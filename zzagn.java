package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagn {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] zzd = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] zze = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    private static final int[] zzf = {5, 8, 10, 12};
    private static final int[] zzg = {6, 9, 12, 15};
    private static final int[] zzh = {2, 4, 6, 8};
    private static final int[] zzi = {9, 11, 13, 16};
    private static final int[] zzj = {5, 8, 10, 12};

    public static boolean zza(@Nullable String str) {
        return Objects.equals(str, MimeTypes.AUDIO_DTS) || Objects.equals(str, MimeTypes.AUDIO_DTS_HD);
    }

    public static int zzb(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static zzv zzc(byte[] bArr, @Nullable String str, @Nullable String str2, int i2, String str3, @Nullable zzq zzqVar) {
        zzet zzetVarZzl = zzl(bArr);
        zzetVarZzl.zzh(60);
        int i3 = zzb[zzetVarZzl.zzj(6)];
        int i4 = zzc[zzetVarZzl.zzj(4)];
        int iZzj = zzetVarZzl.zzj(5);
        int i5 = iZzj >= 29 ? -1 : (zzd[iZzj] * 1000) / 2;
        zzetVarZzl.zzh(10);
        int i6 = i3 + (zzetVarZzl.zzj(2) > 0 ? 1 : 0);
        zzt zztVar = new zzt();
        zztVar.zza(str);
        zztVar.zzn("video/mp2t");
        zztVar.zzo(MimeTypes.AUDIO_DTS);
        zztVar.zzi(i5);
        zztVar.zzH(i6);
        zztVar.zzJ(i4);
        zztVar.zzs(null);
        zztVar.zze(str2);
        zztVar.zzg(i2);
        return zztVar.zzQ();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int zzd(byte[] bArr) {
        int i2;
        int i3;
        byte b;
        int i4;
        int i5;
        int i6;
        byte b2;
        boolean z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i5 = (bArr[7] & 3) << 12;
                i6 = (bArr[6] & 255) << 4;
                b2 = bArr[9];
            } else if (b3 != 31) {
                i2 = (bArr[5] & 3) << 12;
                i3 = (bArr[6] & 255) << 4;
                b = bArr[7];
            } else {
                i5 = (bArr[6] & 3) << 12;
                i6 = (bArr[7] & 255) << 4;
                b2 = bArr[8];
            }
            i4 = (((b2 & 60) >> 2) | i5 | i6) + 1;
            z = true;
            if (z) {
                return (i4 * 16) / 14;
            }
            return i4;
        }
        i2 = (bArr[4] & 3) << 12;
        i3 = (bArr[7] & 255) << 4;
        b = bArr[6];
        i4 = (((b & 240) >> 4) | i2 | i3) + 1;
        if (z) {
            return (i4 * 16) / 14;
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    public static zzagm zze(byte[] bArr) throws zzat {
        int i2;
        boolean zZzi;
        int i3;
        int iZzj;
        int[] iArr;
        int i4;
        String str;
        int i5;
        long jZzw;
        int i6;
        int i7;
        ?? r19;
        ?? r11;
        int i8;
        int i9;
        ?? r12;
        ?? Zzi;
        int iZzj2;
        boolean zZzi2;
        zzet zzetVarZzl = zzl(bArr);
        zzetVarZzl.zzh(40);
        int iZzj3 = zzetVarZzl.zzj(2);
        boolean zZzi3 = zzetVarZzl.zzi();
        int i10 = 1;
        int i11 = true != zZzi3 ? 16 : 20;
        zzetVarZzl.zzh(true != zZzi3 ? 8 : 12);
        int iZzj4 = zzetVarZzl.zzj(i11) + 1;
        boolean zZzi4 = zzetVarZzl.zzi();
        if (zZzi4) {
            iZzj = zzetVarZzl.zzj(2);
            int iZzj5 = zzetVarZzl.zzj(3) + 1;
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzh(36);
            }
            int iZzj6 = zzetVarZzl.zzj(3) + 1;
            int iZzj7 = zzetVarZzl.zzj(3) + 1;
            if (iZzj6 != 1 || iZzj7 != 1) {
                throw zzat.zzc("Multiple audio presentations or assets not supported");
            }
            int i12 = iZzj3 + 1;
            int iZzj8 = zzetVarZzl.zzj(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                if (((iZzj8 >> i13) & 1) == 1) {
                    zzetVarZzl.zzh(8);
                }
            }
            i2 = 0;
            zZzi = zzetVarZzl.zzi();
            if (zZzi) {
                zzetVarZzl.zzh(2);
                int iZzj9 = (zzetVarZzl.zzj(2) + 1) << 2;
                int iZzj10 = zzetVarZzl.zzj(2) + 1;
                iArr = new int[iZzj10];
                for (int i14 = 0; i14 < iZzj10; i14++) {
                    iArr[i14] = zzj(zzetVarZzl.zzj(iZzj9));
                }
            } else {
                iArr = null;
            }
            i3 = iZzj5 * 512;
        } else {
            i2 = 0;
            zZzi = false;
            i3 = 0;
            iZzj = -1;
            iArr = null;
        }
        zzetVarZzl.zzh(i11);
        zzetVarZzl.zzh(12);
        if (zZzi4) {
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzh(4);
            }
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzh(24);
            }
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzo(zzetVarZzl.zzj(10) + 1);
            }
            int i15 = 5;
            zzetVarZzl.zzh(5);
            i4 = zze[zzetVarZzl.zzj(4)];
            int iZzj11 = zzetVarZzl.zzj(8) + 1;
            int i16 = 6;
            if (zzetVarZzl.zzi()) {
                if (iZzj11 > 2) {
                    zZzi2 = zzetVarZzl.zzi();
                } else {
                    r12 = i2;
                }
                if (iZzj11 > 6) {
                    r12 = zZzi2;
                    Zzi = zzetVarZzl.zzi();
                } else {
                    r12 = zZzi2;
                    Zzi = i2;
                }
                if (zzetVarZzl.zzi()) {
                    iZzj2 = (zzetVarZzl.zzj(2) + 1) << 2;
                    zzetVarZzl.zzh(iZzj2);
                } else {
                    iZzj2 = i2;
                }
                int iZzj12 = zzetVarZzl.zzj(3);
                int[] iArr2 = new int[iZzj12];
                for (int i17 = i2; i17 < iZzj12; i17++) {
                    iArr2[i17] = zzetVarZzl.zzj(iZzj2);
                }
                int i18 = i2;
                while (i18 < iZzj12) {
                    int iZzj13 = zzj(iArr2[i18]);
                    int i19 = i15;
                    int iZzj14 = zzetVarZzl.zzj(i15) + 1;
                    int i20 = i2;
                    while (i20 < iZzj13) {
                        zzetVarZzl.zzh(Integer.bitCount(zzetVarZzl.zzj(iZzj14)) * 5);
                        i20++;
                        iArr2 = iArr2;
                    }
                    i18++;
                    i15 = i19;
                }
                i7 = i15;
                r11 = r12;
                r19 = Zzi;
            } else {
                i10 = 1;
                i7 = 5;
                zzetVarZzl.zzh(3);
                int i21 = i2;
                r19 = i21 == true ? 1 : 0;
                r11 = i21;
            }
            boolean zZzi5 = zzetVarZzl.zzi();
            if (zZzi5) {
                zzetVarZzl.zzh(8);
            }
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzh(i7);
            }
            if (zZzi5 && r11 != 0) {
                zzetVarZzl.zzh(8);
            }
            if (zZzi && zzetVarZzl.zzi()) {
                iArr.getClass();
                zzetVarZzl.zzh(7);
                if (zzetVarZzl.zzj(2) < 3) {
                    zzetVarZzl.zzh(3);
                } else {
                    zzetVarZzl.zzh(8);
                }
                boolean zZzi6 = zzetVarZzl.zzi();
                int length = iArr.length;
                int i22 = i2;
                while (i22 < length) {
                    int i23 = iArr[i22];
                    if (zZzi6) {
                        zzetVarZzl.zzh(i23 * 6);
                        i9 = i16;
                    } else {
                        i9 = i16;
                        zzetVarZzl.zzh(i9);
                    }
                    i22++;
                    i16 = i9;
                }
                int i24 = i16;
                int[] iArr3 = new int[3];
                iArr3[i2] = iZzj11;
                if (r19 != 0) {
                    iArr3[i10] = i24;
                    i8 = 2;
                } else {
                    i8 = i10;
                }
                if (r11 != 0) {
                    iArr3[i8] = 2;
                    i8++;
                }
                int length2 = iArr.length;
                for (int i25 = i2; i25 < length2; i25++) {
                    int i26 = iArr[i25];
                    for (int i27 = i2; i27 < i8; i27++) {
                        int i28 = iArr3[i27];
                        int i29 = i2;
                        while (i29 < i28) {
                            zzetVarZzl.zzh(Integer.bitCount(zzetVarZzl.zzj(i26)) * 6);
                            i29++;
                            iArr3 = iArr3;
                        }
                    }
                }
            }
            int iZzj15 = zzetVarZzl.zzj(2);
            String str2 = MimeTypes.AUDIO_DTS_HD;
            if (iZzj15 != 0) {
                if (iZzj15 != i10) {
                    if (iZzj15 != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzj15).length() + 42);
                        sb.append("Unsupported coding mode in DTS HD header: ");
                        sb.append(iZzj15);
                        throw zzat.zzb(sb.toString(), null);
                    }
                    str2 = MimeTypes.AUDIO_DTS_EXPRESS;
                }
            } else if ((zzetVarZzl.zzj(12) & 256) != 0) {
                str2 = MimeTypes.AUDIO_DTS_EXPRESS;
            }
            i5 = iZzj11;
            str = str2;
        } else {
            i4 = -2147483647;
            str = null;
            i5 = -1;
        }
        int i30 = i4;
        if (zZzi4) {
            if (iZzj == 0) {
                i6 = 32000;
            } else if (iZzj == 1) {
                i6 = 44100;
            } else {
                if (iZzj != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzj).length() + 51);
                    sb2.append("Unsupported reference clock code in DTS HD header: ");
                    sb2.append(iZzj);
                    throw zzat.zzb(sb2.toString(), null);
                }
                i6 = 48000;
            }
            jZzw = zzfq.zzw(i3, 1000000L, i6, RoundingMode.DOWN);
        } else {
            jZzw = C.TIME_UNSET;
        }
        return new zzagm(str, i5, i30, iZzj4, jZzw, 0, null);
    }

    public static int zzf(byte[] bArr) {
        zzet zzetVarZzl = zzl(bArr);
        zzetVarZzl.zzh(42);
        return zzetVarZzl.zzj(true != zzetVarZzl.zzi() ? 8 : 12) + 1;
    }

    public static zzagm zzg(byte[] bArr, AtomicInteger atomicInteger) throws zzat {
        long jZzw;
        int iZzj;
        AtomicInteger atomicInteger2;
        int i2;
        int i3;
        zzet zzetVarZzl = zzl(bArr);
        int iZzj2 = zzetVarZzl.zzj(32);
        int iZzk = zzk(zzetVarZzl, zzf, true);
        int i4 = iZzk + 1;
        char c = iZzj2 == 1078008818 ? (char) 1 : (char) 0;
        if (c == 0) {
            jZzw = C.TIME_UNSET;
            iZzj = -2147483647;
        } else {
            if (!zzetVarZzl.zzi()) {
                throw zzat.zzc("Only supports full channel mask-based audio presentation");
            }
            int i5 = iZzk - 1;
            if (((bArr[iZzk] & 255) | ((char) (bArr[i5] << 8))) != zzfq.zzM(bArr, 0, i5, 65535)) {
                throw zzat.zzb("CRC check failed", null);
            }
            int iZzj3 = zzetVarZzl.zzj(2);
            if (iZzj3 == 0) {
                i2 = 512;
            } else if (iZzj3 == 1) {
                i2 = 480;
            } else {
                if (iZzj3 != 2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzj3).length() + 51);
                    sb.append("Unsupported base duration index in DTS UHD header: ");
                    sb.append(iZzj3);
                    throw zzat.zzb(sb.toString(), null);
                }
                i2 = 384;
            }
            int iZzj4 = zzetVarZzl.zzj(3) + 1;
            int iZzj5 = zzetVarZzl.zzj(2);
            if (iZzj5 == 0) {
                i3 = 32000;
            } else if (iZzj5 == 1) {
                i3 = 44100;
            } else {
                if (iZzj5 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzj5).length() + 48);
                    sb2.append("Unsupported clock rate index in DTS UHD header: ");
                    sb2.append(iZzj5);
                    throw zzat.zzb(sb2.toString(), null);
                }
                i3 = 48000;
            }
            if (zzetVarZzl.zzi()) {
                zzetVarZzl.zzh(36);
            }
            iZzj = (1 << zzetVarZzl.zzj(2)) * i3;
            jZzw = zzfq.zzw(i2 * iZzj4, 1000000L, i3, RoundingMode.DOWN);
        }
        int i6 = iZzj;
        long j = jZzw;
        int iZzk2 = 0;
        for (char c2 = 0; c2 < c; c2 = 1) {
            iZzk2 += zzk(zzetVarZzl, zzg, true);
        }
        for (int i7 = 0; i7 <= 0; i7++) {
            if (c != 0) {
                atomicInteger2 = atomicInteger;
                atomicInteger2.set(zzk(zzetVarZzl, zzh, true));
            } else {
                atomicInteger2 = atomicInteger;
            }
            iZzk2 += atomicInteger2.get() != 0 ? zzk(zzetVarZzl, zzi, true) : 0;
        }
        return new zzagm("audio/vnd.dts.uhd;profile=p2", 2, i6, i4 + iZzk2, j, 0, null);
    }

    public static int zzh(byte[] bArr) {
        zzet zzetVarZzl = zzl(bArr);
        zzetVarZzl.zzh(32);
        return zzk(zzetVarZzl, zzj, true) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    public static zzv zzi(zzagp zzagpVar, int i2, zzv zzvVar) throws IOException {
        int iZzf;
        String str;
        String str2;
        zzey zzeyVar = new zzey(i2);
        if (zzagpVar.zzh(zzeyVar.zzi(), 0, i2, true)) {
            zzagpVar.zzl();
            int iZzr = zzeyVar.zzr();
            if (zzb(iZzr) != 1) {
                if (zzb(iZzr) == 2 && zzeyVar.zzd() >= 7) {
                    int iZzg = zzeyVar.zzg();
                    byte[] bArr = new byte[7];
                    zzeyVar.zzm(bArr, 0, 7);
                    zzeyVar.zzh(iZzg);
                    iZzf = zzf(bArr);
                    if (iZzf > 0 && zzeyVar.zzd() >= iZzf) {
                        byte[] bArr2 = new byte[iZzf];
                        zzeyVar.zzm(bArr2, 0, iZzf);
                        str = zze(bArr2).zza;
                        str2 = zzvVar.zzp;
                        if (str == null) {
                            str = MimeTypes.AUDIO_DTS_HD;
                        }
                        if (!Objects.equals(str2, str)) {
                            zzt zztVarZza = zzvVar.zza();
                            zztVarZza.zzo(str);
                            return zztVarZza.zzQ();
                        }
                    }
                }
            } else if (zzeyVar.zzd() >= 10) {
                byte[] bArr3 = new byte[10];
                zzeyVar.zzm(bArr3, 0, 10);
                int iZzd = zzd(bArr3);
                if (zzeyVar.zze() >= iZzd + 4) {
                    zzeyVar.zzh(iZzd);
                    iZzr = zzeyVar.zzr();
                    if (zzb(iZzr) == 2) {
                        int iZzg2 = zzeyVar.zzg();
                        byte[] bArr4 = new byte[7];
                        zzeyVar.zzm(bArr4, 0, 7);
                        zzeyVar.zzh(iZzg2);
                        iZzf = zzf(bArr4);
                        if (iZzf > 0) {
                            byte[] bArr5 = new byte[iZzf];
                            zzeyVar.zzm(bArr5, 0, iZzf);
                            str = zze(bArr5).zza;
                            str2 = zzvVar.zzp;
                            if (str == null) {
                                str = MimeTypes.AUDIO_DTS_HD;
                            }
                            if (!Objects.equals(str2, str)) {
                                zzt zztVarZza2 = zzvVar.zza();
                                zztVarZza2.zzo(str);
                                return zztVarZza2.zzQ();
                            }
                        }
                    }
                }
            }
        }
        return zzvVar;
    }

    private static int zzj(int i2) {
        int i3 = i2 & 1;
        if ((i2 & 2) != 0) {
            i3 += 2;
        }
        if ((i2 & 4) != 0) {
            i3 += 2;
        }
        if ((i2 & 8) != 0) {
            i3++;
        }
        if ((i2 & 16) != 0) {
            i3++;
        }
        if ((i2 & 32) != 0) {
            i3 += 2;
        }
        if ((i2 & 64) != 0) {
            i3 += 2;
        }
        if ((i2 & 128) != 0) {
            i3++;
        }
        if ((i2 & 256) != 0) {
            i3++;
        }
        if ((i2 & 512) != 0) {
            i3 += 2;
        }
        if ((i2 & 1024) != 0) {
            i3 += 2;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            i3 += 2;
        }
        if ((i2 & 4096) != 0) {
            i3++;
        }
        if ((i2 & 8192) != 0) {
            i3 += 2;
        }
        if ((i2 & 16384) != 0) {
            i3++;
        }
        return (i2 & 32768) != 0 ? i3 + 2 : i3;
    }

    private static int zzk(zzet zzetVar, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && zzetVar.zzi(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return zzetVar.zzj(iArr[i2]) + i4;
    }

    private static zzet zzl(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new zzet(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = bArrCopyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b3 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b3;
            }
        }
        int length = bArrCopyOf.length;
        zzet zzetVar = new zzet(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            zzet zzetVar2 = new zzet(bArrCopyOf, length);
            while (zzetVar2.zzc() >= 16) {
                zzetVar2.zzh(2);
                zzetVar.zzp(zzetVar2.zzj(14), 14);
            }
        }
        zzetVar.zzb(bArrCopyOf, bArrCopyOf.length);
        return zzetVar;
    }
}
