package defpackage;

import com.facebook.datasource.c;
import com.facebook.datasource.d;
import com.facebook.datasource.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends d {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q0 c;

    public o0(q0 q0Var, String str, boolean z) {
        this.c = q0Var;
        this.a = str;
        this.b = z;
    }

    @Override // com.facebook.datasource.d, com.facebook.datasource.g
    public final void a(e eVar) {
        c cVar = (c) eVar;
        boolean zF = cVar.f();
        float fD = cVar.d();
        String str = this.a;
        q0 q0Var = this.c;
        if (!q0Var.g(str, cVar)) {
            q0Var.h("ignore_old_datasource @ onProgress", null);
            cVar.close();
        } else {
            if (zF) {
                return;
            }
            d74 d74Var = q0Var.f;
            ak3 ak3Var = d74Var.e;
            if (ak3Var.c(3) == null) {
                return;
            }
            ak3Var.r++;
            d74Var.i(fD);
            ak3Var.a();
        }
    }

    @Override // com.facebook.datasource.d
    public final void d(e eVar) {
        c cVar = (c) eVar;
        this.c.k(this.a, cVar, cVar.c(), true);
    }

    @Override // com.facebook.datasource.d
    public final void e(c cVar) {
        boolean zF = cVar.f();
        float fD = cVar.d();
        Object result = cVar.getResult();
        q0 q0Var = this.c;
        if (result != null) {
            q0Var.l(this.a, cVar, result, fD, zF, this.b, false);
        } else if (zF) {
            q0Var.k(this.a, cVar, new NullPointerException(), true);
        }
    }
}
