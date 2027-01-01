package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class om7 extends wm7 {
    public final float c;

    public om7(float f) {
        super(3);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof om7) && Float.valueOf(this.c).equals(Float.valueOf(((om7) obj).c));
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return ij6.p(new StringBuilder("RelativeHorizontalTo(dx="), this.c, ')');
    }
}
