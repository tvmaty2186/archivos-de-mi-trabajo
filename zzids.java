package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzids implements zzhhb {
    private final RSAPublicKey zza;
    private final zzidg zzb;
    private final zzidg zzc;
    private final int zzd;
    private final byte[] zze;
    private final byte[] zzf;

    public /* synthetic */ zzids(RSAPublicKey rSAPublicKey, zzidg zzidgVar, zzidg zzidgVar2, int i2, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (zzhno.zza()) {
            j2b.m("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        zzidv.zzb(zzidgVar);
        if (!zzidgVar.equals(zzidgVar2)) {
            j2b.m("sigHash and mgf1Hash must be the same");
            throw null;
        }
        zzidv.zzc(rSAPublicKey.getModulus().bitLength());
        zzidv.zzd(rSAPublicKey.getPublicExponent());
        this.zza = rSAPublicKey;
        this.zzb = zzidgVar;
        this.zzc = zzidgVar2;
        this.zzd = i2;
        this.zze = bArr;
        this.zzf = bArr2;
    }

    private final void zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = this.zza;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = modulus.bitLength() + 7;
        int iBitLength2 = modulus.bitLength() + 6;
        if (iBitLength / 8 != bArr.length) {
            j2b.m("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            j2b.m("signature out of range");
            return;
        }
        byte[] bArrZzb = zzhnq.zzb(bigInteger.modPow(publicExponent, modulus), iBitLength2 / 8);
        int iBitLength3 = modulus.bitLength() - 1;
        zzidg zzidgVar = this.zzb;
        zzidv.zzb(zzidgVar);
        zzicx zzicxVar = zzicx.zzd;
        MessageDigest messageDigest = (MessageDigest) zzicxVar.zzb(zzidu.zzb(zzidgVar));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.zzf;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = bArrZzb.length;
        int i2 = this.zzd;
        if (length < digestLength + i2 + 2) {
            j2b.m("inconsistent");
            return;
        }
        if (bArrZzb[length - 1] != -68) {
            j2b.m("inconsistent");
            return;
        }
        int i3 = length - digestLength;
        int i4 = i3 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrZzb, i4);
        int length2 = bArrCopyOf.length;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrZzb, length2, length2 + digestLength);
        int i5 = 0;
        while (true) {
            long j = (((long) length) * 8) - ((long) iBitLength3);
            if (i5 < j) {
                if (((bArrCopyOf[i5 / 8] >> (7 - (i5 % 8))) & 1) != 0) {
                    j2b.m("inconsistent");
                    return;
                }
                i5++;
            } else {
                MessageDigest messageDigest2 = (MessageDigest) zzicxVar.zzb(zzidu.zzb(this.zzc));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i4];
                int i6 = 0;
                int i7 = 0;
                while (i6 <= (i3 - 2) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(bArrCopyOfRange);
                    messageDigest2.update(zzhnq.zzb(BigInteger.valueOf(i6), 4));
                    byte[] bArrDigest2 = messageDigest2.digest();
                    int length3 = bArrDigest2.length;
                    System.arraycopy(bArrDigest2, 0, bArr4, i7, Math.min(length3, i4 - i7));
                    i7 += length3;
                    i6++;
                    messageDigest2 = messageDigest2;
                }
                byte[] bArr5 = new byte[i4];
                for (int i8 = 0; i8 < i4; i8++) {
                    bArr5[i8] = (byte) (bArr4[i8] ^ bArrCopyOf[i8]);
                }
                for (int i9 = 0; i9 <= j; i9++) {
                    int i10 = i9 / 8;
                    bArr5[i10] = (byte) ((~(1 << (7 - (i9 % 8)))) & bArr5[i10]);
                }
                int i11 = 0;
                while (true) {
                    int i12 = (i3 - i2) - 2;
                    if (i11 >= i12) {
                        if (bArr5[i12] != 1) {
                            j2b.m("inconsistent");
                            return;
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr5, i4 - i2, i4);
                        int i13 = digestLength + 8;
                        byte[] bArr6 = new byte[i2 + i13];
                        System.arraycopy(bArrDigest, 0, bArr6, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr6, i13, bArrCopyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr6), bArrCopyOfRange)) {
                            return;
                        }
                        j2b.m("inconsistent");
                        return;
                    }
                    if (bArr5[i11] != 0) {
                        j2b.m("inconsistent");
                        return;
                    }
                    i11++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zze;
        int length = bArr3.length;
        if (length == 0) {
            zzb(bArr, bArr2);
        } else if (zzhqq.zzc(bArr3, bArr)) {
            zzb(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            j2b.m("Invalid signature (output prefix mismatch)");
        }
    }
}
