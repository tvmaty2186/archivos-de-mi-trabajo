package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.ij6;
import defpackage.js1;
import defpackage.k5c;
import defpackage.v10;
import defpackage.zg0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzamd {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        String str = zzfq.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code duplicated, block: B:270:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:611:0x0df2  */
    /* JADX WARN: Code duplicated, block: B:612:0x0e1d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    public static List zza(zzgd zzgdVar, zzahh zzahhVar, long j, @Nullable zzq zzqVar, boolean z, boolean z2, zzgvq zzgvqVar, boolean z3) throws zzat {
        int i2;
        long jZzz;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        int i8;
        ArrayList arrayList;
        long jZzw;
        long j2;
        zzgd zzgdVar2;
        zzhcp zzhcpVar;
        zzhcp zzhcpVar2;
        boolean z6;
        zzane zzaneVarZzo;
        zzap zzapVar;
        zzgd zzgdVarZzd;
        Pair pairZzo;
        zzge zzgeVarZzc;
        long j3;
        int i9;
        zzq zzqVarZzb;
        String str;
        zzgd zzgdVar3;
        String str2;
        String str3;
        int i10;
        boolean z7;
        String str4;
        int i11;
        String str5;
        String str6;
        int i12;
        int i13;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String str7;
        zzgzb zzgzbVarZzj;
        long j4;
        boolean z12;
        boolean z13;
        zzane zzaneVar;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int i14 = 0;
        while (true) {
            List list = zzgdVar.zzc;
            if (i14 >= list.size()) {
                return arrayList3;
            }
            zzgd zzgdVar4 = (zzgd) list.get(i14);
            if (zzgdVar4.zzd != 1953653099) {
                arrayList2 = arrayList3;
                i2 = i14;
            } else {
                zzge zzgeVarZzc2 = zzgdVar.zzc(1836476516);
                zzgeVarZzc2.getClass();
                zzgd zzgdVarZzd2 = zzgdVar4.zzd(1835297121);
                zzgdVarZzd2.getClass();
                zzge zzgeVarZzc3 = zzgdVarZzd2.zzc(1751411826);
                zzgeVarZzc3.getClass();
                int iZzj = zzj(zzi(zzgeVarZzc3.zza));
                if (iZzj == -1) {
                    arrayList = arrayList3;
                    i2 = i14;
                } else {
                    zzge zzgeVarZzc4 = zzgdVar4.zzc(1953196132);
                    zzgeVarZzc4.getClass();
                    zzey zzeyVar = zzgeVarZzc4.zza;
                    zzeyVar.zzh(8);
                    int iZzB = (zzeyVar.zzB() >> 24) & 255;
                    zzeyVar.zzk(iZzB == 0 ? 8 : 16);
                    int iZzB2 = zzeyVar.zzB();
                    int i15 = 4;
                    zzeyVar.zzk(4);
                    int iZzg = zzeyVar.zzg();
                    int i16 = 0;
                    while (true) {
                        int i17 = iZzB == 0 ? i15 : 8;
                        i2 = i14;
                        if (i16 >= i17) {
                            zzeyVar.zzk(i17);
                        } else {
                            if (zzeyVar.zzi()[iZzg + i16] != -1) {
                                jZzz = iZzB == 0 ? zzeyVar.zzz() : zzeyVar.zzJ();
                                if (jZzz != 0) {
                                    break;
                                }
                                break;
                            }
                            i16++;
                            i14 = i2;
                            i15 = 4;
                        }
                        jZzz = C.TIME_UNSET;
                        break;
                    }
                    zzeyVar.zzk(10);
                    int iZzt = zzeyVar.zzt();
                    zzeyVar.zzk(4);
                    int iZzB3 = zzeyVar.zzB();
                    int iZzB4 = zzeyVar.zzB();
                    zzeyVar.zzk(4);
                    int iZzB5 = zzeyVar.zzB();
                    int iZzB6 = zzeyVar.zzB();
                    int i18 = 65536;
                    if (iZzB3 != 0) {
                        if (iZzB3 == 0) {
                            i3 = iZzB5;
                            i18 = iZzB4;
                            i4 = iZzB3;
                            i5 = -65536;
                        } else if (iZzB4 == -65536) {
                            if (iZzB5 != 65536) {
                                if (iZzB5 == -65536) {
                                    if (iZzB6 == 0) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    i8 = -65536;
                                    i3 = -65536;
                                } else {
                                    i3 = iZzB5;
                                }
                                i5 = -65536;
                                i4 = 0;
                                iZzB4 = -65536;
                                i18 = -65536;
                                iZzB3 = 0;
                            } else {
                                if (iZzB6 == 0) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                i3 = iZzB5;
                                z5 = z4;
                                i8 = i3;
                            }
                            if (true != z5) {
                                int i19 = iZzB4;
                                i7 = 270;
                                i18 = i19;
                                iZzB5 = i8;
                                i6 = iZzB3;
                            } else {
                                iZzB5 = i8;
                                i5 = -65536;
                                i4 = 0;
                                iZzB4 = -65536;
                                i18 = -65536;
                                iZzB3 = 0;
                            }
                        } else {
                            i3 = iZzB5;
                            i5 = -65536;
                            i4 = 0;
                            iZzB3 = 0;
                            i18 = iZzB4;
                        }
                        if (i4 != i5) {
                            i6 = 65536;
                            if (i4 == 65536) {
                                i6 = iZzB3;
                            }
                            i7 = 0;
                        } else {
                            i6 = i4;
                        }
                        if (iZzB4 != 0 && i3 == 0 && iZzB6 == -65536) {
                            i7 = 180;
                            iZzB6 = -65536;
                            i18 = i18;
                        } else {
                            i7 = 0;
                        }
                    } else {
                        if (iZzB4 == 65536) {
                            if (iZzB5 != -65536) {
                                if (iZzB5 == 65536) {
                                    z12 = iZzB6 != 0;
                                    z13 = true;
                                    iZzB5 = 65536;
                                }
                                iZzB4 = 65536;
                            } else {
                                z12 = iZzB6 != 0;
                                z13 = true;
                            }
                            if (z13 != z12) {
                                i7 = 90;
                                i6 = 0;
                            } else {
                                iZzB4 = 65536;
                            }
                        }
                        iZzB3 = 0;
                        if (iZzB3 == 0) {
                            i3 = iZzB5;
                            i18 = iZzB4;
                            i4 = iZzB3;
                            i5 = -65536;
                        } else if (iZzB4 == -65536) {
                            if (iZzB5 != 65536) {
                                if (iZzB5 == -65536) {
                                    if (iZzB6 == 0) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    i8 = -65536;
                                    i3 = -65536;
                                } else {
                                    i3 = iZzB5;
                                }
                                i5 = -65536;
                                i4 = 0;
                                iZzB4 = -65536;
                                i18 = -65536;
                                iZzB3 = 0;
                            } else {
                                if (iZzB6 == 0) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                i3 = iZzB5;
                                z5 = z4;
                                i8 = i3;
                            }
                            if (true != z5) {
                                int i110 = iZzB4;
                                i7 = 270;
                                i18 = i110;
                                iZzB5 = i8;
                                i6 = iZzB3;
                            } else {
                                iZzB5 = i8;
                                i5 = -65536;
                                i4 = 0;
                                iZzB4 = -65536;
                                i18 = -65536;
                                iZzB3 = 0;
                            }
                        } else {
                            i3 = iZzB5;
                            i5 = -65536;
                            i4 = 0;
                            iZzB3 = 0;
                            i18 = iZzB4;
                        }
                        if (i4 != i5) {
                            i6 = 65536;
                            if (i4 == 65536) {
                                i6 = iZzB3;
                            }
                            i7 = 0;
                        } else {
                            i6 = i4;
                        }
                        if (iZzB4 != 0) {
                        }
                        i7 = 0;
                    }
                    zzeyVar.zzk(16);
                    short sZzv = zzeyVar.zzv();
                    arrayList = arrayList3;
                    zzeyVar.zzk(2);
                    short sZzv2 = zzeyVar.zzv();
                    int i20 = i7;
                    int i21 = iZzj;
                    int i22 = iZzt;
                    boolean z14 = (((long) iZzB6) * ((long) i6)) - (((long) i18) * ((long) iZzB5)) < 0;
                    long j5 = j == C.TIME_UNSET ? jZzz : j;
                    long j6 = zzc(zzgeVarZzc2.zza).zzc;
                    if (j5 == C.TIME_UNSET) {
                        j2 = j6;
                        jZzw = -9223372036854775807L;
                    } else {
                        jZzw = zzfq.zzw(j5, 1000000L, j6, RoundingMode.DOWN);
                        j2 = j6;
                    }
                    zzgd zzgdVarZzd3 = zzgdVarZzd2.zzd(1835626086);
                    zzgdVarZzd3.getClass();
                    zzgd zzgdVarZzd4 = zzgdVarZzd3.zzd(1937007212);
                    zzgdVarZzd4.getClass();
                    zzge zzgeVarZzc5 = zzgdVarZzd2.zzc(1835296868);
                    zzgeVarZzc5.getClass();
                    zzalw zzalwVarZzk = zzk(zzgeVarZzc5.zza);
                    zzge zzgeVarZzc6 = zzgdVarZzd4.zzc(1937011556);
                    String str8 = "BoxParsers";
                    if (zzgeVarZzc6 == null) {
                        zzeh.zzc("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                    } else {
                        String strZzc = zzalwVarZzk.zzc();
                        zzey zzeyVar2 = zzgeVarZzc6.zza;
                        zzeyVar2.zzh(12);
                        int iZzB7 = zzeyVar2.zzB();
                        zzalz zzalzVar = new zzalz(iZzB7);
                        long j7 = jZzw;
                        int i23 = 0;
                        while (i23 < iZzB7) {
                            int iZzg2 = zzeyVar2.zzg();
                            int i24 = i23;
                            int iZzB8 = zzeyVar2.zzB();
                            boolean z15 = iZzB8 > 0;
                            int i25 = iZzB8;
                            String str9 = "childAtomSize must be positive";
                            zzags.zza(z15, "childAtomSize must be positive");
                            int iZzB9 = zzeyVar2.zzB();
                            String str10 = str8;
                            if (iZzB9 == 1635148593 || iZzB9 == 1635148595 || iZzB9 == 1701733238 || iZzB9 == 1831958048 || iZzB9 == 1836070006 || iZzB9 == 1752589105 || iZzB9 == 1751479857 || iZzB9 == 1987470129 || iZzB9 == 1987471665 || iZzB9 == 1932670515 || iZzB9 == 1211250227 || iZzB9 == 1748121139 || iZzB9 == 1987063864 || iZzB9 == 1987063865 || iZzB9 == 1635135537 || iZzB9 == 1685479798 || iZzB9 == 1685479729 || iZzB9 == 1685481573 || iZzB9 == 1685481521 || iZzB9 == 1634760241 || iZzB9 == 1684108849) {
                                int i26 = iZzB2;
                                sZzv2 = sZzv2;
                                iZzB7 = iZzB7;
                                zzalz zzalzVar2 = zzalzVar;
                                zzalwVarZzk = zzalwVarZzk;
                                i21 = i21;
                                i22 = i22;
                                j7 = j7;
                                int i27 = i25;
                                String str11 = str10;
                                iZzg2 = iZzg2;
                                zzeyVar2.zzh(iZzg2 + 16);
                                zzeyVar2.zzk(16);
                                int iZzt2 = zzeyVar2.zzt();
                                i24 = i24;
                                int iZzt3 = zzeyVar2.zzt();
                                sZzv = sZzv;
                                zzeyVar2.zzk(50);
                                int iZzg3 = zzeyVar2.zzg();
                                j3 = j2;
                                int iIntValue = 1701733238;
                                if (iZzB9 == 1701733238) {
                                    Pair pairZzs = zzs(zzeyVar2, iZzg2, i27);
                                    if (pairZzs != null) {
                                        iIntValue = ((Integer) pairZzs.first).intValue();
                                        zzqVarZzb = zzqVar == null ? null : zzqVar.zzb(((zzanf) pairZzs.second).zzb);
                                        zzalzVar2.zza[i24] = (zzanf) pairZzs.second;
                                    } else {
                                        zzqVarZzb = zzqVar;
                                    }
                                    i9 = iIntValue;
                                    zzeyVar2.zzh(iZzg3);
                                } else {
                                    iZzg2 = iZzg2;
                                    i9 = iZzB9;
                                    zzqVarZzb = zzqVar;
                                }
                                if (i9 == 1831958048) {
                                    str = MimeTypes.VIDEO_MPEG;
                                } else if (i9 == 1211250227) {
                                    i9 = 1211250227;
                                    str = MimeTypes.VIDEO_H263;
                                } else {
                                    str = null;
                                }
                                boolean z16 = z14;
                                String str12 = strZzc;
                                zzq zzqVar2 = zzqVarZzb;
                                zzgdVar3 = zzgdVar4;
                                int i28 = iZzg3;
                                float fZzH = 1.0f;
                                List listZzj = null;
                                int i29 = -1;
                                zzgs zzgsVar = null;
                                int i30 = 8;
                                int iZzc = -1;
                                int iZzb = -1;
                                int i31 = -1;
                                int i32 = -1;
                                ByteBuffer byteBufferZzn = null;
                                int i33 = -1;
                                String str13 = null;
                                byte[] bArrCopyOfRange = null;
                                zzals zzalsVarZzr = null;
                                zzalu zzaluVar = null;
                                int i34 = -1;
                                int i35 = -1;
                                boolean z17 = false;
                                zzga zzgaVarZza = null;
                                String str14 = str;
                                int i36 = 8;
                                while (i28 - iZzg2 < i27) {
                                    zzeyVar2.zzh(i28);
                                    int iZzg4 = zzeyVar2.zzg();
                                    int iZzB10 = zzeyVar2.zzB();
                                    if (iZzB10 != 0) {
                                        i11 = iZzB10;
                                    } else {
                                        if (zzeyVar2.zzg() - iZzg2 == i27) {
                                            break;
                                        }
                                        i11 = 0;
                                    }
                                    zzags.zza(i11 > 0, str9);
                                    int iZzB11 = zzeyVar2.zzB();
                                    if (iZzB11 == 1635148611) {
                                        int i37 = iZzg4 + 8;
                                        zzags.zza(str14 == null, null);
                                        zzeyVar2.zzh(i37);
                                        zzaft zzaftVarZza = zzaft.zza(zzeyVar2);
                                        List list2 = zzaftVarZza.zza;
                                        zzalzVar2.zzc = zzaftVarZza.zzb;
                                        if (z17) {
                                            z11 = true;
                                        } else {
                                            fZzH = zzaftVarZza.zzk;
                                            z11 = false;
                                        }
                                        String str15 = zzaftVarZza.zzl;
                                        int i38 = zzaftVarZza.zzj;
                                        int i39 = zzaftVarZza.zzg;
                                        i13 = i9;
                                        str5 = str9;
                                        z17 = z11;
                                        str13 = str15;
                                        zzalzVar2 = zzalzVar2;
                                        i29 = zzaftVarZza.zzh;
                                        iZzc = zzaftVarZza.zzi;
                                        i12 = zzaftVarZza.zze;
                                        str6 = "video/avc";
                                        str11 = str11;
                                        i33 = i38;
                                        iZzb = i39;
                                        i30 = zzaftVarZza.zzf;
                                        listZzj = list2;
                                    } else {
                                        int i40 = i9;
                                        if (iZzB11 == 1752589123) {
                                            int i41 = iZzg4 + 8;
                                            zzags.zza(str14 == null, null);
                                            zzeyVar2.zzh(i41);
                                            zzahi zzahiVarZza = zzahi.zza(zzeyVar2);
                                            List list3 = zzahiVarZza.zza;
                                            zzalzVar2.zzc = zzahiVarZza.zzb;
                                            if (z17) {
                                                z10 = true;
                                            } else {
                                                fZzH = zzahiVarZza.zzl;
                                                z10 = false;
                                            }
                                            int i42 = zzahiVarZza.zzm;
                                            int i43 = zzahiVarZza.zzc;
                                            String str16 = zzahiVarZza.zzn;
                                            int i44 = zzahiVarZza.zzk;
                                            if (i44 != -1) {
                                                i31 = i44;
                                            }
                                            int i45 = zzahiVarZza.zzd;
                                            int i46 = zzahiVarZza.zze;
                                            int i47 = zzahiVarZza.zzh;
                                            int i48 = zzahiVarZza.zzi;
                                            int i49 = zzahiVarZza.zzj;
                                            int i50 = zzahiVarZza.zzf;
                                            int i51 = zzahiVarZza.zzg;
                                            zzgsVar = zzahiVarZza.zzo;
                                            listZzj = list3;
                                            i32 = i43;
                                            str6 = "video/hevc";
                                            str5 = str9;
                                            z17 = z10;
                                            zzalzVar2 = zzalzVar2;
                                            i35 = i45;
                                            i34 = i46;
                                            i29 = i48;
                                            iZzc = i49;
                                            i12 = i50;
                                            str11 = str11;
                                            i13 = i40;
                                            i33 = i42;
                                            str13 = str16;
                                            iZzb = i47;
                                            i30 = i51;
                                        } else {
                                            if (iZzB11 == 1818785347) {
                                                int i52 = iZzg4 + 8;
                                                zzags.zza("video/hevc".equals(str14), "lhvC must follow hvcC atom");
                                                if (zzgsVar != null) {
                                                    z9 = zzgsVar.zza.size() >= 2;
                                                } else {
                                                    z9 = false;
                                                    zzgsVar = null;
                                                }
                                                zzags.zza(z9, "must have at least two layers");
                                                zzeyVar2.zzh(i52);
                                                zzgsVar.getClass();
                                                zzahi zzahiVarZzb = zzahi.zzb(zzeyVar2, zzgsVar);
                                                zzags.zza(zzalzVar2.zzc == zzahiVarZzb.zzb, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                int i53 = zzahiVarZzb.zzh;
                                                if (i53 != -1) {
                                                    zzags.zza(iZzb == i53, "colorSpace must be the same for both views");
                                                }
                                                int i54 = zzahiVarZzb.zzi;
                                                if (i54 != -1) {
                                                    zzags.zza(i29 == i54, "colorRange must be the same for both views");
                                                }
                                                int i55 = zzahiVarZzb.zzj;
                                                if (i55 != -1) {
                                                    zzags.zza(iZzc == i55, "colorTransfer must be the same for both views");
                                                }
                                                zzags.zza(i36 == zzahiVarZzb.zzf, "bitdepthLuma must be the same for both views");
                                                zzags.zza(i30 == zzahiVarZzb.zzg, "bitdepthChroma must be the same for both views");
                                                if (listZzj == null) {
                                                    throw zzat.zzb("initializationData must be already set from hvcC atom", null);
                                                }
                                                int i56 = zzgzb.zzd;
                                                zzgyy zzgyyVar = new zzgyy();
                                                zzgyyVar.zzh(listZzj);
                                                zzgyyVar.zzh(zzahiVarZzb.zza);
                                                listZzj = zzgyyVar.zzi();
                                                str13 = zzahiVarZzb.zzn;
                                                str6 = "video/mv-hevc";
                                                str5 = str9;
                                            } else if (iZzB11 == 1987470147) {
                                                int i57 = iZzg4 + 8;
                                                zzags.zza(str14 == null, null);
                                                zzeyVar2.zzh(i57);
                                                zzaid zzaidVarZza = zzaid.zza(zzeyVar2);
                                                List list4 = zzaidVarZza.zza;
                                                zzalzVar2.zzc = zzaidVarZza.zzb;
                                                String str17 = zzaidVarZza.zzc;
                                                i30 = zzaidVarZza.zzd;
                                                i12 = i30;
                                                listZzj = list4;
                                                str13 = str17;
                                                str5 = str9;
                                                str6 = "video/vvc";
                                                zzalzVar2 = zzalzVar2;
                                                str11 = str11;
                                                i13 = i40;
                                                i33 = 16;
                                            } else if (iZzB11 == 1986361461) {
                                                zzeyVar2.zzh(iZzg4 + 8);
                                                int iZzg5 = zzeyVar2.zzg();
                                                zzalv zzalvVar = null;
                                                while (iZzg5 - iZzg4 < i11) {
                                                    zzeyVar2.zzh(iZzg5);
                                                    int iZzB12 = zzeyVar2.zzB();
                                                    zzags.zza(iZzB12 > 0, str9);
                                                    String str18 = str14;
                                                    if (zzeyVar2.zzB() == 1702454643) {
                                                        zzeyVar2.zzh(iZzg5 + 8);
                                                        int iZzg6 = zzeyVar2.zzg();
                                                        while (true) {
                                                            if (iZzg6 - iZzg5 >= iZzB12) {
                                                                zzalvVar = null;
                                                                break;
                                                            }
                                                            zzeyVar2.zzh(iZzg6);
                                                            int iZzB13 = zzeyVar2.zzB();
                                                            zzags.zza(iZzB13 > 0, str9);
                                                            int i58 = iZzg6;
                                                            if (zzeyVar2.zzB() == 1937011305) {
                                                                zzeyVar2.zzk(4);
                                                                int iZzs = zzeyVar2.zzs();
                                                                zzalvVar = new zzalv(new zzaly(1 == (iZzs & 1), (iZzs & 2) == 2, (iZzs & 8) == 8));
                                                                break;
                                                            }
                                                            iZzg6 = i58 + iZzB13;
                                                        }
                                                    }
                                                    iZzg5 += iZzB12;
                                                    str14 = str18;
                                                    str9 = str9;
                                                }
                                                str5 = str9;
                                                str6 = str14;
                                                zzamc zzamcVar = zzalvVar == null ? null : new zzamc(zzalvVar);
                                                if (zzamcVar != null) {
                                                    if (zzgsVar == null) {
                                                        zzgsVar = null;
                                                    } else if (zzgsVar.zza.size() >= 2) {
                                                        zzags.zza(zzamcVar.zza(), "both eye views must be marked as available");
                                                        zzags.zza(!zzamcVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                    }
                                                    if (i31 != -1) {
                                                        i12 = i36;
                                                        zzalzVar2 = zzalzVar2;
                                                        str11 = str11;
                                                        i13 = i40;
                                                    } else if (true != zzamcVar.zzb().zza().zzc()) {
                                                        i12 = i36;
                                                        zzalzVar2 = zzalzVar2;
                                                        str11 = str11;
                                                        i13 = i40;
                                                        i31 = 4;
                                                    } else {
                                                        i31 = 5;
                                                    }
                                                }
                                                i29 = i29;
                                                i12 = i36;
                                                zzalzVar2 = zzalzVar2;
                                                i30 = i30;
                                                i13 = i40;
                                                zzgsVar = zzgsVar;
                                                zzgsVar = zzgsVar;
                                                i30 = i30;
                                                i29 = i29;
                                            } else {
                                                str5 = str9;
                                                str6 = str14;
                                                if (iZzB11 == 1685480259 || iZzB11 == 1685485123 || iZzB11 == 1685485379) {
                                                    i29 = i29;
                                                    i12 = i36;
                                                    zzalzVar2 = zzalzVar2;
                                                    i30 = i30;
                                                    i13 = i40;
                                                    zzgsVar = zzgsVar;
                                                    zzgaVarZza = zzga.zza(zzeyVar2);
                                                } else if (iZzB11 == 1987076931) {
                                                    int i59 = iZzg4 + 12;
                                                    zzags.zza(str6 == null, null);
                                                    zzeyVar2.zzh(i59);
                                                    byte bZzs = (byte) zzeyVar2.zzs();
                                                    byte bZzs2 = (byte) zzeyVar2.zzs();
                                                    int iZzs2 = zzeyVar2.zzs();
                                                    int i60 = iZzs2 >> 4;
                                                    int i61 = iZzs2 >> 1;
                                                    String str19 = i40 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                                    if (str19.equals(MimeTypes.VIDEO_VP9)) {
                                                        listZzj = zzdr.zza(bZzs, bZzs2, (byte) i60, (byte) (i61 & 7));
                                                    }
                                                    int i62 = iZzs2 & 1;
                                                    int iZzs3 = zzeyVar2.zzs();
                                                    int iZzs4 = zzeyVar2.zzs();
                                                    iZzb = zzi.zzb(iZzs3);
                                                    i30 = i60;
                                                    i12 = i30;
                                                    zzalzVar2 = zzalzVar2;
                                                    i13 = i40;
                                                    str6 = str19;
                                                    str11 = str11;
                                                    i29 = 1 != i62 ? 2 : 1;
                                                    iZzc = zzi.zzc(iZzs4);
                                                } else {
                                                    if (iZzB11 == 1635135811) {
                                                        int i63 = i11 - 8;
                                                        byte[] bArr = new byte[i63];
                                                        zzeyVar2.zzm(bArr, 0, i63);
                                                        listZzj = zzgzb.zzj(bArr);
                                                        zzafs zzafsVarZza = zzafs.zza(bArr);
                                                        if (zzafsVarZza != null) {
                                                            String str20 = zzafsVarZza.zze;
                                                            iZzc = zzafsVarZza.zzd;
                                                            i29 = zzafsVarZza.zzc;
                                                            iZzb = zzafsVarZza.zzb;
                                                            i36 = zzafsVarZza.zza;
                                                            str13 = str20;
                                                            i30 = i36;
                                                        }
                                                        str6 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                    } else if (iZzB11 == 1668050025) {
                                                        if (byteBufferZzn == null) {
                                                            byteBufferZzn = zzn();
                                                        }
                                                        ByteBuffer byteBuffer = byteBufferZzn;
                                                        byteBuffer.position(21);
                                                        byteBuffer.putShort(zzeyVar2.zzv());
                                                        byteBuffer.putShort(zzeyVar2.zzv());
                                                        byteBufferZzn = byteBuffer;
                                                    } else if (iZzB11 == 1835295606) {
                                                        if (byteBufferZzn == null) {
                                                            byteBufferZzn = zzn();
                                                        }
                                                        ByteBuffer byteBuffer2 = byteBufferZzn;
                                                        short sZzv3 = zzeyVar2.zzv();
                                                        short sZzv4 = zzeyVar2.zzv();
                                                        short sZzv5 = zzeyVar2.zzv();
                                                        zzgs zzgsVar2 = zzgsVar;
                                                        short sZzv6 = zzeyVar2.zzv();
                                                        i13 = i40;
                                                        short sZzv7 = zzeyVar2.zzv();
                                                        short sZzv8 = zzeyVar2.zzv();
                                                        int i64 = i30;
                                                        short sZzv9 = zzeyVar2.zzv();
                                                        i12 = i36;
                                                        short sZzv10 = zzeyVar2.zzv();
                                                        long jZzz2 = zzeyVar2.zzz();
                                                        long jZzz3 = zzeyVar2.zzz();
                                                        byteBuffer2.position(1);
                                                        byteBuffer2.putShort(sZzv7);
                                                        byteBuffer2.putShort(sZzv8);
                                                        byteBuffer2.putShort(sZzv3);
                                                        byteBuffer2.putShort(sZzv4);
                                                        byteBuffer2.putShort(sZzv5);
                                                        byteBuffer2.putShort(sZzv6);
                                                        byteBuffer2.putShort(sZzv9);
                                                        byteBuffer2.putShort(sZzv10);
                                                        byteBuffer2.putShort((short) (jZzz2 / 10000));
                                                        byteBuffer2.putShort((short) (jZzz3 / 10000));
                                                        byteBufferZzn = byteBuffer2;
                                                        zzgsVar = zzgsVar2;
                                                        i30 = i64;
                                                        i29 = i29;
                                                    } else {
                                                        i29 = i29;
                                                        i12 = i36;
                                                        zzgsVar = zzgsVar;
                                                        zzalzVar2 = zzalzVar2;
                                                        i30 = i30;
                                                        i13 = i40;
                                                        if (iZzB11 == 1681012275) {
                                                            zzags.zza(str6 == null, null);
                                                            str6 = MimeTypes.VIDEO_H263;
                                                        } else if (iZzB11 == 1702061171) {
                                                            zzags.zza(str6 == null, null);
                                                            zzalu zzaluVarZzq = zzq(zzeyVar2, iZzg4);
                                                            String strZza = zzaluVarZzq.zza();
                                                            byte[] bArrZzb = zzaluVarZzq.zzb();
                                                            if (bArrZzb != null) {
                                                                listZzj = zzgzb.zzj(bArrZzb);
                                                            }
                                                            zzaluVar = zzaluVarZzq;
                                                            str6 = strZza;
                                                        } else if (iZzB11 == 1651798644) {
                                                            zzalsVarZzr = zzr(zzeyVar2, iZzg4);
                                                        } else if (iZzB11 == 1885434736) {
                                                            zzeyVar2.zzh(iZzg4 + 8);
                                                            fZzH = zzeyVar2.zzH() / zzeyVar2.zzH();
                                                            str11 = str11;
                                                            zzgsVar = zzgsVar;
                                                            i30 = i30;
                                                            i29 = i29;
                                                            z17 = true;
                                                        } else if (iZzB11 == 1937126244) {
                                                            int i65 = iZzg4 + 8;
                                                            while (true) {
                                                                if (i65 - iZzg4 >= i11) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                zzeyVar2.zzh(i65);
                                                                int iZzB14 = zzeyVar2.zzB() + i65;
                                                                if (zzeyVar2.zzB() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(zzeyVar2.zzi(), i65, iZzB14);
                                                                    break;
                                                                }
                                                                i65 = iZzB14;
                                                            }
                                                        } else if (iZzB11 == 1936995172) {
                                                            int iZzs5 = zzeyVar2.zzs();
                                                            zzeyVar2.zzk(3);
                                                            if (iZzs5 == 0) {
                                                                int iZzs6 = zzeyVar2.zzs();
                                                                if (iZzs6 == 0) {
                                                                    str11 = str11;
                                                                    zzgsVar = zzgsVar;
                                                                    i30 = i30;
                                                                    i29 = i29;
                                                                    i31 = 0;
                                                                } else if (iZzs6 == 1) {
                                                                    str11 = str11;
                                                                    zzgsVar = zzgsVar;
                                                                    i30 = i30;
                                                                    i29 = i29;
                                                                    i31 = 1;
                                                                } else if (iZzs6 == 2) {
                                                                    str11 = str11;
                                                                    zzgsVar = zzgsVar;
                                                                    i30 = i30;
                                                                    i29 = i29;
                                                                    i31 = 2;
                                                                } else if (iZzs6 == 3) {
                                                                    i31 = 3;
                                                                }
                                                            }
                                                        } else if (iZzB11 == 1634760259) {
                                                            int i66 = i11 - 12;
                                                            byte[] bArr2 = new byte[i66];
                                                            zzeyVar2.zzh(iZzg4 + 12);
                                                            zzeyVar2.zzm(bArr2, 0, i66);
                                                            String strZzd = zzdr.zzd(bArr2);
                                                            zzgzb zzgzbVarZzj2 = zzgzb.zzj(bArr2);
                                                            zzi zziVarZzm = zzm(new zzey(bArr2));
                                                            int i67 = zziVarZzm.zzf;
                                                            int i68 = zziVarZzm.zzg;
                                                            int i69 = zziVarZzm.zzb;
                                                            int i70 = zziVarZzm.zzc;
                                                            str13 = strZzd;
                                                            iZzc = zziVarZzm.zzd;
                                                            listZzj = zzgzbVarZzj2;
                                                            i12 = i67;
                                                            iZzb = i69;
                                                            i29 = i70;
                                                            str6 = "video/apv";
                                                            str11 = str11;
                                                            i30 = i68;
                                                        } else if (iZzB11 == 1668246642 && iZzb == -1) {
                                                            if (iZzc == -1) {
                                                                int iZzB15 = zzeyVar2.zzB();
                                                                if (iZzB15 == 1852009592 || iZzB15 == 1852009571) {
                                                                    str11 = str11;
                                                                    int iZzt4 = zzeyVar2.zzt();
                                                                    int iZzt5 = zzeyVar2.zzt();
                                                                    zzeyVar2.zzk(2);
                                                                    if (i11 != 19) {
                                                                        z8 = false;
                                                                    } else if ((zzeyVar2.zzs() & 128) != 0) {
                                                                        i11 = 19;
                                                                        z8 = true;
                                                                    } else {
                                                                        i11 = 19;
                                                                        z8 = false;
                                                                    }
                                                                    int iZzb2 = zzi.zzb(iZzt4);
                                                                    int i71 = true != z8 ? 2 : 1;
                                                                    iZzb = iZzb2;
                                                                    iZzc = zzi.zzc(iZzt5);
                                                                    i29 = i71;
                                                                    zzgsVar = zzgsVar;
                                                                    i30 = i30;
                                                                } else {
                                                                    str11 = str11;
                                                                    zzeh.zzc(str11, "Unsupported color type: ".concat(zzgf.zze(iZzB15)));
                                                                    iZzc = -1;
                                                                    iZzb = -1;
                                                                    i30 = i30;
                                                                    i29 = i29;
                                                                }
                                                            } else {
                                                                iZzb = -1;
                                                            }
                                                        }
                                                    }
                                                    i12 = i36;
                                                    i13 = i40;
                                                }
                                                zzgsVar = zzgsVar;
                                                i30 = i30;
                                                i29 = i29;
                                            }
                                            i12 = i36;
                                            i13 = i40;
                                        }
                                    }
                                    i28 += i11;
                                    str11 = str11;
                                    i27 = i27;
                                    i9 = i13;
                                    str14 = str6;
                                    zzalzVar2 = zzalzVar2;
                                    str9 = str5;
                                    i36 = i12;
                                }
                                i25 = i27;
                                int i72 = i29;
                                int i73 = i36;
                                zzalz zzalzVar3 = zzalzVar2;
                                int i74 = i30;
                                String str21 = str14;
                                str10 = str11;
                                if (zzgaVarZza != null) {
                                    str2 = zzgaVarZza.zza;
                                    str3 = "video/dolby-vision";
                                } else {
                                    str2 = str13;
                                    str3 = str21;
                                }
                                if (str3 == null) {
                                    i20 = i20;
                                    str4 = str12;
                                    z7 = z16;
                                    i10 = i26;
                                    zzalzVar = zzalzVar3;
                                } else {
                                    zzt zztVar = new zzt();
                                    i10 = i26;
                                    zztVar.zzb(i10);
                                    zztVar.zzo(str3);
                                    zztVar.zzk(str2);
                                    zztVar.zzv(iZzt2);
                                    zztVar.zzw(iZzt3);
                                    zztVar.zzx(i35);
                                    zztVar.zzy(i34);
                                    zztVar.zzC(fZzH);
                                    i20 = i20;
                                    zztVar.zzA(i20);
                                    z7 = z16;
                                    zztVar.zzB(z7);
                                    zztVar.zzD(bArrCopyOfRange);
                                    zztVar.zzE(i31);
                                    zztVar.zzr(listZzj);
                                    zztVar.zzq(i33);
                                    zztVar.zzG(i32);
                                    zztVar.zzs(zzqVar2);
                                    str4 = str12;
                                    zztVar.zze(str4);
                                    zzh zzhVar = new zzh();
                                    zzhVar.zza(iZzb);
                                    zzhVar.zzb(i72);
                                    zzhVar.zzc(iZzc);
                                    zzhVar.zzd(byteBufferZzn != null ? byteBufferZzn.array() : null);
                                    zzhVar.zze(i73);
                                    zzhVar.zzf(i74);
                                    zztVar.zzF(zzhVar.zzg());
                                    if (zzalsVarZzr != null) {
                                        zztVar.zzi(zzhcr.zzb(zzalsVarZzr.zza()));
                                        zztVar.zzj(zzhcr.zzb(zzalsVarZzr.zzb()));
                                    } else if (zzaluVar != null) {
                                        zztVar.zzi(zzhcr.zzb(zzaluVar.zzc()));
                                        zztVar.zzj(zzhcr.zzb(zzaluVar.zzd()));
                                    }
                                    zzalzVar = zzalzVar3;
                                    zzalzVar.zzb = zztVar.zzQ();
                                }
                            } else if (iZzB9 == 1836069985 || iZzB9 == 1701733217 || iZzB9 == 1633889587 || iZzB9 == 1700998451 || iZzB9 == 1633889588 || iZzB9 == 1835823201 || iZzB9 == 1685353315 || iZzB9 == 1685353317 || iZzB9 == 1685353320 || iZzB9 == 1685353324 || iZzB9 == 1685353336 || iZzB9 == 1935764850 || iZzB9 == 1935767394 || iZzB9 == 1819304813 || iZzB9 == 1936684916 || iZzB9 == 1953984371 || iZzB9 == 778924082 || iZzB9 == 778924083 || iZzB9 == 1835557169 || iZzB9 == 1835560241 || iZzB9 == 1634492771 || iZzB9 == 1634492791 || iZzB9 == 1970037111 || iZzB9 == 1332770163 || iZzB9 == 1716281667 || iZzB9 == 1767992678 || iZzB9 == 1768973165 || iZzB9 == 1718641517) {
                                zzey zzeyVar3 = zzeyVar2;
                                int i75 = iZzB2;
                                sZzv2 = sZzv2;
                                iZzB7 = iZzB7;
                                zzalzVar = zzalzVar;
                                zzalwVarZzk = zzalwVarZzk;
                                i21 = i21;
                                i22 = i22;
                                j7 = j7;
                                zzp(zzeyVar3, iZzB9, iZzg2, i25, i75, strZzc, z2, zzqVar, zzalzVar, i24);
                                zzeyVar2 = zzeyVar3;
                                z7 = z14;
                                iZzg2 = iZzg2;
                                i25 = i25;
                                str4 = strZzc;
                                i24 = i24;
                                j3 = j2;
                                zzgdVar3 = zzgdVar4;
                                sZzv = sZzv;
                                i20 = i20;
                                str10 = str10;
                                i10 = i75;
                            } else {
                                if (iZzB9 == 1414810956 || iZzB9 == 1954034535 || iZzB9 == 2004251764 || iZzB9 == 1937010800 || iZzB9 == 1664495672 || iZzB9 == 1836070003 || iZzB9 == 1952807028) {
                                    zzeyVar2.zzh(iZzg2 + 16);
                                    if (iZzB9 == 1414810956) {
                                        str7 = MimeTypes.APPLICATION_TTML;
                                    } else {
                                        if (iZzB9 == 1954034535) {
                                            int i76 = i25 - 16;
                                            byte[] bArr3 = new byte[i76];
                                            zzeyVar2.zzm(bArr3, 0, i76);
                                            zzgzbVarZzj = zzgzb.zzj(bArr3);
                                            str7 = MimeTypes.APPLICATION_TX3G;
                                        } else if (iZzB9 == 2004251764) {
                                            str7 = MimeTypes.APPLICATION_MP4VTT;
                                        } else if (iZzB9 == 1937010800) {
                                            str7 = MimeTypes.APPLICATION_TTML;
                                            j4 = 0;
                                            zzgzbVarZzj = null;
                                            if (str7 != null) {
                                                zzey zzeyVar4 = zzeyVar2;
                                                zzt zztVar2 = new zzt();
                                                zztVar2.zzb(iZzB2);
                                                zztVar2.zzo(str7);
                                                zztVar2.zze(strZzc);
                                                zztVar2.zzt(j4);
                                                zztVar2.zzr(zzgzbVarZzj);
                                                zzalzVar.zzb = zztVar2.zzQ();
                                                zzeyVar2 = zzeyVar4;
                                            }
                                            z7 = z14;
                                            str4 = strZzc;
                                            i10 = iZzB2;
                                            j3 = j2;
                                            zzgdVar3 = zzgdVar4;
                                        } else if (iZzB9 == 1664495672) {
                                            zzalzVar.zzd = 1;
                                            str7 = MimeTypes.APPLICATION_MP4CEA608;
                                        } else if (iZzB9 == 1836070003) {
                                            int iZzg7 = zzeyVar2.zzg();
                                            zzeyVar2.zzk(4);
                                            if (zzeyVar2.zzB() == 1702061171) {
                                                zzalu zzaluVarZzq2 = zzq(zzeyVar2, iZzg7);
                                                if (zzaluVarZzq2.zzb() != null && zzaluVarZzq2.zzb().length == 64) {
                                                    String strZzl = zzl(zzaluVarZzq2.zzb(), sZzv, sZzv2);
                                                    String str22 = zzfq.zza;
                                                    zzgzbVarZzj = zzgzb.zzj(strZzl.getBytes(StandardCharsets.UTF_8));
                                                    str7 = MimeTypes.APPLICATION_VOBSUB;
                                                }
                                                z7 = z14;
                                                str4 = strZzc;
                                                i10 = iZzB2;
                                                j3 = j2;
                                                zzgdVar3 = zzgdVar4;
                                            } else {
                                                zzgzbVarZzj = null;
                                                str7 = null;
                                            }
                                        } else {
                                            str7 = "text/x-unknown";
                                        }
                                        j4 = Long.MAX_VALUE;
                                        if (str7 != null) {
                                            zzey zzeyVar5 = zzeyVar2;
                                            zzt zztVar3 = new zzt();
                                            zztVar3.zzb(iZzB2);
                                            zztVar3.zzo(str7);
                                            zztVar3.zze(strZzc);
                                            zztVar3.zzt(j4);
                                            zztVar3.zzr(zzgzbVarZzj);
                                            zzalzVar.zzb = zztVar3.zzQ();
                                            zzeyVar2 = zzeyVar5;
                                        }
                                        z7 = z14;
                                        str4 = strZzc;
                                        i10 = iZzB2;
                                        j3 = j2;
                                        zzgdVar3 = zzgdVar4;
                                    }
                                    j4 = Long.MAX_VALUE;
                                    zzgzbVarZzj = null;
                                    if (str7 != null) {
                                        zzey zzeyVar6 = zzeyVar2;
                                        zzt zztVar4 = new zzt();
                                        zztVar4.zzb(iZzB2);
                                        zztVar4.zzo(str7);
                                        zztVar4.zze(strZzc);
                                        zztVar4.zzt(j4);
                                        zztVar4.zzr(zzgzbVarZzj);
                                        zzalzVar.zzb = zztVar4.zzQ();
                                        zzeyVar2 = zzeyVar6;
                                    }
                                    z7 = z14;
                                    str4 = strZzc;
                                    i10 = iZzB2;
                                    j3 = j2;
                                    zzgdVar3 = zzgdVar4;
                                } else if (iZzB9 == 1835365492 || iZzB9 == 1769222965) {
                                    zzeyVar2.zzh(iZzg2 + 16);
                                    if (iZzB9 == 1835365492) {
                                        zzeyVar2.zzM((char) 0);
                                        String strZzM = zzeyVar2.zzM((char) 0);
                                        if (strZzM != null) {
                                            zzt zztVar5 = new zzt();
                                            zztVar5.zzb(iZzB2);
                                            zztVar5.zzo(strZzM);
                                            zzalzVar.zzb = zztVar5.zzQ();
                                        }
                                    } else if (iZzB9 == 1769222965) {
                                        int iZzs7 = zzeyVar2.zzs();
                                        byte[] bArr4 = new byte[iZzs7];
                                        zzeyVar2.zzm(bArr4, 0, iZzs7);
                                        zzt zztVar6 = new zzt();
                                        zztVar6.zzb(iZzB2);
                                        zztVar6.zzo("application/x-itut-t35");
                                        zztVar6.zzr(zzgzb.zzj(bArr4));
                                        zzalzVar.zzb = zztVar6.zzQ();
                                    }
                                } else if (iZzB9 == 1667329389) {
                                    zzt zztVar7 = new zzt();
                                    zztVar7.zzb(iZzB2);
                                    zztVar7.zzo(MimeTypes.APPLICATION_CAMERA_MOTION);
                                    zzalzVar.zzb = zztVar7.zzQ();
                                }
                                z7 = z14;
                                str4 = strZzc;
                                i10 = iZzB2;
                                j3 = j2;
                                zzgdVar3 = zzgdVar4;
                            }
                            zzeyVar2.zzh(iZzg2 + i25);
                            i23 = i24 + 1;
                            str8 = str10;
                            i20 = i20;
                            iZzB2 = i10;
                            zzalzVar = zzalzVar;
                            iZzB7 = iZzB7;
                            sZzv = sZzv;
                            zzgdVar4 = zzgdVar3;
                            j2 = j3;
                            zzalwVarZzk = zzalwVarZzk;
                            i21 = i21;
                            i22 = i22;
                            j7 = j7;
                            strZzc = str4;
                            z14 = z7;
                            sZzv2 = sZzv2;
                        }
                        int i77 = iZzB2;
                        zzalz zzalzVar4 = zzalzVar;
                        long j8 = j2;
                        zzalw zzalwVar = zzalwVarZzk;
                        int i78 = i21;
                        int i79 = i22;
                        long j9 = j7;
                        int iZzB16 = -1;
                        zzgdVar2 = zzgdVar4;
                        zzgd zzgdVarZzd5 = zzgdVar2.zzd(1953654118);
                        if (zzgdVarZzd5 != null && (zzgeVarZzc = zzgdVarZzd5.zzc(1667785072)) != null) {
                            zzey zzeyVar7 = zzgeVarZzc.zza;
                            zzeyVar7.zzh(8);
                            if (zzeyVar7.zzd() >= 4) {
                                iZzB16 = zzeyVar7.zzB();
                            }
                        }
                        if (z || (zzgdVarZzd = zzgdVar2.zzd(1701082227)) == null || (pairZzo = zzo(zzgdVarZzd)) == null) {
                            zzhcpVar = null;
                            zzhcpVar2 = null;
                        } else {
                            zzhcpVar2 = (zzhcp) pairZzo.first;
                            zzhcpVar = (zzhcp) pairZzo.second;
                        }
                        zzv zzvVarZzQ = zzalzVar4.zzb;
                        if (zzvVarZzQ == null) {
                            zzgvqVar = zzgvqVar;
                            zzaneVarZzo = null;
                        } else {
                            if (i79 != 0) {
                                zzgc zzgcVar = new zzgc(i79);
                                zzt zztVarZza = zzvVarZzQ.zza();
                                zzap zzapVar2 = zzvVarZzQ.zzl;
                                if (zzapVar2 != null) {
                                    z6 = true;
                                    zzapVar = zzapVar2.zzg(zzgcVar);
                                } else {
                                    z6 = true;
                                    zzapVar = new zzap(C.TIME_UNSET, zzgcVar);
                                }
                                zztVarZza.zzl(zzapVar);
                                zzvVarZzQ = zztVarZza.zzQ();
                            } else {
                                z6 = true;
                            }
                            boolean zEquals = Objects.equals(zzvVarZzQ.zzp, "text/x-unknown") ^ z6;
                            zzand zzandVar = new zzand();
                            zzandVar.zza(i77);
                            zzandVar.zzb(i78);
                            zzandVar.zzc(zzalwVar.zza());
                            zzandVar.zzd(j8);
                            zzandVar.zze(j9);
                            zzandVar.zzf(zzalwVar.zzb());
                            zzandVar.zzg(zzvVarZzQ);
                            zzandVar.zzh(zzalzVar4.zzd);
                            zzandVar.zzi(zzalzVar4.zza);
                            zzandVar.zzj(zzalzVar4.zzc);
                            zzandVar.zzk(zzhcpVar2);
                            zzandVar.zzl(zzhcpVar);
                            zzandVar.zzm(zEquals);
                            zzandVar.zzn(iZzB16);
                            zzaneVarZzo = zzandVar.zzo();
                            zzgvqVar = zzgvqVar;
                        }
                    }
                    zzaneVar = (zzane) zzgvqVar.apply(zzaneVarZzo);
                    if (zzaneVar != null) {
                        zzgd zzgdVarZzd6 = zzgdVar2.zzd(1835297121);
                        zzgdVarZzd6.getClass();
                        zzgd zzgdVarZzd7 = zzgdVarZzd6.zzd(1835626086);
                        zzgdVarZzd7.getClass();
                        zzgd zzgdVarZzd8 = zzgdVarZzd7.zzd(1937007212);
                        zzgdVarZzd8.getClass();
                        zzanh zzanhVarZzf = zzf(zzaneVar, zzgdVarZzd8, zzahhVar, false);
                        arrayList2 = arrayList;
                        arrayList2.add(zzanhVarZzf);
                    } else {
                        arrayList2 = arrayList;
                    }
                    i14 = i2 + 1;
                    arrayList3 = arrayList2;
                }
                zzgdVar2 = zzgdVar4;
                zzaneVarZzo = null;
                zzaneVar = (zzane) zzgvqVar.apply(zzaneVarZzo);
                if (zzaneVar != null) {
                    zzgd zzgdVarZzd9 = zzgdVar2.zzd(1835297121);
                    zzgdVarZzd9.getClass();
                    zzgd zzgdVarZzd10 = zzgdVarZzd9.zzd(1835626086);
                    zzgdVarZzd10.getClass();
                    zzgd zzgdVarZzd11 = zzgdVarZzd10.zzd(1937007212);
                    zzgdVarZzd11.getClass();
                    zzanh zzanhVarZzf2 = zzf(zzaneVar, zzgdVarZzd11, zzahhVar, false);
                    arrayList2 = arrayList;
                    arrayList2.add(zzanhVarZzf2);
                } else {
                    arrayList2 = arrayList;
                }
                i14 = i2 + 1;
                arrayList3 = arrayList2;
            }
            i14 = i2 + 1;
            arrayList3 = arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    public static zzap zzb(zzge zzgeVar, boolean z) {
        int iZzF;
        zzey zzeyVar = zzgeVar.zza;
        zzeyVar.zzh(8);
        zzap zzapVar = new zzap(C.TIME_UNSET, new zzao[0]);
        while (zzeyVar.zzd() >= 8) {
            int iZzg = zzeyVar.zzg();
            int iZzB = zzeyVar.zzB() + iZzg;
            int iZzB2 = zzeyVar.zzB();
            zzap zzapVar2 = null;
            if (iZzB2 == 1835365473) {
                zzeyVar.zzh(iZzg);
                zzeyVar.zzk(8);
                zze(zzeyVar);
                while (zzeyVar.zzg() < iZzB) {
                    int iZzg2 = zzeyVar.zzg();
                    int iZzB3 = zzeyVar.zzB() + iZzg2;
                    if (zzeyVar.zzB() == 1768715124) {
                        zzeyVar.zzh(iZzg2);
                        zzeyVar.zzk(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzeyVar.zzg() < iZzB3) {
                            zzao zzaoVarZzc = zzamn.zzc(zzeyVar, false);
                            if (zzaoVarZzc != null) {
                                arrayList.add(zzaoVarZzc);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzapVar2 = new zzap(arrayList);
                            break;
                        }
                        break;
                    }
                    zzeyVar.zzh(iZzB3);
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == 1936553057) {
                zzeyVar.zzh(iZzg);
                zzeyVar.zzk(12);
                while (zzeyVar.zzg() < iZzB) {
                    int iZzg3 = zzeyVar.zzg();
                    int iZzB4 = zzeyVar.zzB();
                    if (zzeyVar.zzB() == 1935766900) {
                        if (iZzB4 < 16) {
                            break;
                        }
                        zzeyVar.zzk(4);
                        int i2 = -1;
                        int i3 = 0;
                        for (int i4 = 0; i4 < 2; i4++) {
                            int iZzs = zzeyVar.zzs();
                            int iZzs2 = zzeyVar.zzs();
                            if (iZzs == 0) {
                                i2 = iZzs2;
                            } else if (iZzs == 1) {
                                i3 = iZzs2;
                            }
                        }
                        if (i2 == 12) {
                            iZzF = PsExtractor.VIDEO_STREAM_MASK;
                        } else if (i2 == 13) {
                            iZzF = 120;
                        } else if (i2 == 21 && zzeyVar.zzd() >= 8 && zzeyVar.zzg() + 8 <= iZzB) {
                            int iZzB5 = zzeyVar.zzB();
                            int iZzB6 = zzeyVar.zzB();
                            if (iZzB5 < 12 || iZzB6 != 1936877170) {
                                iZzF = -2147483647;
                            } else {
                                iZzF = zzeyVar.zzF();
                            }
                        } else {
                            iZzF = -2147483647;
                        }
                        if (iZzF == -2147483647) {
                            break;
                        }
                        zzapVar2 = new zzap(C.TIME_UNSET, new zzakp(iZzF, i3));
                        break;
                    }
                    zzeyVar.zzh(iZzg3 + iZzB4);
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == -1451722374) {
                zzapVar = zzapVar.zzf(zzh(zzeyVar));
            } else if (iZzB2 == 1667788908) {
                zzapVar = zzapVar.zzf(zzg(zzeyVar));
            }
            zzeyVar.zzh(iZzB);
        }
        return zzapVar;
    }

    public static zzgh zzc(zzey zzeyVar) {
        long jZzD;
        long jZzD2;
        zzeyVar.zzh(8);
        if (((zzeyVar.zzB() >> 24) & 255) == 0) {
            jZzD = zzeyVar.zzz();
            jZzD2 = zzeyVar.zzz();
        } else {
            jZzD = zzeyVar.zzD();
            jZzD2 = zzeyVar.zzD();
        }
        return new zzgh(jZzD, jZzD2, zzeyVar.zzz());
    }

    @Nullable
    public static zzap zzd(zzgd zzgdVar) {
        zzgb zzgbVar;
        zzge zzgeVarZzc = zzgdVar.zzc(1751411826);
        zzge zzgeVarZzc2 = zzgdVar.zzc(1801812339);
        zzge zzgeVarZzc3 = zzgdVar.zzc(1768715124);
        if (zzgeVarZzc != null && zzgeVarZzc2 != null && zzgeVarZzc3 != null && zzi(zzgeVarZzc.zza) == 1835299937) {
            zzey zzeyVar = zzgeVarZzc2.zza;
            zzeyVar.zzh(12);
            int iZzB = zzeyVar.zzB();
            String[] strArr = new String[iZzB];
            for (int i2 = 0; i2 < iZzB; i2++) {
                int iZzB2 = zzeyVar.zzB();
                zzeyVar.zzk(4);
                strArr[i2] = zzeyVar.zzK(iZzB2 - 8, StandardCharsets.UTF_8);
            }
            zzey zzeyVar2 = zzgeVarZzc3.zza;
            zzeyVar2.zzh(8);
            ArrayList arrayList = new ArrayList();
            while (zzeyVar2.zzd() > 8) {
                int iZzB3 = zzeyVar2.zzB() + zzeyVar2.zzg();
                int iZzB4 = zzeyVar2.zzB() - 1;
                if (iZzB4 < 0 || iZzB4 >= iZzB) {
                    k5c.v(new StringBuilder(String.valueOf(iZzB4).length() + 41), "Skipped metadata with unknown key index: ", iZzB4, "BoxParsers");
                } else {
                    String str = strArr[iZzB4];
                    while (true) {
                        int iZzg = zzeyVar2.zzg();
                        if (iZzg < iZzB3) {
                            int iZzB5 = zzeyVar2.zzB();
                            if (zzeyVar2.zzB() == 1684108385) {
                                int iZzB6 = zzeyVar2.zzB();
                                int iZzB7 = zzeyVar2.zzB();
                                int i3 = iZzB5 - 16;
                                byte[] bArr = new byte[i3];
                                zzeyVar2.zzm(bArr, 0, i3);
                                try {
                                    zzgbVar = new zzgb(str, bArr, iZzB7, iZzB6);
                                    break;
                                } catch (Exception unused) {
                                    k5c.t(str, "Failed to parse metadata entry with key: ", "MetadataUtil");
                                    zzgbVar = null;
                                    break;
                                }
                            }
                            zzeyVar2.zzh(iZzg + iZzB5);
                        }
                        zzgbVar = null;
                        break;
                    }
                    if (zzgbVar != null) {
                        arrayList.add(zzgbVar);
                    }
                }
                zzeyVar2.zzh(iZzB3);
            }
            if (!arrayList.isEmpty()) {
                return new zzap(arrayList);
            }
        }
        return null;
    }

    public static void zze(zzey zzeyVar) {
        int iZzg = zzeyVar.zzg();
        zzeyVar.zzk(4);
        if (zzeyVar.zzB() != 1751411826) {
            iZzg += 4;
        }
        zzeyVar.zzh(iZzg);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:103:0x027e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0291  */
    /* JADX WARN: Code duplicated, block: B:109:0x029b  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d7 A[DONT_INVERT, LOOP:14: B:119:0x02d7->B:123:0x02e1, LOOP_START, PHI: r33
      0x02d7: PHI (r33v3 int) = (r33v1 int), (r33v4 int) binds: [B:118:0x02d5, B:123:0x02e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e1 A[LOOP:14: B:119:0x02d7->B:123:0x02e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x02e7 A[EDGE_INSN: B:124:0x02e7->B:125:0x02e8 BREAK  A[LOOP:14: B:119:0x02d7->B:123:0x02e1]] */
    /* JADX WARN: Code duplicated, block: B:126:0x02ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x030b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0317  */
    /* JADX WARN: Code duplicated, block: B:136:0x0322  */
    /* JADX WARN: Code duplicated, block: B:137:0x032e  */
    /* JADX WARN: Code duplicated, block: B:138:0x033b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0393  */
    /* JADX WARN: Code duplicated, block: B:142:0x0396  */
    /* JADX WARN: Code duplicated, block: B:147:0x03db  */
    /* JADX WARN: Code duplicated, block: B:154:0x0423  */
    /* JADX WARN: Code duplicated, block: B:156:0x0430  */
    /* JADX WARN: Code duplicated, block: B:183:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:196:0x054b  */
    /* JADX WARN: Code duplicated, block: B:197:0x054d  */
    /* JADX WARN: Code duplicated, block: B:201:0x056b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0577  */
    /* JADX WARN: Code duplicated, block: B:206:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:208:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:209:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:221:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:223:0x05da  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:232:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:233:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:235:0x0600  */
    /* JADX WARN: Code duplicated, block: B:239:0x061c  */
    /* JADX WARN: Code duplicated, block: B:240:0x061e  */
    /* JADX WARN: Code duplicated, block: B:243:0x0623  */
    /* JADX WARN: Code duplicated, block: B:244:0x0626  */
    /* JADX WARN: Code duplicated, block: B:246:0x0629  */
    /* JADX WARN: Code duplicated, block: B:248:0x062d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0631  */
    /* JADX WARN: Code duplicated, block: B:252:0x0635  */
    /* JADX WARN: Code duplicated, block: B:253:0x0638  */
    /* JADX WARN: Code duplicated, block: B:255:0x063b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0641  */
    /* JADX WARN: Code duplicated, block: B:260:0x0651  */
    /* JADX WARN: Code duplicated, block: B:262:0x065f  */
    /* JADX WARN: Code duplicated, block: B:265:0x066e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0692  */
    /* JADX WARN: Code duplicated, block: B:269:0x0697  */
    /* JADX WARN: Code duplicated, block: B:284:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:297:0x05b8 A[EDGE_INSN: B:297:0x05b8->B:213:0x05b8 BREAK  A[LOOP:6: B:204:0x05a1->B:212:0x05b5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148 A[LOOP:0: B:63:0x0142->B:65:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[LOOP:1: B:67:0x015e->B:68:0x0160, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[LOOP:3: B:72:0x0195->B:73:0x0197, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x020e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0214  */
    /* JADX WARN: Code duplicated, block: B:84:0x021a A[LOOP:12: B:81:0x0212->B:84:0x021a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x024e A[ADDED_TO_REGION, LOOP:13: B:93:0x024e->B:95:0x0252, LOOP_START, PHI: r11 r23 r33
      0x024e: PHI (r11v12 int) = (r11v2 int), (r11v13 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r23v6 int) = (r23v1 int), (r23v10 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r33v6 int) = (r33v1 int), (r33v7 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0252 A[LOOP:13: B:93:0x024e->B:95:0x0252, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r28v3, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r28v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    public static zzanh zzf(zzane zzaneVar, zzgd zzgdVar, zzahh zzahhVar, boolean z) throws zzat {
        zzalx zzambVar;
        boolean z2;
        int iZzH;
        int iZzH2;
        int iZzH3;
        int i2;
        boolean z3;
        ArrayList arrayList;
        ?? r30;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        zzey zzeyVar;
        ?? r0;
        int i3;
        int iZzH4;
        long j;
        long j2;
        long j3;
        int i4;
        int iZzH5;
        int iZzH6;
        int i5;
        int iZzB;
        zzalx zzalxVar;
        int i6;
        int i7;
        int i8;
        int iZzB2;
        long[] jArr3;
        long[] jArrCopyOf;
        int[] iArr2;
        ?? CopyOf;
        ?? r15;
        boolean z4;
        int i9;
        int i10;
        int i11;
        boolean z5;
        int i12;
        int i13;
        long[] jArr4;
        long j4;
        long j5;
        String str;
        long j6;
        boolean zZza;
        int i14;
        int i15;
        int iZzc;
        int i16;
        int[] iArr3;
        ?? r28;
        int i17;
        long j7;
        long j8;
        long jZzw;
        int[] iArrZze;
        zzhcp zzhcpVar;
        long j9;
        long j10;
        long j11;
        long[] jArr5;
        int i18;
        boolean z6;
        int[] iArr4;
        int[] iArr5;
        zzhcp zzhcpVar2;
        int i19;
        int i20;
        boolean z7;
        int i21;
        int[] iArr6;
        ArrayList arrayList2;
        int i22;
        boolean z8;
        boolean z9;
        long[] jArr6;
        int[] iArr7;
        ?? r9;
        ArrayList arrayList3;
        long[] jArr7;
        int i23;
        boolean z10;
        long jZzc;
        long jZzc2;
        int i24;
        int i25;
        long[] jArr8;
        int i26;
        long jZzw2;
        boolean z11;
        int[] iArr8;
        int[] iArr9;
        long jZzc3;
        int i27;
        long jZzw3;
        int iZzq;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z12;
        boolean z13;
        int length;
        long jZzw4;
        int i32;
        long[] jArr9;
        int[] iArr10;
        long j12;
        int iMax;
        int i33;
        int i34;
        long[] jArr10;
        int[] iArr11;
        int i35;
        int i36;
        int i37;
        int i38;
        long j13;
        int iMax2;
        int i39;
        int i40;
        zzane zzaneVarZzo = zzaneVar;
        zzge zzgeVarZzc = zzgdVar.zzc(1937011578);
        if (zzgeVarZzc != null) {
            zzambVar = new zzama(zzgeVarZzc, zzaneVarZzo.zzg);
        } else {
            zzge zzgeVarZzc2 = zzgdVar.zzc(1937013298);
            if (zzgeVarZzc2 == null) {
                throw zzat.zzb("Track has no sample table size information", null);
            }
            zzambVar = new zzamb(zzgeVarZzc2);
        }
        int iZza = zzambVar.zza();
        if (iZza == 0) {
            return new zzanh(zzaneVarZzo, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (zzaneVarZzo.zzb == 2) {
            long j14 = zzaneVarZzo.zzf;
            if (j14 > 0) {
                zzt zztVarZza = zzaneVarZzo.zzg.zza();
                zztVarZza.zzz(iZza / (j14 / 1000000.0f));
                zzv zzvVarZzQ = zztVarZza.zzQ();
                zzand zzandVar = new zzand(zzaneVarZzo, null);
                zzandVar.zzg(zzvVarZzQ);
                zzaneVarZzo = zzandVar.zzo();
            }
        }
        zzge zzgeVarZzc3 = zzgdVar.zzc(1937007471);
        if (zzgeVarZzc3 == null) {
            zzgeVarZzc3 = zzgdVar.zzc(1668232756);
            zzgeVarZzc3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        zzge zzgeVarZzc4 = zzgdVar.zzc(1937011555);
        zzgeVarZzc4.getClass();
        zzey zzeyVar2 = zzgeVarZzc4.zza;
        zzge zzgeVarZzc5 = zzgdVar.zzc(1937011827);
        zzgeVarZzc5.getClass();
        zzey zzeyVar3 = zzgeVarZzc5.zza;
        zzge zzgeVarZzc6 = zzgdVar.zzc(1937011571);
        zzey zzeyVar4 = zzgeVarZzc6 != null ? zzgeVarZzc6.zza : null;
        zzge zzgeVarZzc7 = zzgdVar.zzc(1668576371);
        zzey zzeyVar5 = zzgeVarZzc7 != null ? zzgeVarZzc7.zza : null;
        zzalt zzaltVar = new zzalt(zzeyVar2, zzgeVarZzc3.zza, z2);
        zzeyVar3.zzh(12);
        int iZzH7 = zzeyVar3.zzH() - 1;
        int iZzH8 = zzeyVar3.zzH();
        int iZzH9 = zzeyVar3.zzH();
        if (zzeyVar5 != null) {
            zzeyVar5.zzh(12);
            iZzH = zzeyVar5.zzH();
        } else {
            iZzH = 0;
        }
        if (zzeyVar4 != null) {
            zzeyVar4.zzh(12);
            iZzH3 = zzeyVar4.zzH();
            if (iZzH3 > 0) {
                iZzH2 = zzeyVar4.zzH() - 1;
            } else {
                zzeyVar4 = null;
                iZzH2 = -1;
            }
        } else {
            iZzH2 = -1;
            iZzH3 = 0;
        }
        int iZzb = zzambVar.zzb();
        zzv zzvVar = zzaneVarZzo.zzg;
        if (iZzb != -1) {
            String str2 = zzvVar.zzp;
            if ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iZzH7 == 0) {
                z3 = iZzH == 0 && iZzH3 == 0;
                i2 = 0;
            }
            arrayList = new ArrayList();
            if (zzeyVar4 == null) {
                r30 = 1;
            } else {
                r30 = 0;
            }
            if (z3) {
                i32 = zzaltVar.zza;
                jArr9 = new long[i32];
                iArr10 = new int[i32];
                while (zzaltVar.zza()) {
                    int i41 = zzaltVar.zzb;
                    jArr9[i41] = zzaltVar.zzd;
                    iArr10[i41] = zzaltVar.zzc;
                }
                j12 = iZzH9;
                iMax = Math.max(1, 8192 / iZzb);
                i34 = 0;
                for (i33 = 0; i33 < i32; i33++) {
                    int i42 = iArr10[i33];
                    String str3 = zzfq.zza;
                    i34 += ((i42 + iMax) - 1) / iMax;
                }
                jArr10 = new long[i34];
                iArr2 = new int[i34];
                jArr4 = new long[i34];
                iArr11 = new int[i34];
                i35 = 0;
                i36 = 0;
                i37 = 0;
                i8 = 0;
                i38 = 0;
                while (i35 < i32) {
                    int i43 = iArr10[i35];
                    j13 = jArr9[i35];
                    int i44 = i38;
                    int i45 = i32;
                    iMax2 = i8;
                    i39 = i44;
                    int i46 = i35;
                    i40 = i43;
                    while (i40 > 0) {
                        int iMin = Math.min(iMax, i40);
                        jArr10[i39] = j13;
                        int i47 = i40;
                        int i48 = iZzb * iMin;
                        iArr2[i39] = i48;
                        iMax2 = Math.max(iMax2, i48);
                        jArr4[i39] = ((long) i36) * j12;
                        iArr11[i39] = 1;
                        j13 += (long) iArr2[i39];
                        i36 += iMin;
                        i39++;
                        i37 += i48;
                        i40 = i47 - iMin;
                        iMax = iMax;
                    }
                    int i49 = iMax;
                    i35 = i46 + 1;
                    int i50 = i39;
                    i8 = iMax2;
                    i32 = i45;
                    i38 = i50;
                    iMax = i49;
                }
                j5 = i37;
                jArr3 = jArr10;
                j4 = j12 * ((long) i36);
                i13 = i34;
                r15 = iArr11;
            } else {
                jArr = new long[iZza];
                iArr = new int[iZza];
                jArr2 = new long[iZza];
                zzeyVar = zzeyVar5;
                r0 = new int[iZza];
                i3 = iZzH3;
                iZzH4 = iZzH8;
                j = 0;
                j2 = 0;
                j3 = 0;
                i4 = iZzH;
                iZzH5 = iZzH2;
                iZzH6 = 0;
                i5 = 0;
                iZzB = iZzH9;
                zzalxVar = zzambVar;
                i6 = i2;
                i7 = 0;
                i8 = 0;
                iZzB2 = 0;
                while (true) {
                    if (i7 < iZza) {
                        jArr3 = jArr;
                        jArrCopyOf = jArr2;
                        iArr2 = iArr;
                        CopyOf = r0;
                        break;
                    }
                    j6 = j;
                    zZza = true;
                    while (true) {
                        if (i5 != 0) {
                            i14 = i5;
                            break;
                        }
                        zZza = zzaltVar.zza();
                        if (zZza) {
                            i14 = 0;
                            break;
                        }
                        j6 = zzaltVar.zzd;
                        i5 = zzaltVar.zzc;
                        iZza = iZza;
                    }
                    i15 = iZza;
                    if (!zZza) {
                        zzeh.zzc("BoxParsers", "Unexpected end of chunk data");
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr, i7);
                        int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
                        jArrCopyOf = Arrays.copyOf(jArr2, i7);
                        jArr3 = jArrCopyOf2;
                        iArr2 = iArrCopyOf;
                        iZza = i7;
                        CopyOf = Arrays.copyOf((int[]) r0, i7);
                        break;
                    }
                    if (zzeyVar != null) {
                        while (iZzH6 == 0) {
                            if (i4 > 0) {
                                iZzH6 = 0;
                                break;
                            }
                            i4--;
                            iZzH6 = zzeyVar.zzH();
                            iZzB2 = zzeyVar.zzB();
                        }
                        iZzH6--;
                    }
                    iZzc = zzalxVar.zzc();
                    int[] iArr12 = iArr;
                    zzalt zzaltVar2 = zzaltVar;
                    long j15 = iZzc;
                    j3 += j15;
                    if (iZzc > i8) {
                        i8 = iZzc;
                    }
                    jArr[i7] = j6;
                    iArr12[i7] = iZzc;
                    int i51 = i14;
                    jArr2[i7] = j2 + ((long) iZzB2);
                    r0[i7] = r30;
                    if (i7 == iZzH5) {
                        r0[i7] = 1;
                        arrayList.add(Integer.valueOf(i7));
                    }
                    if (zzeyVar4 != null && i7 == iZzH5) {
                        i16 = i3 - 1;
                        if (i16 > 0) {
                            i3 = i16;
                            iZzH5 = zzeyVar4.zzH() - 1;
                        } else {
                            i3 = i16;
                        }
                    }
                    j2 += (long) iZzB;
                    iZzH4--;
                    if (iZzH4 != 0) {
                        if (i6 > 0) {
                            i6--;
                            iZzH4 = zzeyVar3.zzH();
                            iZzB = zzeyVar3.zzB();
                        } else {
                            iZzH4 = 0;
                        }
                    }
                    long j16 = j6 + j15;
                    i5 = i51 - 1;
                    i7++;
                    zzaltVar = zzaltVar2;
                    iArr = iArr12;
                    iZza = i15;
                    j = j16;
                }
                r15 = CopyOf;
                long j17 = j2 + ((long) iZzB2);
                if (zzeyVar != null) {
                    z4 = true;
                    break;
                }
                while (true) {
                    if (i4 > 0) {
                        z4 = true;
                        break;
                    }
                    if (zzeyVar.zzH() != 0) {
                        z4 = false;
                        break;
                    }
                    zzeyVar.zzB();
                    i4--;
                }
                if (i3 == 0) {
                    if (iZzH4 == 0) {
                        i9 = i6;
                        i10 = i5;
                        i11 = iZzH4;
                    } else if (i5 == 0) {
                        i9 = i6;
                        i10 = i5;
                        i11 = 0;
                    } else if (i6 == 0) {
                        if (iZzH6 == 0) {
                            i11 = 0;
                            i10 = 0;
                            i9 = 0;
                        } else if (z4) {
                            iZza = iZza;
                            jArrCopyOf = jArrCopyOf;
                        } else {
                            iZza = iZza;
                            jArrCopyOf = jArrCopyOf;
                            i12 = 0;
                            i11 = 0;
                            z5 = false;
                            i10 = 0;
                            i9 = 0;
                            iZzH6 = 0;
                        }
                        i13 = iZza;
                        jArr4 = jArrCopyOf;
                        j4 = j17;
                        j5 = j3;
                    } else {
                        i9 = i6;
                        i11 = 0;
                        i10 = 0;
                    }
                    z5 = z4;
                    i12 = 0;
                } else {
                    iZza = iZza;
                    jArrCopyOf = jArrCopyOf;
                    i9 = i6;
                    iZzH6 = iZzH6;
                    i10 = i5;
                    i11 = iZzH4;
                    z5 = z4;
                    i12 = i3;
                }
                int i52 = zzaneVarZzo.zza;
                int length2 = String.valueOf(i9).length() + String.valueOf(i10).length() + String.valueOf(i11).length() + String.valueOf(i12).length() + String.valueOf(i52).length() + 66 + 35 + 26 + 33 + 36;
                int length3 = String.valueOf(iZzH6).length();
                if (true != z5) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb = new StringBuilder(str.length() + length2 + length3);
                v10.p(i52, i12, "Inconsistent stbl box for track ", ": remainingSynchronizationSamples ", sb);
                v10.p(i11, i10, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb);
                v10.p(i9, iZzH6, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb);
                sb.append(str);
                zzeh.zzc("BoxParsers", sb.toString());
                i13 = iZza;
                jArr4 = jArrCopyOf;
                j4 = j17;
                j5 = j3;
            }
            iArr3 = iArr2;
            r28 = r15;
            i17 = i8;
            j7 = zzaneVarZzo.zzf;
            if (j7 > 0) {
                jZzw4 = zzfq.zzw(j5 * 8, 1000000L, j7, RoundingMode.HALF_DOWN);
                if (jZzw4 > 0 && jZzw4 < 2147483647L) {
                    zzt zztVarZza2 = zzvVar.zza();
                    zztVarZza2.zzi((int) jZzw4);
                    zzv zzvVarZzQ2 = zztVarZza2.zzQ();
                    zzand zzandVar2 = new zzand(zzaneVarZzo, null);
                    zzandVar2.zzg(zzvVarZzQ2);
                    zzaneVarZzo = zzandVar2.zzo();
                }
            }
            j8 = zzaneVarZzo.zzc;
            RoundingMode roundingMode = RoundingMode.DOWN;
            jZzw = zzfq.zzw(j4, 1000000L, j8, roundingMode);
            iArrZze = zzhcr.zze(arrayList);
            zzhcpVar = zzaneVarZzo.zzi;
            if (zzhcpVar == null) {
                zzfq.zzx(jArr4, 1000000L, j8);
                return new zzanh(zzaneVarZzo, jArr3, iArr3, i17, jArr4, r28, iArrZze, r30, jZzw, i13);
            }
            if (zzhcpVar.zzb() == 1 || zzaneVarZzo.zzb != 1 || (length = jArr4.length) < 2) {
                j9 = j4;
                j10 = j8;
            } else {
                zzhcp zzhcpVar3 = zzaneVarZzo.zzj;
                zzhcpVar3.getClass();
                long jZzc4 = zzhcpVar3.zzc(0);
                long jZzc5 = zzhcpVar.zzc(0);
                long j18 = zzaneVarZzo.zzd;
                long jZzw5 = jZzc4 + zzfq.zzw(jZzc5, j8, j18, roundingMode);
                int i53 = length - 1;
                int iMax3 = Math.max(0, Math.min(4, i53));
                int iMax4 = Math.max(0, Math.min(length - 4, i53));
                if (jArr4[0] > jZzc4 || jZzc4 >= jArr4[iMax3] || jArr4[iMax4] >= jZzw5 || jZzw5 > 2 + j4) {
                    j9 = j4;
                    j10 = j8;
                } else {
                    long jMax = Math.max(0L, j4 - jZzw5);
                    long j19 = jZzc4 - jArr4[0];
                    long j20 = zzaneVarZzo.zzg.zzK;
                    long jZzw6 = zzfq.zzw(j19, j20, j8, roundingMode);
                    long jZzw7 = zzfq.zzw(jMax, j20, j8, roundingMode);
                    j9 = j4;
                    j10 = j8;
                    if (jZzw6 != 0) {
                        if (jZzw6 <= 2147483647L && jZzw7 <= 2147483647L) {
                            zzahhVar.zza = (int) jZzw6;
                            zzahhVar.zzb = (int) jZzw7;
                            zzfq.zzx(jArr4, 1000000L, j10);
                            return new zzanh(zzaneVarZzo, jArr3, iArr3, i17, jArr4, r28, iArrZze, r30, zzfq.zzw(zzhcpVar.zzc(0), 1000000L, j18, roundingMode), i13);
                        }
                    } else if (jZzw7 != 0) {
                        jZzw6 = 0;
                        if (jZzw6 <= 2147483647L) {
                            zzahhVar.zza = (int) jZzw6;
                            zzahhVar.zzb = (int) jZzw7;
                            zzfq.zzx(jArr4, 1000000L, j10);
                            return new zzanh(zzaneVarZzo, jArr3, iArr3, i17, jArr4, r28, iArrZze, r30, zzfq.zzw(zzhcpVar.zzc(0), 1000000L, j18, roundingMode), i13);
                        }
                    }
                }
            }
            if (zzhcpVar.zzb() != 1 && zzhcpVar.zzc(0) == 0) {
                zzhcp zzhcpVar4 = zzaneVarZzo.zzj;
                zzhcpVar4.getClass();
                long jZzc6 = zzhcpVar4.zzc(0);
                int i54 = 0;
                while (i54 < jArr4.length) {
                    long j21 = j10;
                    jArr4[i54] = zzfq.zzw(jArr4[i54] - jZzc6, 1000000L, j21, RoundingMode.DOWN);
                    i54++;
                    j10 = j21;
                }
                return new zzanh(zzaneVarZzo, jArr3, iArr3, i17, jArr4, r28, iArrZze, r30, zzfq.zzw(j9 - jZzc6, 1000000L, j10, RoundingMode.DOWN), i13);
            }
            j11 = j10;
            jArr5 = jArr3;
            i18 = i13;
            if (zzaneVarZzo.zzb == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            iArr4 = new int[zzhcpVar.zzb()];
            iArr5 = new int[zzhcpVar.zzb()];
            zzhcpVar2 = zzaneVarZzo.zzj;
            zzhcpVar2.getClass();
            i19 = 0;
            i20 = 0;
            z7 = false;
            i21 = 0;
            while (i20 < zzhcpVar.zzb()) {
                iArr9 = iArr5;
                jZzc3 = zzhcpVar2.zzc(i20);
                if (jZzc3 != -1) {
                    i27 = i20;
                    boolean z14 = z7;
                    long j22 = j11;
                    j11 = j22;
                    jZzw3 = zzfq.zzw(zzhcpVar.zzc(i20), j22, zzaneVarZzo.zzd, RoundingMode.DOWN) + jZzc3;
                    iArr4[i27] = zzfq.zzo(jArr4, jZzc3, true, true);
                    iZzq = zzfq.zzq(jArr4, jZzw3, z6, false);
                    i28 = iZzq - 1;
                    i29 = 0;
                    while (iZzq < jArr4.length) {
                        if (jArr4[iZzq] < jZzw3) {
                            i29++;
                            if (i29 > zzaneVarZzo.zzg.zzr) {
                                break;
                            }
                        } else {
                            i28 = iZzq;
                        }
                        iZzq++;
                    }
                    iArr9[i27] = i28 + 1;
                    i30 = iArr4[i27];
                    while (true) {
                        i31 = iArr4[i27];
                        if (i31 > 0 || (r28[i31] & 1) != 0) {
                            break;
                            break;
                        }
                        iArr4[i27] = i31 - 1;
                    }
                    if (i31 == 0) {
                        z12 = false;
                        if ((r28[0] & 1) == 0) {
                            iArr4[i27] = i30;
                            while (true) {
                                i31 = iArr4[i27];
                                if (i31 >= iArr9[i27] || (r28[i31] & 1) != 0) {
                                    break;
                                }
                                iArr4[i27] = i31 + 1;
                            }
                        }
                    } else {
                        z12 = false;
                    }
                    int i55 = iArr9[i27];
                    int i56 = (i55 - i31) + i19;
                    if (i21 != i31) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    i21 = i55;
                    z7 = z14 | z13;
                    i19 = i56;
                } else {
                    i27 = i20;
                }
                i20 = i27 + 1;
                arrayList = arrayList;
                iArr5 = iArr9;
                z6 = z6;
            }
            iArr6 = iArr5;
            boolean z15 = z7;
            arrayList2 = arrayList;
            i22 = 0;
            if (i19 != i18) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z15 | z8;
            if (z9) {
                jArr6 = new long[i19];
            } else {
                jArr6 = jArr5;
            }
            if (z9) {
                iArr7 = new int[i19];
            } else {
                iArr7 = iArr3;
            }
            if (true == z9) {
                i17 = 0;
            }
            if (z9) {
                iArr8 = new int[i19];
            } else {
                r9 = r28;
            }
            if (z9) {
                r9 = iArr8;
                arrayList3 = new ArrayList();
            } else {
                r9 = iArr8;
                arrayList3 = arrayList2;
            }
            jArr7 = new long[i19];
            i23 = 0;
            z10 = false;
            jZzc = 0;
            while (i23 < zzhcpVar.zzb()) {
                jZzc2 = zzhcpVar2.zzc(i23);
                i24 = iArr4[i23];
                zzhcp zzhcpVar5 = zzhcpVar2;
                i25 = iArr6[i23];
                jArr8 = jArr7;
                if (z9) {
                    int i57 = i25 - i24;
                    System.arraycopy(jArr5, i24, jArr6, i22, i57);
                    System.arraycopy(iArr3, i24, iArr7, i22, i57);
                    System.arraycopy(r28, i24, r9, i22, i57);
                }
                i26 = i17;
                while (i24 < i25) {
                    int i58 = i22;
                    int i59 = i25;
                    long j23 = zzaneVarZzo.zzd;
                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                    long jZzw8 = zzfq.zzw(jZzc, 1000000L, j23, roundingMode2);
                    jZzw2 = zzfq.zzw(jArr4[i24] - jZzc2, 1000000L, j11, roundingMode2);
                    if (jZzw2 < 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    z10 = (!z11) | z10;
                    jArr8[i58] = jZzw8 + jZzw2;
                    if (z9 && iArr7[i58] > i26) {
                        i26 = iArr3[i24];
                    }
                    if (!z9 && r30 == 0 && (r9[i58] & 1) != 0) {
                        arrayList3.add(Integer.valueOf(i58));
                    }
                    i22 = i58 + 1;
                    i24++;
                    i25 = i59;
                }
                jZzc = zzhcpVar.zzc(i23) + jZzc;
                i23++;
                i22 = i22;
                i17 = i26;
                zzhcpVar2 = zzhcpVar5;
                jArr7 = jArr8;
            }
            long[] jArr11 = jArr7;
            long jZzw9 = zzfq.zzw(jZzc, 1000000L, zzaneVarZzo.zzd, RoundingMode.DOWN);
            if (z10) {
                zzt zztVarZza3 = zzaneVarZzo.zzg.zza();
                zztVarZza3.zzu(true);
                zzv zzvVarZzQ3 = zztVarZza3.zzQ();
                zzand zzandVar3 = new zzand(zzaneVarZzo, null);
                zzandVar3.zzg(zzvVarZzQ3);
                zzaneVarZzo = zzandVar3.zzo();
            }
            return new zzanh(zzaneVarZzo, jArr6, iArr7, i17, jArr11, r9, zzhcr.zze(arrayList3), r30, jZzw9, jArr6.length);
        }
        i2 = iZzH7;
        z3 = false;
        arrayList = new ArrayList();
        if (zzeyVar4 == null) {
            r30 = 1;
        } else {
            r30 = 0;
        }
        if (z3) {
            i32 = zzaltVar.zza;
            jArr9 = new long[i32];
            iArr10 = new int[i32];
            while (zzaltVar.zza()) {
                int i410 = zzaltVar.zzb;
                jArr9[i410] = zzaltVar.zzd;
                iArr10[i410] = zzaltVar.zzc;
            }
            j12 = iZzH9;
            iMax = Math.max(1, 8192 / iZzb);
            i34 = 0;
            while (i33 < i32) {
                int i411 = iArr10[i33];
                String str4 = zzfq.zza;
                i34 += ((i411 + iMax) - 1) / iMax;
            }
            jArr10 = new long[i34];
            iArr2 = new int[i34];
            jArr4 = new long[i34];
            iArr11 = new int[i34];
            i35 = 0;
            i36 = 0;
            i37 = 0;
            i8 = 0;
            i38 = 0;
            while (i35 < i32) {
                int i412 = iArr10[i35];
                j13 = jArr9[i35];
                int i413 = i38;
                int i414 = i32;
                iMax2 = i8;
                i39 = i413;
                int i415 = i35;
                i40 = i412;
                while (i40 > 0) {
                    int iMin2 = Math.min(iMax, i40);
                    jArr10[i39] = j13;
                    int i416 = i40;
                    int i417 = iZzb * iMin2;
                    iArr2[i39] = i417;
                    iMax2 = Math.max(iMax2, i417);
                    jArr4[i39] = ((long) i36) * j12;
                    iArr11[i39] = 1;
                    j13 += (long) iArr2[i39];
                    i36 += iMin2;
                    i39++;
                    i37 += i417;
                    i40 = i416 - iMin2;
                    iMax = iMax;
                }
                int i418 = iMax;
                i35 = i415 + 1;
                int i510 = i39;
                i8 = iMax2;
                i32 = i414;
                i38 = i510;
                iMax = i418;
            }
            j5 = i37;
            jArr3 = jArr10;
            j4 = j12 * ((long) i36);
            i13 = i34;
            r15 = iArr11;
        } else {
            jArr = new long[iZza];
            iArr = new int[iZza];
            jArr2 = new long[iZza];
            zzeyVar = zzeyVar5;
            r0 = new int[iZza];
            i3 = iZzH3;
            iZzH4 = iZzH8;
            j = 0;
            j2 = 0;
            j3 = 0;
            i4 = iZzH;
            iZzH5 = iZzH2;
            iZzH6 = 0;
            i5 = 0;
            iZzB = iZzH9;
            zzalxVar = zzambVar;
            i6 = i2;
            i7 = 0;
            i8 = 0;
            iZzB2 = 0;
            while (true) {
                if (i7 < iZza) {
                    jArr3 = jArr;
                    jArrCopyOf = jArr2;
                    iArr2 = iArr;
                    CopyOf = r0;
                    break;
                }
                j6 = j;
                zZza = true;
                while (true) {
                    if (i5 != 0) {
                        i14 = i5;
                        break;
                    }
                    zZza = zzaltVar.zza();
                    if (zZza) {
                        i14 = 0;
                        break;
                    }
                    j6 = zzaltVar.zzd;
                    i5 = zzaltVar.zzc;
                    iZza = iZza;
                }
                i15 = iZza;
                if (!zZza) {
                    zzeh.zzc("BoxParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf3 = Arrays.copyOf(jArr, i7);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr, i7);
                    jArrCopyOf = Arrays.copyOf(jArr2, i7);
                    jArr3 = jArrCopyOf3;
                    iArr2 = iArrCopyOf2;
                    iZza = i7;
                    CopyOf = Arrays.copyOf((int[]) r0, i7);
                    break;
                }
                if (zzeyVar != null) {
                    while (iZzH6 == 0) {
                        if (i4 > 0) {
                            iZzH6 = 0;
                            break;
                        }
                        i4--;
                        iZzH6 = zzeyVar.zzH();
                        iZzB2 = zzeyVar.zzB();
                    }
                    iZzH6--;
                }
                iZzc = zzalxVar.zzc();
                int[] iArr13 = iArr;
                zzalt zzaltVar3 = zzaltVar;
                long j110 = iZzc;
                j3 += j110;
                if (iZzc > i8) {
                    i8 = iZzc;
                }
                jArr[i7] = j6;
                iArr13[i7] = iZzc;
                int i511 = i14;
                jArr2[i7] = j2 + ((long) iZzB2);
                r0[i7] = r30;
                if (i7 == iZzH5) {
                    r0[i7] = 1;
                    arrayList.add(Integer.valueOf(i7));
                }
                if (zzeyVar4 != null) {
                    i16 = i3 - 1;
                    if (i16 > 0) {
                        i3 = i16;
                        iZzH5 = zzeyVar4.zzH() - 1;
                    } else {
                        i3 = i16;
                    }
                }
                j2 += (long) iZzB;
                iZzH4--;
                if (iZzH4 != 0) {
                    if (i6 > 0) {
                        i6--;
                        iZzH4 = zzeyVar3.zzH();
                        iZzB = zzeyVar3.zzB();
                    } else {
                        iZzH4 = 0;
                    }
                }
                long j111 = j6 + j110;
                i5 = i511 - 1;
                i7++;
                zzaltVar = zzaltVar3;
                iArr = iArr13;
                iZza = i15;
                j = j111;
            }
            r15 = CopyOf;
            long j112 = j2 + ((long) iZzB2);
            if (zzeyVar != null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i4 > 0) {
                    z4 = true;
                    break;
                }
                if (zzeyVar.zzH() != 0) {
                    z4 = false;
                    break;
                }
                zzeyVar.zzB();
                i4--;
            }
            if (i3 == 0) {
                if (iZzH4 == 0) {
                    i9 = i6;
                    i10 = i5;
                    i11 = iZzH4;
                } else if (i5 == 0) {
                    i9 = i6;
                    i10 = i5;
                    i11 = 0;
                } else if (i6 == 0) {
                    if (iZzH6 == 0) {
                        i11 = 0;
                        i10 = 0;
                        i9 = 0;
                    } else if (z4) {
                        iZza = iZza;
                        jArrCopyOf = jArrCopyOf;
                        i12 = 0;
                        i11 = 0;
                        z5 = false;
                        i10 = 0;
                        i9 = 0;
                        iZzH6 = 0;
                    } else {
                        iZza = iZza;
                        jArrCopyOf = jArrCopyOf;
                    }
                    i13 = iZza;
                    jArr4 = jArrCopyOf;
                    j4 = j112;
                    j5 = j3;
                } else {
                    i9 = i6;
                    i11 = 0;
                    i10 = 0;
                }
                z5 = z4;
                i12 = 0;
            } else {
                iZza = iZza;
                jArrCopyOf = jArrCopyOf;
                i9 = i6;
                iZzH6 = iZzH6;
                i10 = i5;
                i11 = iZzH4;
                z5 = z4;
                i12 = i3;
            }
            int i512 = zzaneVarZzo.zza;
            int length4 = String.valueOf(i9).length() + String.valueOf(i10).length() + String.valueOf(i11).length() + String.valueOf(i12).length() + String.valueOf(i512).length() + 66 + 35 + 26 + 33 + 36;
            int length5 = String.valueOf(iZzH6).length();
            if (true != z5) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            StringBuilder sb2 = new StringBuilder(str.length() + length4 + length5);
            v10.p(i512, i12, "Inconsistent stbl box for track ", ": remainingSynchronizationSamples ", sb2);
            v10.p(i11, i10, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb2);
            v10.p(i9, iZzH6, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb2);
            sb2.append(str);
            zzeh.zzc("BoxParsers", sb2.toString());
            i13 = iZza;
            jArr4 = jArrCopyOf;
            j4 = j112;
            j5 = j3;
        }
        iArr3 = iArr2;
        r28 = r15;
        i17 = i8;
        j7 = zzaneVarZzo.zzf;
        if (j7 > 0) {
            jZzw4 = zzfq.zzw(j5 * 8, 1000000L, j7, RoundingMode.HALF_DOWN);
            if (jZzw4 > 0) {
                zzt zztVarZza4 = zzvVar.zza();
                zztVarZza4.zzi((int) jZzw4);
                zzv zzvVarZzQ4 = zztVarZza4.zzQ();
                zzand zzandVar4 = new zzand(zzaneVarZzo, null);
                zzandVar4.zzg(zzvVarZzQ4);
                zzaneVarZzo = zzandVar4.zzo();
            }
        }
        j8 = zzaneVarZzo.zzc;
        RoundingMode roundingMode3 = RoundingMode.DOWN;
        jZzw = zzfq.zzw(j4, 1000000L, j8, roundingMode3);
        iArrZze = zzhcr.zze(arrayList);
        zzhcpVar = zzaneVarZzo.zzi;
        if (zzhcpVar == null) {
            zzfq.zzx(jArr4, 1000000L, j8);
            return new zzanh(zzaneVarZzo, jArr3, iArr3, i17, jArr4, r28, iArrZze, r30, jZzw, i13);
        }
        if (zzhcpVar.zzb() == 1) {
            j9 = j4;
            j10 = j8;
        } else {
            j9 = j4;
            j10 = j8;
        }
        if (zzhcpVar.zzb() != 1) {
        }
        j11 = j10;
        jArr5 = jArr3;
        i18 = i13;
        if (zzaneVarZzo.zzb == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        iArr4 = new int[zzhcpVar.zzb()];
        iArr5 = new int[zzhcpVar.zzb()];
        zzhcpVar2 = zzaneVarZzo.zzj;
        zzhcpVar2.getClass();
        i19 = 0;
        i20 = 0;
        z7 = false;
        i21 = 0;
        while (i20 < zzhcpVar.zzb()) {
            iArr9 = iArr5;
            jZzc3 = zzhcpVar2.zzc(i20);
            if (jZzc3 != -1) {
                i27 = i20;
                boolean z16 = z7;
                long j24 = j11;
                j11 = j24;
                jZzw3 = zzfq.zzw(zzhcpVar.zzc(i20), j24, zzaneVarZzo.zzd, RoundingMode.DOWN) + jZzc3;
                iArr4[i27] = zzfq.zzo(jArr4, jZzc3, true, true);
                iZzq = zzfq.zzq(jArr4, jZzw3, z6, false);
                i28 = iZzq - 1;
                i29 = 0;
                while (iZzq < jArr4.length) {
                    if (jArr4[iZzq] < jZzw3) {
                        i29++;
                        if (i29 > zzaneVarZzo.zzg.zzr) {
                            break;
                            break;
                        }
                    } else {
                        i28 = iZzq;
                    }
                    iZzq++;
                }
                iArr9[i27] = i28 + 1;
                i30 = iArr4[i27];
                while (true) {
                    i31 = iArr4[i27];
                    if (i31 > 0) {
                        break;
                    }
                    iArr4[i27] = i31 - 1;
                }
                if (i31 == 0) {
                    z12 = false;
                    if ((r28[0] & 1) == 0) {
                        iArr4[i27] = i30;
                        while (true) {
                            i31 = iArr4[i27];
                            if (i31 >= iArr9[i27]) {
                                break;
                            }
                            break;
                            break;
                            iArr4[i27] = i31 + 1;
                        }
                    }
                } else {
                    z12 = false;
                }
                int i513 = iArr9[i27];
                int i514 = (i513 - i31) + i19;
                if (i21 != i31) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                i21 = i513;
                z7 = z16 | z13;
                i19 = i514;
            } else {
                i27 = i20;
            }
            i20 = i27 + 1;
            arrayList = arrayList;
            iArr5 = iArr9;
            z6 = z6;
        }
        iArr6 = iArr5;
        boolean z17 = z7;
        arrayList2 = arrayList;
        i22 = 0;
        if (i19 != i18) {
            z8 = true;
        } else {
            z8 = false;
        }
        z9 = z17 | z8;
        if (z9) {
            jArr6 = new long[i19];
        } else {
            jArr6 = jArr5;
        }
        if (z9) {
            iArr7 = new int[i19];
        } else {
            iArr7 = iArr3;
        }
        if (true == z9) {
            i17 = 0;
        }
        if (z9) {
            iArr8 = new int[i19];
        } else {
            r9 = r28;
        }
        if (z9) {
            r9 = iArr8;
            arrayList3 = new ArrayList();
        } else {
            r9 = iArr8;
            arrayList3 = arrayList2;
        }
        jArr7 = new long[i19];
        i23 = 0;
        z10 = false;
        jZzc = 0;
        while (i23 < zzhcpVar.zzb()) {
            jZzc2 = zzhcpVar2.zzc(i23);
            i24 = iArr4[i23];
            zzhcp zzhcpVar6 = zzhcpVar2;
            i25 = iArr6[i23];
            jArr8 = jArr7;
            if (z9) {
                int i515 = i25 - i24;
                System.arraycopy(jArr5, i24, jArr6, i22, i515);
                System.arraycopy(iArr3, i24, iArr7, i22, i515);
                System.arraycopy(r28, i24, r9, i22, i515);
            }
            i26 = i17;
            while (i24 < i25) {
                int i516 = i22;
                int i517 = i25;
                long j25 = zzaneVarZzo.zzd;
                RoundingMode roundingMode4 = RoundingMode.DOWN;
                long jZzw10 = zzfq.zzw(jZzc, 1000000L, j25, roundingMode4);
                jZzw2 = zzfq.zzw(jArr4[i24] - jZzc2, 1000000L, j11, roundingMode4);
                if (jZzw2 < 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                z10 = (!z11) | z10;
                jArr8[i516] = jZzw10 + jZzw2;
                if (z9) {
                    i26 = iArr3[i24];
                }
                if (!z9) {
                }
                i22 = i516 + 1;
                i24++;
                i25 = i517;
            }
            jZzc = zzhcpVar.zzc(i23) + jZzc;
            i23++;
            i22 = i22;
            i17 = i26;
            zzhcpVar2 = zzhcpVar6;
            jArr7 = jArr8;
        }
        long[] jArr12 = jArr7;
        long jZzw11 = zzfq.zzw(jZzc, 1000000L, zzaneVarZzo.zzd, RoundingMode.DOWN);
        if (z10) {
            zzt zztVarZza5 = zzaneVarZzo.zzg.zza();
            zztVarZza5.zzu(true);
            zzv zzvVarZzQ5 = zztVarZza5.zzQ();
            zzand zzandVar5 = new zzand(zzaneVarZzo, null);
            zzandVar5.zzg(zzvVarZzQ5);
            zzaneVarZzo = zzandVar5.zzo();
        }
        return new zzanh(zzaneVarZzo, jArr6, iArr7, i17, jArr12, r9, zzhcr.zze(arrayList3), r30, jZzw11, jArr6.length);
    }

    @Nullable
    public static zzap zzg(zzey zzeyVar) {
        try {
            zzeyVar.zzk(5);
            int iZzB = zzeyVar.zzB();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < iZzB; i2++) {
                long jZzD = zzeyVar.zzD() / 10000;
                if (jZzD < 0) {
                    jZzD = C.TIME_UNSET;
                }
                String strZzK = zzeyVar.zzK(zzeyVar.zzs(), StandardCharsets.UTF_8);
                zzajm zzajmVar = new zzajm();
                zzajmVar.zza(jZzD);
                zzajmVar.zzd(new zzx(null, strZzK));
                arrayList.add(zzajmVar.zze());
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new zzap(arrayList);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Nullable
    private static zzap zzh(zzey zzeyVar) {
        short sZzv = zzeyVar.zzv();
        zzeyVar.zzk(2);
        String strZzK = zzeyVar.zzK(sZzv, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzK.lastIndexOf(43), strZzK.lastIndexOf(45));
        try {
            return new zzap(C.TIME_UNSET, new zzgg(Float.parseFloat(strZzK.substring(0, iMax)), Float.parseFloat(strZzK.substring(iMax, strZzK.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int zzi(zzey zzeyVar) {
        zzeyVar.zzh(16);
        return zzeyVar.zzB();
    }

    private static int zzj(int i2) {
        if (i2 == 1936684398) {
            return 1;
        }
        if (i2 == 1986618469) {
            return 2;
        }
        if (i2 == 1952807028 || i2 == 1935832172 || i2 == 1937072756 || i2 == 1668047728 || i2 == 1937072752) {
            return 3;
        }
        return i2 == 1835365473 ? 5 : -1;
    }

    private static zzalw zzk(zzey zzeyVar) {
        long j;
        String str;
        zzeyVar.zzh(8);
        int iZzB = (zzeyVar.zzB() >> 24) & 255;
        zzeyVar.zzk(iZzB == 0 ? 8 : 16);
        long jZzz = zzeyVar.zzz();
        int iZzg = zzeyVar.zzg();
        int i2 = 0;
        while (true) {
            int i3 = iZzB == 0 ? 4 : 8;
            if (i2 >= i3) {
                zzeyVar.zzk(i3);
            } else {
                if (zzeyVar.zzi()[iZzg + i2] != -1) {
                    long jZzz2 = iZzB == 0 ? zzeyVar.zzz() : zzeyVar.zzJ();
                    if (jZzz2 != 0) {
                        long jZzw = zzfq.zzw(jZzz2, 1000000L, jZzz, RoundingMode.DOWN);
                        jZzz = jZzz;
                        j = jZzw;
                        break;
                    }
                    break;
                }
                i2++;
            }
            j = -9223372036854775807L;
            break;
        }
        int iZzt = zzeyVar.zzt();
        char[] cArr = {(char) (((iZzt >> 10) & 31) + 96), (char) (((iZzt >> 5) & 31) + 96), (char) ((iZzt & 31) + 96)};
        for (int i4 = 0; i4 < 3; i4++) {
            char c = cArr[i4];
            str = null;
            if (c < 'a' || c > 'z') {
                return new zzalw(jZzz, j, str);
            }
        }
        str = new String(cArr);
        return new zzalw(jZzz, j, str);
    }

    private static String zzl(byte[] bArr, int i2, int i3) {
        zzgvz.zzh(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i4 = 0; i4 < bArr.length - 3; i4 += 4) {
            int i5 = (bArr[i4] << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8) | (bArr[i4 + 3] & 255);
            String str = zzfq.zza;
            int i6 = ((i5 >> 8) & 255) - 128;
            int i7 = (i5 >> 16) & 255;
            int i8 = (i5 & 255) - 128;
            arrayList.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(((i8 * 17790) / 10000) + i7, 255)) | (Math.max(0, Math.min(((i6 * 14075) / 10000) + i7, 255)) << 16) | (Math.max(0, Math.min((i7 - ((i8 * 3455) / 10000)) - ((i6 * 7169) / 10000), 255)) << 8))));
        }
        String strZzd = zzgvt.zzd(arrayList, ", ");
        StringBuilder sb = new StringBuilder(js1.d(js1.d(String.valueOf(i2).length() + 7, 10, String.valueOf(i3)), 1, strZzd));
        sb.append("size: ");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        return ij6.q(sb, "\npalette: ", strZzd, "\n");
    }

    private static zzi zzm(zzey zzeyVar) {
        zzh zzhVar = new zzh();
        byte[] bArrZzi = zzeyVar.zzi();
        zzet zzetVar = new zzet(bArrZzi, bArrZzi.length);
        zzetVar.zzf(zzeyVar.zzg() * 8);
        zzetVar.zzo(1);
        int iZzj = zzetVar.zzj(8);
        for (int i2 = 0; i2 < iZzj; i2++) {
            zzetVar.zzo(1);
            int iZzj2 = zzetVar.zzj(8);
            for (int i3 = 0; i3 < iZzj2; i3++) {
                zzetVar.zzh(6);
                boolean zZzi = zzetVar.zzi();
                zzetVar.zzg();
                zzetVar.zzo(11);
                zzetVar.zzh(4);
                int iZzj3 = zzetVar.zzj(4) + 8;
                zzhVar.zze(iZzj3);
                zzhVar.zzf(iZzj3);
                zzetVar.zzo(1);
                if (zZzi) {
                    int iZzj4 = zzetVar.zzj(8);
                    int iZzj5 = zzetVar.zzj(8);
                    zzetVar.zzo(1);
                    boolean zZzi2 = zzetVar.zzi();
                    zzhVar.zza(zzi.zzb(iZzj4));
                    zzhVar.zzb(true != zZzi2 ? 2 : 1);
                    zzhVar.zzc(zzi.zzc(iZzj5));
                }
            }
        }
        return zzhVar.zzg();
    }

    private static ByteBuffer zzn() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Nullable
    private static Pair zzo(zzgd zzgdVar) {
        zzge zzgeVarZzc = zzgdVar.zzc(1701606260);
        if (zzgeVarZzc == null) {
            return null;
        }
        zzey zzeyVar = zzgeVarZzc.zza;
        zzeyVar.zzh(8);
        int iZzB = zzeyVar.zzB() >> 24;
        int iZzH = zzeyVar.zzH();
        zzhco zzhcoVarZza = zzhcp.zza(iZzH);
        zzhco zzhcoVarZza2 = zzhcp.zza(iZzH);
        for (int i2 = 0; i2 < iZzH; i2++) {
            int i3 = iZzB & 255;
            zzhcoVarZza.zza(i3 == 1 ? zzeyVar.zzJ() : zzeyVar.zzz());
            zzhcoVarZza2.zza(i3 == 1 ? zzeyVar.zzD() : zzeyVar.zzB());
            if (zzeyVar.zzv() != 1) {
                zg0.p("Unsupported media rate.");
                return null;
            }
            zzeyVar.zzk(2);
        }
        return Pair.create(zzhcoVarZza.zzb(), zzhcoVarZza2.zzb());
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    private static void zzp(zzey zzeyVar, int i2, int i3, int i4, int i5, @Nullable String str, boolean z, @Nullable zzq zzqVar, zzalz zzalzVar, int i6) throws zzat {
        int iZzt;
        int iZzB;
        int iZzH;
        int iRound;
        int iZzC;
        String strZza;
        int i7;
        int i8;
        int i9 = i2;
        int i10 = i4;
        zzq zzqVarZzb = zzqVar;
        zzeyVar.zzh(i3 + 16);
        if (z) {
            iZzt = zzeyVar.zzt();
            zzeyVar.zzk(6);
        } else {
            zzeyVar.zzk(8);
            iZzt = 0;
        }
        int i11 = 2;
        if (iZzt == 0 || iZzt == 1) {
            int iZzt2 = zzeyVar.zzt();
            zzeyVar.zzk(6);
            int iZzF = zzeyVar.zzF();
            zzeyVar.zzh(zzeyVar.zzg() - 4);
            iZzB = zzeyVar.zzB();
            if (iZzt == 1) {
                zzeyVar.zzk(16);
            }
            iZzH = iZzt2;
            iRound = iZzF;
            iZzC = -1;
        } else {
            if (iZzt != 2) {
                return;
            }
            zzeyVar.zzk(16);
            iRound = (int) Math.round(Double.longBitsToDouble(zzeyVar.zzD()));
            iZzH = zzeyVar.zzH();
            zzeyVar.zzk(4);
            int iZzH2 = zzeyVar.zzH();
            int iZzH3 = zzeyVar.zzH();
            int i12 = iZzH3 & 1;
            int i13 = iZzH3 & 2;
            if (i12 != 0) {
                iZzC = zzfq.zzD(iZzH2, i13 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            } else {
                iZzC = zzfq.zzC(iZzH2, i13 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            }
            if (iZzC == 0) {
                iZzC = -1;
            }
            zzeyVar.zzk(8);
            iZzB = 0;
        }
        if (i9 == 1767992678) {
            iRound = -1;
            iZzH = -1;
        } else {
            if (i9 == 1935764850) {
                iRound = 8000;
            } else if (i9 == 1935767394) {
                iRound = 16000;
                i9 = 1935767394;
            }
            iZzH = 1;
        }
        int iZzg = zzeyVar.zzg();
        int iIntValue = 1701733217;
        if (i9 == 1701733217) {
            Pair pairZzs = zzs(zzeyVar, i3, i10);
            if (pairZzs != null) {
                iIntValue = ((Integer) pairZzs.first).intValue();
                zzqVarZzb = zzqVarZzb == null ? null : zzqVarZzb.zzb(((zzanf) pairZzs.second).zzb);
                zzalzVar.zza[i6] = (zzanf) pairZzs.second;
            }
            i9 = iIntValue;
            zzeyVar.zzh(iZzg);
        }
        String str2 = "audio/mhm1";
        if (i9 == 1633889587) {
            strZza = MimeTypes.AUDIO_AC3;
        } else if (i9 == 1700998451) {
            strZza = MimeTypes.AUDIO_E_AC3;
        } else if (i9 == 1633889588) {
            strZza = "audio/ac4";
        } else if (i9 == 1685353315) {
            strZza = MimeTypes.AUDIO_DTS;
        } else if (i9 == 1685353320 || i9 == 1685353324) {
            strZza = MimeTypes.AUDIO_DTS_HD;
        } else if (i9 == 1685353317) {
            strZza = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i9 == 1685353336) {
            strZza = "audio/vnd.dts.uhd;profile=p2";
        } else if (i9 == 1935764850) {
            strZza = MimeTypes.AUDIO_AMR_NB;
        } else if (i9 == 1935767394) {
            strZza = MimeTypes.AUDIO_AMR_WB;
        } else if (i9 != 1936684916) {
            if (i9 == 1953984371) {
                iZzC = 268435456;
            } else if (i9 == 1819304813) {
                if (iZzC == -1) {
                    iZzC = 2;
                }
            } else if (i9 == 778924082 || i9 == 778924083) {
                strZza = MimeTypes.AUDIO_MPEG;
            } else if (i9 == 1835557169) {
                strZza = "audio/mha1";
            } else if (i9 == 1835560241) {
                strZza = "audio/mhm1";
            } else if (i9 == 1634492771) {
                strZza = MimeTypes.AUDIO_ALAC;
            } else if (i9 == 1634492791) {
                strZza = MimeTypes.AUDIO_ALAW;
            } else if (i9 == 1970037111) {
                strZza = MimeTypes.AUDIO_MLAW;
            } else if (i9 == 1332770163) {
                strZza = MimeTypes.AUDIO_OPUS;
            } else if (i9 == 1716281667) {
                strZza = MimeTypes.AUDIO_FLAC;
            } else if (i9 == 1835823201) {
                strZza = MimeTypes.AUDIO_TRUEHD;
            } else if (i9 == 1767992678) {
                strZza = "audio/iamf";
                i9 = 1767992678;
            } else {
                strZza = null;
            }
            strZza = MimeTypes.AUDIO_RAW;
        } else {
            iZzC = 2;
            strZza = MimeTypes.AUDIO_RAW;
        }
        int iZzD = iZzC;
        List listZzj = null;
        String strQ = null;
        zzalu zzaluVarZzq = null;
        zzals zzalsVarZzr = null;
        while (iZzg - i3 < i10) {
            zzeyVar.zzh(iZzg);
            int iZzB2 = zzeyVar.zzB();
            String str3 = strQ;
            String str4 = "childAtomSize must be positive";
            zzags.zza(iZzB2 > 0, "childAtomSize must be positive");
            int iZzB3 = zzeyVar.zzB();
            iRound = iRound;
            if (iZzB3 == 1835557187) {
                zzeyVar.zzh(iZzg + 8);
                zzeyVar.zzk(1);
                int iZzs = zzeyVar.zzs();
                zzeyVar.zzk(1);
                String str5 = Objects.equals(strZza, str2) ? String.format("mhm1.%02X", Integer.valueOf(iZzs)) : String.format("mha1.%02X", Integer.valueOf(iZzs));
                int iZzt3 = zzeyVar.zzt();
                byte[] bArr = new byte[iZzt3];
                str3 = str5;
                zzeyVar.zzm(bArr, 0, iZzt3);
                if (listZzj == null) {
                    listZzj = zzgzb.zzj(bArr);
                    iZzD = iZzD;
                    iZzB2 = iZzB2;
                    iZzB = iZzB;
                    str2 = str2;
                    iRound = iRound;
                    strQ = str3;
                } else {
                    listZzj = zzgzb.zzk(bArr, (byte[]) listZzj.get(0));
                    iZzB2 = iZzB2;
                    iZzB = iZzB;
                    strQ = str3;
                    iRound = iRound;
                }
            } else if (iZzB3 == 1835557200) {
                zzeyVar.zzh(iZzg + 8);
                int iZzs2 = zzeyVar.zzs();
                if (iZzs2 > 0) {
                    byte[] bArr2 = new byte[iZzs2];
                    zzeyVar.zzm(bArr2, 0, iZzs2);
                    if (listZzj == null) {
                        listZzj = zzgzb.zzj(bArr2);
                        iZzD = iZzD;
                        iZzB2 = iZzB2;
                        iZzB = iZzB;
                        str2 = str2;
                        strQ = str3;
                        iRound = iRound;
                    } else {
                        listZzj = zzgzb.zzk((byte[]) listZzj.get(0), bArr2);
                        iZzB2 = iZzB2;
                        iZzB = iZzB;
                        strQ = str3;
                        iRound = iRound;
                    }
                } else {
                    iZzB2 = iZzB2;
                    iZzB = iZzB;
                    str2 = str2;
                    iRound = iRound;
                    iZzD = iZzD;
                    strQ = str3;
                }
            } else {
                if (iZzB3 == 1702061171) {
                    i7 = iZzg;
                    i8 = -1;
                } else if (z && iZzB3 == 2002876005) {
                    int iZzg2 = zzeyVar.zzg();
                    zzags.zza(iZzg2 >= iZzg, null);
                    int i14 = iZzg2;
                    while (true) {
                        if (i14 - iZzg >= iZzB2) {
                            i7 = -1;
                            i8 = -1;
                            break;
                        }
                        zzeyVar.zzh(i14);
                        int iZzB4 = zzeyVar.zzB();
                        zzags.zza(iZzB4 > 0, str4);
                        String str6 = str4;
                        if (zzeyVar.zzB() == 1702061171) {
                            i7 = i14;
                            i8 = -1;
                            break;
                        } else {
                            i14 += iZzB4;
                            str4 = str6;
                        }
                    }
                } else if (iZzB3 == 1651798644) {
                    zzalsVarZzr = zzr(zzeyVar, iZzg);
                    iZzB2 = iZzB2;
                    iZzB = iZzB;
                    strQ = str3;
                    iRound = iRound;
                } else if (iZzB3 == 1684103987) {
                    zzeyVar.zzh(iZzg + 8);
                    zzalzVar.zzb = zzafo.zza(zzeyVar, Integer.toString(i5), str, zzqVarZzb);
                    iZzB2 = iZzB2;
                    iZzB = iZzB;
                    str2 = str2;
                    iRound = iRound;
                    iZzD = iZzD;
                    strQ = str3;
                } else {
                    if (iZzB3 == 1684366131) {
                        int i15 = iZzB2 - 8;
                        int i16 = iZzg + 8;
                        byte[] bArr3 = new byte[i15];
                        zzeyVar.zzh(i16);
                        iZzB2 = iZzB2;
                        zzeyVar.zzm(bArr3, 0, i15);
                        zzeyVar.zzh(i16);
                        zzt zztVarZza = zzafo.zzb(zzeyVar, Integer.toString(i5), str, zzqVarZzb).zza();
                        zztVarZza.zzr(zzgzb.zzj(bArr3));
                        zzalzVar.zzb = zztVarZza.zzQ();
                    } else {
                        iZzB2 = iZzB2;
                        if (iZzB3 == 1684103988) {
                            zzeyVar.zzh(iZzg + 8);
                            zzalzVar.zzb = zzafr.zza(zzeyVar, Integer.toString(i5), str, zzqVarZzb);
                        } else if (iZzB3 != 1684892784) {
                            if (iZzB3 == 1684305011 || iZzB3 == 1969517683) {
                                iZzB = iZzB;
                                str2 = str2;
                                zzt zztVar = new zzt();
                                zztVar.zzb(i5);
                                zztVar.zzo(strZza);
                                zztVar.zzH(iZzH);
                                iRound = iRound;
                                zztVar.zzJ(iRound);
                                zztVar.zzs(zzqVarZzb);
                                zztVar.zze(str);
                                zzalzVar.zzb = zztVar.zzQ();
                            } else {
                                if (iZzB3 == 1682927731) {
                                    int i17 = iZzB2 - 8;
                                    byte[] bArr4 = zzb;
                                    int length = bArr4.length;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, length + i17);
                                    zzeyVar.zzh(iZzg + 8);
                                    zzeyVar.zzm(bArrCopyOf, length, i17);
                                    listZzj = zzhc.zza(bArrCopyOf);
                                } else if (iZzB3 == 1684425825) {
                                    byte[] bArr5 = new byte[iZzB2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i11] = 97;
                                    bArr5[3] = 67;
                                    zzeyVar.zzh(iZzg + 12);
                                    zzeyVar.zzm(bArr5, 4, iZzB2 - 12);
                                    listZzj = zzgzb.zzj(bArr5);
                                } else if (iZzB3 == 1634492771) {
                                    int i18 = iZzB2 - 12;
                                    byte[] bArr6 = new byte[i18];
                                    zzeyVar.zzh(iZzg + 12);
                                    zzeyVar.zzm(bArr6, 0, i18);
                                    int i19 = zzdr.zza;
                                    zzey zzeyVar2 = new zzey(bArr6);
                                    zzeyVar2.zzh(5);
                                    int iZzs3 = zzeyVar2.zzs();
                                    zzeyVar2.zzh(9);
                                    int iZzs4 = zzeyVar2.zzs();
                                    zzeyVar2.zzh(20);
                                    int[] iArr = {zzeyVar2.zzH(), iZzs4, iZzs3};
                                    int i20 = iArr[0];
                                    int i21 = iArr[1];
                                    int iZzC2 = zzfq.zzC(iZzs3, ByteOrder.LITTLE_ENDIAN);
                                    if (iZzC2 == 0) {
                                        iZzC2 = -1;
                                    }
                                    iRound = i20;
                                    iZzB = iZzB;
                                    str2 = str2;
                                    iZzH = i21;
                                    listZzj = zzgzb.zzj(bArr6);
                                    iZzD = iZzC2;
                                    strQ = str3;
                                } else {
                                    if (iZzB3 == 1767990114) {
                                        zzeyVar.zzh(iZzg + 9);
                                        int iZza = zzhcr.zza(zzeyVar.zzP());
                                        byte[] bArr7 = new byte[iZza];
                                        zzeyVar.zzm(bArr7, 0, iZza);
                                        int i22 = zzdr.zza;
                                        zzey zzeyVar3 = new zzey(bArr7);
                                        String str7 = null;
                                        String str8 = null;
                                        while (zzeyVar3.zzd() > 0 && (str8 == null || str7 == null)) {
                                            int iZzs5 = zzeyVar3.zzs();
                                            int i23 = iZzs5 >> 3;
                                            int i24 = iZzs5 & 2;
                                            int i25 = iZzs5 & 1;
                                            int iZza2 = zzhcr.zza(zzeyVar3.zzP());
                                            byte[] bArr8 = bArr7;
                                            if (i23 > 4 && i23 < 24 && i24 != 0) {
                                                zzeyVar3.zzQ();
                                                zzeyVar3.zzQ();
                                            }
                                            if (i25 != 0) {
                                                zzeyVar3.zzk(zzhcr.zza(zzeyVar3.zzP()));
                                            }
                                            int iZzg3 = zzeyVar3.zzg() + iZza2;
                                            int i26 = iZzB;
                                            if (i23 == 31) {
                                                zzeyVar3.zzk(4);
                                                Object[] objArr = {Integer.valueOf(zzeyVar3.zzs()), Integer.valueOf(zzeyVar3.zzs())};
                                                String str9 = zzfq.zza;
                                                str8 = String.format(Locale.US, "iamf.%03X.%03X", objArr);
                                            } else {
                                                if (i23 == 0) {
                                                    zzeyVar3.zzQ();
                                                    String strZzK = zzeyVar3.zzK(4, StandardCharsets.UTF_8);
                                                    if (strZzK.equals("mp4a")) {
                                                        zzeyVar3.zzQ();
                                                        zzeyVar3.zzk(i11);
                                                        zzet zzetVar = new zzet();
                                                        zzetVar.zza(zzeyVar3);
                                                        int iZzj = zzetVar.zzj(5);
                                                        if (iZzj == 31) {
                                                            iZzj = zzetVar.zzj(6) + 32;
                                                        }
                                                        StringBuilder sb = new StringBuilder(strZzK.length() + 4 + String.valueOf(iZzj).length());
                                                        sb.append(strZzK);
                                                        sb.append(".40.");
                                                        sb.append(iZzj);
                                                        strZzK = sb.toString();
                                                    }
                                                    str7 = strZzK;
                                                }
                                                zzeyVar3.zzh(iZzg3);
                                                str2 = str2;
                                                iZzB = i26;
                                                bArr7 = bArr8;
                                                i11 = 2;
                                            }
                                            str2 = str2;
                                            zzeyVar3.zzh(iZzg3);
                                            str2 = str2;
                                            iZzB = i26;
                                            bArr7 = bArr8;
                                            i11 = 2;
                                        }
                                        byte[] bArr9 = bArr7;
                                        iZzB = iZzB;
                                        str2 = str2;
                                        strQ = (str8 == null || str7 == null) ? null : ij6.q(new StringBuilder(str8.length() + 1 + str7.length()), str8, ".", str7);
                                        listZzj = zzgzb.zzj(bArr9);
                                        iZzD = iZzD;
                                    } else {
                                        iZzB = iZzB;
                                        str2 = str2;
                                        if (iZzB3 == 1885564227) {
                                            zzeyVar.zzh(iZzg + 12);
                                            ByteOrder byteOrder = (zzeyVar.zzs() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int iZzs6 = zzeyVar.zzs();
                                            if (i9 == 1768973165) {
                                                iZzD = zzfq.zzC(iZzs6, byteOrder);
                                            } else {
                                                iZzD = i9 == 1718641517 ? zzfq.zzD(iZzs6, byteOrder) : iZzD;
                                            }
                                            if (iZzD == 0) {
                                                iZzD = -1;
                                            }
                                            if (iZzD != -1) {
                                                strZza = MimeTypes.AUDIO_RAW;
                                            }
                                            strQ = str3;
                                        } else {
                                            iRound = iRound;
                                        }
                                    }
                                    iRound = iRound;
                                }
                                iZzB = iZzB;
                                strQ = str3;
                                iRound = iRound;
                            }
                            iZzD = iZzD;
                            strQ = str3;
                        } else {
                            if (iZzB <= 0) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iZzB).length() + 49);
                                sb2.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                sb2.append(iZzB);
                                throw zzat.zzb(sb2.toString(), null);
                            }
                            iZzD = iZzD;
                            iRound = iZzB;
                            iZzB = iRound;
                            iZzH = i11;
                            strQ = str3;
                        }
                    }
                    iZzB = iZzB;
                    str2 = str2;
                    iRound = iRound;
                    iZzD = iZzD;
                    strQ = str3;
                }
                if (i7 != i8) {
                    zzaluVarZzq = zzq(zzeyVar, i7);
                    strZza = zzaluVarZzq.zza();
                    byte[] bArrZzb = zzaluVarZzq.zzb();
                    if (bArrZzb != null) {
                        if (MimeTypes.AUDIO_VORBIS.equals(strZza)) {
                            int i27 = zzaic.zza;
                            zzey zzeyVar4 = new zzey(bArrZzb);
                            int i28 = 1;
                            zzeyVar4.zzk(1);
                            int i29 = 0;
                            while (zzeyVar4.zzd() > 0 && zzeyVar4.zzn() == 255) {
                                zzeyVar4.zzk(i28);
                                i29 += 255;
                                i28 = 1;
                            }
                            int iZzs7 = zzeyVar4.zzs() + i29;
                            int i30 = 0;
                            while (zzeyVar4.zzd() > 0 && zzeyVar4.zzn() == 255) {
                                zzeyVar4.zzk(1);
                                i30 += 255;
                            }
                            int iZzs8 = zzeyVar4.zzs() + i30;
                            byte[] bArr10 = new byte[iZzs7];
                            int iZzg4 = zzeyVar4.zzg();
                            System.arraycopy(bArrZzb, iZzg4, bArr10, 0, iZzs7);
                            int i31 = iZzg4 + iZzs7 + iZzs8;
                            int length2 = bArrZzb.length - i31;
                            byte[] bArr11 = new byte[length2];
                            System.arraycopy(bArrZzb, i31, bArr11, 0, length2);
                            listZzj = zzgzb.zzk(bArr10, bArr11);
                        } else {
                            if (MimeTypes.AUDIO_AAC.equals(strZza)) {
                                zzafl zzaflVarZza = zzafm.zza(bArrZzb);
                                iRound = zzaflVarZza.zza;
                                iZzH = zzaflVarZza.zzb;
                                strQ = zzaflVarZza.zzc;
                            } else {
                                strQ = str3;
                            }
                            listZzj = zzgzb.zzj(bArrZzb);
                        }
                        iZzD = iZzD;
                    }
                    strQ = str3;
                    iZzD = iZzD;
                } else {
                    iZzD = iZzD;
                    strQ = str3;
                }
            }
            iZzg += iZzB2;
            iZzD = iZzD;
            str2 = str2;
            iZzB = iZzB;
            i11 = 2;
            i10 = i4;
        }
        String str10 = strQ;
        if (zzalzVar.zzb != null || strZza == null) {
            return;
        }
        zzt zztVar2 = new zzt();
        zztVar2.zzb(i5);
        zztVar2.zzo(strZza);
        zztVar2.zzk(str10);
        zztVar2.zzH(iZzH);
        zztVar2.zzJ(iRound);
        zztVar2.zzK(iZzD);
        zztVar2.zzr(listZzj);
        zztVar2.zzs(zzqVarZzb);
        zztVar2.zze(str);
        if (zzaluVarZzq != null) {
            zztVar2.zzi(zzhcr.zzb(zzaluVarZzq.zzc()));
            zztVar2.zzj(zzhcr.zzb(zzaluVarZzq.zzd()));
        } else if (zzalsVarZzr != null) {
            zztVar2.zzi(zzhcr.zzb(zzalsVarZzr.zza()));
            zztVar2.zzj(zzhcr.zzb(zzalsVarZzr.zzb()));
        }
        zzalzVar.zzb = zztVar2.zzQ();
    }

    private static zzalu zzq(zzey zzeyVar, int i2) {
        zzeyVar.zzh(i2 + 12);
        zzeyVar.zzk(1);
        zzt(zzeyVar);
        zzeyVar.zzk(2);
        int iZzs = zzeyVar.zzs();
        if ((iZzs & 128) != 0) {
            zzeyVar.zzk(2);
        }
        if ((iZzs & 64) != 0) {
            zzeyVar.zzk(zzeyVar.zzs());
        }
        if ((iZzs & 32) != 0) {
            zzeyVar.zzk(2);
        }
        zzeyVar.zzk(1);
        zzt(zzeyVar);
        String strZze = zzas.zze(zzeyVar.zzs());
        if (MimeTypes.AUDIO_MPEG.equals(strZze) || MimeTypes.AUDIO_DTS.equals(strZze) || MimeTypes.AUDIO_DTS_HD.equals(strZze)) {
            return new zzalu(strZze, null, -1L, -1L);
        }
        zzeyVar.zzk(4);
        long jZzz = zzeyVar.zzz();
        long jZzz2 = zzeyVar.zzz();
        zzeyVar.zzk(1);
        int iZzt = zzt(zzeyVar);
        long j = jZzz2;
        byte[] bArr = new byte[iZzt];
        zzeyVar.zzm(bArr, 0, iZzt);
        if (j <= 0) {
            j = -1;
        }
        return new zzalu(strZze, bArr, j, jZzz > 0 ? jZzz : -1L);
    }

    private static zzals zzr(zzey zzeyVar, int i2) {
        zzeyVar.zzh(i2 + 8);
        zzeyVar.zzk(4);
        return new zzals(zzeyVar.zzz(), zzeyVar.zzz());
    }

    @Nullable
    private static Pair zzs(zzey zzeyVar, int i2, int i3) throws zzat {
        zzanf zzanfVar;
        Pair pairCreate;
        int i4;
        int i5;
        int iZzg = zzeyVar.zzg();
        while (iZzg - i2 < i3) {
            zzeyVar.zzh(iZzg);
            int iZzB = zzeyVar.zzB();
            zzags.zza(iZzB > 0, "childAtomSize must be positive");
            if (zzeyVar.zzB() == 1936289382) {
                int i6 = iZzg + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strZzK = null;
                while (i6 - iZzg < iZzB) {
                    zzeyVar.zzh(i6);
                    int iZzB2 = zzeyVar.zzB();
                    int iZzB3 = zzeyVar.zzB();
                    if (iZzB3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzeyVar.zzB());
                    } else if (iZzB3 == 1935894637) {
                        zzeyVar.zzk(4);
                        strZzK = zzeyVar.zzK(4, StandardCharsets.UTF_8);
                    } else if (iZzB3 == 1935894633) {
                        i8 = i6;
                        i7 = iZzB2;
                    }
                    i6 += iZzB2;
                }
                byte[] bArr = null;
                if (C.CENC_TYPE_cenc.equals(strZzK) || C.CENC_TYPE_cbc1.equals(strZzK) || C.CENC_TYPE_cens.equals(strZzK) || C.CENC_TYPE_cbcs.equals(strZzK)) {
                    zzags.zza(numValueOf != null, "frma atom is mandatory");
                    zzags.zza(i8 != -1, "schi atom is mandatory");
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            zzanfVar = null;
                            break;
                        }
                        zzeyVar.zzh(i9);
                        int iZzB4 = zzeyVar.zzB();
                        if (zzeyVar.zzB() == 1952804451) {
                            int iZzB5 = zzeyVar.zzB() >> 24;
                            zzeyVar.zzk(1);
                            if ((iZzB5 & 255) == 0) {
                                zzeyVar.zzk(1);
                                i5 = 0;
                                i4 = 0;
                            } else {
                                int iZzs = zzeyVar.zzs();
                                i4 = iZzs & 15;
                                i5 = (iZzs & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z = zzeyVar.zzs() == 1;
                            int iZzs2 = zzeyVar.zzs();
                            byte[] bArr2 = new byte[16];
                            zzeyVar.zzm(bArr2, 0, 16);
                            if (z && iZzs2 == 0) {
                                int iZzs3 = zzeyVar.zzs();
                                byte[] bArr3 = new byte[iZzs3];
                                zzeyVar.zzm(bArr3, 0, iZzs3);
                                bArr = bArr3;
                            }
                            zzanfVar = new zzanf(z, strZzK, iZzs2, bArr2, i5, i4, bArr);
                            break;
                        }
                        i9 += iZzB4;
                    }
                    zzags.zza(zzanfVar != null, "tenc atom is mandatory");
                    String str = zzfq.zza;
                    pairCreate = Pair.create(numValueOf, zzanfVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzg += iZzB;
        }
        return null;
    }

    private static int zzt(zzey zzeyVar) {
        int iZzs = zzeyVar.zzs();
        int i2 = iZzs & 127;
        while ((iZzs & 128) == 128) {
            iZzs = zzeyVar.zzs();
            i2 = (i2 << 7) | (iZzs & 127);
        }
        return i2;
    }
}
