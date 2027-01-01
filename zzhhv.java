package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhhv implements zzhoj {
    static final /* synthetic */ zzhhv zza = new zzhhv();

    private /* synthetic */ zzhhv() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhic zzhicVar = (zzhic) zzhgtVar;
        int i2 = zzhhy.zza;
        if (zzhicVar.zzc() != 16 && zzhicVar.zzc() != 32) {
            j2b.m("AES key size must be 16 or 32 bytes");
            return null;
        }
        zzhht zzhhtVar = new zzhht(null);
        zzhhtVar.zza(zzhicVar);
        zzhhtVar.zzd(num);
        zzhhtVar.zzb(zzidz.zzb(zzhicVar.zzc()));
        zzhhtVar.zzc(zzidz.zzb(zzhicVar.zzd()));
        return zzhhtVar.zze();
    }
}
