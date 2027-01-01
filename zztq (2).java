package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zztq extends zzcq {

    @Nullable
    private zzhcn zzd;

    @Nullable
    private zzhcn zze;

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    @Override // com.google.android.gms.internal.ads.zzcp
    public final void zzd(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        zzhcn zzhcnVar = this.zze;
        zzhcnVar.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferZzk = zzk(((iLimit - iPosition) / this.zzb.zze) * this.zzc.zze);
        while (iPosition < iLimit) {
            for (int i7 = 0; i7 < zzhcnVar.zzg(); i7++) {
                int iZzI = (zzfq.zzI(this.zzb.zzd) * zzhcnVar.zzh(i7)) + iPosition;
                int i8 = this.zzb.zzd;
                if (i8 == 2) {
                    byteBufferZzk.putShort(byteBuffer.getShort(iZzI));
                } else if (i8 == 3) {
                    byteBufferZzk.put(byteBuffer.get(iZzI));
                } else if (i8 == 4) {
                    byteBufferZzk.putFloat(byteBuffer.getFloat(iZzI));
                } else if (i8 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i2 = iZzI;
                    } else {
                        i2 = iZzI + 2;
                    }
                    byte b = byteBuffer.get(i2);
                    byte b2 = byteBuffer.get(iZzI + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iZzI += 2;
                    }
                    i3 = ((b << 24) & (-16777216)) | ((b2 << 16) & 16711680) | ((byteBuffer.get(iZzI) << 8) & 65280);
                    i4 = i3 >> 8;
                    if ((i4 & (-16777216)) != 0 || (i4 & (-8388608)) == -8388608) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zzgvz.zzf(z, "Value out of range of 24-bit integer: %s", Integer.toHexString(i4));
                    zzgvz.zza(byteBufferZzk.remaining() >= 3);
                    if (byteBufferZzk.order() == byteOrder) {
                        i5 = (i3 >> 24) & 255;
                    } else {
                        i5 = i4 & 255;
                    }
                    byte b3 = (byte) i5;
                    int i9 = (i3 >> 16) & 255;
                    if (byteBufferZzk.order() == byteOrder) {
                        i6 = i4 & 255;
                    } else {
                        i6 = (i3 >> 24) & 255;
                    }
                    byteBufferZzk.put(b3).put((byte) i9).put((byte) i6);
                } else if (i8 == 22) {
                    byteBufferZzk.putInt(byteBuffer.getInt(iZzI));
                } else if (i8 == 268435456) {
                    byteBufferZzk.putShort(byteBuffer.getShort(iZzI));
                } else if (i8 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i2 = iZzI;
                    } else {
                        i2 = iZzI + 2;
                    }
                    byte b4 = byteBuffer.get(i2);
                    byte b5 = byteBuffer.get(iZzI + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iZzI += 2;
                    }
                    i3 = ((b4 << 24) & (-16777216)) | ((b5 << 16) & 16711680) | ((byteBuffer.get(iZzI) << 8) & 65280);
                    i4 = i3 >> 8;
                    if ((i4 & (-16777216)) != 0) {
                        z = true;
                    } else {
                        z = true;
                    }
                    zzgvz.zzf(z, "Value out of range of 24-bit integer: %s", Integer.toHexString(i4));
                    zzgvz.zza(byteBufferZzk.remaining() >= 3);
                    if (byteBufferZzk.order() == byteOrder) {
                        i5 = (i3 >> 24) & 255;
                    } else {
                        i5 = i4 & 255;
                    }
                    byte b6 = (byte) i5;
                    int i10 = (i3 >> 16) & 255;
                    if (byteBufferZzk.order() == byteOrder) {
                        i6 = i4 & 255;
                    } else {
                        i6 = (i3 >> 24) & 255;
                    }
                    byteBufferZzk.put(b6).put((byte) i10).put((byte) i6);
                } else if (i8 != 1610612736) {
                    if (i8 != 1879048192) {
                        if (i8 == 1895825408) {
                            byteBufferZzk.putFloat(byteBuffer.getFloat(iZzI));
                        } else if (i8 != 1912602624) {
                            j2b.h(jl5.j(new StringBuilder(String.valueOf(i8).length() + 21), "Unexpected encoding: ", i8));
                            return;
                        }
                    }
                    byteBufferZzk.putDouble(byteBuffer.getDouble(iZzI));
                } else {
                    byteBufferZzk.putInt(byteBuffer.getInt(iZzI));
                }
            }
            iPosition += this.zzb.zze;
        }
        byteBuffer.position(iLimit);
        byteBufferZzk.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final zzcl zzm(zzcl zzclVar) throws zzco {
        zzhcn zzhcnVar = this.zzd;
        if (zzhcnVar == null) {
            return zzcl.zza;
        }
        int i2 = zzclVar.zzd;
        if (!zzfq.zzE(i2)) {
            throw new zzco("Unhandled input format:", zzclVar);
        }
        int iZzg = zzhcnVar.zzg();
        int i3 = zzclVar.zzc;
        boolean z = i3 != iZzg;
        int i4 = 0;
        while (i4 < iZzg) {
            int iZzh = zzhcnVar.zzh(i4);
            if (iZzh >= i3) {
                String string = zzhcnVar.toString();
                throw new zzco(ij6.q(new StringBuilder(string.length() + 59), "Channel map (", string, ") trying to access non-existent input channel."), zzclVar);
            }
            z |= iZzh != i4;
            i4++;
        }
        return z ? new zzcl(zzclVar.zzb, iZzg, i2) : zzcl.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzo(zzcn zzcnVar) {
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzp() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzq(@Nullable zzhcn zzhcnVar) {
        this.zzd = zzhcnVar;
    }
}
