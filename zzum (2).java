package com.google.android.gms.internal.ads;

import com.facebook.g0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzum extends zzcq {
    private static void zzq(int i2, ByteBuffer byteBuffer) {
        float f = (float) (((double) i2) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f) ? 0 : Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    public final void zzd(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferZzk;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.zzb.zzd;
        if (i3 == 2) {
            byteBufferZzk = zzk(i2 + i2);
            while (iPosition < iLimit) {
                zzq(byteBuffer.getShort(iPosition) << 16, byteBufferZzk);
                iPosition += 2;
            }
        } else if (i3 == 3) {
            byteBufferZzk = zzk(i2 * 4);
            while (iPosition < iLimit) {
                zzq(((byteBuffer.get(iPosition) & 255) - 128) << 24, byteBufferZzk);
                iPosition++;
            }
        } else if (i3 == 21) {
            byteBufferZzk = zzk((i2 / 3) * 4);
            while (iPosition < iLimit) {
                zzq((byteBuffer.get(iPosition + 2) << 24) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 8), byteBufferZzk);
                iPosition += 3;
            }
        } else if (i3 == 22) {
            byteBufferZzk = zzk(i2);
            while (iPosition < iLimit) {
                zzq(byteBuffer.getInt(iPosition), byteBufferZzk);
                iPosition += 4;
            }
        } else if (i3 == 268435456) {
            byteBufferZzk = zzk(i2 + i2);
            while (iPosition < iLimit) {
                zzq(Short.reverseBytes(byteBuffer.getShort(iPosition)) << 16, byteBufferZzk);
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            byteBufferZzk = zzk((i2 / 3) * 4);
            while (iPosition < iLimit) {
                zzq((byteBuffer.get(iPosition) << 24) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 8), byteBufferZzk);
                iPosition += 3;
            }
        } else if (i3 == 1610612736) {
            byteBufferZzk = zzk(i2);
            while (iPosition < iLimit) {
                zzq(Integer.reverseBytes(byteBuffer.getInt(iPosition)), byteBufferZzk);
                iPosition += 4;
            }
        } else if (i3 == 1879048192) {
            byteBufferZzk = zzk(i2 / 2);
            while (iPosition < iLimit) {
                byteBufferZzk.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i3 == 1895825408) {
            byteBufferZzk = zzk(i2);
            while (iPosition < iLimit) {
                byteBufferZzk.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition))));
                iPosition += 4;
            }
        } else {
            if (i3 != 1912602624) {
                g0.e();
                return;
            }
            byteBufferZzk = zzk(i2 / 2);
            while (iPosition < iLimit) {
                byteBufferZzk.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferZzk.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final zzcl zzm(zzcl zzclVar) throws zzco {
        int i2 = zzclVar.zzd;
        if (zzfq.zzE(i2)) {
            return i2 != 4 ? new zzcl(zzclVar.zzb, zzclVar.zzc, 4) : zzcl.zza;
        }
        throw new zzco("Unhandled input format:", zzclVar);
    }
}
