package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nb7 extends yq6 {
    public final Object a;
    public int b;
    public final /* synthetic */ ob7 c;

    public nb7(ob7 ob7Var, int i2) {
        this.c = ob7Var;
        this.a = ob7Var.a[i2];
        this.b = i2;
    }

    @Override // defpackage.wq6
    public final int getCount() {
        int i2 = this.b;
        Object obj = this.a;
        ob7 ob7Var = this.c;
        if (i2 == -1 || i2 >= ob7Var.c || !hya.y(obj, ob7Var.a[i2])) {
            this.b = ob7Var.f(obj);
        }
        int i3 = this.b;
        if (i3 == -1) {
            return 0;
        }
        return ob7Var.b[i3];
    }

    @Override // defpackage.wq6
    public final Object getElement() {
        return this.a;
    }
}
