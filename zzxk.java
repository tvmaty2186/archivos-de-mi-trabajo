package com.google.android.gms.internal.pal;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxk implements zzjw {
    private static final Collection zza = Arrays.asList(64);
    private static final byte[] zzb = new byte[16];
    private final zzyl zzc;
    private final byte[] zzd;

    public zzxk(byte[] bArr) throws GeneralSecurityException {
        if (!zzna.zza(1)) {
            j2b.m("Can not use AES-SIV in FIPS-mode.");
            throw null;
        }
        Collection collection = zza;
        int length = bArr.length;
        if (!collection.contains(Integer.valueOf(length))) {
            throw new InvalidKeyException(ij6.k(length, "invalid key size: ", " bytes; key must have 64 bytes"));
        }
        int i2 = length >> 1;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i2);
        this.zzd = Arrays.copyOfRange(bArr, i2, length);
        this.zzc = new zzyl(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.pal.zzjw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZzd;
        if (bArr.length > 2147483631) {
            j2b.m("plaintext too long");
            return null;
        }
        Cipher cipher = (Cipher) zzxz.zza.zza("AES/CTR/NoPadding");
        byte[][] bArr3 = {bArr2, bArr};
        byte[] bArrZza = this.zzc.zza(zzb, 16);
        for (int i2 = 0; i2 <= 0; i2++) {
            byte[] bArr4 = bArr3[i2];
            if (bArr4 == null) {
                bArr4 = new byte[0];
            }
            bArrZza = zzxo.zzd(zzqy.zzb(bArrZza), this.zzc.zza(bArr4, 16));
        }
        byte[] bArr5 = bArr3[1];
        int length = bArr5.length;
        if (length >= 16) {
            int length2 = bArrZza.length;
            if (length < length2) {
                zg0.p("xorEnd requires a.length >= b.length");
                return null;
            }
            int i3 = length - length2;
            bArrZzd = Arrays.copyOf(bArr5, length);
            for (int i4 = 0; i4 < bArrZza.length; i4++) {
                int i5 = i3 + i4;
                bArrZzd[i5] = (byte) (bArrZzd[i5] ^ bArrZza[i4]);
            }
        } else {
            bArrZzd = zzxo.zzd(zzqy.zza(bArr5), zzqy.zzb(bArrZza));
        }
        byte[] bArrZza2 = this.zzc.zza(bArrZzd, 16);
        byte[] bArr6 = (byte[]) bArrZza2.clone();
        bArr6[8] = (byte) (bArr6[8] & 127);
        bArr6[12] = (byte) (bArr6[12] & 127);
        cipher.init(1, new SecretKeySpec(this.zzd, "AES"), new IvParameterSpec(bArr6));
        return zzxo.zzc(bArrZza2, cipher.doFinal(bArr));
    }
}
