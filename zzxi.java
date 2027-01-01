package com.google.android.gms.internal.pal;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxi implements zzjt {
    private static final ThreadLocal zza = new zzxg();
    private static final ThreadLocal zzb = new zzxh();
    private final byte[] zzc;
    private final byte[] zzd;
    private final SecretKeySpec zze;
    private final int zzf;

    public zzxi(byte[] bArr, int i2) throws GeneralSecurityException {
        if (!zzna.zza(1)) {
            j2b.m("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i2 != 12 && i2 != 16) {
            zg0.p("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.zzf = i2;
        zzys.zza(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.zze = secretKeySpec;
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrZzb = zzb(cipher.doFinal(new byte[16]));
        this.zzc = bArrZzb;
        this.zzd = zzb(bArrZzb);
    }

    private static byte[] zzb(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i2 = 0;
        while (i2 < 15) {
            byte b = bArr[i2];
            int i3 = i2 + 1;
            bArr2[i2] = (byte) (((b + b) ^ ((bArr[i3] & 255) >>> 7)) & 255);
            i2 = i3;
        }
        byte b2 = bArr[15];
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (b2 + b2));
        return bArr2;
    }

    private final byte[] zzc(Cipher cipher, int i2, byte[] bArr, int i3, int i4) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrCopyOf;
        int length;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i2;
        if (i4 == 0) {
            return cipher.doFinal(zzd(bArr2, this.zzc));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i5 = 0;
        int i6 = 0;
        while (i4 - i6 > 16) {
            for (int i7 = 0; i7 < 16; i7++) {
                bArrDoFinal[i7] = (byte) (bArrDoFinal[i7] ^ bArr[(i3 + i6) + i7]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i6 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i6 + i3, i3 + i4);
        if (bArrCopyOfRange.length == 16) {
            bArrCopyOf = zzd(bArrCopyOfRange, this.zzc);
        } else {
            bArrCopyOf = Arrays.copyOf(this.zzd, 16);
            while (true) {
                length = bArrCopyOfRange.length;
                if (i5 >= length) {
                    break;
                }
                bArrCopyOf[i5] = (byte) (bArrCopyOf[i5] ^ bArrCopyOfRange[i5]);
                i5++;
            }
            bArrCopyOf[length] = (byte) (bArrCopyOf[length] ^ 128);
        }
        return cipher.doFinal(zzd(bArrDoFinal, bArrCopyOf));
    }

    private static byte[] zzd(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr3[i2] = (byte) (bArr[i2] ^ bArr2[i2]);
        }
        return bArr3;
    }

    @Override // com.google.android.gms.internal.pal.zzjt
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i2 = this.zzf;
        if (length > 2147483631 - i2) {
            j2b.m("plaintext too long");
            return null;
        }
        byte[] bArr3 = new byte[i2 + length + 16];
        byte[] bArrZza = zzyq.zza(i2);
        System.arraycopy(bArrZza, 0, bArr3, 0, this.zzf);
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, this.zze);
        byte[] bArrZzc = zzc(cipher, 0, bArrZza, 0, bArrZza.length);
        byte[] bArrZzc2 = zzc(cipher, 1, bArr2, 0, 0);
        Cipher cipher2 = (Cipher) zzb.get();
        cipher2.init(1, this.zze, new IvParameterSpec(bArrZzc));
        cipher2.doFinal(bArr, 0, length, bArr3, this.zzf);
        byte[] bArrZzc3 = zzc(cipher, 2, bArr3, this.zzf, length);
        int i3 = length + this.zzf;
        for (int i4 = 0; i4 < 16; i4++) {
            bArr3[i3 + i4] = (byte) ((bArrZzc2[i4] ^ bArrZzc[i4]) ^ bArrZzc3[i4]);
        }
        return bArr3;
    }
}
