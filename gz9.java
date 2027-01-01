package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gz9 extends i03 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;

    public gz9(int i2, int i3, float f, float f2, int i4) {
        f2 = (i4 & 2) != 0 ? 4.0f : f2;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        this.a = f;
        this.b = f2;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz9)) {
            return false;
        }
        gz9 gz9Var = (gz9) obj;
        return this.a == gz9Var.a && this.b == gz9Var.b && this.c == gz9Var.c && this.d == gz9Var.d;
    }

    public final int hashCode() {
        return ij6.d(this.d, ij6.d(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.a);
        sb.append(", miter=");
        sb.append(this.b);
        sb.append(", cap=");
        String str2 = "Unknown";
        int i2 = this.c;
        if (i2 == 0) {
            str = "Butt";
        } else if (i2 == 1) {
            str = "Round";
        } else {
            str = i2 == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i3 = this.d;
        if (i3 == 0) {
            str2 = "Miter";
        } else if (i3 == 1) {
            str2 = "Round";
        } else if (i3 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
