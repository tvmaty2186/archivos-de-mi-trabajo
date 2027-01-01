package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jwa implements z3a {
    public final /* synthetic */ int a;
    public final /* synthetic */ m29 b;

    public /* synthetic */ jwa(m29 m29Var, int i2) {
        this.a = i2;
        this.b = m29Var;
    }

    @Override // defpackage.z3a
    public final Object execute() {
        int i2 = this.a;
        m29 m29Var = this.b;
        switch (i2) {
            case 0:
                m29Var.getClass();
                int i3 = z91.e;
                ve9 ve9Var = new ve9(8, false);
                ve9Var.c = null;
                ve9Var.d = new ArrayList();
                ve9Var.e = null;
                ve9Var.b = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseD = m29Var.d();
                sQLiteDatabaseD.beginTransaction();
                try {
                    z91 z91Var = (z91) m29.r(sQLiteDatabaseD.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new cd(m29Var, 22, map, ve9Var));
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return z91Var;
                } finally {
                    sQLiteDatabaseD.endTransaction();
                }
            default:
                long time = m29Var.b.getTime() - m29Var.d.d;
                SQLiteDatabase sQLiteDatabaseD2 = m29Var.d();
                sQLiteDatabaseD2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(time)};
                    Cursor cursorRawQuery = sQLiteDatabaseD2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    try {
                        Cursor cursor = cursorRawQuery;
                        while (cursor.moveToNext()) {
                            m29Var.m(cursor.getInt(0), LogEventDropped$Reason.MESSAGE_TOO_OLD, cursor.getString(1));
                        }
                        cursorRawQuery.close();
                        int iDelete = sQLiteDatabaseD2.delete("events", "timestamp_ms < ?", strArr);
                        sQLiteDatabaseD2.setTransactionSuccessful();
                        sQLiteDatabaseD2.endTransaction();
                        return Integer.valueOf(iDelete);
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseD2.endTransaction();
                    throw th2;
                }
        }
    }
}
