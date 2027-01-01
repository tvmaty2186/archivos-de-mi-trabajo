package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gu9 extends ju1 {
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2889h;

    public gu9(int i2, float f) {
        boolean z = false;
        jna.c("maxStars must be a positive integer", i2 > 0);
        if (f >= 0.0f && f <= i2) {
            z = true;
        }
        jna.c("starRating is out of range [0, maxStars]", z);
        this.g = i2;
        this.f2889h = f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gu9)) {
            return false;
        }
        gu9 gu9Var = (gu9) obj;
        return this.g == gu9Var.g && this.f2889h == gu9Var.f2889h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), Float.valueOf(this.f2889h)});
    }

    public gu9(int i2) {
        jna.c("maxStars must be a positive integer", i2 > 0);
        this.g = i2;
        this.f2889h = -1.0f;
    }
}
