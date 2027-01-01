package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class au5 extends lu0 {
    public final /* synthetic */ int p;

    @Override // defpackage.lu0
    public final void h0(Object obj, int i2, Object obj2, Object obj3) {
        switch (this.p) {
            case 0:
                cc7 cc7Var = (cc7) obj;
                dc7 dc7Var = (dc7) obj2;
                bu5 bu5Var = (bu5) obj3;
                if (i2 == 1) {
                    cc7Var.onItemRangeChanged(dc7Var, bu5Var.a, bu5Var.b);
                } else if (i2 == 2) {
                    cc7Var.onItemRangeInserted(dc7Var, bu5Var.a, bu5Var.b);
                } else if (i2 == 3) {
                    cc7Var.onItemRangeMoved(dc7Var, bu5Var.a, bu5Var.c, bu5Var.b);
                } else if (i2 == 4) {
                    cc7Var.onItemRangeRemoved(dc7Var, bu5Var.a, bu5Var.b);
                } else {
                    cc7Var.onChanged(dc7Var);
                }
                break;
            default:
                ((ac7) obj).a((bc7) obj2, i2);
                break;
        }
    }
}
