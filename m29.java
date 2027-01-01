package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m29 implements Closeable {
    public static final y83 f = new y83("proto");
    public final r69 a;
    public final ra1 b;
    public final ra1 c;
    public final x80 d;
    public final Provider e;

    public m29(ra1 ra1Var, ra1 ra1Var2, x80 x80Var, r69 r69Var, Provider provider) {
        this.a = r69Var;
        this.b = ra1Var;
        this.c = ra1Var2;
        this.d = x80Var;
        this.e = provider;
    }

    public static Long h(SQLiteDatabase sQLiteDatabase, y90 y90Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(y90Var.a, String.valueOf(w68.a(y90Var.c))));
        byte[] bArr = y90Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{DynamicRoomEventStore.ID_COLUMN}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            Cursor cursor = cursorQuery;
            return !cursor.moveToNext() ? null : Long.valueOf(cursor.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String p(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((l90) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object r(Cursor cursor, k29 k29Var) {
        try {
            return k29Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final SQLiteDatabase d() {
        r69 r69Var = this.a;
        Objects.requireNonNull(r69Var);
        gx8 gx8Var = new gx8(9);
        ra1 ra1Var = this.c;
        long time = ra1Var.getTime();
        while (true) {
            try {
                return r69Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (ra1Var.getTime() >= ((long) this.d.c) + time) {
                    gx8Var.apply(e);
                    throw null;
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object i(k29 k29Var) {
        SQLiteDatabase sQLiteDatabaseD = d();
        sQLiteDatabaseD.beginTransaction();
        try {
            Object objApply = k29Var.apply(sQLiteDatabaseD);
            sQLiteDatabaseD.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    public final ArrayList k(SQLiteDatabase sQLiteDatabase, y90 y90Var, int i2) {
        ArrayList arrayList = new ArrayList();
        Long lH = h(sQLiteDatabase, y90Var);
        if (lH == null) {
            return arrayList;
        }
        r(sQLiteDatabase.query("events", new String[]{DynamicRoomEventStore.ID_COLUMN, "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lH.toString()}, null, null, null, String.valueOf(i2)), new cd(this, 21, arrayList, y90Var));
        return arrayList;
    }

    public final void m(long j, LogEventDropped$Reason logEventDropped$Reason, String str) {
        i(new cu1(str, j, logEventDropped$Reason));
    }

    public final Object n(z3a z3aVar) {
        SQLiteDatabase sQLiteDatabaseD = d();
        gx8 gx8Var = new gx8(8);
        ra1 ra1Var = this.c;
        long time = ra1Var.getTime();
        while (true) {
            try {
                sQLiteDatabaseD.beginTransaction();
                try {
                    Object objExecute = z3aVar.execute();
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseD.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (ra1Var.getTime() >= ((long) this.d.c) + time) {
                    gx8Var.apply(e);
                    throw null;
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
