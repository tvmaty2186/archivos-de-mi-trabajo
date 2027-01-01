package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjj extends zzjk {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private zzjj(byte[] bArr, int i2, int i3, boolean z) {
        super();
        this.zzj = Integer.MAX_VALUE;
        this.zzd = bArr;
        this.zze = i3 + i2;
        this.zzg = i2;
        this.zzh = i2;
    }

    private final long zzaa() throws IOException {
        long j;
        long j2;
        long j3;
        int i2 = this.zzg;
        int i3 = this.zze;
        if (i3 != i2) {
            byte[] bArr = this.zzd;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzg = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            long j4 = (-2080896) ^ i10;
                            i5 = i9;
                            j = j4;
                        } else {
                            long j5 = i10;
                            i5 = i2 + 5;
                            long j6 = j5 ^ (((long) bArr[i9]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i11 = i2 + 6;
                                long j7 = j6 ^ (((long) bArr[i5]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i5 = i2 + 7;
                                    j6 = j7 ^ (((long) bArr[i11]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i11 = i2 + 8;
                                        j7 = j6 ^ (((long) bArr[i5]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i5 = i2 + 9;
                                            long j8 = (j7 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i12;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j = j7 ^ j2;
                                i5 = i11;
                            }
                            j = j6 ^ j3;
                        }
                    }
                }
                this.zzg = i5;
                return j;
            }
        }
        return zzm();
    }

    private final void zzab() {
        int i2 = this.zze + this.zzf;
        this.zze = i2;
        int i3 = i2 - this.zzh;
        int i4 = this.zzj;
        if (i3 <= i4) {
            this.zzf = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzf = i5;
        this.zze = i2 - i5;
    }

    private final void zzf(int i2) throws IOException {
        if (i2 >= 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (i2 <= i3 - i4) {
                this.zzg = i4 + i2;
                return;
            }
        }
        if (i2 >= 0) {
            throw zzkp.zzi();
        }
        throw zzkp.zzf();
    }

    private final byte zzw() throws IOException {
        int i2 = this.zzg;
        if (i2 == this.zze) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 1;
        return bArr[i2];
    }

    private final int zzx() throws IOException {
        int i2 = this.zzg;
        if (this.zze - i2 < 4) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    private final int zzy() throws IOException {
        int i2;
        int i3 = this.zzg;
        int i4 = this.zze;
        if (i4 != i3) {
            byte[] bArr = this.zzd;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.zzg = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.zzg = i6;
                return i2;
            }
        }
        return (int) zzm();
    }

    private final long zzz() throws IOException {
        int i2 = this.zzg;
        if (this.zze - i2 < 8) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 8;
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zza(int i2) throws zzkp {
        if (i2 < 0) {
            throw zzkp.zzf();
        }
        int iZzc = i2 + zzc();
        if (iZzc < 0) {
            throw zzkp.zzg();
        }
        int i3 = this.zzj;
        if (iZzc > i3) {
            throw zzkp.zzi();
        }
        this.zzj = iZzc;
        zzab();
        return i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final void zzb(int i2) throws zzkp {
        if (this.zzi != i2) {
            throw zzkp.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzd(int i2) throws IOException {
        boolean zZzd;
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 == 0) {
            if (this.zze - this.zzg < 10) {
                while (i4 < 10) {
                    if (zzw() < 0) {
                        i4++;
                    }
                }
                throw zzkp.zze();
            }
            while (i4 < 10) {
                byte[] bArr = this.zzd;
                int i5 = this.zzg;
                this.zzg = i5 + 1;
                if (bArr[i5] < 0) {
                    i4++;
                }
            }
            throw zzkp.zze();
            return true;
        }
        if (i3 == 1) {
            zzf(8);
            return true;
        }
        if (i3 == 2) {
            zzf(zzy());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (this.zzb == 0) {
                    zzb(0);
                }
                return false;
            }
            if (i3 != 5) {
                throw zzkp.zza();
            }
            zzf(4);
            return true;
        }
        do {
            int iZzi = zzi();
            if (iZzi == 0) {
                break;
            }
            zzv();
            this.zzb++;
            zZzd = zzd(iZzi);
            this.zzb--;
        } while (zZzd);
        zzb(((i2 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zze() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzg() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzh() throws IOException {
        return zzjk.zze(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzi() throws IOException {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int iZzy = zzy();
        this.zzi = iZzy;
        if ((iZzy >>> 3) != 0) {
            return iZzy;
        }
        throw zzkp.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzj() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzk() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzl() throws IOException {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzm() throws IOException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bZzw = zzw();
            j |= ((long) (bZzw & 127)) << i2;
            if ((bZzw & 128) == 0) {
                return j;
            }
        }
        throw zzkp.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzn() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzo() throws IOException {
        return zzjk.zza(zzaa());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzp() throws IOException {
        return zzaa();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // com.google.android.gms.internal.measurement.zzjk
    public final zziy zzq() throws IOException {
        byte[] bArrCopyOfRange;
        int iZzy = zzy();
        if (iZzy > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzy <= i2 - i3) {
                zziy zziyVarZza = zziy.zza(this.zzd, i3, iZzy);
                this.zzg += iZzy;
                return zziyVarZza;
            }
        }
        if (iZzy == 0) {
            return zziy.zza;
        }
        if (iZzy > 0) {
            int i4 = this.zze;
            int i5 = this.zzg;
            if (iZzy <= i4 - i5) {
                int i6 = iZzy + i5;
                this.zzg = i6;
                bArrCopyOfRange = Arrays.copyOfRange(this.zzd, i5, i6);
            } else {
                if (iZzy <= 0) {
                    throw zzkp.zzi();
                }
                if (iZzy == 0) {
                    throw zzkp.zzf();
                }
                bArrCopyOfRange = zzkj.zzb;
            }
        } else {
            if (iZzy <= 0) {
                throw zzkp.zzi();
            }
            if (iZzy == 0) {
                throw zzkp.zzf();
            }
            bArrCopyOfRange = zzkj.zzb;
        }
        return zziy.zzb(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final String zzr() throws IOException {
        int iZzy = zzy();
        if (iZzy > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzy <= i2 - i3) {
                String str = new String(this.zzd, i3, iZzy, zzkj.zza);
                this.zzg += iZzy;
                return str;
            }
        }
        if (iZzy == 0) {
            return "";
        }
        if (iZzy < 0) {
            throw zzkp.zzf();
        }
        throw zzkp.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final String zzs() throws IOException {
        int iZzy = zzy();
        if (iZzy > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzy <= i2 - i3) {
                String strZzb = zzna.zzb(this.zzd, i3, iZzy);
                this.zzg += iZzy;
                return strZzb;
            }
        }
        if (iZzy == 0) {
            return "";
        }
        if (iZzy <= 0) {
            throw zzkp.zzf();
        }
        throw zzkp.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzt() throws IOException {
        return this.zzg == this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzu() throws IOException {
        return zzaa() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final void zzc(int i2) {
        this.zzj = i2;
        zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzf() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzd() throws IOException {
        return zzy();
    }
}
