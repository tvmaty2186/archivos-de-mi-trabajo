package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m69 {
    public static final /* synthetic */ int a = 0;

    static {
        vy5.e("Schedulers");
    }

    public static void a(jvb jvbVar, b4a b4aVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            b4aVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jvbVar.j(jCurrentTimeMillis, ((evb) obj).a);
            }
        }
    }

    public static void b(tm1 tm1Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        fvb fvbVarWorkSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            jvb jvbVar = (jvb) fvbVarWorkSpecDao;
            ArrayList arrayListD = jvbVar.d();
            a(jvbVar, tm1Var.d, arrayListD);
            ArrayList arrayListC = jvbVar.c(tm1Var.l);
            a(jvbVar, tm1Var.d, arrayListC);
            arrayListC.addAll(arrayListD);
            ArrayList arrayListB = jvbVar.b();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (arrayListC.size() > 0) {
                evb[] evbVarArr = (evb[]) arrayListC.toArray(new evb[arrayListC.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k69 k69Var = (k69) it.next();
                    if (k69Var.b()) {
                        k69Var.a(evbVarArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                evb[] evbVarArr2 = (evb[]) arrayListB.toArray(new evb[arrayListB.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    k69 k69Var2 = (k69) it2.next();
                    if (!k69Var2.b()) {
                        k69Var2.a(evbVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
