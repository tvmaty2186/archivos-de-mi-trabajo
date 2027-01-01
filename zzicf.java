package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzicf implements zzhfw {
    private final SecretKey zza;
    private final byte[] zzb;

    private zzicf(byte[] bArr, zzidx zzidxVar) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            j2b.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.zza = zzhlq.zzb(bArr);
        this.zzb = zzidxVar.zzc();
    }

    public static zzhfw zzb(zzhim zzhimVar) throws GeneralSecurityException {
        zzhimVar.zzf();
        zzhimVar.zzf();
        return new zzicf(zzhimVar.zze().zzc(zzhga.zza()), zzhimVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            j2b.o("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            j2b.m("ciphertext too short");
            return null;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecZzc = zzhlq.zzc(bArr, length2, 12);
        SecretKey secretKey = this.zza;
        Cipher cipherZza = zzhlq.zza();
        cipherZza.init(2, secretKey, algorithmParameterSpecZzc);
        if (bArr2 != null && bArr2.length != 0) {
            cipherZza.updateAAD(bArr2);
        }
        return cipherZza.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
