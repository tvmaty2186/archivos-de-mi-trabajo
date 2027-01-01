package defpackage;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.w0;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j20 {
    public static final j20 d;
    public final int a;
    public final int b;
    public final ImmutableSet c;

    static {
        j20 j20Var;
        if (jya.a >= 33) {
            w0 w0Var = new w0(4);
            for (int i2 = 1; i2 <= 10; i2++) {
                w0Var.a(Integer.valueOf(jya.s(i2)));
            }
            j20Var = new j20(2, w0Var.b());
        } else {
            j20Var = new j20(2, 10);
        }
        d = j20Var;
    }

    public j20(int i2, Set set) {
        this.a = i2;
        ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Collection) set);
        this.c = immutableSetCopyOf;
        cva it = immutableSetCopyOf.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j20)) {
            return false;
        }
        j20 j20Var = (j20) obj;
        return this.a == j20Var.a && this.b == j20Var.b && Objects.equals(this.c, j20Var.c);
    }

    public final int hashCode() {
        int i2 = ((this.a * 31) + this.b) * 31;
        ImmutableSet immutableSet = this.c;
        return i2 + (immutableSet == null ? 0 : immutableSet.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public j20(int i2, int i3) {
        this.a = i2;
        this.b = i3;
        this.c = null;
    }
}
