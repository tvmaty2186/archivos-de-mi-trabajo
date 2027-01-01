package com.google.android.gms.internal.ads;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsk extends Exception {
    public zzsk(long j, long j2) {
        StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 63 + String.valueOf(j).length());
        ij6.y(sb, j2, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
        sb.append(j);
        super(sb.toString());
    }
}
