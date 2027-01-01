package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"InlinedApi"})
public final class zzwp {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzvy zza(String str, boolean z, boolean z2) throws zzwj {
        List listZzb = zzb(MimeTypes.AUDIO_RAW, false, false);
        if (listZzb.isEmpty()) {
            return null;
        }
        return (zzvy) listZzb.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0199  */
    /* JADX WARN: Code duplicated, block: B:108:0x019d  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:159:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[EDGE_INSN: B:39:0x00a1->B:63:0x00f9 BREAK  A[LOOP:1: B:24:0x0069->B:28:0x0077]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153 A[Catch: all -> 0x0051, Exception -> 0x014b, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:130:0x0212, B:132:0x021c, B:134:0x0222, B:136:0x0233, B:138:0x024c, B:140:0x0253, B:142:0x0259, B:144:0x025f, B:146:0x026f, B:147:0x0278, B:150:0x0281, B:151:0x0287), top: B:154:0x0009, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:93:0x015b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:130:0x0212, B:132:0x021c, B:134:0x0222, B:136:0x0233, B:138:0x024c, B:140:0x0253, B:142:0x0259, B:144:0x025f, B:146:0x026f, B:147:0x0278, B:150:0x0281, B:151:0x0287), top: B:154:0x0009, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0176 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:130:0x0212, B:132:0x021c, B:134:0x0222, B:136:0x0233, B:138:0x024c, B:140:0x0253, B:142:0x0259, B:144:0x025f, B:146:0x026f, B:147:0x0278, B:150:0x0281, B:151:0x0287), top: B:154:0x0009, inners: #6 }] */
    public static synchronized List zzb(String str, boolean z, boolean z2) throws zzwj {
        int i2;
        zzwk zzwkVar;
        int i3;
        int i4;
        String str2;
        String str3;
        int i5;
        boolean zIsFeatureSupported;
        boolean z3;
        boolean z4;
        int i6;
        boolean zIsHardwareAccelerated;
        boolean zZzh;
        boolean z5;
        String strZza;
        boolean zIsVendor;
        try {
            zzwi zzwiVar = new zzwi(str, z, z2);
            HashMap map = zzb;
            List list = (List) map.get(zzwiVar);
            if (list != null) {
                return list;
            }
            zzwk zzwkVar2 = new zzwk(z, z2, str.equals("video/mv-hevc"));
            try {
                ArrayList arrayList = new ArrayList();
                String str4 = zzwiVar.zza;
                int iZza = zzwkVar2.zza();
                int i7 = 0;
                while (i7 < iZza) {
                    MediaCodecInfo mediaCodecInfoZzb = zzwkVar2.zzb(i7);
                    if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfoZzb.isAlias()) {
                        int i8 = iZza;
                        String name = mediaCodecInfoZzb.getName();
                        if (mediaCodecInfoZzb.isEncoder()) {
                            zzwkVar = zzwkVar2;
                        } else {
                            String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                            int length = supportedTypes.length;
                            zzwkVar = zzwkVar2;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= length) {
                                    if (!str4.equals("video/dolby-vision")) {
                                        if (!str4.equals("video/mv-hevc")) {
                                            if (!str4.equals(MimeTypes.AUDIO_ALAC) || !"OMX.lge.alac.decoder".equals(name)) {
                                                if (!str4.equals(MimeTypes.AUDIO_FLAC) || !"OMX.lge.flac.decoder".equals(name)) {
                                                    if (!str4.equals(MimeTypes.AUDIO_AC3) || !"OMX.lge.ac3.decoder".equals(name)) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = "audio/lg-ac3";
                                                    break;
                                                }
                                                str2 = "audio/x-lg-flac";
                                                break;
                                            }
                                            str2 = "audio/x-lg-alac";
                                            break;
                                        }
                                        if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/x-mvhevc";
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/dv_hevc";
                                        break;
                                    }
                                    str2 = "video/hevcdv";
                                    break;
                                }
                                int i10 = length;
                                str2 = supportedTypes[i9];
                                if (str2.equalsIgnoreCase(str4)) {
                                    break;
                                }
                                i9++;
                                length = i10;
                            }
                            if (str2 != null) {
                                i3 = i7;
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str2);
                                    boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                    String str5 = str2;
                                    try {
                                        boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                        if (zzwiVar.zzc) {
                                            if (zIsFeatureSupported2) {
                                                zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                                z3 = zzwiVar.zzb;
                                                if (!z3) {
                                                }
                                                if (z3) {
                                                    z4 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z4 = true;
                                                }
                                                i6 = Build.VERSION.SDK_INT;
                                                if (i6 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzh(mediaCodecInfoZzb, str4)) {
                                                    zIsHardwareAccelerated = false;
                                                } else {
                                                    zIsHardwareAccelerated = true;
                                                }
                                                zZzh = zzh(mediaCodecInfoZzb, str4);
                                                z5 = zIsHardwareAccelerated;
                                                if (i6 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzgvh.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (z3 == z4) {
                                                    str3 = str5;
                                                    i3 = i3;
                                                    i4 = i8;
                                                    name = name;
                                                    i5 = 1;
                                                    arrayList.add(zzvy.zza(name, str4, str3, capabilitiesForType, z5, zZzh, zIsVendor, false, false));
                                                } else {
                                                    i4 = i8;
                                                    i3 = i3;
                                                }
                                            }
                                        } else if (!zIsFeatureRequired) {
                                            zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                            boolean zIsFeatureRequired3 = capabilitiesForType.isFeatureRequired("secure-playback");
                                            z3 = zzwiVar.zzb;
                                            if (!z3 || !zIsFeatureRequired3) {
                                                if (z3) {
                                                    z4 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z4 = true;
                                                }
                                                i6 = Build.VERSION.SDK_INT;
                                                if (i6 >= 29) {
                                                    try {
                                                        zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                    } catch (Exception e) {
                                                        e = e;
                                                        str3 = str5;
                                                        name = name;
                                                        i5 = 1;
                                                        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 24 + str3.length() + i5);
                                                        sb.append("Failed to query codec ");
                                                        sb.append(name);
                                                        sb.append(" (");
                                                        sb.append(str3);
                                                        sb.append(")");
                                                        zzeh.zze("MediaCodecUtil", sb.toString());
                                                        throw e;
                                                    }
                                                } else if (zzh(mediaCodecInfoZzb, str4)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                try {
                                                    zZzh = zzh(mediaCodecInfoZzb, str4);
                                                    z5 = zIsHardwareAccelerated;
                                                    if (i6 >= 29) {
                                                        zIsVendor = mediaCodecInfoZzb.isVendor();
                                                    } else {
                                                        strZza = zzgvh.zza(mediaCodecInfoZzb.getName());
                                                        if (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = true;
                                                        }
                                                    }
                                                    if (z3 == z4) {
                                                        str3 = str5;
                                                        i3 = i3;
                                                        i4 = i8;
                                                        name = name;
                                                        i5 = 1;
                                                        try {
                                                            arrayList.add(zzvy.zza(name, str4, str3, capabilitiesForType, z5, zZzh, zIsVendor, false, false));
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 24 + str3.length() + i5);
                                                            sb2.append("Failed to query codec ");
                                                            sb2.append(name);
                                                            sb2.append(" (");
                                                            sb2.append(str3);
                                                            sb2.append(")");
                                                            zzeh.zze("MediaCodecUtil", sb2.toString());
                                                            throw e;
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                        i3 = i3;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str3 = str5;
                                                    name = name;
                                                    i5 = 1;
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str3 = str5;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    str3 = str2;
                                }
                            }
                            i4 = i8;
                        }
                        i3 = i7;
                        i4 = i8;
                    } else {
                        zzwkVar = zzwkVar2;
                        i4 = iZza;
                        i3 = i7;
                    }
                    i7 = i3 + 1;
                    iZza = i4;
                    zzwkVar2 = zzwkVar;
                }
                if (z) {
                    arrayList.isEmpty();
                }
                if (MimeTypes.AUDIO_RAW.equals(str)) {
                    if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1) {
                        i2 = 0;
                        if (((zzvy) arrayList.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                            arrayList.add(zzvy.zza("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
                        }
                    } else {
                        i2 = 0;
                    }
                    zzi(arrayList, zzwl.zza);
                } else {
                    i2 = 0;
                }
                if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzvy) arrayList.get(i2)).zza)) {
                    arrayList.add((zzvy) arrayList.remove(i2));
                }
                zzgzb zzgzbVarZzp = zzgzb.zzp(arrayList);
                map.put(zzwiVar, zzgzbVarZzp);
                return zzgzbVarZzp;
            } catch (Exception e6) {
                throw new zzwj(e6, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static List zzc(zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        List listZza = zzwhVar.zza(zzvVar.zzp, z, z2);
        List listZzd = zzd(zzwhVar, zzvVar, z, z2);
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        zzgyyVar.zzh(listZza);
        zzgyyVar.zzh(listZzd);
        return zzgyyVar.zzi();
    }

    public static List zzd(zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        String strZzg = zzg(zzvVar);
        return strZzg == null ? zzgzb.zzi() : zzwhVar.zza(strZzg, z, z2);
    }

    @CheckResult
    public static List zze(final Context context, List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        zzi(arrayList, new zzwo() { // from class: com.google.android.gms.internal.ads.zzwn
            @Override // com.google.android.gms.internal.ads.zzwo
            public final /* synthetic */ int zza(Object obj) {
                int i2 = zzwp.zza;
                return ((zzvy) obj).zzd(context, zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public static MediaCodecInfo.CodecProfileLevel zzf(int i2, int i3) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i2;
        codecProfileLevel.level = i3;
        return codecProfileLevel;
    }

    @Nullable
    public static String zzg(zzv zzvVar) {
        zzdq zzdqVarZzf;
        String str = zzvVar.zzp;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return MimeTypes.AUDIO_E_AC3;
        }
        if (MimeTypes.AUDIO_DTS_HD.equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return MimeTypes.AUDIO_DTS;
        }
        if ("video/dolby-vision".equals(str) && (zzdqVarZzf = zzdr.zzf(zzvVar)) != null && zzdqVarZzf.zzc()) {
            int iZza = zzdqVarZzf.zza();
            if (iZza == 16 || iZza == 256) {
                return "video/hevc";
            }
            if (iZza == 512) {
                return "video/avc";
            }
            if (iZza == 1024) {
                zzi zziVar = zzvVar.zzG;
                if (zziVar != null && zziVar.zzd == 6 && zziVar.zzc == 1) {
                    return null;
                }
                return com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    private static boolean zzh(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzas.zza(str)) {
            return true;
        }
        String strZza = zzgvh.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.") || ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google."))) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }

    private static void zzi(List list, final zzwo zzwoVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwm
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                int i2 = zzwp.zza;
                zzwo zzwoVar2 = zzwoVar;
                return zzwoVar2.zza(obj2) - zzwoVar2.zza(obj);
            }
        });
    }
}
