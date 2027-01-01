package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ica extends ju1 {
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3009h;

    public ica() {
        this.g = false;
        this.f3009h = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ica)) {
            return false;
        }
        ica icaVar = (ica) obj;
        return this.f3009h == icaVar.f3009h && this.g == icaVar.g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.g), Boolean.valueOf(this.f3009h)});
    }

    public ica(boolean z) {
        this.g = true;
        this.f3009h = z;
    }
}
