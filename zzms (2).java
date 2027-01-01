package com.google.android.gms.internal.pal;

import defpackage.zg0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzms {
    int[] zza;
    private final int zzb;

    public zzms(byte[] bArr, int i2) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzmo.zzd(bArr);
        this.zzb = i2;
    }

    public abstract int zza();

    public abstract int[] zzb(int[] iArr, int i2);

    public final ByteBuffer zzc(byte[] bArr, int i2) {
        int[] iArrZzb = zzb(zzmo.zzd(bArr), i2);
        int[] iArr = (int[]) iArrZzb.clone();
        zzmo.zzc(iArr);
        for (int i3 = 0; i3 < 16; i3++) {
            iArrZzb[i3] = iArrZzb[i3] + iArr[i3];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZzb, 0, 16);
        return byteBufferOrder;
    }

    public final void zzd(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            zg0.p("Given ByteBuffer output is too small");
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        if (bArr.length != zza()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + zza());
        }
        int iRemaining = byteBufferWrap.remaining();
        int i2 = iRemaining / 64;
        int i3 = i2 + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            ByteBuffer byteBufferZzc = zzc(bArr, this.zzb + i4);
            if (i4 == i2) {
                zzxo.zza(byteBuffer, byteBufferWrap, byteBufferZzc, iRemaining % 64);
            } else {
                zzxo.zza(byteBuffer, byteBufferWrap, byteBufferZzc, 64);
            }
        }
    }
}
