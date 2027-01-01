package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzics implements zzhfw {
    private final zzidi zza;
    private final zzhgs zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzics(zzidi zzidiVar, zzhgs zzhgsVar, int i2, byte[] bArr) {
        this.zza = zzidiVar;
        this.zzb = zzhgsVar;
        this.zzc = i2;
        this.zzd = bArr;
    }

    public static zzhfw zzb(zzhhu zzhhuVar) throws GeneralSecurityException {
        zzicc zziccVar = new zzicc(zzhhuVar.zze().zzc(zzhga.zza()), zzhhuVar.zzg().zzf());
        String strValueOf = String.valueOf(zzhhuVar.zzg().zzh());
        return new zzics(zziccVar, new zzidn(new zzidm("HMAC".concat(strValueOf), new SecretKeySpec(zzhhuVar.zzf().zzc(zzhga.zza()), "HMAC")), zzhhuVar.zzg().zze()), zzhhuVar.zzg().zze(), zzhhuVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzd;
        int length = bArr.length;
        int i2 = this.zzc;
        int length2 = bArr3.length;
        if (length < i2 + length2) {
            j2b.m("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int i3 = length - i2;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i3);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i3, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8);
        if (MessageDigest.isEqual(((zzidn) this.zzb).zzc(zzicj.zza(bArr2, bArrCopyOfRange, bArrCopyOf)), bArrCopyOfRange2)) {
            return this.zza.zza(bArrCopyOfRange);
        }
        j2b.m("invalid MAC");
        return null;
    }
}
