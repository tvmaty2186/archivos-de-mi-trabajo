package com.moloco.sdk.internal.services;

import defpackage.ij6;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public final int a;
    public final float b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1697h;

    public e(int i2, float f, int i3, float f2, float f3, int i4, float f4, float f5) {
        this.a = i2;
        this.b = f;
        this.c = i3;
        this.d = f2;
        this.e = f3;
        this.f = i4;
        this.g = f4;
        this.f1697h = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && Float.compare(this.b, eVar.b) == 0 && this.c == eVar.c && Float.compare(this.d, eVar.d) == 0 && Float.compare(this.e, eVar.e) == 0 && this.f == eVar.f && Float.compare(this.g, eVar.g) == 0 && Float.compare(this.f1697h, eVar.f1697h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1697h) + js1.a(this.g, ij6.d(this.f, js1.a(this.e, js1.a(this.d, ij6.d(this.c, js1.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenInfo(screenWidthPx=");
        sb.append(this.a);
        sb.append(", screenWidthDp=");
        sb.append(this.b);
        sb.append(", screenHeightPx=");
        sb.append(this.c);
        sb.append(", screenHeightDp=");
        sb.append(this.d);
        sb.append(", density=");
        sb.append(this.e);
        sb.append(", dpi=");
        sb.append(this.f);
        sb.append(", xdpi=");
        sb.append(this.g);
        sb.append(", ydpi=");
        return ij6.p(sb, this.f1697h, ')');
    }
}
