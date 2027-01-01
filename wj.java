package defpackage;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wj implements tr0, yj, lc2 {
    public final /* synthetic */ xj a;

    public /* synthetic */ wj(xj xjVar) {
        this.a = xjVar;
    }

    @Override // defpackage.tr0
    public void b(zt1 zt1Var) {
        xj xjVar = this.a;
        synchronized (xjVar) {
            try {
                if (((tr0) xjVar.c) instanceof xn2) {
                    ((ArrayList) xjVar.a).add(zt1Var);
                }
                ((tr0) xjVar.c).b(zt1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yj
    public void e(Bundle bundle) {
        ((yj) this.a.b).e(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lc2
    public void g(tb8 tb8Var) {
        xj xjVar = this.a;
        uj ujVar = (uj) tb8Var.get();
        aa4 aa4Var = new aa4(ujVar, 11);
        int i2 = 0;
        Object[] objArr = 0;
        py5 py5Var = new py5(3, (boolean) (0 == true ? 1 : 0));
        vj vjVar = (vj) ujVar;
        fi4 fi4VarB = vjVar.b("clx", py5Var);
        if (fi4VarB == null) {
            fi4VarB = vjVar.b("crash", py5Var);
        }
        if (fi4VarB != null) {
            aa4 aa4Var2 = new aa4(6, (boolean) (objArr == true ? 1 : 0));
            jw jwVar = new jw(aa4Var);
            synchronized (xjVar) {
                try {
                    ArrayList arrayList = (ArrayList) xjVar.a;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        aa4Var2.b = (zt1) obj;
                    }
                    py5Var.c = aa4Var2;
                    py5Var.b = jwVar;
                    xjVar.c = aa4Var2;
                    xjVar.b = jwVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
