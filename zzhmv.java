package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhmv implements zzhfw {
    private final byte[] zza;
    private final int zzb;
    private final zzhsw zzc;

    private zzhmv(byte[] bArr, zzidx zzidxVar, int i2) throws GeneralSecurityException {
        this.zzc = zzidk.zzb(zzhsu.zzc(zzhsv.zzb(bArr.length), zzidz.zza(bArr, zzhga.zza())));
        this.zza = zzidxVar.zzc();
        this.zzb = i2;
    }

    public static zzhfw zzb(zzhks zzhksVar) throws GeneralSecurityException {
        zzhksVar.zzf();
        zzhksVar.zzf();
        return new zzhmv(zzhksVar.zze().zzc(zzhga.zza()), zzhksVar.zzc(), zzhksVar.zzf().zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            j2b.o("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.zza;
        int i2 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i3 = i2 + length2;
        if (length < i3 + 28) {
            j2b.m("ciphertext too short");
            return null;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i3);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = bArrCopyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            j2b.m("invalid salt size");
            return null;
        }
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(bArrCopyOfRange, 0, bArr5, 4, length3);
        zzhsw zzhswVar = this.zzc;
        byte[] bArr6 = new byte[32];
        System.arraycopy(zzhswVar.zza(bArr4, 16), 0, bArr6, 0, 16);
        System.arraycopy(zzhswVar.zza(bArr5, 16), 0, bArr6, 16, 16);
        if (!zzhnn.zza(2)) {
            j2b.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKey secretKeyZzb = zzhlq.zzb(bArr6);
        int i4 = i3 + 12;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i3, i4);
        if (bArrCopyOfRange2.length != 12) {
            j2b.m("iv is wrong size");
            return null;
        }
        if (length < i3 + 28) {
            j2b.m("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecZzc = zzhlq.zzc(bArrCopyOfRange2, 0, 12);
        Cipher cipherZza = zzhlq.zza();
        cipherZza.init(2, secretKeyZzb, algorithmParameterSpecZzc);
        if (bArr2 != null && bArr2.length != 0) {
            cipherZza.updateAAD(bArr2);
        }
        return cipherZza.doFinal(bArr, i4, length - i4);
    }
}
