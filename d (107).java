package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import defpackage.apa;
import defpackage.dpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends f {
    public final int a;

    public d(int i2) {
        this.a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.a == ((d) obj).a;
    }

    public final int hashCode() {
        apa apaVar = dpa.b;
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Countdown(seconds=");
        apa apaVar = dpa.b;
        sb.append((Object) String.valueOf(((long) this.a) & 4294967295L));
        sb.append(')');
        return sb.toString();
    }
}
