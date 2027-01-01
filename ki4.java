package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ki4 extends ju1 {
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3500h;

    public ki4() {
        this.g = false;
        this.f3500h = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ki4)) {
            return false;
        }
        ki4 ki4Var = (ki4) obj;
        return this.f3500h == ki4Var.f3500h && this.g == ki4Var.g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.g), Boolean.valueOf(this.f3500h)});
    }

    public ki4(boolean z) {
        this.g = true;
        this.f3500h = z;
    }
}
