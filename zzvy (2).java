package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.config.AppConstants;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.js1;
import defpackage.v10;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvy {
    public static final /* synthetic */ int zzi = 0;
    private static final zzgwr zzj = zzgwu.zza(zzvx.zza);
    public final String zza;
    public final String zzb;
    public final String zzc;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzk;
    private int zzl;
    private int zzm;
    private float zzn;

    public zzvy(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z;
        this.zze = z4;
        this.zzf = z6;
        this.zzh = z7;
        this.zzk = zzas.zzb(str2);
        this.zzn = -3.4028235E38f;
        this.zzl = -1;
        this.zzm = -1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    public static zzvy zza(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        boolean z7 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        boolean z8 = codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean z9 = codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z6 = false;
        } else {
            Integer num = (Integer) zzj.zza();
            if (num != null && num.intValue() <= 202604) {
                String str4 = Build.MANUFACTURER;
                if (str4.equals("Xiaomi") || str4.equals(AppConstants.BRAND_NAME_OPPO) || str4.equals(AppConstants.BRAND_NAME_REALME) || str4.equals(AppConstants.BRAND_NAME_MOTOROLA) || str4.equals("LENOVO") || str4.equals("Fairphone")) {
                    z6 = false;
                }
            }
            z6 = true;
        }
        return new zzvy(str, str2, str3, codecCapabilities, z, z2, z3, z7, z8, z9, z6);
    }

    private final boolean zzj(zzv zzvVar) {
        String str = this.zzb;
        return str.equals(zzvVar.zzp) || str.equals(zzwp.zzg(zzvVar));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    private final boolean zzk(Context context, zzv zzvVar, boolean z) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        zzdq zzdqVarZzf = zzdr.zzf(zzvVar);
        String str = zzvVar.zzp;
        if (str != null && str.equals("video/mv-hevc")) {
            String strZzh = zzas.zzh(this.zzc);
            if (strZzh.equals("video/mv-hevc")) {
                return true;
            }
            if (strZzh.equals("video/hevc")) {
                int i2 = zzwp.zza;
                String strZzk = zzgv.zzk(zzvVar.zzs);
                if (strZzk == null) {
                    zzdqVarZzf = null;
                } else {
                    String strTrim = strZzk.trim();
                    String str2 = zzfq.zza;
                    zzdqVarZzf = zzdr.zzg(strZzk, strTrim.split("\\.", -1), zzvVar.zzG);
                }
            }
        }
        if (zzdqVarZzf == null) {
            return true;
        }
        if (!zzdqVarZzf.zzc()) {
            return false;
        }
        int iZza = zzdqVarZzf.zza();
        int iZzb = zzdqVarZzf.zzb();
        int i3 = 8;
        if ("video/dolby-vision".equals(str)) {
            String str3 = this.zzb;
            int iHashCode = str3.hashCode();
            if (iHashCode != -1662735862) {
                if (iHashCode != -1662541442) {
                    if (iHashCode == 1331836730 && str3.equals("video/avc")) {
                        iZzb = 0;
                        iZza = 8;
                    }
                } else if (str3.equals("video/hevc")) {
                    iZzb = 0;
                    iZza = 2;
                }
            } else if (str3.equals(MimeTypes.VIDEO_AV1)) {
                iZzb = 0;
                iZza = 2;
            }
        }
        if (!this.zzk && !this.zzb.equals("audio/ac4") && iZza != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzb = zzb();
        String str4 = this.zzb;
        if (str4.equals("audio/ac4") && codecProfileLevelArrZzb.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities != null && (audioCapabilities = codecCapabilities.getAudioCapabilities()) != null && audioCapabilities.getMaxInputChannelCount() > 18) {
                i3 = 16;
            }
            codecProfileLevelArrZzb = zzfq.zzS(context) ? new MediaCodecInfo.CodecProfileLevel[]{zzwp.zzf(1026, i3)} : new MediaCodecInfo.CodecProfileLevel[]{zzwp.zzf(257, i3), zzwp.zzf(EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE, i3), zzwp.zzf(EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE, i3), zzwp.zzf(1026, i3), zzwp.zzf(1028, i3)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrZzb) {
            if (codecProfileLevel.profile == iZza && (codecProfileLevel.level >= iZzb || !z)) {
                int i4 = zzal.zza;
                if ("video/hevc".equals(str4) && iZza == 2) {
                    String str5 = Build.DEVICE;
                    if ("sailfish".equals(str5) || "marlin".equals(str5)) {
                    }
                }
                return true;
            }
        }
        String str6 = zzvVar.zzk;
        String str7 = this.zzc;
        zzn(v10.j(new StringBuilder(str7.length() + String.valueOf(str6).length() + 22), "codec.profileLevel, ", str6, ", ", str7));
        return false;
    }

    private final boolean zzl(zzv zzvVar) {
        return (Objects.equals(zzvVar.zzp, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC) && zzvVar.zzL == 22 && Build.VERSION.SDK_INT < 34 && this.zza.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static Point zzm(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzfq.zza;
        return new Point((((i2 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i3 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzn(String str) {
        String str2 = zzfq.zza;
        String str3 = this.zzb;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length();
        String str4 = this.zza;
        StringBuilder sb = new StringBuilder(str4.length() + length3 + 14 + 2 + length + 3 + length2 + 1);
        dv9.x(sb, "NoSupport [", str, "] [", str4);
        dv9.x(sb, ", ", str3, "] [", str2);
        sb.append("]");
        zzeh.zza(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb.toString());
    }

    private static boolean zzo(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        Point pointZzm = zzm(videoCapabilities, i2, i3);
        int i4 = pointZzm.x;
        int i5 = pointZzm.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i4, i5);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i4, i5, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i4, i5);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    public final String toString() {
        return this.zza;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzb() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public final boolean zzc(Context context, zzv zzvVar) {
        int i2;
        int i3;
        if (!zzj(zzvVar) || !zzk(context, zzvVar, true) || !zzl(zzvVar)) {
            return false;
        }
        if (this.zzk) {
            int i4 = zzvVar.zzw;
            if (i4 <= 0 || (i3 = zzvVar.zzx) <= 0) {
                return true;
            }
            return zzg(i4, i3, zzvVar.zzA);
        }
        int i5 = zzvVar.zzK;
        if (i5 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzn("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzn("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i5)) {
                zzn(jl5.j(new StringBuilder(String.valueOf(i5).length() + 20), "sampleRate.support, ", i5));
                return false;
            }
        }
        int i6 = zzvVar.zzI;
        if (i6 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
            if (codecCapabilities2 == null) {
                zzn("channelCount.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                zzn("channelCount.aCaps");
                return false;
            }
            String str = this.zza;
            String str2 = this.zzb;
            int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
            if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_NB.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_WB.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_VORBIS.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_ALAW.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MLAW.equals(str2) && !com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MSGSM.equals(str2))) {
                if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3.equals(str2)) {
                    i2 = 6;
                } else {
                    i2 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                }
                StringBuilder sb = new StringBuilder(js1.d(String.valueOf(maxInputChannelCount).length() + str.length() + 32 + 4, 1, String.valueOf(i2)));
                sb.append("AssumedMaxChannelAdjustment: ");
                sb.append(str);
                sb.append(", [");
                sb.append(maxInputChannelCount);
                sb.append(" to ");
                sb.append(i2);
                sb.append("]");
                zzeh.zzc(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb.toString());
                maxInputChannelCount = i2;
            }
            if (maxInputChannelCount < i6) {
                zzn(jl5.j(new StringBuilder(String.valueOf(i6).length() + 22), "channelCount.support, ", i6));
                return false;
            }
        }
        return true;
    }

    public final boolean zzd(Context context, zzv zzvVar) {
        return zzj(zzvVar) && zzk(context, zzvVar, false) && zzl(zzvVar);
    }

    public final boolean zze(zzv zzvVar) {
        if (this.zzk) {
            return this.zze;
        }
        zzdq zzdqVarZzf = zzdr.zzf(zzvVar);
        return zzdqVarZzf != null && zzdqVarZzf.zzc() && zzdqVarZzf.zza() == 42;
    }

    public final zzjj zzf(zzv zzvVar, zzv zzvVar2) {
        zzv zzvVar3;
        zzv zzvVar4;
        int i2;
        String str = zzvVar.zzp;
        String str2 = zzvVar2.zzp;
        int i3 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.zzk) {
            if (zzvVar.zzB != zzvVar2.zzB) {
                i3 |= 1024;
            }
            boolean z = (zzvVar.zzw == zzvVar2.zzw && zzvVar.zzx == zzvVar2.zzx) ? false : true;
            if (!this.zze && z) {
                i3 |= 512;
            }
            zzi zziVar = zzvVar.zzG;
            if ((!zzi.zza(zziVar) || !zzi.zza(zzvVar2.zzG)) && !Objects.equals(zziVar, zzvVar2.zzG)) {
                i3 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            }
            String str3 = this.zza;
            int i4 = zzal.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !zzvVar.zzd(zzvVar2)) {
                i3 |= 2;
            }
            int i5 = zzvVar.zzy;
            if (i5 != -1 && (i2 = zzvVar.zzz) != -1 && i5 == zzvVar2.zzy && i2 == zzvVar2.zzz && z) {
                i3 |= 2;
            }
            if (i3 == 0 && Objects.equals(str2, "video/dolby-vision")) {
                Pair pairZze = zzdr.zze(zzvVar);
                Pair pairZze2 = zzdr.zze(zzvVar2);
                if (pairZze == null || pairZze2 == null || !((Integer) pairZze.first).equals(pairZze2.first)) {
                    i3 = 2;
                }
            }
            if (i3 == 0) {
                return new zzjj(str3, zzvVar, zzvVar2, true == zzvVar.zzd(zzvVar2) ? 3 : 2, 0);
            }
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
        } else {
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
            if (zzvVar3.zzI != zzvVar4.zzI) {
                i3 |= 4096;
            }
            if (zzvVar3.zzK != zzvVar4.zzK) {
                i3 |= 8192;
            }
            if (zzvVar3.zzL != zzvVar4.zzL) {
                i3 |= 16384;
            }
            if (i3 == 0) {
                String str4 = this.zzb;
                if (str4.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC) || str4.equals("audio/ac4")) {
                    Pair pairZze3 = zzdr.zze(zzvVar3);
                    Pair pairZze4 = zzdr.zze(zzvVar4);
                    if (pairZze3 != null && pairZze4 != null) {
                        int iIntValue = ((Integer) pairZze3.first).intValue();
                        int iIntValue2 = ((Integer) pairZze4.first).intValue();
                        if (iIntValue == 42 && iIntValue2 == 42) {
                            return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                        }
                        if (str4.equals("audio/ac4") && pairZze3.equals(pairZze4)) {
                            return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                        }
                    }
                }
            }
            if (i3 == 0) {
                String str5 = this.zzb;
                if (str5.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3_JOC) || str5.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3)) {
                    return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                }
            }
            if (!zzvVar3.zzd(zzvVar4)) {
                i3 |= 32;
            }
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new zzjj(this.zza, zzvVar3, zzvVar4, 1, 0);
            }
        }
        return new zzjj(this.zza, zzvVar3, zzvVar4, 0, i3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    public final boolean zzg(int i2, int i3, double d) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzn("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzn("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iZza = zzwa.zza(videoCapabilities, i2, i3, d);
            if (iZza != 2) {
                if (iZza == 1) {
                    StringBuilder sb = new StringBuilder(js1.d(String.valueOf(i2).length() + 20, 1, String.valueOf(i3)) + String.valueOf(d).length());
                    v10.p(i2, i3, "sizeAndRate.cover, ", "x", sb);
                    sb.append("@");
                    sb.append(d);
                    zzn(sb.toString());
                    return false;
                }
                if (!zzo(videoCapabilities, i2, i3, d)) {
                    if (i2 < i3) {
                        str = this.zza;
                        int i4 = zzal.zza;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + v10.a(i2, 22) + 1 + String.valueOf(d).length());
                            v10.p(i2, i3, "sizeAndRate.rotated, ", "x", sb2);
                            sb2.append("@");
                            sb2.append(d);
                            String string = sb2.toString();
                            String str2 = this.zzb;
                            int length = str.length();
                            String str3 = zzfq.zza;
                            int length2 = String.valueOf(str2).length();
                            StringBuilder sb3 = new StringBuilder(string.length() + 19 + length + 2 + length2 + 3 + String.valueOf(str3).length() + 1);
                            sb3.append("AssumedSupport [");
                            sb3.append(string);
                            sb3.append("] [");
                            sb3.append(str);
                            dv9.x(sb3, ", ", str2, "] [", str3);
                            sb3.append("]");
                            zzeh.zza(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb3.toString());
                        } else {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i3).length() + v10.a(i2, 22) + 1 + String.valueOf(d).length());
                            v10.p(i2, i3, "sizeAndRate.rotated, ", "x", sb4);
                            sb4.append("@");
                            sb4.append(d);
                            String string2 = sb4.toString();
                            String str4 = this.zzb;
                            int length3 = str.length();
                            String str5 = zzfq.zza;
                            int length4 = String.valueOf(str4).length();
                            StringBuilder sb5 = new StringBuilder(string2.length() + 19 + length3 + 2 + length4 + 3 + String.valueOf(str5).length() + 1);
                            sb5.append("AssumedSupport [");
                            sb5.append(string2);
                            sb5.append("] [");
                            sb5.append(str);
                            dv9.x(sb5, ", ", str4, "] [", str5);
                            sb5.append("]");
                            zzeh.zza(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb5.toString());
                        }
                    }
                    StringBuilder sb6 = new StringBuilder(String.valueOf(i3).length() + v10.a(i2, 22) + 1 + String.valueOf(d).length());
                    v10.p(i2, i3, "sizeAndRate.support, ", "x", sb6);
                    sb6.append("@");
                    sb6.append(d);
                    zzn(sb6.toString());
                    return false;
                }
            }
        } else if (!zzo(videoCapabilities, i2, i3, d)) {
            if (i2 < i3) {
                str = this.zza;
                int i5 = zzal.zza;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && zzo(videoCapabilities, i3, i2, d)) {
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i3).length() + v10.a(i2, 22) + 1 + String.valueOf(d).length());
                    v10.p(i2, i3, "sizeAndRate.rotated, ", "x", sb7);
                    sb7.append("@");
                    sb7.append(d);
                    String string3 = sb7.toString();
                    String str6 = this.zzb;
                    int length5 = str.length();
                    String str7 = zzfq.zza;
                    int length6 = String.valueOf(str6).length();
                    StringBuilder sb8 = new StringBuilder(string3.length() + 19 + length5 + 2 + length6 + 3 + String.valueOf(str7).length() + 1);
                    sb8.append("AssumedSupport [");
                    sb8.append(string3);
                    sb8.append("] [");
                    sb8.append(str);
                    dv9.x(sb8, ", ", str6, "] [", str7);
                    sb8.append("]");
                    zzeh.zza(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb8.toString());
                }
            }
            StringBuilder sb9 = new StringBuilder(String.valueOf(i3).length() + v10.a(i2, 22) + 1 + String.valueOf(d).length());
            v10.p(i2, i3, "sizeAndRate.support, ", "x", sb9);
            sb9.append("@");
            sb9.append(d);
            zzn(sb9.toString());
            return false;
        }
        return true;
    }

    public final float zzh(int i2, int i3) {
        if (!this.zzk) {
            return -3.4028235E38f;
        }
        float f = this.zzn;
        if (f != -3.4028235E38f && this.zzl == i2 && this.zzm == i3) {
            return f;
        }
        float f2 = 1024.0f;
        if (!zzg(i2, i3, 1024.0d)) {
            float f3 = 0.0f;
            while (true) {
                float f4 = f2 - f3;
                if (Math.abs(f4) <= 5.0f) {
                    break;
                }
                float f5 = (f4 / 2.0f) + f3;
                boolean zZzg = zzg(i2, i3, f5);
                if (true == zZzg) {
                    f3 = f5;
                }
                if (true != zZzg) {
                    f2 = f5;
                }
            }
            f2 = f3;
        }
        this.zzn = f2;
        this.zzl = i2;
        this.zzm = i3;
        return f2;
    }

    @Nullable
    public final Point zzi(int i2, int i3) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzm(videoCapabilities, i2, i3);
    }
}
