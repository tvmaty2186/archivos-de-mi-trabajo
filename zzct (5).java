package com.google.android.gms.internal.ads;

import defpackage.v10;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzct implements zzcs {
    final /* synthetic */ zzcu zza;
    private final short[] zzb;
    private short[] zzc;
    private short[] zzd;
    private short[] zze;
    private int zzf;
    private int zzg;
    private int zzh;

    public zzct(zzcu zzcuVar) {
        Objects.requireNonNull(zzcuVar);
        this.zza = zzcuVar;
        this.zzb = new short[zzcuVar.zzh()];
        this.zzc = new short[zzcuVar.zzh() * zzcuVar.zzg()];
        this.zzd = new short[zzcuVar.zzh() * zzcuVar.zzg()];
        this.zze = new short[zzcuVar.zzh() * zzcuVar.zzg()];
    }

    private final int zzs(short[] sArr, int i2, int i3, int i4) {
        int i5 = 1;
        int i6 = 255;
        int i7 = 0;
        int i8 = 0;
        while (i3 <= i4) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i3; i9++) {
                int iZzg = this.zza.zzg() * i2;
                iAbs += Math.abs(sArr[iZzg + i9] - sArr[(iZzg + i3) + i9]);
            }
            int i10 = iAbs * i7;
            int i11 = i5 * i3;
            if (i10 < i11) {
                i5 = iAbs;
            }
            if (i10 < i11) {
                i7 = i3;
            }
            int i12 = iAbs * i6;
            int i13 = i8 * i3;
            if (i12 > i13) {
                i8 = iAbs;
            }
            if (i12 > i13) {
                i6 = i3;
            }
            i3++;
        }
        this.zzf = i5 / i7;
        this.zzg = i8 / i6;
        return i7;
    }

    private final short[] zzt(short[] sArr, int i2, int i3) {
        zzcu zzcuVar = this.zza;
        int length = sArr.length / zzcuVar.zzg();
        return i2 + i3 <= length ? sArr : Arrays.copyOf(sArr, v10.b(length, 3, 2, i3) * zzcuVar.zzg());
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzb(int i2, long j, long j2) {
        int i3 = 0;
        while (true) {
            zzcu zzcuVar = this.zza;
            if (i3 >= zzcuVar.zzg()) {
                return;
            }
            short[] sArr = this.zzd;
            int iZzg = zzcuVar.zzg();
            int iZzj = zzcuVar.zzj();
            short[] sArr2 = this.zze;
            int iZzg2 = (zzcuVar.zzg() * i2) + i3;
            short s = sArr2[iZzg2];
            short s2 = sArr2[iZzg2 + zzcuVar.zzg()];
            long jZzm = ((long) zzcuVar.zzm()) * j;
            long jZzl = ((long) zzcuVar.zzl()) * j2;
            long jZzl2 = ((long) (zzcuVar.zzl() + 1)) * j2;
            int i4 = i3;
            long j3 = jZzl2 - jZzl;
            long j4 = jZzl2 - jZzm;
            sArr[(iZzj * iZzg) + i4] = (short) ((((j3 - j4) * ((long) s2)) + (j4 * ((long) s))) / j3);
            i3 = i4 + 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final boolean zzc() {
        int i2 = this.zzf;
        return i2 != 0 && this.zza.zzn() != 0 && this.zzg <= i2 * 3 && i2 + i2 > this.zzh * 3;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzd(int i2, int i3) {
        int iZzg;
        short[] sArr = this.zzc;
        int i4 = 0;
        while (true) {
            zzcu zzcuVar = this.zza;
            if (i4 >= zzcuVar.zzh() / i3) {
                return;
            }
            int i5 = 0;
            int i6 = 0;
            while (true) {
                iZzg = zzcuVar.zzg() * i3;
                if (i5 < iZzg) {
                    i6 += sArr[(iZzg * i4) + (zzcuVar.zzg() * i2) + i5];
                    i5++;
                }
            }
            this.zzb[i4] = (short) (i6 / iZzg);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final int zze(int i2, int i3, int i4) {
        return zzs(this.zzb, 0, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final int zzf(int i2, int i3, int i4) {
        return zzs(this.zzc, i2, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzg() {
        this.zzh = 0;
        this.zzf = 0;
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzh(int i2, int i3, int i4, int i5, int i6) {
        short[] sArr = this.zzd;
        short[] sArr2 = this.zzc;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i5 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i4 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i10] = (short) (((sArr2[i9] * i11) + ((i2 - i11) * sArr2[i8])) / i2);
                i10 += i3;
                i8 += i3;
                i9 += i3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzi() {
        this.zzh = this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzj(int i2) {
        this.zzc = zzt(this.zzc, this.zza.zzi(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzk(int i2) {
        this.zzd = zzt(this.zzd, this.zza.zzj(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzl(int i2) {
        this.zze = zzt(this.zze, this.zza.zzk(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzm(int i2, int i3) {
        for (int i4 = 0; i4 < this.zza.zzg() * i3; i4++) {
            this.zzc[i2 + i4] = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzn(ByteBuffer byteBuffer, int i2) {
        zzcu zzcuVar = this.zza;
        byteBuffer.asShortBuffer().get(this.zzc, zzcuVar.zzi() * zzcuVar.zzg(), i2 / 2);
        byteBuffer.position(byteBuffer.position() + i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final void zzo(ByteBuffer byteBuffer, int i2) {
        zzcu zzcuVar = this.zza;
        byteBuffer.asShortBuffer().put(this.zzd, 0, zzcuVar.zzg() * i2);
        byteBuffer.position(((i2 + i2) * zzcuVar.zzg()) + byteBuffer.position());
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final /* synthetic */ Object zzp() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final /* synthetic */ Object zzq() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcs
    public final /* synthetic */ Object zzr() {
        return this.zzc;
    }
}
