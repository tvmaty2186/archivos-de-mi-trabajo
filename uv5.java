package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv5 {
    public final jc7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ vv5 d;

    public uv5(vv5 vv5Var, jc7 jc7Var) {
        this.d = vv5Var;
        this.a = jc7Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i2 = z ? 1 : -1;
        vv5 vv5Var = this.d;
        vv5Var.changeActiveCounter(i2);
        if (this.b) {
            vv5Var.dispatchingValue(this);
        }
    }

    public boolean c(ds5 ds5Var) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
