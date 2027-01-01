package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzidw implements zzhfw {
    private final zzhmp zza;
    private final byte[] zzb;

    private zzidw(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.zza = new zzhmp(bArr);
        this.zzb = bArr2;
    }

    public static zzhfw zzb(zzhky zzhkyVar) throws GeneralSecurityException {
        return new zzidw(zzhkyVar.zze().zzc(zzhga.zza()), zzhkyVar.zzc().zzc());
    }

    private final byte[] zzc(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            j2b.m("ciphertext too short");
            return null;
        }
        return this.zza.zzb(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0) {
            return zzc(bArr, bArr2);
        }
        if (zzhqq.zzc(bArr3, bArr)) {
            return zzc(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
        j2b.m("Decryption failed (OutputPrefix mismatch).");
        return null;
    }
}
