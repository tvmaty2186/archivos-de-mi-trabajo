package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import defpackage.js1;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final String a;
    public final String b;
    public final float c;
    public final long d;

    public a(String str, String str2, float f, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && Intrinsics.b(this.b, aVar.b) && Float.compare(this.c, aVar.c) == 0 && this.d == aVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + js1.a(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreativeRenderingCheckParams(eventUrl=");
        sb.append(this.a);
        sb.append(", creativeType=");
        sb.append(this.b);
        sb.append(", opacityRate=");
        sb.append(this.c);
        sb.append(", captureDelayMillis=");
        return js1.j(sb, this.d, ')');
    }
}
