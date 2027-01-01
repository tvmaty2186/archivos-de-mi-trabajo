package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzicm implements zzhha {
    private final byte[] zza;

    private zzicm(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            zg0.p("Given private key's length is not 32");
            throw null;
        }
        byte[] bArrZzb = zzhny.zzb(bArr);
        this.zza = bArrZzb;
        zzhny.zza(bArrZzb);
    }

    public static zzhha zzb(zzhxv zzhxvVar) throws GeneralSecurityException {
        if (zzhnn.zza(1)) {
            try {
                return zziaz.zzb(zzhxvVar);
            } catch (GeneralSecurityException unused) {
                return new zzicm(zzhxvVar.zzf().zzc(zzhga.zza()), zzhxvVar.zze().zze().zzc(), zzhxvVar.zzd().zzc().equals(zzhxt.zzc) ? new byte[]{0} : new byte[0]);
            }
        }
        j2b.m("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
