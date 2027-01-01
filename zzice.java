package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzice implements zzhfw {
    private static final ThreadLocal zza = new zzicd();
    private final byte[] zzb;
    private final zzhsw zzc;
    private final SecretKeySpec zzd;
    private final int zze;

    private zzice(byte[] bArr, int i2, byte[] bArr2) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i2 != 12 && i2 != 16) {
            zg0.p("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.zze = i2;
        int length = bArr.length;
        zzidv.zza(length);
        this.zzd = new SecretKeySpec(bArr, "AES");
        this.zzc = zzidk.zzb(zzhsu.zzc(zzhsv.zzb(length), zzidz.zza(bArr, zzhga.zza())));
        this.zzb = bArr2;
    }

    public static zzhfw zzb(zzhie zzhieVar) throws GeneralSecurityException {
        if (zzhnn.zza(1)) {
            zzhieVar.zzf();
            return new zzice(zzhieVar.zze().zzc(zzhga.zza()), zzhieVar.zzf().zzd(), zzhieVar.zzc().zzc());
        }
        j2b.m("Can not use AES-EAX in FIPS-mode.");
        return null;
    }

    private final byte[] zzc(int i2, byte[] bArr, int i3, int i4) throws GeneralSecurityException {
        byte[] bArr2 = new byte[i4 + 16];
        bArr2[15] = (byte) i2;
        System.arraycopy(bArr, i3, bArr2, 16, i4);
        return this.zzc.zza(bArr2, 16);
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i2 = this.zze;
        int i3 = ((length - length2) - i2) - 16;
        if (i3 < 0) {
            j2b.m("ciphertext too short");
            return null;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrZzc = zzc(0, bArr, length2, i2);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrZzc2 = zzc(1, bArr2, 0, bArr2.length);
        byte[] bArrZzc3 = zzc(2, bArr, length2 + i2, i3);
        int i4 = length - 16;
        byte b = 0;
        for (int i5 = 0; i5 < 16; i5++) {
            b = (byte) (b | (((bArr[i4 + i5] ^ bArrZzc2[i5]) ^ bArrZzc[i5]) ^ bArrZzc3[i5]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, this.zzd, new IvParameterSpec(bArrZzc));
        return cipher.doFinal(bArr, bArr3.length + i2, i3);
    }
}
