package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xi7 implements wi7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public xi7(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xi7)) {
            return false;
        }
        xi7 xi7Var = (xi7) obj;
        return yz2.a(this.a, xi7Var.a) && yz2.a(this.b, xi7Var.b) && yz2.a(this.c, xi7Var.c) && yz2.a(this.d, xi7Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) yz2.b(this.a)) + ", top=" + ((Object) yz2.b(this.b)) + ", end=" + ((Object) yz2.b(this.c)) + ", bottom=" + ((Object) yz2.b(this.d)) + ')';
    }
}
