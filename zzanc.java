package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzanc {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    @Nullable
    public static zzahv zza(zzagp zzagpVar) throws IOException {
        return zzc(zzagpVar, true);
    }

    @Nullable
    public static zzahv zzb(zzagp zzagpVar) throws IOException {
        return zzc(zzagpVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:104:0x017c  */
    /* JADX WARN: Code duplicated, block: B:106:0x017f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:0x0173  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static zzahv zzc(zzagp zzagpVar, boolean z) throws IOException {
        zzahv zzahvVar;
        long jZzD;
        int i2;
        zzey zzeyVar;
        int i3;
        boolean z2;
        int[] iArr;
        long jZzo = zzagpVar.zzo();
        long j = -1;
        long j2 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (jZzo != -1 && jZzo <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j2 = jZzo;
        }
        zzey zzeyVar2 = new zzey(64);
        int i4 = (int) j2;
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        while (true) {
            if (i6 < i4) {
                zzeyVar2.zza(8);
                if (zzagpVar.zzh(zzeyVar2.zzi(), i5, 8, true)) {
                    long jZzz = zzeyVar2.zzz();
                    int iZzB = zzeyVar2.zzB();
                    if (jZzz == 1) {
                        zzagpVar.zzi(zzeyVar2.zzi(), 8, 8);
                        i2 = 16;
                        zzeyVar2.zzf(16);
                        jZzD = zzeyVar2.zzD();
                    } else {
                        if (jZzz == 0) {
                            long jZzo2 = zzagpVar.zzo();
                            if (jZzo2 != j) {
                                jZzz = (jZzo2 - zzagpVar.zzm()) + 8;
                            }
                        }
                        jZzD = jZzz;
                        i2 = 8;
                    }
                    long j3 = i2;
                    if (jZzD < j3) {
                        zzahvVar = null;
                        if (iZzB == 1718773093) {
                            if (i2 == 8) {
                                iZzB = 1718773093;
                                jZzD = 8;
                            } else {
                                iZzB = 1718773093;
                            }
                        }
                        return new zzalr(iZzB, jZzD, i2);
                    }
                    zzahvVar = null;
                    i6 += i2;
                    if (iZzB == 1836019574) {
                        i4 += (int) jZzD;
                        if (jZzo != -1 && i4 > jZzo) {
                            i4 = (int) jZzo;
                        }
                        if (iZzB == 1836019574) {
                            zzeyVar2 = zzeyVar2;
                            j = -1;
                            i5 = 0;
                        } else {
                            if (iZzB != 1953653099 || iZzB == 1835297121 || iZzB == 1835626086) {
                                zzeyVar = zzeyVar2;
                                i3 = 0;
                            } else if (iZzB == 1836019558 || iZzB == 1836475768) {
                                i5 = 1;
                            } else {
                                z3 |= !(iZzB != 1835295092);
                                if (iZzB == 1937007212) {
                                    if (jZzD <= 1000000) {
                                        iZzB = 1937007212;
                                    }
                                    i5 = 0;
                                }
                                int i7 = iZzB;
                                if ((((long) i6) + jZzD) - j3 >= i4) {
                                    i5 = 0;
                                } else {
                                    int i8 = (int) (jZzD - j3);
                                    i6 += i8;
                                    if (i7 != 1718909296) {
                                        zzeyVar = zzeyVar2;
                                        i3 = 0;
                                        if (i8 != 0) {
                                            zzagpVar.zzk(i8);
                                        }
                                    } else {
                                        if (i8 < 8) {
                                            return new zzalr(1718909296, i8, 8);
                                        }
                                        zzeyVar = zzeyVar2;
                                        zzeyVar.zza(i8);
                                        i3 = 0;
                                        zzagpVar.zzi(zzeyVar.zzi(), 0, i8);
                                        int iZzB2 = zzeyVar.zzB();
                                        boolean zZzd = zzd(iZzB2) | z3;
                                        zzeyVar.zzk(4);
                                        int iZzd = zzeyVar.zzd() / 4;
                                        if (!zZzd && iZzd > 0) {
                                            int[] iArr2 = new int[iZzd];
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 >= iZzd) {
                                                    z2 = zZzd;
                                                    iArr = iArr2;
                                                    break;
                                                }
                                                int iZzB3 = zzeyVar.zzB();
                                                iArr2[i9] = iZzB3;
                                                if (zzd(iZzB3)) {
                                                    iArr = iArr2;
                                                    z2 = true;
                                                    break;
                                                }
                                                i9++;
                                            }
                                        } else {
                                            z2 = zZzd;
                                            iArr = zzahvVar;
                                        }
                                        if (!z2) {
                                            return new zzani(iZzB2, iArr);
                                        }
                                        z3 = z2;
                                    }
                                }
                            }
                            i5 = i3;
                            zzeyVar2 = zzeyVar;
                            j = -1;
                        }
                    } else {
                        if (iZzB == 1970628964) {
                            iZzB = 1970628964;
                            i4 += (int) jZzD;
                            if (jZzo != -1) {
                                i4 = (int) jZzo;
                            }
                            if (iZzB == 1836019574) {
                                zzeyVar2 = zzeyVar2;
                                j = -1;
                                i5 = 0;
                            }
                        }
                        if (iZzB != 1953653099) {
                            zzeyVar = zzeyVar2;
                            i3 = 0;
                        } else {
                            zzeyVar = zzeyVar2;
                            i3 = 0;
                        }
                        i5 = i3;
                        zzeyVar2 = zzeyVar;
                        j = -1;
                    }
                }
                if (!z3) {
                    return zzamy.zza;
                }
                if (z != i5) {
                    return i5 != 0 ? zzamm.zza : zzamm.zzb;
                }
                return zzahvVar;
            }
            zzahvVar = null;
            if (!z3) {
                return zzamy.zza;
            }
            if (z != i5) {
                if (i5 != 0) {
                }
            }
            return zzahvVar;
        }
    }

    private static boolean zzd(int i2) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        int[] iArr = zza;
        for (int i3 = 0; i3 < 29; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }
}
