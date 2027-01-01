package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxv extends zziad {
    private final zzhyb zza;
    private final zzidz zzb;

    private zzhxv(zzhyb zzhybVar, zzidz zzidzVar) {
        this.zza = zzhybVar;
        this.zzb = zzidzVar;
    }

    public static zzhxv zzc(zzhyb zzhybVar, zzidz zzidzVar) throws GeneralSecurityException {
        if (zzidzVar.zzd() != 32) {
            int iZzd = zzidzVar.zzd();
            throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZzd).length() + 65), "Ed25519 key must be constructed with key of length 32 bytes, not ", iZzd));
        }
        if (Arrays.equals(zzhybVar.zzd().zzc(), zzhny.zza(zzhny.zzb(zzidzVar.zzc(zzhga.zza()))))) {
            return new zzhxv(zzhybVar, zzidzVar);
        }
        j2b.m("Ed25519 keys mismatch");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zziad, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza.zzf();
    }

    public final zzhxu zzd() {
        return this.zza.zzf();
    }

    public final zzhyb zze() {
        return this.zza;
    }

    public final zzidz zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zziad
    public final /* synthetic */ zziae zzg() {
        return this.zza;
    }
}
