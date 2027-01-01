package com.google.android.gms.internal.ads;

import defpackage.js1;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzalr implements zzahv {
    public final int zza;
    public final long zzb;
    public final int zzc;

    public zzalr(int i2, long j, int i3) {
        this.zza = i2;
        this.zzb = j;
        this.zzc = i3;
    }

    public final String toString() {
        String strZzA = zzfq.zzA(this.zza);
        int length = strZzA.length();
        long j = this.zzb;
        int length2 = String.valueOf(j).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(js1.c(length, 29, length2, 16, String.valueOf(i2).length()) + 1);
        js1.s(sb, "AtomSizeTooSmall{type=", strZzA, ", size=");
        yz0.r(sb, j, ", minHeaderSize=", i2);
        sb.append("}");
        return sb.toString();
    }
}
