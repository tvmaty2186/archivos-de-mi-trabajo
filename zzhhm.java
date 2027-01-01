package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhhm implements zzhqg {
    static final /* synthetic */ zzhhm zza = new zzhhm();

    private /* synthetic */ zzhhm() {
    }

    @Override // com.google.android.gms.internal.ads.zzhqg
    public final /* synthetic */ Object zza(zzhgl zzhglVar) throws GeneralSecurityException {
        zzhgc zzhgcVarZza = zzhglVar.zza();
        if (zzhgcVarZza instanceof zzhhu) {
            return zzics.zzb((zzhhu) zzhgcVarZza);
        }
        if (zzhgcVarZza instanceof zzhim) {
            return zzicf.zzb((zzhim) zzhgcVarZza);
        }
        if (zzhgcVarZza instanceof zzhiv) {
            return zzhnj.zzb((zzhiv) zzhgcVarZza);
        }
        if (zzhgcVarZza instanceof zzhie) {
            return zzice.zzb((zzhie) zzhgcVarZza);
        }
        if (zzhgcVarZza instanceof zzhjd) {
            zzhjd zzhjdVar = (zzhjd) zzhgcVarZza;
            return zzhmd.zzd() ? zzhmd.zzb(zzhjdVar) : zzick.zzb(zzhjdVar);
        }
        if (zzhgcVarZza instanceof zzhky) {
            zzhky zzhkyVar = (zzhky) zzhgcVarZza;
            return zzhmd.zzd() ? zzhnb.zzb(zzhkyVar) : zzidw.zzb(zzhkyVar);
        }
        if (zzhgcVarZza instanceof zzhks) {
            return zzhmv.zzb((zzhks) zzhgcVarZza);
        }
        throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(zzhgcVarZza.getClass())));
    }
}
