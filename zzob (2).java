package com.google.android.gms.internal.pal;

import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzob implements zzjy {
    private static final byte[] zza = new byte[0];
    private final zzvj zzb;
    private final zzoc zzc;
    private final zzny zzd;
    private final zznx zze;

    private zzob(zzvj zzvjVar, zzoc zzocVar, zznx zznxVar, zzny zznyVar, byte[] bArr) {
        this.zzb = zzvjVar;
        this.zzc = zzocVar;
        this.zze = zznxVar;
        this.zzd = zznyVar;
    }

    public static zzob zzb(zzvj zzvjVar) throws GeneralSecurityException {
        if (zzvjVar.zzh().zzs()) {
            zg0.p("HpkePublicKey.public_key is empty.");
            return null;
        }
        zzvd zzvdVarZzc = zzvjVar.zzc();
        return new zzob(zzvjVar, zzof.zzb(zzvdVarZzc), zzof.zzc(zzvdVarZzc), zzof.zza(zzvdVarZzc), null);
    }

    @Override // com.google.android.gms.internal.pal.zzjy
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArr3 = bArr2;
        zzvj zzvjVar = this.zzb;
        zzoc zzocVar = this.zzc;
        zznx zznxVar = this.zze;
        zzny zznyVar = this.zzd;
        zzod zzodVarZza = zzocVar.zza(zzvjVar.zzh().zzt());
        zznz zznzVarZzc = zznz.zzc(zzodVarZza.zza(), zzodVarZza.zzb(), zzocVar, zznxVar, zznyVar, bArr3);
        return zzxo.zzc(zznzVarZzc.zza(), zznzVarZzc.zzb(bArr, zza));
    }
}
