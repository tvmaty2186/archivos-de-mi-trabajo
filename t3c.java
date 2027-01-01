package defpackage;

import io.bidmachine.rendering.internal.adform.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class t3c implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws1 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ t3c(Object obj, ws1 ws1Var, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = z;
        this.b = ws1Var;
    }

    @Override // defpackage.h49
    public final void p() {
        switch (this.a) {
            case 0:
                i54 i54Var = (i54) this.c;
                boolean z = this.d;
                boolean z2 = i54Var.c != z;
                i54Var.c = z;
                if (z) {
                    i54Var.k();
                } else {
                    i54Var.m();
                }
                if (z2) {
                    i54Var.h(z);
                }
                break;
            default:
                a aVar = (a) ((nib) this.c);
                aVar.C(this.d);
                aVar.u = true;
                break;
        }
    }
}
