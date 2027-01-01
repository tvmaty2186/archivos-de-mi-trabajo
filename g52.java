package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g52 implements jv5, kv5, kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ g52(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // defpackage.kq5
    public Object get() {
        switch (this.a) {
            case 2:
                return dv9.h("Sending event to server - ", this.b);
            case 3:
            case 4:
            case 5:
            default:
                return ij6.o("Video at third quartile: ", this.b, '%');
            case 6:
                return ij6.o("Video started: ", this.b, '%');
            case 7:
                return ij6.o("Video at first quartile: ", this.b, '%');
            case 8:
                return ij6.o("Video at midpoint: ", this.b, '%');
        }
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                ck ckVar = (ck) obj;
                ckVar.getClass();
                fe6 fe6Var = (fe6) ckVar;
                if (i3 == 1) {
                    fe6Var.v = true;
                }
                fe6Var.l = i3;
                break;
            case 1:
                dk dkVar = (dk) obj;
                dkVar.getClass();
                ge6 ge6Var = (ge6) dkVar;
                if (i3 == 1) {
                    ge6Var.u = true;
                }
                ge6Var.k = i3;
                break;
            case 2:
            default:
                ((ou7) obj).m(i3);
                break;
            case 3:
                ((ou7) obj).onRepeatModeChanged(i3);
                break;
            case 4:
                ((pu7) obj).onRepeatModeChanged(i3);
                break;
        }
    }

    public /* synthetic */ g52(Object obj, int i2, Object obj2, Object obj3, int i3) {
        this.a = i3;
        this.b = i2;
    }
}
