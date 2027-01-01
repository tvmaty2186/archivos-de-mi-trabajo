package defpackage;

import io.bidmachine.rendering.internal.adform.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class y3c implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws1 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y3c(Object obj, ws1 ws1Var, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = ws1Var;
    }

    @Override // defpackage.h49
    public final void p() {
        switch (this.a) {
            case 0:
                ((d8c) this.c).pause();
                break;
            case 1:
                ((d8c) this.c).play();
                break;
            case 2:
                ((o) this.c).l();
                break;
            default:
                a aVar = (a) ((nib) this.c);
                aVar.u = false;
                aVar.C(aVar.t);
                break;
        }
    }
}
