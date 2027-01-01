package com.google.android.gms.internal.ads;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzjb extends IllegalStateException {
    public zzjb(int i2, int i3) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21 + String.valueOf(i3).length() + 1);
        v10.p(i2, i3, "Buffer too small (", " < ", sb);
        sb.append(")");
        super(sb.toString());
    }
}
