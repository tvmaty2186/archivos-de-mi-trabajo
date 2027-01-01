package defpackage;

import androidx.work.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ev5 extends fv5 {
    public final a a;

    public ev5(a aVar) {
        this.a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ev5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ev5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (ev5.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
