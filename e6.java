package defpackage;

import com.newleaf.app.android.victor.download.ActiveSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e6 {
    public final gz2 a;
    public final pz2 b;
    public final int c;
    public final dz2 d;
    public final ActiveSource e;
    public volatile boolean f;

    public e6(gz2 gz2Var, pz2 pz2Var, dz2 dz2Var, ActiveSource activeSource) {
        gz2Var.getClass();
        activeSource.getClass();
        int i2 = pz2Var.b;
        this.a = gz2Var;
        this.b = pz2Var;
        this.c = i2;
        this.d = dz2Var;
        this.e = activeSource;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e6) {
            e6 e6Var = (e6) obj;
            if (Intrinsics.b(this.a, e6Var.a) && this.b.equals(e6Var.b) && this.c == e6Var.c && this.d == e6Var.d && this.e == e6Var.e && this.f == e6Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ij6.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ActiveTask(req=" + this.a + ", task=" + this.b + ", taskId=" + this.c + ", listener=" + this.d + ", source=" + this.e + ", running=" + this.f + ")";
    }
}
