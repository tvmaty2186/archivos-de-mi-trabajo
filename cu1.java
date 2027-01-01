package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cu1 implements lc2, k29, z3a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cu1(Object obj, long j, Object obj2) {
        this.a = obj;
        this.c = obj2;
        this.b = j;
    }

    @Override // defpackage.k29
    public Object apply(Object obj) {
        String str = (String) this.a;
        LogEventDropped$Reason logEventDropped$Reason = (LogEventDropped$Reason) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(logEventDropped$Reason.getNumber())});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(ij6.l(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(logEventDropped$Reason.getNumber())});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(logEventDropped$Reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.z3a
    public Object execute() {
        lwa lwaVar = (lwa) this.a;
        y90 y90Var = (y90) this.c;
        m29 m29Var = lwaVar.c;
        long time = lwaVar.g.getTime() + this.b;
        m29Var.getClass();
        m29Var.i(new i29(time, y90Var));
        return null;
    }

    @Override // defpackage.lc2
    public void g(tb8 tb8Var) {
        ((bu1) tb8Var.get()).c((String) this.a, this.b, (s90) this.c);
    }

    public /* synthetic */ cu1(String str, long j, s90 s90Var) {
        this.a = str;
        this.b = j;
        this.c = s90Var;
    }
}
