package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rr6 {
    public final /* synthetic */ int a = 0;
    public float b;
    public float c;
    public float d;
    public float e;

    public rr6(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public void a(float f, float f2, float f3, float f4) {
        this.b = Math.max(f, this.b);
        this.c = Math.max(f2, this.c);
        this.d = Math.min(f3, this.d);
        this.e = Math.min(f4, this.e);
    }

    public boolean b() {
        return this.b >= this.d || this.c >= this.e;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "MutableRect(" + jx6.K(this.b) + ", " + jx6.K(this.c) + ", " + jx6.K(this.d) + ", " + jx6.K(this.e) + ')';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rr6() {
    }
}
