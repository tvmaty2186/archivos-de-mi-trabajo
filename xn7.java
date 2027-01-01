package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xn7 extends ju1 {
    public final float g;

    public xn7(float f) {
        jna.c("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.g = f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xn7) {
            return this.g == ((xn7) obj).g;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.g)});
    }

    public xn7() {
        this.g = -1.0f;
    }
}
