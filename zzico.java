package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzico implements zzhhb {
    public static zzhhb zzb(zzhyb zzhybVar) throws GeneralSecurityException {
        byte[] bArr = null;
        if (zzhnn.zza(1)) {
            try {
                return zziba.zzb(zzhybVar);
            } catch (GeneralSecurityException unused) {
                return new zzicn(zzhybVar.zzd().zzc(), zzhybVar.zze().zzc(), zzhybVar.zzf().zzc().equals(zzhxt.zzc) ? new byte[]{0} : new byte[0], bArr);
            }
        }
        j2b.m("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
