package com.google.android.gms.internal.ads;

import defpackage.ij6;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqm implements zzhgy {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public /* synthetic */ zzhqm(zzhql zzhqlVar, byte[] bArr) {
        this.zza = new HashMap(zzhqlVar.zze());
        this.zzb = new HashMap(zzhqlVar.zzf());
        this.zzc = new HashMap(zzhqlVar.zzg());
        this.zzd = new HashMap(zzhqlVar.zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgc zza(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String strZzb = zzhgxVar.zzb();
        if (map.containsKey(strZzb)) {
            return ((zzhon) map.get(strZzb)).zza(zzhgxVar, zzhhgVar);
        }
        throw new GeneralSecurityException(ij6.q(new StringBuilder(String.valueOf(strZzb).length() + 47), "No Key Parser for requested key type ", strZzb, " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgx zzb(zzhgc zzhgcVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (map.containsKey(zzhgcVar.getClass())) {
            return ((zzhoq) map.get(zzhgcVar.getClass())).zza(zzhgcVar, zzhhgVar);
        }
        String strValueOf = String.valueOf(zzhgcVar.getClass());
        throw new GeneralSecurityException(ij6.q(new StringBuilder(strValueOf.length() + 32), "No Key serializer for ", strValueOf, " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgz zzc(zzhgt zzhgtVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (map.containsKey(zzhgtVar.getClass())) {
            return ((zzhpu) map.get(zzhgtVar.getClass())).zza(zzhgtVar);
        }
        String strValueOf = String.valueOf(zzhgtVar.getClass());
        throw new GeneralSecurityException(ij6.q(new StringBuilder(strValueOf.length() + 39), "No Key Format serializer for ", strValueOf, " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgt zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String strZzc = zzhgzVar.zzc();
        if (map.containsKey(strZzc)) {
            return ((zzhpr) map.get(strZzc)).zza(zzhgzVar);
        }
        throw new GeneralSecurityException(ij6.q(new StringBuilder(String.valueOf(strZzc).length() + 54), "No Parameters Parser for requested key type ", strZzc, " available"));
    }

    public final boolean zze(zzhgx zzhgxVar) {
        return this.zzb.containsKey(zzhgxVar.zzb());
    }

    public final boolean zzf(zzhgz zzhgzVar) {
        return this.zzd.containsKey(zzhgzVar.zzc());
    }

    public final /* synthetic */ Map zzg() {
        return this.zza;
    }

    public final /* synthetic */ Map zzh() {
        return this.zzb;
    }

    public final /* synthetic */ Map zzi() {
        return this.zzc;
    }

    public final /* synthetic */ Map zzj() {
        return this.zzd;
    }
}
