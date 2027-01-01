package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzido implements zzhhb {
    private final RSAPublicKey zza;
    private final zzidg zzb;
    private final byte[] zzc;
    private final byte[] zzd;

    public /* synthetic */ zzido(RSAPublicKey rSAPublicKey, zzidg zzidgVar, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (zzhno.zza()) {
            j2b.m("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
            throw null;
        }
        zzidv.zzb(zzidgVar);
        zzidv.zzc(rSAPublicKey.getModulus().bitLength());
        zzidv.zzd(rSAPublicKey.getPublicExponent());
        this.zza = rSAPublicKey;
        this.zzb = zzidgVar;
        this.zzc = bArr;
        this.zzd = bArr2;
    }

    private final void zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZza;
        int i2;
        RSAPublicKey rSAPublicKey = this.zza;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            j2b.m("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            j2b.m("signature out of range");
            return;
        }
        byte[] bArrZzb = zzhnq.zzb(bigInteger.modPow(publicExponent, modulus), iBitLength);
        zzidg zzidgVar = this.zzb;
        zzidv.zzb(zzidgVar);
        MessageDigest messageDigest = (MessageDigest) zzicx.zzd.zzb(zzidu.zzb(zzidgVar));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.zzd;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = zzidgVar.ordinal();
        int i3 = 2;
        if (iOrdinal == 2) {
            bArrZza = zzidh.zza("3031300d060960864801650304020105000420");
        } else if (iOrdinal == 3) {
            bArrZza = zzidh.zza("3041300d060960864801650304020205000430");
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(zzidgVar.toString()));
            }
            bArrZza = zzidh.zza("3051300d060960864801650304020305000440");
        }
        int length = bArrZza.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            j2b.m("intended encoded message length too short");
            return;
        }
        byte[] bArr4 = new byte[iBitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i4 = 0;
        while (true) {
            i2 = i3 + 1;
            if (i4 >= (iBitLength - length) - 3) {
                break;
            }
            bArr4[i3] = -1;
            i4++;
            i3 = i2;
        }
        bArr4[i3] = 0;
        int length2 = bArrZza.length;
        System.arraycopy(bArrZza, 0, bArr4, i2, length2);
        System.arraycopy(bArrDigest, 0, bArr4, i2 + length2, bArrDigest.length);
        if (MessageDigest.isEqual(bArrZzb, bArr4)) {
            return;
        }
        j2b.m("invalid signature");
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzc;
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
