package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class nc6 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            int i2 = 26;
            if (jya.a < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((yb6) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(yb6.i("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false));
            }
            Collections.sort(arrayList, new si1(new my5(i2), 2));
        }
        if (jya.a >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((yb6) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((yb6) arrayList.remove(0));
    }

    public static String b(b bVar) {
        Pair pairD;
        String str = bVar.n;
        String str2 = bVar.n;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if ("video/dolby-vision".equals(str2) && (pairD = d(bVar)) != null) {
            int iIntValue = ((Integer) pairD.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(MimeTypes.AUDIO_AC3) && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01da  */
    /* JADX WARN: Code duplicated, block: B:121:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:137:0x0202  */
    /* JADX WARN: Code duplicated, block: B:140:0x020a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0211  */
    /* JADX WARN: Code duplicated, block: B:144:0x0216  */
    /* JADX WARN: Code duplicated, block: B:145:0x021b  */
    /* JADX WARN: Code duplicated, block: B:146:0x021e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0221  */
    /* JADX WARN: Code duplicated, block: B:148:0x0224  */
    /* JADX WARN: Code duplicated, block: B:149:0x0227  */
    /* JADX WARN: Code duplicated, block: B:150:0x022a  */
    /* JADX WARN: Code duplicated, block: B:151:0x022d  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0231  */
    /* JADX WARN: Code duplicated, block: B:154:0x0234  */
    /* JADX WARN: Code duplicated, block: B:156:0x0238  */
    /* JADX WARN: Code duplicated, block: B:158:0x024a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0262  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:85:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x017b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0182  */
    /* JADX WARN: Code duplicated, block: B:89:0x0185  */
    /* JADX WARN: Code duplicated, block: B:92:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0192  */
    /* JADX WARN: Code duplicated, block: B:96:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:0x019f  */
    /* JADX WARN: Instruction removed from duplicated block: B:156:0x0238, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0161, please report this as an issue */
    public static Pair d(b bVar) {
        byte b;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        byte b2;
        Integer num2;
        String str;
        byte[] bArr = wb1.a;
        Integer numValueOf = 1;
        String str2 = bVar.k;
        pd1 pd1Var = bVar.B;
        if (str2 == null) {
            return null;
        }
        String[] strArrSplit = str2.split("\\.");
        int i10 = 16;
        if (!"video/dolby-vision".equals(bVar.n)) {
            String str3 = strArrSplit[0];
            str3.getClass();
            switch (str3) {
                case "av01":
                    b = 0;
                    break;
                case "avc1":
                    b = 1;
                    break;
                case "avc2":
                    b = 2;
                    break;
                case "hev1":
                    b = 3;
                    break;
                case "hvc1":
                    b = 4;
                    break;
                case "mp4a":
                    b = 5;
                    break;
                case "s263":
                    b = 6;
                    break;
                case "vp09":
                    b = 7;
                    break;
                default:
                    b = -1;
                    break;
            }
            int i11 = 16384;
            switch (b) {
                case 0:
                    if (strArrSplit.length < 4) {
                        te6.J0("Ignoring malformed AV1 codec string: ".concat(str2));
                        return null;
                    }
                    try {
                        int i12 = Integer.parseInt(strArrSplit[1]);
                        int i13 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i14 = Integer.parseInt(strArrSplit[3]);
                        if (i12 != 0) {
                            ij6.t(i12, "Unknown AV1 profile: ");
                            return null;
                        }
                        if (i14 != 8 && i14 != 10) {
                            ij6.t(i14, "Unknown AV1 bit depth: ");
                            return null;
                        }
                        int i15 = i14 == 8 ? 1 : (pd1Var == null || !(pd1Var.d != null || (i2 = pd1Var.c) == 7 || i2 == 6)) ? 2 : 4096;
                        switch (i13) {
                            case 0:
                                i11 = 1;
                                break;
                            case 1:
                                i11 = 2;
                                break;
                            case 2:
                                i11 = 4;
                                break;
                            case 3:
                                i11 = 8;
                                break;
                            case 4:
                                i11 = 16;
                                break;
                            case 5:
                                i11 = 32;
                                break;
                            case 6:
                                i11 = 64;
                                break;
                            case 7:
                                i11 = 128;
                                break;
                            case 8:
                                i11 = 256;
                                break;
                            case 9:
                                i11 = 512;
                                break;
                            case 10:
                                i11 = 1024;
                                break;
                            case 11:
                                i11 = 2048;
                                break;
                            case 12:
                                i11 = 4096;
                                break;
                            case 13:
                                i11 = 8192;
                                break;
                            case 14:
                                break;
                            case 15:
                                i11 = 32768;
                                break;
                            case 16:
                                i11 = 65536;
                                break;
                            case 17:
                                i11 = 131072;
                                break;
                            case 18:
                                i11 = 262144;
                                break;
                            case 19:
                                i11 = 524288;
                                break;
                            case 20:
                                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                break;
                            case 21:
                                i11 = 2097152;
                                break;
                            case 22:
                                i11 = 4194304;
                                break;
                            case 23:
                                i11 = 8388608;
                                break;
                            default:
                                i11 = -1;
                                break;
                        }
                        if (i11 != -1) {
                            return new Pair(Integer.valueOf(i15), Integer.valueOf(i11));
                        }
                        ij6.t(i13, "Unknown AV1 level: ");
                        return null;
                    } catch (NumberFormatException unused) {
                        te6.J0("Ignoring malformed AV1 codec string: ".concat(str2));
                    }
                    break;
                case 1:
                case 2:
                    if (strArrSplit.length < 2) {
                        te6.J0("Ignoring malformed AVC codec string: ".concat(str2));
                        return null;
                    }
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i3 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i4 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            if (strArrSplit.length < 3) {
                                te6.J0("Ignoring malformed AVC codec string: ".concat(str2));
                                return null;
                            }
                            i3 = Integer.parseInt(strArrSplit[1]);
                            i4 = Integer.parseInt(strArrSplit[2]);
                        }
                        if (i3 == 66) {
                            i5 = -1;
                            i6 = 1;
                        } else if (i3 == 77) {
                            i5 = -1;
                            i6 = 2;
                        } else if (i3 == 88) {
                            i5 = -1;
                            i6 = 4;
                        } else if (i3 != 100) {
                            if (i3 == 110) {
                                i6 = 16;
                            } else if (i3 == 122) {
                                i6 = 32;
                            } else if (i3 != 244) {
                                i5 = -1;
                                i6 = -1;
                            } else {
                                i6 = 64;
                            }
                            i5 = -1;
                        } else {
                            i5 = -1;
                            i6 = 8;
                        }
                        if (i6 == i5) {
                            ij6.t(i3, "Unknown AVC profile: ");
                            return null;
                        }
                        switch (i4) {
                            case 10:
                                i11 = 1;
                                break;
                            case 11:
                                i11 = 4;
                                break;
                            case 12:
                                i11 = 8;
                                break;
                            case 13:
                                i11 = 16;
                                break;
                            default:
                                switch (i4) {
                                    case 20:
                                        i11 = 32;
                                        break;
                                    case 21:
                                        i11 = 64;
                                        break;
                                    case 22:
                                        i11 = 128;
                                        break;
                                    default:
                                        switch (i4) {
                                            case 30:
                                                i11 = 256;
                                                break;
                                            case 31:
                                                i11 = 512;
                                                break;
                                            case 32:
                                                i11 = 1024;
                                                break;
                                            default:
                                                switch (i4) {
                                                    case 40:
                                                        i11 = 2048;
                                                        break;
                                                    case 41:
                                                        i11 = 4096;
                                                        break;
                                                    case 42:
                                                        i11 = 8192;
                                                        break;
                                                    default:
                                                        switch (i4) {
                                                            case 50:
                                                                break;
                                                            case 51:
                                                                i11 = 32768;
                                                                break;
                                                            case 52:
                                                                i11 = 65536;
                                                                break;
                                                            default:
                                                                i11 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i11 != -1) {
                            return new Pair(Integer.valueOf(i6), Integer.valueOf(i11));
                        }
                        ij6.t(i4, "Unknown AVC level: ");
                        return null;
                    } catch (NumberFormatException unused2) {
                        te6.J0("Ignoring malformed AVC codec string: ".concat(str2));
                    }
                    break;
                case 3:
                case 4:
                    return wb1.b(str2, strArrSplit, pd1Var);
                case 5:
                    if (strArrSplit.length != 3) {
                        te6.J0("Ignoring malformed MP4A codec string: ".concat(str2));
                        return null;
                    }
                    try {
                        if (MimeTypes.AUDIO_AAC.equals(rk6.f(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i16 = Integer.parseInt(strArrSplit[2]);
                            int i17 = 17;
                            if (i16 == 17) {
                                i7 = -1;
                            } else {
                                if (i16 != 20) {
                                    i17 = 23;
                                    if (i16 != 23) {
                                        i17 = 29;
                                        if (i16 != 29) {
                                            i17 = 39;
                                            if (i16 != 39) {
                                                i17 = 42;
                                                if (i16 != 42) {
                                                    switch (i16) {
                                                        case 1:
                                                            i7 = -1;
                                                            i17 = 1;
                                                            break;
                                                        case 2:
                                                            i7 = -1;
                                                            i17 = 2;
                                                            break;
                                                        case 3:
                                                            i7 = -1;
                                                            i17 = 3;
                                                            break;
                                                        case 4:
                                                            i7 = -1;
                                                            i17 = 4;
                                                            break;
                                                        case 5:
                                                            i7 = -1;
                                                            i17 = 5;
                                                            break;
                                                        case 6:
                                                            i7 = -1;
                                                            i17 = 6;
                                                            break;
                                                        default:
                                                            i7 = -1;
                                                            i17 = -1;
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i17 = 20;
                                }
                                i7 = -1;
                            }
                            if (i17 != i7) {
                                return new Pair(Integer.valueOf(i17), 0);
                            }
                        }
                    } catch (NumberFormatException unused3) {
                        te6.J0("Ignoring malformed MP4A codec string: ".concat(str2));
                    }
                    break;
                case 6:
                    Pair pair = new Pair(numValueOf, numValueOf);
                    if (strArrSplit.length < 3) {
                        te6.J0("Ignoring malformed H263 codec string: ".concat(str2));
                        return pair;
                    }
                    try {
                        return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                    } catch (NumberFormatException unused4) {
                        te6.J0("Ignoring malformed H263 codec string: ".concat(str2));
                        return pair;
                    }
                case 7:
                    if (strArrSplit.length < 3) {
                        te6.J0("Ignoring malformed VP9 codec string: ".concat(str2));
                        return null;
                    }
                    try {
                        int i18 = Integer.parseInt(strArrSplit[1]);
                        int i19 = Integer.parseInt(strArrSplit[2]);
                        if (i18 == 0) {
                            i8 = 1;
                        } else if (i18 == 1) {
                            i8 = 2;
                        } else if (i18 != 2) {
                            i8 = i18 != 3 ? -1 : 8;
                        } else {
                            i8 = 4;
                        }
                        if (i8 == -1) {
                            ij6.t(i18, "Unknown VP9 profile: ");
                            return null;
                        }
                        if (i19 == 10) {
                            i9 = -1;
                            i10 = 1;
                        } else if (i19 == 11) {
                            i9 = -1;
                            i10 = 2;
                        } else if (i19 == 20) {
                            i9 = -1;
                            i10 = 4;
                        } else if (i19 == 21) {
                            i9 = -1;
                            i10 = 8;
                        } else if (i19 == 30) {
                            i9 = -1;
                        } else {
                            if (i19 == 31) {
                                i10 = 32;
                            } else if (i19 == 40) {
                                i10 = 64;
                            } else if (i19 == 41) {
                                i10 = 128;
                            } else if (i19 == 50) {
                                i10 = 256;
                            } else if (i19 != 51) {
                                switch (i19) {
                                    case 60:
                                        i10 = 2048;
                                        break;
                                    case 61:
                                        i10 = 4096;
                                        break;
                                    case 62:
                                        i10 = 8192;
                                        break;
                                    default:
                                        i9 = -1;
                                        i10 = -1;
                                        break;
                                }
                            } else {
                                i10 = 512;
                            }
                            i9 = -1;
                        }
                        if (i10 != i9) {
                            return new Pair(Integer.valueOf(i8), Integer.valueOf(i10));
                        }
                        ij6.t(i19, "Unknown VP9 level: ");
                        return null;
                    } catch (NumberFormatException unused5) {
                        te6.J0("Ignoring malformed VP9 codec string: ".concat(str2));
                    }
                    break;
                default:
                    return null;
            }
            return null;
        }
        if (strArrSplit.length < 3) {
            te6.J0("Ignoring malformed Dolby Vision codec string: ".concat(str2));
            return null;
        }
        Matcher matcher = wb1.c.matcher(strArrSplit[1]);
        if (!matcher.matches()) {
            te6.J0("Ignoring malformed Dolby Vision codec string: ".concat(str2));
            return null;
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            switch (strGroup.hashCode()) {
                case 1536:
                    num = 4;
                    b2 = !strGroup.equals("00") ? (byte) -1 : (byte) 0;
                    break;
                case 1537:
                    if (!strGroup.equals("01")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 1;
                    }
                    break;
                case 1538:
                    if (!strGroup.equals("02")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 2;
                    }
                    break;
                case 1539:
                    if (!strGroup.equals("03")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 3;
                    }
                    break;
                case 1540:
                    if (!strGroup.equals("04")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 4;
                    }
                    break;
                case 1541:
                    if (!strGroup.equals("05")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 5;
                    }
                    break;
                case 1542:
                    if (!strGroup.equals("06")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 6;
                    }
                    break;
                case 1543:
                    if (!strGroup.equals("07")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 7;
                    }
                    break;
                case 1544:
                    if (!strGroup.equals("08")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 8;
                    }
                    break;
                case 1545:
                    if (!strGroup.equals("09")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 9;
                    }
                    break;
                case 1567:
                    if (!strGroup.equals("10")) {
                        num = 4;
                    } else {
                        num = 4;
                        b2 = 10;
                    }
                    break;
                default:
                    num = 4;
                    break;
            }
            switch (b2) {
                case 0:
                    num2 = numValueOf;
                    break;
                case 1:
                    num2 = 2;
                    break;
                case 2:
                    num2 = num;
                    break;
                case 3:
                    num2 = 8;
                    break;
                case 4:
                    num2 = 16;
                    break;
                case 5:
                    num2 = 32;
                    break;
                case 6:
                    num2 = 64;
                    break;
                case 7:
                    num2 = 128;
                    break;
                case 8:
                    num2 = 256;
                    break;
                case 9:
                    num2 = 512;
                    break;
                case 10:
                    num2 = 1024;
                    break;
            }
            if (num2 == null) {
                te6.J0("Unknown Dolby Vision profile string: " + strGroup);
                return null;
            }
            str = strArrSplit[2];
            if (str == null) {
                switch (str) {
                    case "01":
                        break;
                    case "02":
                        numValueOf = 2;
                        break;
                    case "03":
                        numValueOf = num;
                        break;
                    case "04":
                        numValueOf = 8;
                        break;
                    case "05":
                        numValueOf = 16;
                        break;
                    case "06":
                        numValueOf = 32;
                        break;
                    case "07":
                        numValueOf = 64;
                        break;
                    case "08":
                        numValueOf = 128;
                        break;
                    case "09":
                        numValueOf = 256;
                        break;
                    case "10":
                        numValueOf = 512;
                        break;
                    case "11":
                        numValueOf = 1024;
                        break;
                    case "12":
                        numValueOf = Integer.valueOf(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                        break;
                    case "13":
                        numValueOf = 4096;
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return new Pair(num2, numValueOf);
            }
            te6.J0("Unknown Dolby Vision level string: " + str);
            return null;
        }
        num = 4;
        num2 = null;
        if (num2 == null) {
            te6.J0("Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        str = strArrSplit[2];
        if (str == null) {
            switch (str) {
                case 1537:
                    if (str.equals("01")) {
                    }
                    break;
                case 1538:
                    if (str.equals("02")) {
                    }
                    break;
                case 1539:
                    if (str.equals("03")) {
                    }
                    break;
                case 1540:
                    if (str.equals("04")) {
                    }
                    break;
                case 1541:
                    if (str.equals("05")) {
                    }
                    break;
                case 1542:
                    if (str.equals("06")) {
                    }
                    break;
                case 1543:
                    if (str.equals("07")) {
                    }
                    break;
                case 1544:
                    if (str.equals("08")) {
                    }
                    break;
                case 1545:
                    if (str.equals("09")) {
                    }
                    break;
                case 1567:
                    if (str.equals("10")) {
                    }
                    break;
                case 1568:
                    if (str.equals("11")) {
                    }
                    break;
                case 1569:
                    if (str.equals("12")) {
                    }
                    break;
                case 1570:
                    if (str.equals("13")) {
                    }
                    break;
                default:
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:295)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:274)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                Method dump skipped, instruction units count: 1824
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.nc6.d(io.bidmachine.media3.common.b):android.util.Pair");
        }

        public static synchronized List e(String str, boolean z, boolean z2) {
            try {
                gc6 gc6Var = new gc6(str, z, z2);
                HashMap map = a;
                List list = (List) map.get(gc6Var);
                if (list != null) {
                    return list;
                }
                ArrayList arrayListF = f(gc6Var, new kc6(z, z2, str.equals("video/mv-hevc")));
                if (z && arrayListF.isEmpty() && jya.a <= 23) {
                    arrayListF = f(gc6Var, new ck6(13));
                    if (!arrayListF.isEmpty()) {
                        te6.J0("MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((yb6) arrayListF.get(0)).a);
                    }
                }
                a(str, arrayListF);
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListF);
                map.put(gc6Var, immutableListCopyOf);
                return immutableListCopyOf;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0047  */
        /* JADX WARN: Code duplicated, block: B:74:0x0119 A[Catch: Exception -> 0x0163, TRY_ENTER, TryCatch #4 {Exception -> 0x0163, blocks: (B:3:0x000a, B:5:0x001f, B:7:0x0029, B:77:0x0138, B:10:0x0035, B:13:0x0040, B:71:0x0111, B:74:0x0119, B:76:0x011f, B:78:0x0140, B:79:0x0161), top: B:92:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0140 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
            jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException.<init>(java.lang.Throwable, ec6):void, class status: GENERATED_AND_UNLOADED
            	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:309)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
            	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:224)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
            	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
            */
        public static java.util.ArrayList f(defpackage.gc6 r20, defpackage.ic6 r21) throws io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException {
            /*
                Method dump skipped, instruction units count: 363
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.nc6.f(gc6, ic6):java.util.ArrayList");
        }

        public static ImmutableList g(a23 a23Var, b bVar, boolean z, boolean z2) {
            List listD = a23Var.d(bVar.n, z, z2);
            String strB = b(bVar);
            List listOf = strB == null ? ImmutableList.of() : a23Var.d(strB, z, z2);
            ev4 ev4VarBuilder = ImmutableList.builder();
            ev4VarBuilder.f(listD);
            ev4VarBuilder.f(listOf);
            return ev4VarBuilder.b();
        }

        public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
            if (mediaCodecInfo.isEncoder()) {
                return false;
            }
            if (!z && str.endsWith(".secure")) {
                return false;
            }
            int i2 = jya.a;
            if (i2 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
                String str3 = Build.DEVICE;
                if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                    return false;
                }
            }
            return (i2 <= 23 && MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
        }

        public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
            if (jya.a >= 29) {
                return mediaCodecInfo.isSoftwareOnly();
            }
            if (rk6.k(str)) {
                return true;
            }
            String strD0 = ofa.d0(mediaCodecInfo.getName());
            if (strD0.startsWith("arc.")) {
                return false;
            }
            if (strD0.startsWith("omx.google.") || strD0.startsWith("omx.ffmpeg.")) {
                return true;
            }
            if ((strD0.startsWith("omx.sec.") && strD0.contains(".sw.")) || strD0.equals("omx.qcom.video.decoder.hevcswvdec") || strD0.startsWith("c2.android.") || strD0.startsWith("c2.google.")) {
                return true;
            }
            return (strD0.startsWith("omx.") || strD0.startsWith("c2.")) ? false : true;
        }
    }
