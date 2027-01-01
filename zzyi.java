package com.google.android.gms.internal.pal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyi {
    private static final int[] zza = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    private static final int[] zzb = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    private static final int[] zzc = {67108863, 33554431};
    private static final int[] zzd = {26, 25};

    public static void zza(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        zzb(jArr4, jArr2, jArr3);
        zzc(jArr4, jArr);
    }

    public static void zzb(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j = jArr2[0];
        long j2 = jArr3[1] * j;
        long j3 = jArr2[1];
        long j4 = jArr3[0];
        jArr[1] = (j3 * j4) + j2;
        long j5 = jArr2[1];
        long j6 = jArr3[1];
        jArr[2] = (jArr2[2] * j4) + (jArr3[2] * j) + ((j5 + j5) * j6);
        long j7 = jArr3[2];
        long j8 = jArr2[2];
        jArr[3] = (jArr2[3] * j4) + (jArr3[3] * j) + (j8 * j6) + (j5 * j7);
        long j9 = jArr3[3];
        long j10 = jArr2[3];
        long j11 = (j10 * j6) + (j5 * j9);
        jArr[4] = (jArr2[4] * j4) + (jArr3[4] * j) + j11 + j11 + (j8 * j7);
        long j12 = jArr3[4];
        long j13 = (j5 * j12) + (j10 * j7) + (j8 * j9);
        long j14 = jArr2[4];
        jArr[5] = (jArr2[5] * j4) + (jArr3[5] * j) + (j14 * j6) + j13;
        long j15 = jArr3[5];
        long j16 = jArr2[5];
        long j17 = (j16 * j6) + (j5 * j15) + (j10 * j9);
        jArr[6] = (jArr2[6] * j4) + (jArr3[6] * j) + (j14 * j7) + (j8 * j12) + j17 + j17;
        long j18 = (j16 * j7) + (j8 * j15) + (j14 * j9) + (j10 * j12);
        long j19 = jArr3[6];
        long j20 = (j5 * j19) + j18;
        long j21 = jArr2[6];
        jArr[7] = (jArr2[7] * j4) + (jArr3[7] * j) + (j21 * j6) + j20;
        long j22 = jArr3[7];
        long j23 = (j5 * j22) + (j16 * j9) + (j10 * j15);
        long j24 = jArr2[7];
        long j25 = (j24 * j6) + j23;
        jArr[8] = (jArr2[8] * j4) + (jArr3[8] * j) + (j21 * j7) + (j8 * j19) + j25 + j25 + (j14 * j12);
        long j26 = (j24 * j7) + (j8 * j22) + (j21 * j9) + (j10 * j19) + (j16 * j12) + (j14 * j15);
        long j27 = jArr3[8];
        long j28 = (j5 * j27) + j26;
        long j29 = jArr2[8];
        jArr[9] = (jArr2[9] * j4) + (j * jArr3[9]) + (j29 * j6) + j28;
        long j30 = (j24 * j9) + (j10 * j22) + (j16 * j15);
        long j31 = jArr3[9];
        long j32 = jArr2[9];
        long j33 = (j6 * j32) + (j5 * j31) + j30;
        long j34 = j21 * j12;
        jArr[10] = (j29 * j7) + (j8 * j27) + j34 + (j14 * j19) + j33 + j33;
        long j35 = j8 * j31;
        long j36 = j7 * j32;
        jArr[11] = j36 + j35 + (j29 * j9) + (j10 * j27) + (j24 * j12) + (j14 * j22) + (j21 * j15) + (j16 * j19);
        long j37 = j10 * j31;
        long j38 = j9 * j32;
        long j39 = j38 + j37 + (j24 * j15) + (j16 * j22);
        long j40 = j29 * j12;
        jArr[12] = j40 + (j14 * j27) + j39 + j39 + (j21 * j19);
        long j41 = j14 * j31;
        long j42 = j12 * j32;
        jArr[13] = j42 + j41 + (j29 * j15) + (j16 * j27) + (j24 * j19) + (j21 * j22);
        long j43 = j15 * j32;
        long j44 = j43 + (j16 * j31) + (j24 * j22);
        long j45 = j29 * j19;
        jArr[14] = j45 + (j21 * j27) + j44 + j44;
        long j46 = j21 * j31;
        long j47 = j19 * j32;
        jArr[15] = j47 + j46 + (j29 * j22) + (j24 * j27);
        long j48 = (j22 * j32) + (j24 * j31);
        jArr[16] = j48 + j48 + (j29 * j27);
        jArr[17] = (j27 * j32) + (j29 * j31);
        jArr[18] = (j32 + j32) * j31;
    }

    public static void zzc(long[] jArr, long[] jArr2) {
        zze(jArr);
        zzd(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static void zzd(long[] jArr) {
        jArr[10] = 0;
        int i2 = 0;
        while (i2 < 10) {
            long j = jArr[i2];
            long j2 = j / 67108864;
            jArr[i2] = j - (j2 << 26);
            int i3 = i2 + 1;
            long j3 = jArr[i3] + j2;
            jArr[i3] = j3;
            long j4 = j3 / 33554432;
            jArr[i3] = j3 - (j4 << 25);
            i2 += 2;
            jArr[i2] = jArr[i2] + j4;
        }
        long j5 = jArr[0];
        long j6 = jArr[10];
        long j7 = j5 + (j6 << 4);
        jArr[0] = j7;
        long j8 = j6 + j6 + j7;
        jArr[0] = j8;
        long j9 = j8 + j6;
        jArr[0] = j9;
        jArr[10] = 0;
        long j10 = j9 / 67108864;
        jArr[0] = j9 - (j10 << 26);
        jArr[1] = jArr[1] + j10;
    }

    public static void zze(long[] jArr) {
        long j = jArr[8];
        long j2 = jArr[18];
        long j3 = j + (j2 << 4);
        jArr[8] = j3;
        long j4 = j2 + j2 + j3;
        jArr[8] = j4;
        jArr[8] = j4 + j2;
        long j5 = jArr[7];
        long j6 = jArr[17];
        long j7 = j5 + (j6 << 4);
        jArr[7] = j7;
        long j8 = j6 + j6 + j7;
        jArr[7] = j8;
        jArr[7] = j8 + j6;
        long j9 = jArr[6];
        long j10 = jArr[16];
        long j11 = j9 + (j10 << 4);
        jArr[6] = j11;
        long j12 = j10 + j10 + j11;
        jArr[6] = j12;
        jArr[6] = j12 + j10;
        long j13 = jArr[5];
        long j14 = jArr[15];
        long j15 = j13 + (j14 << 4);
        jArr[5] = j15;
        long j16 = j14 + j14 + j15;
        jArr[5] = j16;
        jArr[5] = j16 + j14;
        long j17 = jArr[4];
        long j18 = jArr[14];
        long j19 = j17 + (j18 << 4);
        jArr[4] = j19;
        long j20 = j18 + j18 + j19;
        jArr[4] = j20;
        jArr[4] = j20 + j18;
        long j21 = jArr[3];
        long j22 = jArr[13];
        long j23 = j21 + (j22 << 4);
        jArr[3] = j23;
        long j24 = j22 + j22 + j23;
        jArr[3] = j24;
        jArr[3] = j24 + j22;
        long j25 = jArr[2];
        long j26 = jArr[12];
        long j27 = j25 + (j26 << 4);
        jArr[2] = j27;
        long j28 = j26 + j26 + j27;
        jArr[2] = j28;
        jArr[2] = j28 + j26;
        long j29 = jArr[1];
        long j30 = jArr[11];
        long j31 = j29 + (j30 << 4);
        jArr[1] = j31;
        long j32 = j30 + j30 + j31;
        jArr[1] = j32;
        jArr[1] = j32 + j30;
        long j33 = jArr[0];
        long j34 = jArr[10];
        long j35 = j33 + (j34 << 4);
        jArr[0] = j35;
        long j36 = j34 + j34 + j35;
        jArr[0] = j36;
        jArr[0] = j36 + j34;
    }

    public static void zzf(long[] jArr, long[] jArr2, long j) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] * j;
        }
    }

    public static void zzg(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j2 = j * j;
        long j3 = jArr2[1];
        long j4 = (j + j) * j3;
        long j5 = jArr2[2];
        long j6 = (j * j5) + (j3 * j3);
        long j7 = jArr2[3];
        long j8 = (j * j7) + (j3 * j5);
        long j9 = jArr2[4];
        long j10 = ((j + j) * j9) + (j3 * 4 * j7) + (j5 * j5);
        long j11 = jArr2[5];
        long j12 = (j * j11) + (j3 * j9) + (j5 * j7);
        long j13 = jArr2[6];
        long j14 = ((j3 + j3) * j11) + (j * j13) + (j5 * j9) + (j7 * j7);
        long j15 = jArr2[7];
        long j16 = (j * j15) + (j3 * j13) + (j5 * j11) + (j7 * j9);
        long j17 = jArr2[8];
        long j18 = (j7 * j11) + (j3 * j15);
        long j19 = j18 + j18 + (j * j17) + (j5 * j13);
        long j20 = j19 + j19 + (j9 * j9);
        long j21 = jArr2[9];
        long j22 = (j * j21) + (j3 * j17) + (j5 * j15) + (j7 * j13) + (j9 * j11);
        long j23 = (j3 * j21) + (j7 * j15);
        long j24 = j23 + j23 + (j5 * j17) + (j9 * j13) + (j11 * j11);
        long j25 = (j5 * j21) + (j7 * j17) + (j9 * j15) + (j11 * j13);
        long j26 = (j7 * j21) + (j11 * j15);
        long j27 = j26 + j26 + (j9 * j17);
        long j28 = j27 + j27 + (j13 * j13);
        long j29 = (j9 * j21) + (j11 * j17) + (j13 * j15);
        long j30 = ((j11 + j11) * j21) + (j13 * j17) + (j15 * j15);
        long j31 = (j13 * j21) + (j15 * j17);
        zzc(new long[]{j2, j4, j6 + j6, j8 + j8, j10, j12 + j12, j14 + j14, j16 + j16, j20, j22 + j22, j24 + j24, j25 + j25, j28, j29 + j29, j30 + j30, j31 + j31, (j15 * 4 * j21) + (j17 * j17), (j17 + j17) * j21, (j21 + j21) * j21}, jArr);
    }

    public static void zzh(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] - jArr3[i2];
        }
    }

    public static void zzi(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] + jArr3[i2];
        }
    }

    public static byte[] zzj(long[] jArr) {
        int i2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i3 = 0;
        while (true) {
            if (i3 >= 2) {
                break;
            }
            int i4 = 0;
            while (i4 < 9) {
                long j = jArrCopyOf[i4];
                int i5 = zzd[i4 & 1];
                int i6 = -((int) (((j >> 31) & j) >> i5));
                jArrCopyOf[i4] = j + ((long) (i6 << i5));
                i4++;
                jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) i6);
            }
            long j2 = jArrCopyOf[9];
            int i7 = -((int) (((j2 >> 31) & j2) >> 25));
            jArrCopyOf[9] = j2 + ((long) (i7 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - ((long) (i7 * 19));
            i3++;
        }
        long j3 = jArrCopyOf[0];
        int i8 = -((int) (((j3 >> 31) & j3) >> 26));
        jArrCopyOf[0] = j3 + ((long) (i8 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i8);
        for (int i9 = 0; i9 < 2; i9++) {
            int i10 = 0;
            while (i10 < 9) {
                long j4 = jArrCopyOf[i10];
                int i11 = i10 & 1;
                int i12 = zzd[i11];
                jArrCopyOf[i10] = ((long) zzc[i11]) & j4;
                i10++;
                jArrCopyOf[i10] = jArrCopyOf[i10] + ((long) ((int) (j4 >> i12)));
            }
        }
        long j5 = jArrCopyOf[9];
        jArrCopyOf[9] = 33554431 & j5;
        long j6 = jArrCopyOf[0] + ((long) (((int) (j5 >> 25)) * 19));
        jArrCopyOf[0] = j6;
        int i13 = ~((((int) j6) - 67108845) >> 31);
        for (int i14 = 1; i14 < 10; i14++) {
            int i15 = ~(((int) jArrCopyOf[i14]) ^ zzc[i14 & 1]);
            int i16 = i15 & (i15 << 16);
            int i17 = i16 & (i16 << 8);
            int i18 = i17 & (i17 << 4);
            int i19 = i18 & (i18 << 2);
            i13 &= (i19 & (i19 + i19)) >> 31;
        }
        jArrCopyOf[0] = jArrCopyOf[0] - ((long) (67108845 & i13));
        long j7 = 33554431 & i13;
        jArrCopyOf[1] = jArrCopyOf[1] - j7;
        for (i2 = 2; i2 < 10; i2 += 2) {
            jArrCopyOf[i2] = jArrCopyOf[i2] - ((long) (67108863 & i13));
            int i20 = i2 + 1;
            jArrCopyOf[i20] = jArrCopyOf[i20] - j7;
        }
        for (int i21 = 0; i21 < 10; i21++) {
            jArrCopyOf[i21] = jArrCopyOf[i21] << zzb[i21];
        }
        byte[] bArr = new byte[32];
        for (int i22 = 0; i22 < 10; i22++) {
            int i23 = zza[i22];
            byte b = bArr[i23];
            long j8 = jArrCopyOf[i22];
            bArr[i23] = (byte) (((long) b) | (j8 & 255));
            int i24 = i23 + 1;
            bArr[i24] = (byte) (((long) bArr[i24]) | ((j8 >> 8) & 255));
            int i25 = i23 + 2;
            bArr[i25] = (byte) (((long) bArr[i25]) | ((j8 >> 16) & 255));
            int i26 = i23 + 3;
            bArr[i26] = (byte) (((j8 >> 24) & 255) | ((long) bArr[i26]));
        }
        return bArr;
    }

    public static long[] zzk(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = zza[i2];
            jArr[i2] = ((((((long) (bArr[i3] & 255)) | (((long) (bArr[i3 + 1] & 255)) << 8)) | (((long) (bArr[i3 + 2] & 255)) << 16)) | (((long) (bArr[i3 + 3] & 255)) << 24)) >> zzb[i2]) & ((long) zzc[i2 & 1]);
        }
        return jArr;
    }
}
