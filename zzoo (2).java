package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzoo implements zzoc {
    private final zznx zza;

    public zzoo(zznx zznxVar) {
        this.zza = zznxVar;
    }

    @Override // com.google.android.gms.internal.pal.zzoc
    public final zzod zza(byte[] bArr) throws GeneralSecurityException {
        byte[] bArrZzb = zzyt.zzb();
        byte[] bArrZza = zzyt.zza(bArrZzb, bArr);
        byte[] bArrZzc = zzyt.zzc(bArrZzb);
        byte[] bArrZzc2 = zzxo.zzc(bArrZzc, bArr);
        byte[] bArrZzd = zzol.zzd(zzol.zzb);
        zznx zznxVar = this.zza;
        return new zzod(zznxVar.zzb(null, bArrZza, "eae_prk", bArrZzc2, "shared_secret", bArrZzd, zznxVar.zza()), bArrZzc);
    }

    @Override // com.google.android.gms.internal.pal.zzoc
    public final byte[] zzb() throws GeneralSecurityException {
        if (Arrays.equals(this.zza.zzc(), zzol.zzf)) {
            return zzol.zzb;
        }
        j2b.m("Could not determine HPKE KEM ID");
        return null;
    }
}
