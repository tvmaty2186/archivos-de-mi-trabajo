package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcu {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final zzcs zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private double zzq;

    public zzcu(int i2, int i3, float f, float f2, int i4, boolean z) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = f;
        this.zzd = f2;
        this.zze = i2 / i4;
        this.zzf = i2 / 400;
        int i5 = i2 / 65;
        this.zzg = i5;
        this.zzh = i5 + i5;
        this.zzi = z ? new zzcr(this) : new zzct(this);
    }

    private final void zzo(int i2, int i3) {
        zzcs zzcsVar = this.zzi;
        zzcsVar.zzk(i3);
        Object objZzr = zzcsVar.zzr();
        Object objZzq = zzcsVar.zzq();
        int i4 = this.zzk;
        int i5 = this.zzb;
        System.arraycopy(objZzr, i2 * i5, objZzq, i4 * i5, i3 * i5);
        this.zzk += i3;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void zzp() {
        zzcs zzcsVar;
        int i2;
        int i3;
        int iZze;
        int iZze2;
        int i4;
        int i5;
        int i6;
        double d;
        int i7;
        int i8;
        float f;
        int i9;
        int i10;
        long j;
        long j2;
        float f2 = this.zzc;
        float f3 = this.zzd;
        double d2 = f2 / f3;
        int i11 = this.zzk;
        int i12 = 0;
        int i13 = 1;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i14 = this.zzj;
            int i15 = this.zzh;
            if (i14 >= i15) {
                int i16 = 0;
                while (true) {
                    int i17 = this.zzo;
                    if (i17 > 0) {
                        int iMin = Math.min(i15, i17);
                        zzo(i16, iMin);
                        this.zzo -= iMin;
                        i16 += iMin;
                        f3 = f3;
                        d = d2;
                    } else {
                        int i18 = this.zza;
                        int i19 = i18 > 4000 ? i18 / 4000 : i13;
                        int i20 = this.zzb;
                        if (i20 != i13) {
                            zzcsVar = this.zzi;
                            zzcsVar.zzd(i16, i19);
                            i2 = this.zzf;
                            i3 = this.zzg;
                            iZze = zzcsVar.zze(i12, i2 / i19, i3 / i19);
                            if (i19 != i13) {
                                int i21 = iZze * i19;
                                int i22 = i19 * 4;
                                i5 = i21 - i22;
                                if (i5 >= i2) {
                                    i2 = i5;
                                }
                                i6 = i21 + i22;
                                if (i6 <= i3) {
                                    i3 = i6;
                                }
                                if (i20 == i13) {
                                    iZze2 = zzcsVar.zzf(i16, i2, i3);
                                } else {
                                    zzcsVar.zzd(i16, i13);
                                    iZze2 = zzcsVar.zze(i12, i2, i3);
                                }
                            } else {
                                iZze2 = iZze;
                            }
                            i4 = i20;
                        } else if (i19 == i13) {
                            iZze2 = this.zzi.zzf(i16, this.zzf, this.zzg);
                            i4 = i13;
                        } else {
                            i20 = i13;
                            zzcsVar = this.zzi;
                            zzcsVar.zzd(i16, i19);
                            i2 = this.zzf;
                            i3 = this.zzg;
                            iZze = zzcsVar.zze(i12, i2 / i19, i3 / i19);
                            if (i19 != i13) {
                                int i23 = iZze * i19;
                                int i24 = i19 * 4;
                                i5 = i23 - i24;
                                if (i5 >= i2) {
                                    i2 = i5;
                                }
                                i6 = i23 + i24;
                                if (i6 <= i3) {
                                    i3 = i6;
                                }
                                if (i20 == i13) {
                                    iZze2 = zzcsVar.zzf(i16, i2, i3);
                                } else {
                                    zzcsVar.zzd(i16, i13);
                                    iZze2 = zzcsVar.zze(i12, i2, i3);
                                }
                            } else {
                                iZze2 = iZze;
                            }
                            i4 = i20;
                        }
                        zzcs zzcsVar2 = this.zzi;
                        int i25 = zzcsVar2.zzc() ? this.zzp : iZze2;
                        int i26 = i16 + i25;
                        zzcsVar2.zzi();
                        this.zzp = iZze2;
                        double d3 = i25;
                        if (d2 > 1.0d) {
                            double d4 = d2 - 1.0d;
                            double d5 = this.zzq;
                            if (d2 >= 2.0d) {
                                double d6 = (d3 / d4) + d5;
                                int iRound = (int) Math.round(d6);
                                d = d2;
                                this.zzq = d6 - ((double) iRound);
                                i8 = iRound;
                            } else {
                                d = d2;
                                double d7 = (((2.0d - d) * d3) / d4) + d5;
                                int iRound2 = (int) Math.round(d7);
                                this.zzo = iRound2;
                                this.zzq = d7 - ((double) iRound2);
                                i8 = i25;
                            }
                            zzcsVar2.zzk(i8);
                            zzcsVar2.zzh(i8, i4, this.zzk, i16, i26);
                            this.zzk += i8;
                            i16 = i25 + i8 + i16;
                        } else {
                            d = d2;
                            double d8 = 1.0d - d;
                            double d9 = this.zzq;
                            if (d < 0.5d) {
                                double d10 = ((d3 * d) / d8) + d9;
                                int iRound3 = (int) Math.round(d10);
                                this.zzq = d10 - ((double) iRound3);
                                i7 = iRound3;
                            } else {
                                double d11 = ((((d + d) - 1.0d) * d3) / d8) + d9;
                                int iRound4 = (int) Math.round(d11);
                                this.zzo = iRound4;
                                this.zzq = d11 - ((double) iRound4);
                                i7 = i25;
                            }
                            int i27 = i25 + i7;
                            zzcsVar2.zzk(i27);
                            System.arraycopy(zzcsVar2.zzr(), i16 * i4, zzcsVar2.zzq(), this.zzk * i4, i25 * i4);
                            int i28 = i16;
                            zzcsVar2.zzh(i7, i4, this.zzk + i25, i26, i28);
                            this.zzk += i27;
                            i16 = i28 + i7;
                        }
                    }
                    if (i16 + i15 > i14) {
                        break;
                    }
                    f3 = f3;
                    i13 = i13;
                    i15 = i15;
                    d2 = d;
                    i12 = 0;
                }
                int i29 = this.zzj - i16;
                zzcs zzcsVar3 = this.zzi;
                int i30 = this.zzb;
                System.arraycopy(zzcsVar3.zzr(), i16 * i30, zzcsVar3.zzr(), 0, i30 * i29);
                this.zzj = i29;
            }
            f = this.zze * f3;
            if (f != 1.0f || this.zzk == i11) {
            }
            int i31 = this.zza;
            long j3 = i31;
            long j4 = (long) (i31 / f);
            while (j4 != 0 && j3 != 0 && j4 % 2 == 0 && j3 % 2 == 0) {
                j4 /= 2;
                j3 /= 2;
            }
            int i32 = this.zzk - i11;
            zzcs zzcsVar4 = this.zzi;
            zzcsVar4.zzl(i32);
            int i33 = this.zzb;
            System.arraycopy(zzcsVar4.zzq(), i11 * i33, zzcsVar4.zzp(), this.zzl * i33, i32 * i33);
            this.zzk = i11;
            this.zzl += i32;
            int i34 = 0;
            while (true) {
                i9 = this.zzl - 1;
                if (i34 >= i9) {
                    break;
                }
                while (true) {
                    i10 = this.zzm + 1;
                    j = i10;
                    long j5 = j * j4;
                    j2 = this.zzn;
                    if (j5 <= j2 * j3) {
                        break;
                    }
                    int i35 = i13;
                    zzcsVar4.zzk(i35);
                    zzcsVar4.zzb(i34, j3, j4);
                    this.zzn += i35;
                    this.zzk += i35;
                }
                int i36 = i13;
                this.zzm = i10;
                if (j == j3) {
                    this.zzm = 0;
                    zzgvz.zzh(j2 == j4 ? i36 : 0);
                    this.zzn = 0;
                }
                i34++;
                i13 = i36;
            }
            if (i9 != 0) {
                System.arraycopy(zzcsVar4.zzp(), i9 * i33, zzcsVar4.zzp(), 0, (this.zzl - i9) * i33);
                this.zzl -= i9;
                return;
            }
            return;
        }
        zzo(0, this.zzj);
        this.zzj = 0;
        f3 = f3;
        i13 = 1;
        f = this.zze * f3;
        if (f != 1.0f) {
        }
    }

    public final int zza() {
        return this.zzj * this.zzb * this.zzi.zza();
    }

    public final void zzb(ByteBuffer byteBuffer) {
        zzcs zzcsVar = this.zzi;
        int iRemaining = byteBuffer.remaining();
        int iZza = iRemaining / (this.zzb * zzcsVar.zza());
        zzcsVar.zzj(iZza);
        zzcsVar.zzn(byteBuffer, iRemaining);
        this.zzj += iZza;
        zzp();
    }

    public final void zzc(ByteBuffer byteBuffer) {
        zzgvz.zzh(this.zzk >= 0);
        int i2 = this.zzb;
        int iRemaining = byteBuffer.remaining();
        zzcs zzcsVar = this.zzi;
        int iMin = Math.min(iRemaining / (zzcsVar.zza() * i2), this.zzk);
        zzcsVar.zzo(byteBuffer, iMin);
        this.zzk -= iMin;
        System.arraycopy(zzcsVar.zzq(), iMin * i2, zzcsVar.zzq(), 0, this.zzk * i2);
    }

    public final void zzd() {
        int i2 = this.zzj;
        int i3 = this.zzo;
        int i4 = this.zzk;
        float f = this.zzc;
        float f2 = this.zzd;
        int i5 = i4 + ((int) ((((((((double) (i2 - i3)) / ((double) (f / f2))) + ((double) i3)) + this.zzq) + ((double) this.zzl)) / ((double) (this.zze * f2))) + 0.5d));
        this.zzq = 0.0d;
        int i6 = this.zzh;
        int i7 = i6 + i6;
        zzcs zzcsVar = this.zzi;
        zzcsVar.zzj(i2 + i7);
        zzcsVar.zzm(i2 * this.zzb, i7);
        this.zzj += i7;
        zzp();
        if (this.zzk > i5) {
            this.zzk = Math.max(i5, 0);
        }
        this.zzj = 0;
        this.zzo = 0;
        this.zzl = 0;
    }

    public final void zze() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 0;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0.0d;
        this.zzi.zzg();
    }

    public final int zzf() {
        zzgvz.zzh(this.zzk >= 0);
        return this.zzk * this.zzb * this.zzi.zza();
    }

    public final /* synthetic */ int zzg() {
        return this.zzb;
    }

    public final /* synthetic */ int zzh() {
        return this.zzh;
    }

    public final /* synthetic */ int zzi() {
        return this.zzj;
    }

    public final /* synthetic */ int zzj() {
        return this.zzk;
    }

    public final /* synthetic */ int zzk() {
        return this.zzl;
    }

    public final /* synthetic */ int zzl() {
        return this.zzm;
    }

    public final /* synthetic */ int zzm() {
        return this.zzn;
    }

    public final /* synthetic */ int zzn() {
        return this.zzp;
    }
}
