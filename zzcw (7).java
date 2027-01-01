package com.google.android.gms.internal.ads;

import com.facebook.g0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcw extends zzcq {
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    @Override // com.google.android.gms.internal.ads.zzcp
    public final void zzd(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.zzb.zzd;
        if (i3 == 3) {
            i2 += i2;
        } else if (i3 == 4) {
            i2 /= 2;
        } else {
            if (i3 != 21) {
                if (i3 == 22) {
                    i2 /= 2;
                } else if (i3 != 268435456) {
                    if (i3 != 1342177280) {
                        if (i3 == 1610612736) {
                            i2 /= 2;
                        } else {
                            if (i3 != 1879048192) {
                                if (i3 == 1895825408) {
                                    i2 /= 2;
                                } else if (i3 != 1912602624) {
                                    g0.e();
                                    return;
                                }
                            }
                            i2 /= 4;
                        }
                    }
                }
            }
            i2 /= 3;
            i2 += i2;
        }
        ByteBuffer byteBufferZzk = zzk(i2);
        int i4 = this.zzb.zzd;
        if (i4 == 3) {
            while (iPosition < iLimit) {
                byteBufferZzk.put((byte) 0);
                byteBufferZzk.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i4 == 4) {
            while (iPosition < iLimit) {
                float f = byteBuffer.getFloat(iPosition);
                String str = zzfq.zza;
                short sMax = (short) (Math.max(-1.0f, Math.min(f, 1.0f)) * 32767.0f);
                byteBufferZzk.put((byte) (sMax & 255));
                byteBufferZzk.put((byte) ((sMax >> 8) & 255));
                iPosition += 4;
            }
        } else if (i4 == 21) {
            while (iPosition < iLimit) {
                byteBufferZzk.put(byteBuffer.get(iPosition + 1));
                byteBufferZzk.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i4 == 22) {
            while (iPosition < iLimit) {
                byteBufferZzk.put(byteBuffer.get(iPosition + 2));
                byteBufferZzk.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i4 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferZzk.put(byteBuffer.get(iPosition + 1));
                byteBufferZzk.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i4 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferZzk.put(byteBuffer.get(iPosition + 1));
                byteBufferZzk.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i4 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferZzk.put(byteBuffer.get(iPosition + 1));
                byteBufferZzk.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else if (i4 == 1879048192) {
            while (iPosition < iLimit) {
                short sZzm = (short) (zzfq.zzm(byteBuffer.getDouble(iPosition), -1.0d, 1.0d) * 32767.0d);
                byteBufferZzk.put((byte) (sZzm & 255));
                byteBufferZzk.put((byte) ((sZzm >> 8) & 255));
                iPosition += 8;
            }
        } else if (i4 == 1895825408) {
            while (iPosition < iLimit) {
                float fIntBitsToFloat = Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition)));
                String str2 = zzfq.zza;
                short sMax2 = (short) (Math.max(-1.0f, Math.min(fIntBitsToFloat, 1.0f)) * 32767.0f);
                byteBufferZzk.put((byte) (sMax2 & 255));
                byteBufferZzk.put((byte) ((sMax2 >> 8) & 255));
                iPosition += 4;
            }
        } else {
            if (i4 != 1912602624) {
                g0.e();
                return;
            }
            while (iPosition < iLimit) {
                short sZzm2 = (short) (zzfq.zzm(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))), -1.0d, 1.0d) * 32767.0d);
                byteBufferZzk.put((byte) (sZzm2 & 255));
                byteBufferZzk.put((byte) ((sZzm2 >> 8) & 255));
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
            return i2 != 2 ? new zzcl(zzclVar.zzb, zzclVar.zzc, 2) : zzcl.zza;
        }
        throw new zzco("Unhandled input format:", zzclVar);
    }
}
