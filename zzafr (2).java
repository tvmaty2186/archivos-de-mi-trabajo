package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzafr {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, VttCssStyle.STYLE_HAS_SHADOW_WIDTH};

    /* JADX WARN: Code duplicated, block: B:147:0x020c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:156:0x0226  */
    /* JADX WARN: Code duplicated, block: B:158:0x023a A[LOOP:2: B:157:0x0238->B:158:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:163:0x0252  */
    /* JADX WARN: Code duplicated, block: B:165:0x025c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0261  */
    /* JADX WARN: Code duplicated, block: B:170:0x026c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0272  */
    /* JADX WARN: Code duplicated, block: B:179:0x029e  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:183:0x02af  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:188:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:190:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:205:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:217:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:221:0x0300  */
    /* JADX WARN: Code duplicated, block: B:223:0x0303  */
    /* JADX WARN: Code duplicated, block: B:225:0x0306  */
    /* JADX WARN: Code duplicated, block: B:227:0x032d  */
    /* JADX WARN: Code duplicated, block: B:228:0x032f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0332  */
    /* JADX WARN: Code duplicated, block: B:230:0x0334  */
    /* JADX WARN: Code duplicated, block: B:231:0x0336  */
    /* JADX WARN: Code duplicated, block: B:233:0x033a  */
    /* JADX WARN: Code duplicated, block: B:235:0x037f  */
    public static zzv zza(zzey zzeyVar, String str, @Nullable String str2, @Nullable zzq zzqVar) throws zzat {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        boolean zZzi;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int i12;
        boolean z2;
        int i13;
        int i14;
        int i15;
        int i16;
        int iZzc;
        int iZzj4;
        int i17;
        zzet zzetVar = new zzet();
        zzetVar.zza(zzeyVar);
        int iZzc2 = zzetVar.zzc();
        int iZzj5 = zzetVar.zzj(3);
        if (iZzj5 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzj5).length() + 30);
            sb.append("Unsupported AC-4 DSI version: ");
            sb.append(iZzj5);
            throw zzat.zzc(sb.toString());
        }
        int iZzj6 = zzetVar.zzj(7);
        int i18 = true != zzetVar.zzi() ? 44100 : 48000;
        zzetVar.zzh(4);
        int iZzj7 = zzetVar.zzj(9);
        if (iZzj6 > 1) {
            if (iZzj5 == 0) {
                throw zzat.zzc("Invalid AC-4 DSI version: 0");
            }
            if (zzetVar.zzi()) {
                zzetVar.zzh(16);
                if (zzetVar.zzi()) {
                    zzetVar.zzh(128);
                }
            }
        }
        if (iZzj5 == 1) {
            if (!zzg(zzetVar)) {
                throw zzat.zzc("Invalid AC-4 DSI bitrate.");
            }
            zzetVar.zzm();
        }
        zzafp zzafpVar = new zzafp(null);
        int i19 = 0;
        while (true) {
            if (i19 < iZzj7) {
                if (iZzj5 == 0) {
                    zZzi = zzetVar.zzi();
                    iZzj = zzetVar.zzj(5);
                    iZzj2 = zzetVar.zzj(5);
                    iZzj3 = 0;
                    i12 = 0;
                    z2 = false;
                } else {
                    int iZzj8 = zzetVar.zzj(8);
                    iZzj3 = zzetVar.zzj(8);
                    if (iZzj3 == 255) {
                        iZzj3 = zzetVar.zzj(16) + 255;
                    }
                    if (iZzj8 > 2) {
                        zzetVar.zzh(iZzj3 * 8);
                        i19++;
                    } else {
                        int iZzc3 = (iZzc2 - zzetVar.zzc()) / 8;
                        iZzj = zzetVar.zzj(5);
                        iZzj2 = iZzj8;
                        z2 = iZzj == 31;
                        i12 = iZzc3;
                        zZzi = false;
                    }
                }
                zzafpVar.zzf = iZzj2;
                if (zZzi || z2 || iZzj != 6) {
                    zzafpVar.zzg = zzetVar.zzj(3);
                    if (zzetVar.zzi()) {
                        zzetVar.zzh(5);
                    }
                    zzetVar.zzh(2);
                    if (iZzj5 == 1) {
                        if (iZzj2 != 1) {
                            if (iZzj2 == 2) {
                                iZzj2 = 2;
                                zzetVar.zzh(2);
                            }
                            if (iZzj2 <= 0) {
                                i2 = 8;
                                i3 = 5;
                            } else {
                                if (!zzetVar.zzi() && !zzg(zzetVar)) {
                                    throw zzat.zzc("Can't parse bitrate DSI.");
                                }
                                if (zzetVar.zzi()) {
                                    zzetVar.zzm();
                                    zzetVar.zzo(zzetVar.zzj(16));
                                    i3 = 5;
                                    iZzj4 = zzetVar.zzj(5);
                                    for (i17 = 0; i17 < iZzj4; i17++) {
                                        zzetVar.zzh(3);
                                        zzetVar.zzh(8);
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = 8;
                                    i3 = 5;
                                }
                            }
                            zzetVar.zzm();
                            if (iZzj5 == 1) {
                                iZzc = ((i13 - zzetVar.zzc()) / i2) - i12;
                                if (iZzj3 < iZzc) {
                                    throw zzat.zzc("pres_bytes is smaller than presentation bytes read.");
                                }
                                zzetVar.zzo(iZzj3 - iZzc);
                            }
                            if (zzafpVar.zza) {
                                i5 = -1;
                                if (zzafpVar.zzb == -1) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i19).length() + 45);
                                    sb2.append("Can't determine channel mode of presentation ");
                                    sb2.append(i19);
                                    throw zzat.zzc(sb2.toString());
                                }
                            }
                            if (zzafpVar.zza) {
                                i10 = zzafpVar.zzb;
                                z = zzafpVar.zzd;
                                i11 = zzafpVar.zze;
                                switch (i10) {
                                    case 0:
                                        i5 = 1;
                                        break;
                                    case 1:
                                        i5 = 2;
                                        break;
                                    case 2:
                                        i5 = 3;
                                        break;
                                    case 3:
                                        i5 = i3;
                                        break;
                                    case 4:
                                        i5 = 6;
                                        break;
                                    case 5:
                                    case 7:
                                    case 9:
                                        i5 = i4;
                                        break;
                                    case 6:
                                    case 8:
                                    case 10:
                                        i5 = i2;
                                        break;
                                    case 11:
                                        i5 = 11;
                                        break;
                                    case 12:
                                        i5 = 12;
                                        break;
                                    case 13:
                                        i5 = 13;
                                        break;
                                    case 14:
                                        i5 = 14;
                                        break;
                                    case 15:
                                        i5 = 24;
                                        break;
                                }
                                if (i10 != 11 || i10 == 12 || i10 == 13 || i10 == 14) {
                                    if (!z) {
                                        i5 -= 2;
                                    }
                                    i9 = i5;
                                    if (i11 == 0) {
                                        i9 -= 4;
                                    } else if (i11 == 1) {
                                        i9 -= 2;
                                    }
                                } else {
                                    i9 = i5;
                                }
                            } else {
                                i6 = zzafpVar.zzc;
                                i7 = zzafpVar.zzg;
                                if (i6 > 0) {
                                    i9 = i6 + 1;
                                    if (i7 == 4 && i9 == 17) {
                                        i9 = 21;
                                    }
                                } else {
                                    if (i7 != 0) {
                                        i8 = 2;
                                    } else if (i7 != 1) {
                                        i8 = 2;
                                        if (i7 != 2) {
                                            i9 = i2;
                                        } else if (i7 != 3) {
                                            i9 = 10;
                                        } else if (i7 != 4) {
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(i7).length() + 33);
                                            sb3.append("AC-4 level ");
                                            sb3.append(i7);
                                            sb3.append(" has not been defined.");
                                            zzeh.zzc("Ac4Util", sb3.toString());
                                        } else {
                                            i9 = 12;
                                        }
                                    } else {
                                        i9 = 6;
                                    }
                                    i9 = i8;
                                }
                            }
                            if (i9 > 0) {
                                throw zzat.zzc("Cannot determine channel count of presentation.");
                            }
                            Object[] objArr = {Integer.valueOf(iZzj6), Integer.valueOf(zzafpVar.zzf), Integer.valueOf(zzafpVar.zzg)};
                            String str3 = zzfq.zza;
                            String str4 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                            zzt zztVar = new zzt();
                            zztVar.zza(str);
                            zztVar.zzo("audio/ac4");
                            zztVar.zzH(i9);
                            zztVar.zzJ(i18);
                            zztVar.zzs(zzqVar);
                            zztVar.zze(str2);
                            zztVar.zzk(str4);
                            return zztVar.zzQ();
                        }
                        zzetVar.zzh(2);
                    }
                    zzetVar.zzh(5);
                    zzetVar.zzh(10);
                    if (iZzj5 == 1) {
                        if (iZzj2 > 0) {
                            zzafpVar.zza = zzetVar.zzi();
                        }
                        if (zzafpVar.zza) {
                            if (iZzj2 != 1) {
                                i14 = 2;
                                if (iZzj2 == 2) {
                                    i16 = 2;
                                } else {
                                    i13 = iZzc2;
                                    i16 = iZzj2;
                                }
                                zzetVar.zzh(24);
                                i15 = 1;
                            } else {
                                i16 = 1;
                            }
                            i13 = iZzc2;
                            int iZzj9 = zzetVar.zzj(5);
                            if (iZzj9 >= 0 && iZzj9 <= 15) {
                                zzafpVar.zzb = iZzj9;
                            }
                            if (iZzj9 < 11 || iZzj9 > 14) {
                                i14 = 2;
                            } else {
                                zzafpVar.zzd = zzetVar.zzi();
                                i14 = 2;
                                zzafpVar.zze = zzetVar.zzj(2);
                            }
                            zzetVar.zzh(24);
                            i15 = 1;
                        } else {
                            i13 = iZzc2;
                            i14 = 2;
                            i15 = 1;
                            i16 = iZzj2;
                        }
                        if (iZzj2 == i15 || iZzj2 == i14) {
                            if (zzetVar.zzi() && zzetVar.zzi()) {
                                zzetVar.zzh(i14);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzg();
                                int i20 = 8;
                                int iZzj10 = zzetVar.zzj(8);
                                int i21 = 0;
                                while (i21 < iZzj10) {
                                    zzetVar.zzh(i20);
                                    i21++;
                                    i20 = 8;
                                }
                            }
                        }
                        iZzj2 = i16;
                    } else {
                        i13 = iZzc2;
                    }
                    if (!zZzi && !z2) {
                        zzetVar.zzg();
                        if (iZzj == 0 || iZzj == 1 || iZzj == 2) {
                            if (iZzj2 == 0) {
                                for (int i22 = 0; i22 < 2; i22++) {
                                    zzd(zzetVar, zzafpVar);
                                }
                                iZzj2 = 0;
                            } else {
                                for (int i23 = 0; i23 < 2; i23++) {
                                    zze(zzetVar, zzafpVar);
                                }
                            }
                        } else if (iZzj == 3 || iZzj == 4) {
                            if (iZzj2 == 0) {
                                for (int i24 = 0; i24 < 3; i24++) {
                                    zzd(zzetVar, zzafpVar);
                                }
                                iZzj2 = 0;
                            } else {
                                for (int i25 = 0; i25 < 3; i25++) {
                                    zze(zzetVar, zzafpVar);
                                }
                            }
                        } else if (iZzj != 5) {
                            int iZzj11 = zzetVar.zzj(7);
                            for (int i26 = 0; i26 < iZzj11; i26++) {
                                zzetVar.zzh(8);
                            }
                        } else if (iZzj2 == 0) {
                            zzd(zzetVar, zzafpVar);
                            iZzj2 = 0;
                        } else {
                            int iZzj12 = zzetVar.zzj(3);
                            for (int i27 = 0; i27 < iZzj12 + 2; i27++) {
                                zze(zzetVar, zzafpVar);
                            }
                        }
                    } else if (iZzj2 == 0) {
                        zzd(zzetVar, zzafpVar);
                        iZzj2 = 0;
                    } else {
                        zze(zzetVar, zzafpVar);
                    }
                    zzetVar.zzg();
                    if (!zzetVar.zzi()) {
                        i4 = 7;
                    }
                    if (iZzj2 <= 0) {
                        i2 = 8;
                        i3 = 5;
                    } else {
                        if (!zzetVar.zzi()) {
                        }
                        if (zzetVar.zzi()) {
                            zzetVar.zzm();
                            zzetVar.zzo(zzetVar.zzj(16));
                            i3 = 5;
                            iZzj4 = zzetVar.zzj(5);
                            while (i17 < iZzj4) {
                                zzetVar.zzh(3);
                                zzetVar.zzh(8);
                            }
                            i2 = 8;
                        } else {
                            i2 = 8;
                            i3 = 5;
                        }
                    }
                    zzetVar.zzm();
                    if (iZzj5 == 1) {
                        iZzc = ((i13 - zzetVar.zzc()) / i2) - i12;
                        if (iZzj3 < iZzc) {
                            throw zzat.zzc("pres_bytes is smaller than presentation bytes read.");
                        }
                        zzetVar.zzo(iZzj3 - iZzc);
                    }
                    if (zzafpVar.zza) {
                        i5 = -1;
                        if (zzafpVar.zzb == -1) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i19).length() + 45);
                            sb4.append("Can't determine channel mode of presentation ");
                            sb4.append(i19);
                            throw zzat.zzc(sb4.toString());
                        }
                    }
                    if (zzafpVar.zza) {
                        i10 = zzafpVar.zzb;
                        z = zzafpVar.zzd;
                        i11 = zzafpVar.zze;
                        switch (i10) {
                            case 0:
                                i5 = 1;
                                break;
                            case 1:
                                i5 = 2;
                                break;
                            case 2:
                                i5 = 3;
                                break;
                            case 3:
                                i5 = i3;
                                break;
                            case 4:
                                i5 = 6;
                                break;
                            case 5:
                            case 7:
                            case 9:
                                i5 = i4;
                                break;
                            case 6:
                            case 8:
                            case 10:
                                i5 = i2;
                                break;
                            case 11:
                                i5 = 11;
                                break;
                            case 12:
                                i5 = 12;
                                break;
                            case 13:
                                i5 = 13;
                                break;
                            case 14:
                                i5 = 14;
                                break;
                            case 15:
                                i5 = 24;
                                break;
                        }
                        if (i10 != 11) {
                            if (!z) {
                                i5 -= 2;
                            }
                            i9 = i5;
                            if (i11 == 0) {
                                i9 -= 4;
                            } else if (i11 == 1) {
                                i9 -= 2;
                            }
                        } else {
                            if (!z) {
                                i5 -= 2;
                            }
                            i9 = i5;
                            if (i11 == 0) {
                                i9 -= 4;
                            } else if (i11 == 1) {
                                i9 -= 2;
                            }
                        }
                    } else {
                        i6 = zzafpVar.zzc;
                        i7 = zzafpVar.zzg;
                        if (i6 > 0) {
                            i9 = i6 + 1;
                            if (i7 == 4) {
                                i9 = 21;
                            }
                        } else {
                            if (i7 != 0) {
                                i8 = 2;
                            } else if (i7 != 1) {
                                i8 = 2;
                                if (i7 != 2) {
                                    i9 = i2;
                                } else if (i7 != 3) {
                                    i9 = 10;
                                } else if (i7 != 4) {
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(i7).length() + 33);
                                    sb5.append("AC-4 level ");
                                    sb5.append(i7);
                                    sb5.append(" has not been defined.");
                                    zzeh.zzc("Ac4Util", sb5.toString());
                                } else {
                                    i9 = 12;
                                }
                            } else {
                                i9 = 6;
                            }
                            i9 = i8;
                        }
                    }
                    if (i9 > 0) {
                        throw zzat.zzc("Cannot determine channel count of presentation.");
                    }
                    Object[] objArr2 = {Integer.valueOf(iZzj6), Integer.valueOf(zzafpVar.zzf), Integer.valueOf(zzafpVar.zzg)};
                    String str5 = zzfq.zza;
                    String str6 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr2);
                    zzt zztVar2 = new zzt();
                    zztVar2.zza(str);
                    zztVar2.zzo("audio/ac4");
                    zztVar2.zzH(i9);
                    zztVar2.zzJ(i18);
                    zztVar2.zzs(zzqVar);
                    zztVar2.zze(str2);
                    zztVar2.zzk(str6);
                    return zztVar2.zzQ();
                }
                i13 = iZzc2;
                i4 = 7;
                int iZzj13 = zzetVar.zzj(7);
                for (int i28 = 0; i28 < iZzj13; i28++) {
                    zzetVar.zzh(15);
                }
                if (iZzj2 <= 0) {
                    i2 = 8;
                    i3 = 5;
                } else {
                    if (!zzetVar.zzi()) {
                    }
                    if (zzetVar.zzi()) {
                        zzetVar.zzm();
                        zzetVar.zzo(zzetVar.zzj(16));
                        i3 = 5;
                        iZzj4 = zzetVar.zzj(5);
                        while (i17 < iZzj4) {
                            zzetVar.zzh(3);
                            zzetVar.zzh(8);
                        }
                        i2 = 8;
                    } else {
                        i2 = 8;
                        i3 = 5;
                    }
                }
                zzetVar.zzm();
                if (iZzj5 == 1) {
                    iZzc = ((i13 - zzetVar.zzc()) / i2) - i12;
                    if (iZzj3 < iZzc) {
                        throw zzat.zzc("pres_bytes is smaller than presentation bytes read.");
                    }
                    zzetVar.zzo(iZzj3 - iZzc);
                }
                if (zzafpVar.zza) {
                    i5 = -1;
                    if (zzafpVar.zzb == -1) {
                        StringBuilder sb6 = new StringBuilder(String.valueOf(i19).length() + 45);
                        sb6.append("Can't determine channel mode of presentation ");
                        sb6.append(i19);
                        throw zzat.zzc(sb6.toString());
                    }
                }
                if (zzafpVar.zza) {
                    i10 = zzafpVar.zzb;
                    z = zzafpVar.zzd;
                    i11 = zzafpVar.zze;
                    switch (i10) {
                        case 0:
                            i5 = 1;
                            break;
                        case 1:
                            i5 = 2;
                            break;
                        case 2:
                            i5 = 3;
                            break;
                        case 3:
                            i5 = i3;
                            break;
                        case 4:
                            i5 = 6;
                            break;
                        case 5:
                        case 7:
                        case 9:
                            i5 = i4;
                            break;
                        case 6:
                        case 8:
                        case 10:
                            i5 = i2;
                            break;
                        case 11:
                            i5 = 11;
                            break;
                        case 12:
                            i5 = 12;
                            break;
                        case 13:
                            i5 = 13;
                            break;
                        case 14:
                            i5 = 14;
                            break;
                        case 15:
                            i5 = 24;
                            break;
                    }
                    if (i10 != 11) {
                        if (!z) {
                            i5 -= 2;
                        }
                        i9 = i5;
                        if (i11 == 0) {
                            i9 -= 4;
                        } else if (i11 == 1) {
                            i9 -= 2;
                        }
                    } else {
                        if (!z) {
                            i5 -= 2;
                        }
                        i9 = i5;
                        if (i11 == 0) {
                            i9 -= 4;
                        } else if (i11 == 1) {
                            i9 -= 2;
                        }
                    }
                } else {
                    i6 = zzafpVar.zzc;
                    i7 = zzafpVar.zzg;
                    if (i6 > 0) {
                        i9 = i6 + 1;
                        if (i7 == 4) {
                            i9 = 21;
                        }
                    } else {
                        if (i7 != 0) {
                            i8 = 2;
                        } else if (i7 != 1) {
                            i8 = 2;
                            if (i7 != 2) {
                                i9 = i2;
                            } else if (i7 != 3) {
                                i9 = 10;
                            } else if (i7 != 4) {
                                StringBuilder sb7 = new StringBuilder(String.valueOf(i7).length() + 33);
                                sb7.append("AC-4 level ");
                                sb7.append(i7);
                                sb7.append(" has not been defined.");
                                zzeh.zzc("Ac4Util", sb7.toString());
                            } else {
                                i9 = 12;
                            }
                        } else {
                            i9 = 6;
                        }
                        i9 = i8;
                    }
                }
                if (i9 > 0) {
                    throw zzat.zzc("Cannot determine channel count of presentation.");
                }
                Object[] objArr3 = {Integer.valueOf(iZzj6), Integer.valueOf(zzafpVar.zzf), Integer.valueOf(zzafpVar.zzg)};
                String str7 = zzfq.zza;
                String str8 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                zzt zztVar3 = new zzt();
                zztVar3.zza(str);
                zztVar3.zzo("audio/ac4");
                zztVar3.zzH(i9);
                zztVar3.zzJ(i18);
                zztVar3.zzs(zzqVar);
                zztVar3.zze(str2);
                zztVar3.zzk(str8);
                return zztVar3.zzQ();
            }
            i2 = 8;
            i3 = 5;
            i4 = 7;
            i5 = -1;
            if (zzafpVar.zza) {
                i10 = zzafpVar.zzb;
                z = zzafpVar.zzd;
                i11 = zzafpVar.zze;
                switch (i10) {
                    case 0:
                        i5 = 1;
                        break;
                    case 1:
                        i5 = 2;
                        break;
                    case 2:
                        i5 = 3;
                        break;
                    case 3:
                        i5 = i3;
                        break;
                    case 4:
                        i5 = 6;
                        break;
                    case 5:
                    case 7:
                    case 9:
                        i5 = i4;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        i5 = i2;
                        break;
                    case 11:
                        i5 = 11;
                        break;
                    case 12:
                        i5 = 12;
                        break;
                    case 13:
                        i5 = 13;
                        break;
                    case 14:
                        i5 = 14;
                        break;
                    case 15:
                        i5 = 24;
                        break;
                }
                if (i10 != 11) {
                    if (!z) {
                        i5 -= 2;
                    }
                    i9 = i5;
                    if (i11 == 0) {
                        i9 -= 4;
                    } else if (i11 == 1) {
                        i9 -= 2;
                    }
                } else {
                    if (!z) {
                        i5 -= 2;
                    }
                    i9 = i5;
                    if (i11 == 0) {
                        i9 -= 4;
                    } else if (i11 == 1) {
                        i9 -= 2;
                    }
                }
            } else {
                i6 = zzafpVar.zzc;
                i7 = zzafpVar.zzg;
                if (i6 > 0) {
                    i9 = i6 + 1;
                    if (i7 == 4) {
                        i9 = 21;
                    }
                } else {
                    if (i7 != 0) {
                        i8 = 2;
                    } else if (i7 != 1) {
                        i8 = 2;
                        if (i7 != 2) {
                            i9 = i2;
                        } else if (i7 != 3) {
                            i9 = 10;
                        } else if (i7 != 4) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(i7).length() + 33);
                            sb8.append("AC-4 level ");
                            sb8.append(i7);
                            sb8.append(" has not been defined.");
                            zzeh.zzc("Ac4Util", sb8.toString());
                        } else {
                            i9 = 12;
                        }
                    } else {
                        i9 = 6;
                    }
                    i9 = i8;
                }
            }
            if (i9 > 0) {
                throw zzat.zzc("Cannot determine channel count of presentation.");
            }
            Object[] objArr4 = {Integer.valueOf(iZzj6), Integer.valueOf(zzafpVar.zzf), Integer.valueOf(zzafpVar.zzg)};
            String str9 = zzfq.zza;
            String str10 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr4);
            zzt zztVar4 = new zzt();
            zztVar4.zza(str);
            zztVar4.zzo("audio/ac4");
            zztVar4.zzH(i9);
            zztVar4.zzJ(i18);
            zztVar4.zzs(zzqVar);
            zztVar4.zze(str2);
            zztVar4.zzk(str10);
            return zztVar4.zzQ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    public static zzafq zzb(zzet zzetVar) {
        int i2;
        int iZzj;
        int iZzj2 = zzetVar.zzj(16);
        int iZzj3 = zzetVar.zzj(16);
        if (iZzj3 == 65535) {
            iZzj3 = zzetVar.zzj(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i3 = iZzj3 + i2;
        if (iZzj2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iZzj4 = zzetVar.zzj(2);
        int i5 = 0;
        if (iZzj4 == 3) {
            int i6 = 0;
            while (true) {
                iZzj = zzetVar.zzj(2) + i6;
                if (!zzetVar.zzi()) {
                    break;
                }
                i6 = (iZzj + 1) << 2;
            }
            iZzj4 = iZzj + 3;
        }
        int i7 = iZzj4;
        int iZzj5 = zzetVar.zzj(10);
        if (zzetVar.zzi() && zzetVar.zzj(3) > 0) {
            zzetVar.zzh(2);
        }
        int i8 = 48000;
        if (true != zzetVar.zzi()) {
            i8 = 44100;
        }
        int iZzj6 = zzetVar.zzj(4);
        if (i8 == 44100 && iZzj6 == 13) {
            i5 = zzb[13];
        } else if (i8 == 48000 && iZzj6 < 14) {
            i5 = zzb[iZzj6];
            int i9 = iZzj5 % 5;
            if (i9 == 1) {
                if (iZzj6 != 3 || iZzj6 == 8) {
                    i5++;
                }
            } else if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 == 4 && (iZzj6 == 3 || iZzj6 == 8 || iZzj6 == 11)) {
                        i5++;
                    }
                } else if (iZzj6 != 3) {
                    i5++;
                } else {
                    i5++;
                }
            } else if (iZzj6 == 8 || iZzj6 == 11) {
                i5++;
            }
        }
        return new zzafq(i7, 2, i8, i4, i5, null);
    }

    public static void zzc(int i2, zzey zzeyVar) {
        zzeyVar.zza(7);
        byte[] bArrZzi = zzeyVar.zzi();
        bArrZzi[0] = -84;
        bArrZzi[1] = 64;
        bArrZzi[2] = -1;
        bArrZzi[3] = -1;
        bArrZzi[4] = (byte) ((i2 >> 16) & 255);
        bArrZzi[5] = (byte) ((i2 >> 8) & 255);
        bArrZzi[6] = (byte) (i2 & 255);
    }

    private static void zzd(zzet zzetVar, zzafp zzafpVar) throws zzat {
        int iZzj = zzetVar.zzj(5);
        zzetVar.zzh(2);
        if (zzetVar.zzi()) {
            zzetVar.zzh(5);
        }
        if (iZzj >= 7 && iZzj <= 10) {
            zzetVar.zzg();
        }
        if (zzetVar.zzi()) {
            int iZzj2 = zzetVar.zzj(3);
            if (zzafpVar.zzb == -1 && iZzj >= 0 && iZzj <= 15 && (iZzj2 == 0 || iZzj2 == 1)) {
                zzafpVar.zzb = iZzj;
            }
            if (zzetVar.zzi()) {
                zzf(zzetVar);
            }
        }
    }

    private static void zze(zzet zzetVar, zzafp zzafpVar) throws zzat {
        zzetVar.zzh(2);
        boolean zZzi = zzetVar.zzi();
        int iZzj = zzetVar.zzj(8);
        for (int i2 = 0; i2 < iZzj; i2++) {
            zzetVar.zzh(2);
            if (zzetVar.zzi()) {
                zzetVar.zzh(5);
            }
            if (zZzi) {
                zzetVar.zzh(24);
            } else {
                if (zzetVar.zzi()) {
                    if (!zzetVar.zzi()) {
                        zzetVar.zzh(4);
                    }
                    zzafpVar.zzc = zzetVar.zzj(6) + 1;
                }
                zzetVar.zzh(4);
            }
        }
        if (zzetVar.zzi()) {
            zzetVar.zzh(3);
            if (zzetVar.zzi()) {
                zzf(zzetVar);
            }
        }
    }

    private static void zzf(zzet zzetVar) throws zzat {
        int iZzj = zzetVar.zzj(6);
        if (iZzj < 2 || iZzj > 42) {
            throw zzat.zzc(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iZzj)));
        }
        zzetVar.zzh(iZzj * 8);
    }

    private static boolean zzg(zzet zzetVar) {
        if (zzetVar.zzc() < 66) {
            return false;
        }
        zzetVar.zzh(66);
        return true;
    }
}
