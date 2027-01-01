package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class asb {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                asb asbVar = (asb) arrayList.get(i2);
                if (this.e == asbVar.b) {
                    c(this.c, asbVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(et5 et5Var, int i2) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        mo1 mo1Var = (mo1) ((lo1) arrayList.get(0)).V;
        et5Var.t();
        mo1Var.b(et5Var, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((lo1) arrayList.get(i3)).b(et5Var, false);
        }
        if (i2 == 0 && mo1Var.D0 > 0) {
            f94.e(mo1Var, et5Var, arrayList, 0);
        }
        if (i2 == 1 && mo1Var.E0 > 0) {
            f94.e(mo1Var, et5Var, arrayList, 1);
        }
        try {
            et5Var.p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            lo1 lo1Var = (lo1) arrayList.get(i4);
            yy5 yy5Var = new yy5(18);
            new WeakReference(lo1Var);
            et5.n(lo1Var.J);
            et5.n(lo1Var.K);
            et5.n(lo1Var.L);
            et5.n(lo1Var.M);
            et5.n(lo1Var.N);
            this.d.add(yy5Var);
        }
        if (i2 == 0) {
            iN = et5.n(mo1Var.J);
            iN2 = et5.n(mo1Var.L);
            et5Var.t();
        } else {
            iN = et5.n(mo1Var.K);
            iN2 = et5.n(mo1Var.M);
            et5Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i2, asb asbVar) {
        int i3 = asbVar.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            lo1 lo1Var = (lo1) obj;
            ArrayList arrayList2 = asbVar.a;
            if (!arrayList2.contains(lo1Var)) {
                arrayList2.add(lo1Var);
            }
            if (i2 == 0) {
                lo1Var.s0 = i3;
            } else {
                lo1Var.t0 = i3;
            }
        }
        this.e = i3;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = this.c;
        if (i2 == 0) {
            str = "Horizontal";
        } else if (i2 == 1) {
            str = "Vertical";
        } else {
            str = i2 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strK = js1.k(sb, "] <", this.b);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            StringBuilder sbS = ij6.s(strK, " ");
            sbS.append(((lo1) obj).k0);
            strK = sbS.toString();
        }
        return strK.concat(" >");
    }
}
