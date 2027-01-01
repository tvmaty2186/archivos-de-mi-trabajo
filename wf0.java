package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wf0 extends uf0 {
    public wf0(bc7... bc7VarArr) {
        if (bc7VarArr == null || bc7VarArr.length == 0) {
            return;
        }
        vf0 vf0Var = new vf0(this);
        for (bc7 bc7Var : bc7VarArr) {
            bc7Var.addOnPropertyChangedCallback(vf0Var);
        }
    }

    public wf0() {
    }
}
