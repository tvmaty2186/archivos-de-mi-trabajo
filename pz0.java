package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pz0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WorkDatabase b;
    public final /* synthetic */ String c;
    public final /* synthetic */ a d;

    public /* synthetic */ pz0(WorkDatabase workDatabase, String str, a aVar, int i2) {
        this.a = i2;
        this.b = workDatabase;
        this.c = str;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = 0;
        a aVar = this.d;
        String str = this.c;
        WorkDatabase workDatabase = this.b;
        switch (i2) {
            case 0:
                jvb jvbVar = (jvb) workDatabase.workSpecDao();
                jvbVar.getClass();
                e09 e09VarA = e09.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                e09VarA.t(1, str);
                WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(cursorQuery.getString(0));
                    }
                    cursorQuery.close();
                    e09VarA.release();
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        androidx.work.impl.utils.a.a(aVar, (String) obj);
                    }
                    return;
                } catch (Throwable th) {
                    cursorQuery.close();
                    e09VarA.release();
                    throw th;
                }
            default:
                jvb jvbVar2 = (jvb) workDatabase.workSpecDao();
                jvbVar2.getClass();
                e09 e09VarA2 = e09.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                e09VarA2.t(1, str);
                WorkDatabase_Impl workDatabase_Impl2 = jvbVar2.a;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                Cursor cursorQuery2 = workDatabase_Impl2.query(e09VarA2, (CancellationSignal) null);
                try {
                    ArrayList arrayList2 = new ArrayList(cursorQuery2.getCount());
                    while (cursorQuery2.moveToNext()) {
                        arrayList2.add(cursorQuery2.getString(0));
                    }
                    cursorQuery2.close();
                    e09VarA2.release();
                    int size2 = arrayList2.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        androidx.work.impl.utils.a.a(aVar, (String) obj2);
                    }
                    return;
                } catch (Throwable th2) {
                    cursorQuery2.close();
                    e09VarA2.release();
                    throw th2;
                }
        }
    }
}
