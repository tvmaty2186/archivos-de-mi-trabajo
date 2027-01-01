package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ri2 {
    public static final String a = vy5.e("DiagnosticsWrkr");

    public static final String a(xub xubVar, lvb lvbVar, p5a p5aVar, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            evb evbVar = (evb) obj;
            tub tubVarK = jr0.k(evbVar);
            String str = evbVar.a;
            o5a o5aVarA = p5aVar.a(tubVarK);
            Integer numValueOf = o5aVarA != null ? Integer.valueOf(o5aVarA.c) : null;
            py5 py5Var = (py5) xubVar;
            py5Var.getClass();
            e09 e09VarA = e09.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            e09VarA.t(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) py5Var.b;
            workDatabase_Impl.assertNotSuspendingTransaction();
            Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
            try {
                ArrayList arrayList2 = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList2.add(cursorQuery.getString(0));
                }
                cursorQuery.close();
                e09VarA.release();
                String strU = CollectionsKt.U(arrayList2, ",", null, null, null, 62);
                String strU2 = CollectionsKt.U(((jw) lvbVar).l(str), ",", null, null, null, 62);
                StringBuilder sbO = js1.o("\n", str, "\t ");
                sbO.append(evbVar.c);
                sbO.append("\t ");
                sbO.append(numValueOf);
                sbO.append("\t ");
                sbO.append(evbVar.b.name());
                sbO.append("\t ");
                sbO.append(strU);
                sbO.append("\t ");
                sbO.append(strU2);
                sbO.append('\t');
                sb.append(sbO.toString());
            } catch (Throwable th) {
                cursorQuery.close();
                e09VarA.release();
                throw th;
            }
        }
        return sb.toString();
    }
}
