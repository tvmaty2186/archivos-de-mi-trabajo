package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jqb {
    public final WeakReference a;
    public final String c;
    public final boolean e;
    public volatile boolean b = true;
    public volatile long d = 0;

    public jqb(WeakReference weakReference, String str, boolean z) {
        this.a = weakReference;
        this.c = str;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jqb)) {
            return false;
        }
        jqb jqbVar = (jqb) obj;
        return this.a.equals(jqbVar.a) && this.b == jqbVar.b && this.c.equals(jqbVar.c) && this.d == jqbVar.d && this.e == jqbVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + y02.c(y02.d(qub.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        WeakReference weakReference = this.a;
        boolean z = this.b;
        String str = this.c;
        long j = this.d;
        boolean z2 = this.e;
        StringBuilder sb = new StringBuilder("Meta(ref=");
        sb.append(weakReference);
        sb.append(", visible=");
        sb.append(z);
        sb.append(", owner=");
        qub.y(sb, str, ", lastPausedAtMs=", j);
        sb.append(", isProtected=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }
}
