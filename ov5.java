package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ov5 {
    public final Object a;
    public xp3 b = new xp3(1);
    public boolean c;
    public boolean d;

    public ov5(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ov5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ov5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
