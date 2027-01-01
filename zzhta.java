package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhta implements zzhsw {
    private static final ThreadLocal zzd = new zzhsz();
    private final SecretKey zza;
    private final byte[] zzb;
    private final byte[] zzc;

    private zzhta(byte[] bArr) throws GeneralSecurityException {
        zzidv.zza(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.zza = secretKeySpec;
        Cipher cipherZzc = zzc();
        cipherZzc.init(1, secretKeySpec);
        byte[] bArrZza = zzhsf.zza(cipherZzc.doFinal(new byte[16]));
        this.zzb = bArrZza;
        this.zzc = zzhsf.zza(bArrZza);
    }

    public static zzhsw zzb(zzhsu zzhsuVar) throws GeneralSecurityException {
        return new zzhta(zzhsuVar.zzd().zzc(zzhga.zza()));
    }

    private static Cipher zzc() throws GeneralSecurityException {
        if (zzhnn.zza(1)) {
            return (Cipher) zzd.get();
        }
        j2b.m("Can not use AES-CMAC in FIPS-mode.");
        return null;
    }

    private static void zzd(byte[] bArr, byte[] bArr2, int i2, byte[] bArr3) {
        for (int i3 = 0; i3 < 16; i3++) {
            bArr3[i3] = (byte) (bArr[i3] ^ bArr2[i3 + i2]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhsw
    public final byte[] zza(byte[] bArr, int i2) throws GeneralSecurityException {
        byte[] bArrZzb;
        if (i2 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        SecretKey secretKey = this.zza;
        Cipher cipherZzc = zzc();
        cipherZzc.init(1, secretKey);
        int length = bArr.length;
        int i3 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i4 = i3 - 1;
        int i5 = i4 * 16;
        if (i3 * 16 == length) {
            bArrZzb = zzicj.zzb(bArr, i5, this.zzb, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i5, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                zg0.p("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            byte[] bArr2 = this.zzc;
            if (bArrCopyOf.length != 16) {
                zg0.p("The lengths of x and y should match.");
                return null;
            }
            bArrZzb = zzicj.zzb(bArrCopyOf, 0, bArr2, 0, 16);
        }
        byte[] bArr3 = new byte[16];
        byte[] bArr4 = new byte[16];
        for (int i6 = 0; i6 < i4; i6++) {
            zzd(bArr3, bArr, i6 * 16, bArr4);
            if (cipherZzc.doFinal(bArr4, 0, 16, bArr3) != 16) {
                j2b.h("Cipher didn't write full block");
                return null;
            }
        }
        zzd(bArr3, bArrZzb, 0, bArr4);
        if (cipherZzc.doFinal(bArr4, 0, 16, bArr3) == 16) {
            return i2 == 16 ? bArr3 : Arrays.copyOf(bArr3, i2);
        }
        j2b.h("Cipher didn't write full block");
        return null;
    }
}
