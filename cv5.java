package defpackage;

import androidx.work.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cv5 extends fv5 {
    public final a a = a.b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cv5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cv5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (cv5.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
