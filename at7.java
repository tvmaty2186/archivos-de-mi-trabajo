package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class at7 {
    public final String a;
    public final String b;
    public final int c;

    public at7(String str, String str2, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at7)) {
            return false;
        }
        at7 at7Var = (at7) obj;
        return this.a.equals(at7Var.a) && this.b.equals(at7Var.b) && this.c == at7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return js1.k(dv9.o("PendingKey(book=", this.a, ", chapter=", this.b, ", multiplier="), ")", this.c);
    }
}
