package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzxm extends zzxl {
    private static final int[] zzc = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private int zzd;
    private final int[] zze;

    public zzxm(int i2, byte[] bArr) {
        this.zza = bArr;
        this.zze = zzc;
        this.zzd = 0;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
    public final boolean zza(byte[] bArr, int i2, int i3, boolean z) {
        int i4 = this.zzd;
        if (i4 == 6) {
            return false;
        }
        byte[] bArr2 = this.zza;
        int[] iArr = this.zze;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i3) {
            if (i4 == 0) {
                while (true) {
                    int i8 = i5 + 4;
                    if (i8 > i3 || (i6 = (iArr[bArr[i5] & 255] << 18) | (iArr[bArr[i5 + 1] & 255] << 12) | (iArr[bArr[i5 + 2] & 255] << 6) | iArr[bArr[i5 + 3] & 255]) < 0) {
                        break;
                    }
                    bArr2[i7 + 2] = (byte) i6;
                    bArr2[i7 + 1] = (byte) (i6 >> 8);
                    bArr2[i7] = (byte) (i6 >> 16);
                    i7 += 3;
                    i5 = i8;
                }
                if (i5 >= i3) {
                    i4 = 0;
                    break;
                }
                i4 = 0;
            }
            int i9 = i5 + 1;
            int i10 = iArr[bArr[i5] & 255];
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5 && i10 != -1) {
                                    this.zzd = 6;
                                    return false;
                                }
                            } else if (i10 == -2) {
                                i4++;
                            } else if (i10 != -1) {
                                this.zzd = 6;
                                return false;
                            }
                        } else if (i10 >= 0) {
                            i6 = (i6 << 6) | i10;
                            bArr2[i7 + 2] = (byte) i6;
                            bArr2[i7 + 1] = (byte) (i6 >> 8);
                            bArr2[i7] = (byte) (i6 >> 16);
                            i7 += 3;
                            i4 = 0;
                        } else if (i10 == -2) {
                            bArr2[i7 + 1] = (byte) (i6 >> 2);
                            bArr2[i7] = (byte) (i6 >> 10);
                            i7 += 2;
                            i4 = 5;
                        } else if (i10 != -1) {
                            this.zzd = 6;
                            return false;
                        }
                    } else if (i10 >= 0) {
                        i6 = (i6 << 6) | i10;
                        i4++;
                    } else if (i10 == -2) {
                        bArr2[i7] = (byte) (i6 >> 4);
                        i7++;
                        i4 = 4;
                    } else if (i10 != -1) {
                        this.zzd = 6;
                        return false;
                    }
                } else if (i10 >= 0) {
                    i6 = (i6 << 6) | i10;
                    i4++;
                } else if (i10 != -1) {
                    this.zzd = 6;
                    return false;
                }
            } else if (i10 >= 0) {
                i4++;
                i6 = i10;
            } else if (i10 != -1) {
                this.zzd = 6;
                return false;
            }
            i5 = i9;
        }
        if (i4 == 1) {
            this.zzd = 6;
            return false;
        }
        if (i4 == 2) {
            bArr2[i7] = (byte) (i6 >> 4);
            i7++;
        } else if (i4 == 3) {
            int i11 = i7 + 1;
            bArr2[i7] = (byte) (i6 >> 10);
            i7 += 2;
            bArr2[i11] = (byte) (i6 >> 2);
        } else if (i4 == 4) {
            this.zzd = 6;
            return false;
        }
        this.zzd = i4;
        this.zzb = i7;
        return true;
    }
}
