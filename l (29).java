package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l {
    public final boolean a;
    public final float b;
    public final int c;
    public final int d;

    public l(boolean z, int i2, float f, int i3) {
        this.a = z;
        this.b = f;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a == lVar.a && Float.compare(this.b, lVar.b) == 0 && this.c == lVar.c && this.d == lVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ij6.d(this.c, js1.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdaptiveBlurConfig(enabled=");
        sb.append(this.a);
        sb.append(", gapThresholdFraction=");
        sb.append(this.b);
        sb.append(", creativeWidthPx=");
        sb.append(this.c);
        sb.append(", creativeHeightPx=");
        return v10.g(sb, this.d, ')');
    }

    public /* synthetic */ l() {
        this(false, 0, 0.1f, 0);
    }
}
