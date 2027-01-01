package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.spec.PKCS8EncodedKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziaz implements zzhha {
    private static final byte[] zza = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};

    private zziaz(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            zg0.p("Given private key's length is not 32");
            throw null;
        }
        KeyFactory.getInstance("Ed25519", provider).generatePrivate(new PKCS8EncodedKeySpec(zzicj.zza(zza, bArr)));
    }

    public static zzhha zzb(zzhxv zzhxvVar) throws GeneralSecurityException {
        Provider providerZza = zzhnr.zza();
        if (providerZza != null) {
            return new zziaz(zzhxvVar.zzf().zzc(zzhga.zza()), zzhxvVar.zze().zze().zzc(), zzhxvVar.zzd().zzc().equals(zzhxt.zzc) ? new byte[]{0} : new byte[0], providerZza);
        }
        throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
