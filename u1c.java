package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u1c {
    public final Integer a;
    public final float b;
    public final float c;
    public final float d;

    public u1c(Integer num, float f, float f2, float f3) {
        this.a = num;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1c)) {
            return false;
        }
        u1c u1cVar = (u1c) obj;
        return this.a.equals(u1cVar.a) && Float.compare(this.b, u1cVar.b) == 0 && Float.compare(this.c, u1cVar.c) == 0 && Float.compare(this.d, u1cVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + js1.a(this.c, js1.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(backgroundColor=");
        sb.append(this.a);
        sb.append(", alphaThreshold=");
        sb.append(this.b);
        sb.append(", tolerance=");
        sb.append(this.c);
        sb.append(", brightnessThreshold=");
        return ij6.p(sb, this.d, ')');
    }
}
