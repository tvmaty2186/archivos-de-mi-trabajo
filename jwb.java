package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jwb {
    public int a;
    public float b;
    public int c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwb)) {
            return false;
        }
        jwb jwbVar = (jwb) obj;
        return this.a == jwbVar.a && Float.compare(this.b, jwbVar.b) == 0 && this.c == jwbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + js1.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        int i2 = this.a;
        float f = this.b;
        int i3 = this.c;
        StringBuilder sb = new StringBuilder("ViewPagerPageChangeOffset(position=");
        sb.append(i2);
        sb.append(", positionOffset=");
        sb.append(f);
        sb.append(", positionOffsetPixels=");
        return js1.k(sb, ")", i3);
    }
}
