package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateCrtKey;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzidq implements zzhha {
    public /* synthetic */ zzidq(RSAPrivateCrtKey rSAPrivateCrtKey, zzidg zzidgVar, zzidg zzidgVar2, int i2, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (zzhno.zza()) {
            j2b.m("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        zzidv.zzb(zzidgVar);
        if (!zzidgVar.equals(zzidgVar2)) {
            j2b.m("sigHash and mgf1Hash must be the same");
            throw null;
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
