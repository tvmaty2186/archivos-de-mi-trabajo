package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase_Impl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface p5a {
    default o5a a(tub tubVar) {
        tubVar.getClass();
        String str = tubVar.a;
        int i2 = tubVar.b;
        e09 e09VarA = e09.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        e09VarA.t(1, str);
        e09VarA.e(2, i2);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ((pq) this).a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? new o5a(cursorQuery.getString(rv.G(cursorQuery, "work_spec_id")), cursorQuery.getInt(rv.G(cursorQuery, "generation")), cursorQuery.getInt(rv.G(cursorQuery, "system_id"))) : null;
        } finally {
            cursorQuery.close();
            e09VarA.release();
        }
    }
}
