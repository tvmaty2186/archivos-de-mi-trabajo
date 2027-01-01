package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhjn implements zzhqa {
    static final /* synthetic */ zzhjn zza = new zzhjn();

    private /* synthetic */ zzhjn() {
    }

    @Override // com.google.android.gms.internal.ads.zzhqa
    public final /* synthetic */ Object zza(zzhgc zzhgcVar) throws GeneralSecurityException {
        zzhjy zzhjyVar = (zzhjy) zzhgcVar;
        int i2 = zzhjp.zza;
        String strZzb = zzhjyVar.zze().zzb();
        zzhhq zzhhqVarZzd = zzhjyVar.zze().zzd();
        zzhfw zzhfwVarZzb = zzhgr.zza(strZzb).zzb();
        int i3 = zzhjm.zza;
        try {
            return zzhmq.zzc(new zzhjm(zzhvj.zzc(zzhhj.zza(zzhhqVarZzd, zzhhf.zza()), zzigm.zzb()), zzhfwVarZzb), zzhjyVar.zzc());
        } catch (zzihu e) {
            throw new GeneralSecurityException(e);
        }
    }
}
