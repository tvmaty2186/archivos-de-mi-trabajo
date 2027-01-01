package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tg1 {
    public final boolean a;
    public final int b;
    public final int c;

    public tg1(boolean z, int i2, int i3) {
        this.a = z;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg1)) {
            return false;
        }
        tg1 tg1Var = (tg1) obj;
        return this.a == tg1Var.a && this.b == tg1Var.b && this.c == tg1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComicScrollerData(fromUser=");
        sb.append(this.a);
        sb.append(", chapterIndex=");
        sb.append(this.b);
        sb.append(", scrollerOffset=");
        return js1.k(sb, ")", this.c);
    }
}
