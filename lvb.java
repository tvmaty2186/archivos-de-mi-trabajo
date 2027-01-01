package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface lvb {
    default void b(String str, Set set) {
        str.getClass();
        set.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            kvb kvbVar = new kvb((String) it.next(), str);
            jw jwVar = (jw) this;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jwVar.b;
            workDatabase_Impl.assertNotSuspendingTransaction();
            workDatabase_Impl.beginTransaction();
            try {
                ((df2) jwVar.c).e(kvbVar);
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
            } catch (Throwable th) {
                workDatabase_Impl.endTransaction();
                throw th;
            }
        }
    }
}
