package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tn6 implements tj6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public tn6(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tn6.class == obj.getClass()) {
            tn6 tn6Var = (tn6) obj;
            if (this.a == tn6Var.a && this.b == tn6Var.b && this.c == tn6Var.c && this.d == tn6Var.d && this.e == tn6Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return jna.G(this.e) + ((jna.G(this.d) + ((jna.G(this.c) + ((jna.G(this.b) + ((jna.G(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
