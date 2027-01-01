package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nv5 {
    public final Object a;
    public xp3 b = new xp3(0);
    public boolean c;
    public boolean d;

    public nv5(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nv5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nv5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
