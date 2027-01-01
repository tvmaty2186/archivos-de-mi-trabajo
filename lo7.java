package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class lo7 {
    public ArrayList a;
    public boolean b;
    public boolean c;
    public go7[] d;

    static {
        new ConcurrentHashMap();
    }

    public static Object[] d(List list) {
        int size = list.size();
        if (size == 0) {
            io7 io7Var = io7.b;
            return new Object[]{io7Var, io7Var};
        }
        if (size == 1) {
            return new Object[]{list.get(0), list.get(1)};
        }
        eo7 eo7Var = new eo7(list);
        return new Object[]{eo7Var, eo7Var};
    }

    public static do7 e(List list, boolean z, boolean z2) {
        if (z && z2) {
            j2b.h("Builder has created neither a printer nor a parser");
            return null;
        }
        int size = list.size();
        if (size >= 2 && (list.get(0) instanceof jo7)) {
            jo7 jo7Var = (jo7) list.get(0);
            if (jo7Var.f == null && jo7Var.d == null) {
                do7 do7VarE = e(list.subList(2, size), z, z2);
                no7 no7Var = do7VarE.a;
                mo7 mo7Var = do7VarE.b;
                jo7Var.d = no7Var;
                jo7Var.f = mo7Var;
                return new do7(jo7Var, jo7Var);
            }
        }
        Object[] objArrD = d(list);
        if (z) {
            return new do7(null, (mo7) objArrD[1]);
        }
        return z2 ? new do7((no7) objArrD[0], null) : new do7((no7) objArrD[0], (mo7) objArrD[1]);
    }

    public final void a(no7 no7Var, mo7 mo7Var) {
        this.a.add(no7Var);
        this.a.add(mo7Var);
        this.b = this.b;
        this.c = this.c;
    }

    public final void b(int i2) {
        go7 go7Var = new go7(i2, this.d);
        a(go7Var, go7Var);
        this.d[i2] = go7Var;
    }

    public final void c(String str) {
        Object objE;
        Object objE2;
        ko7 ko7Var = new ko7(str);
        if (this.a.size() > 0) {
            objE = yz0.e(2, this.a);
            objE2 = yz0.e(1, this.a);
        } else {
            objE = null;
            objE2 = null;
        }
        if (objE == null || objE2 == null || objE != objE2 || !(objE instanceof go7)) {
            j2b.h("No field to apply suffix to");
            return;
        }
        go7 go7Var = new go7((go7) objE, ko7Var);
        ArrayList arrayList = this.a;
        arrayList.set(arrayList.size() - 2, go7Var);
        ArrayList arrayList2 = this.a;
        arrayList2.set(arrayList2.size() - 1, go7Var);
        this.d[go7Var.d] = go7Var;
    }
}
