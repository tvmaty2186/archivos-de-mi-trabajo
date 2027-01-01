package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class a44 implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ c44 b;

    public /* synthetic */ a44(c44 c44Var, int i2) {
        this.a = i2;
        this.b = c44Var;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        c44 c44Var = this.b;
        switch (i2) {
            case 0:
                pz pzVar = c44Var.c;
                if (pzVar != null) {
                    pzVar.F(c44Var);
                }
                break;
            case 1:
                pz pzVar2 = c44Var.c;
                if (pzVar2 != null) {
                    pzVar2.onAdLoaded(c44Var);
                }
                break;
            default:
                pz pzVar3 = c44Var.c;
                if (pzVar3 != null) {
                    pzVar3.onAdExpired(c44Var);
                }
                break;
        }
    }
}
