package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ad2 implements fd2, z3a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ad2(lwa lwaVar, Iterable iterable, y90 y90Var, long j) {
        this.a = 2;
        this.b = lwaVar;
        this.e = iterable;
        this.d = y90Var;
        this.c = j;
    }

    @Override // defpackage.fd2
    public ScheduledFuture a(oz6 oz6Var) {
        int i2 = this.a;
        int i3 = 1;
        Object obj = this.d;
        long j = this.c;
        Object obj2 = this.e;
        ed2 ed2Var = (ed2) this.b;
        switch (i2) {
            case 0:
                return ed2Var.b.schedule(new dd2(ed2Var, (Runnable) obj2, oz6Var, i3), j, (TimeUnit) obj);
            default:
                return ed2Var.b.schedule(new gt0(ed2Var, i3, (Callable) obj2, oz6Var), j, (TimeUnit) obj);
        }
    }

    @Override // defpackage.z3a
    public Object execute() {
        lwa lwaVar = (lwa) this.b;
        Iterable iterable = (Iterable) this.e;
        y90 y90Var = (y90) this.d;
        m29 m29Var = lwaVar.c;
        m29Var.getClass();
        if (iterable.iterator().hasNext()) {
            String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(m29.p(iterable));
            SQLiteDatabase sQLiteDatabaseD = m29Var.d();
            sQLiteDatabaseD.beginTransaction();
            try {
                sQLiteDatabaseD.compileStatement(strConcat).execute();
                Cursor cursorRawQuery = sQLiteDatabaseD.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                try {
                    Cursor cursor = cursorRawQuery;
                    while (cursor.moveToNext()) {
                        m29Var.m(cursor.getInt(0), LogEventDropped$Reason.MAX_RETRIES_REACHED, cursor.getString(1));
                    }
                    cursorRawQuery.close();
                    sQLiteDatabaseD.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    sQLiteDatabaseD.setTransactionSuccessful();
                    sQLiteDatabaseD.endTransaction();
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                sQLiteDatabaseD.endTransaction();
                throw th2;
            }
        }
        m29Var.i(new i29(lwaVar.g.getTime() + this.c, y90Var));
        return null;
    }

    public /* synthetic */ ad2(ed2 ed2Var, Object obj, long j, TimeUnit timeUnit, int i2) {
        this.a = i2;
        this.b = ed2Var;
        this.e = obj;
        this.c = j;
        this.d = timeUnit;
    }
}
