package defpackage;

import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y5b {
    public static final v54 c = new v54(18);
    public final int a;
    public final int b;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public y5b(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(y5b.class)) {
            y5b y5bVar = (y5b) obj;
            if (this.b == y5bVar.b && this.a == y5bVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b));
    }

    public final String toString() {
        return ij6.j(this.a, this.b, "[", ", ", "]");
    }
}
