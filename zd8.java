package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zd8 {
    public static final zd8 c = new zd8(0, 0);
    public final int a;
    public final int b;

    public zd8(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(zd8.class.getSimpleName());
        sb.append("[position = ");
        sb.append(this.a);
        sb.append(", length = ");
        return js1.k(sb, "]", this.b);
    }
}
