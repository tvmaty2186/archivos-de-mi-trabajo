package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k09 {
    public final n74 a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3450h;

    public k09(n74 n74Var) {
        this.a = n74Var;
    }

    public final void a() {
        if (this.g) {
            this.g = false;
            if (this.f3450h) {
                o74 o74Var = this.a.a;
                if (o74Var.m) {
                    o74Var.G.f = false;
                }
                o74Var.m = false;
                o74Var.t = true;
                this.f3450h = false;
            }
        }
    }
}
