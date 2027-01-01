package defpackage;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zx7 {
    public final String a;
    public final np1 b;
    public final Object c;

    static {
        new zx7("");
    }

    public zx7(String str) {
        this.a = str;
        this.b = jya.a >= 31 ? new np1() : null;
        this.c = new Object();
    }

    public final synchronized LogSessionId a() {
        np1 np1Var;
        np1Var = this.b;
        np1Var.getClass();
        return (LogSessionId) np1Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zx7)) {
            return false;
        }
        zx7 zx7Var = (zx7) obj;
        return Objects.equals(this.a, zx7Var.a) && this.b == zx7Var.b && this.c == zx7Var.c;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
