package com.google.android.gms.internal.ads;

import defpackage.kd4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzawc implements zzawb {
    @Override // com.google.android.gms.internal.ads.zzawb
    public final byte zza(zzawn zzawnVar, int i2) {
        return zzawnVar.zzb(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzawb
    public final zzawn zzb(zzawn zzawnVar, int i2, int i3) {
        byte[] bArr;
        int length;
        if (i2 >= 0 && i2 <= i3 && i3 <= (length = (bArr = zzawnVar.zza).length) && i2 <= i3 && i3 <= length) {
            return new zzawn(zzawn.zzh(bArr, i2, i3 - i2));
        }
        kd4.l();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzawb
    public final zzawb zzc() {
        return new zzawc();
    }
}
