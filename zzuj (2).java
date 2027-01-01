package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzuj extends zzcq {
    private int zzd;
    private boolean zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private byte[] zzi;
    private int zzj;
    private int zzk;
    private byte[] zzl;

    public zzuj(long j, float f, long j2, int i2, short s) {
        this.zzh = 0;
        this.zzj = 0;
        this.zzk = 0;
        byte[] bArr = zzfq.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    private final void zzs(boolean z) {
        int i2;
        int length;
        int i3 = this.zzk;
        int length2 = this.zzi.length;
        if (i3 != length2) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        if (this.zzh == 0) {
            if (z) {
                zzu(i3, 3);
                length = i3;
            } else {
                zzgvz.zzh(i3 >= (length2 >> 1));
                length = this.zzi.length >> 1;
                zzu(length, 0);
            }
            i2 = length;
        } else {
            int i4 = length2 >> 1;
            int i5 = i3 - i4;
            if (z) {
                int iZzt = zzt(i5) + (this.zzi.length >> 1);
                zzu(iZzt, 2);
                int i6 = i4 + i5;
                i2 = iZzt;
                length = i6;
            } else {
                int iZzt2 = zzt(i5);
                zzu(iZzt2, 1);
                i2 = iZzt2;
                length = i5;
            }
        }
        if (length % this.zzd != 0) {
            j2b.h(zzgwq.zzd("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            return;
        }
        zzgvz.zzh(i3 >= i2);
        this.zzk -= length;
        int i7 = this.zzj + length;
        this.zzj = i7;
        this.zzj = i7 % this.zzi.length;
        int i8 = this.zzh;
        int i9 = this.zzd;
        this.zzh = (i2 / i9) + i8;
        this.zzg += (long) ((length - i2) / i9);
    }

    private final int zzt(int i2) {
        int iZzv = ((zzv(2000000L) - this.zzh) * this.zzd) - (this.zzi.length >> 1);
        zzgvz.zzh(iZzv >= 0);
        int iMin = (int) Math.min((i2 * 0.2f) + 0.5f, iZzv);
        int i3 = this.zzd;
        return (iMin / i3) * i3;
    }

    private final void zzu(int i2, int i3) {
        int i4;
        if (i2 == 0) {
            return;
        }
        zzgvz.zza(this.zzk >= i2);
        int i5 = this.zzj;
        if (i3 == 2) {
            int i6 = this.zzk;
            int i7 = i5 + i6;
            byte[] bArr = this.zzi;
            int length = bArr.length;
            if (i7 <= length) {
                System.arraycopy(bArr, i7 - i2, this.zzl, 0, i2);
            } else {
                int i8 = i6 - (length - i5);
                byte[] bArr2 = this.zzl;
                if (i8 >= i2) {
                    System.arraycopy(bArr, i8 - i2, bArr2, 0, i2);
                } else {
                    int i9 = i2 - i8;
                    System.arraycopy(bArr, length - i9, bArr2, 0, i9);
                    System.arraycopy(this.zzi, 0, this.zzl, i9, i8);
                }
            }
        } else {
            int i10 = i5 + i2;
            byte[] bArr3 = this.zzi;
            int length2 = bArr3.length;
            byte[] bArr4 = this.zzl;
            if (i10 <= length2) {
                System.arraycopy(bArr3, i5, bArr4, 0, i2);
            } else {
                int i11 = length2 - i5;
                System.arraycopy(bArr3, i5, bArr4, 0, i11);
                System.arraycopy(this.zzi, 0, this.zzl, i11, i2 - i11);
            }
        }
        zzgvz.zzd(i2 % this.zzd == 0, "sizeToOutput is not aligned to frame size: %s", i2);
        zzgvz.zzh(this.zzj < this.zzi.length);
        byte[] bArr5 = this.zzl;
        zzgvz.zzd(i2 % this.zzd == 0, "byteOutput size is not aligned to frame size %s", i2);
        if (i3 != 3) {
            for (int i12 = 0; i12 < i2; i12 += 2) {
                int i13 = i12 + 1;
                byte b = bArr5[i13];
                int i14 = bArr5[i12] & 255;
                int i15 = b << 8;
                if (i3 == 0) {
                    i4 = ((((i12 * 1000) / (i2 - 1)) * (-90)) / 1000) + 100;
                } else {
                    i4 = 10;
                    if (i3 == 2) {
                        i4 = 10 + (((90000 * i12) / (i2 - 1)) / 1000);
                    }
                }
                int i16 = ((i15 | i14) * i4) / 100;
                if (i16 >= 32767) {
                    bArr5[i12] = -1;
                    bArr5[i13] = 127;
                } else if (i16 <= -32768) {
                    bArr5[i12] = 0;
                    bArr5[i13] = -128;
                } else {
                    bArr5[i12] = (byte) (i16 & 255);
                    bArr5[i13] = (byte) (i16 >> 8);
                }
            }
        }
        zzk(i2).put(bArr5, 0, i2).flip();
    }

    private final int zzv(long j) {
        return (int) ((j * ((long) this.zzb.zzb)) / 1000000);
    }

    private static final boolean zzw(byte b, byte b2) {
        return Math.abs((b << 8) | (b2 & 255)) > 1024;
    }

    @Override // com.google.android.gms.internal.ads.zzcq, com.google.android.gms.internal.ads.zzcp
    public final boolean zzc() {
        return super.zzc() && this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    public final void zzd(ByteBuffer byteBuffer) {
        int iLimit;
        int i2;
        int iPosition;
        while (byteBuffer.hasRemaining() && !zzl()) {
            if (this.zzf != 0) {
                zzgvz.zzh(this.zzj < this.zzi.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (zzw(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i3 = this.zzd;
                            iLimit = (iPosition2 / i3) * i3;
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i4 = this.zzj;
                int i5 = this.zzk;
                int i6 = i4 + i5;
                int length = this.zzi.length;
                if (i6 < length) {
                    i2 = length - i6;
                } else {
                    i6 = i5 - (length - i4);
                    i2 = i4 - i6;
                }
                int iMin = Math.min(iPosition3, i2);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.zzi, i6, iMin);
                int i7 = this.zzk + iMin;
                this.zzk = i7;
                zzgvz.zzh(i7 <= this.zzi.length);
                boolean z = iLimit < iLimit2 && iPosition3 < i2;
                zzs(z);
                if (z) {
                    this.zzf = 0;
                    this.zzh = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.zzi.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (zzw(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i8 = this.zzd;
                            iPosition = jl5.a(iLimit4, i8, i8, i8);
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.zzf = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    zzk(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final zzcl zzm(zzcl zzclVar) throws zzco {
        if (zzclVar.zzd == 2) {
            return zzclVar.zzb == -1 ? zzcl.zza : zzclVar;
        }
        throw new zzco("Unhandled input format:", zzclVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzn() {
        if (this.zzk > 0) {
            zzs(true);
            this.zzh = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzo(zzcn zzcnVar) {
        if (zzc()) {
            int i2 = this.zzb.zzc;
            this.zzd = i2 + i2;
            int iZzv = zzv(100000L) / 2;
            int i3 = this.zzd;
            int i4 = (iZzv / i3) * i3;
            int i5 = i4 + i4;
            if (this.zzi.length != i5) {
                this.zzi = new byte[i5];
                this.zzl = new byte[i5];
            }
        }
        this.zzf = 0;
        this.zzg = 0L;
        this.zzh = 0;
        this.zzj = 0;
        this.zzk = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzp() {
        this.zze = false;
        byte[] bArr = zzfq.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    public final void zzq(boolean z) {
        this.zze = z;
    }

    public final long zzr() {
        return this.zzg;
    }

    public zzuj() {
        throw null;
    }
}
