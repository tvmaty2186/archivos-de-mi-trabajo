package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzidz {
    private final zzidx zza;

    private zzidz(zzidx zzidxVar) {
        this.zza = zzidxVar;
    }

    public static zzidz zza(byte[] bArr, zzhhg zzhhgVar) {
        return new zzidz(zzidx.zza(bArr));
    }

    public static zzidz zzb(int i2) {
        return new zzidz(zzidx.zza(zzhqk.zza(i2)));
    }

    public final byte[] zzc(zzhhg zzhhgVar) {
        return this.zza.zzc();
    }

    public final int zzd() {
        return this.zza.zzd();
    }
}
