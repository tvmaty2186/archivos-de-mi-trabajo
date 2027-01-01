package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhlx implements zzhfw {
    private static final byte[] zza = zzidh.zza("7a806c");
    private static final byte[] zzb = zzidh.zza("46bb91c3c5");
    private static final byte[] zzc = zzidh.zza("36864200e0eaf5284d884a0e77d31646");
    private static final byte[] zzd = zzidh.zza("bae8e37fc83441b16034566b");
    private static final byte[] zze = zzidh.zza("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    private final zzhlw zzf;
    private final SecretKey zzg;
    private final byte[] zzh;

    private zzhlx(byte[] bArr, byte[] bArr2, zzhlw zzhlwVar) throws GeneralSecurityException {
        this.zzh = bArr2;
        zzidv.zza(bArr.length);
        this.zzg = new SecretKeySpec(bArr, "AES");
        this.zzf = zzhlwVar;
    }

    public static boolean zzb(Cipher cipher) {
        try {
            byte[] bArr = zzd;
            cipher.init(2, new SecretKeySpec(zzc, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(zzb);
            byte[] bArr2 = zze;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), zza);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public static zzhfw zzc(zzhiv zzhivVar, zzhlw zzhlwVar) throws GeneralSecurityException {
        if (zzb((Cipher) zzhlwVar.zza())) {
            return new zzhlx(zzhivVar.zze().zzc(zzhga.zza()), zzhivVar.zzc().zzc(), zzhlwVar);
        }
        j2b.h("Cipher does not implement AES GCM SIV.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.zzh;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            j2b.m("ciphertext too short");
            return null;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        Cipher cipher = (Cipher) this.zzf.zza();
        cipher.init(2, this.zzg, new GCMParameterSpec(128, bArr, length2, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
