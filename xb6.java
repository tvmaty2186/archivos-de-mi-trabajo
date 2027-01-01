package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xb6 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4554h;

    public xb6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z2;
        this.f = z3;
        this.f4554h = qk6.i(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(iya.f(i2, widthAlignment) * widthAlignment, iya.f(i3, heightAlignment) * heightAlignment);
        int i4 = point.x;
        int i5 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i4, i5) : videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public static xb6 g(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        boolean z3;
        int i2;
        if (codecCapabilities == null || (i2 = iya.a) < 19 || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z3 = false;
        } else {
            if (i2 <= 22) {
                String str4 = iya.d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (codecCapabilities != null && iya.a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new xb6(str, str2, str3, codecCapabilities, z, z3, z2 || (codecCapabilities != null && iya.a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final o42 b(ox3 ox3Var, ox3 ox3Var2) {
        ox3 ox3Var3;
        ox3 ox3Var4;
        int i2 = !iya.a(ox3Var.l, ox3Var2.l) ? 8 : 0;
        if (this.f4554h) {
            if (ox3Var.t != ox3Var2.t) {
                i2 |= 1024;
            }
            if (!this.e && (ox3Var.q != ox3Var2.q || ox3Var.r != ox3Var2.r)) {
                i2 |= 512;
            }
            if (!iya.a(ox3Var.x, ox3Var2.x)) {
                i2 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            }
            if (iya.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !ox3Var.b(ox3Var2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new o42(this.a, ox3Var, ox3Var2, ox3Var.b(ox3Var2) ? 3 : 2, 0);
            }
            ox3Var3 = ox3Var;
            ox3Var4 = ox3Var2;
        } else {
            ox3Var3 = ox3Var;
            ox3Var4 = ox3Var2;
            if (ox3Var3.y != ox3Var4.y) {
                i2 |= 4096;
            }
            if (ox3Var3.z != ox3Var4.z) {
                i2 |= 8192;
            }
            if (ox3Var3.A != ox3Var4.A) {
                i2 |= 16384;
            }
            String str = this.b;
            if (i2 == 0 && MimeTypes.AUDIO_AAC.equals(str)) {
                Pair pairD = oc6.d(ox3Var3);
                Pair pairD2 = oc6.d(ox3Var4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new o42(this.a, ox3Var3, ox3Var4, 3, 0);
                    }
                }
            }
            if (!ox3Var3.b(ox3Var4)) {
                i2 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new o42(this.a, ox3Var3, ox3Var4, 1, 0);
            }
        }
        return new o42(this.a, ox3Var3, ox3Var4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public final boolean c(ox3 ox3Var) {
        Pair pairD;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z;
        int i2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        String str = ox3Var.l;
        int i3 = ox3Var.r;
        int i4 = ox3Var.q;
        String str2 = ox3Var.f3848i;
        String str3 = this.b;
        if (!str3.equals(str) && !str3.equals(oc6.b(ox3Var))) {
            return false;
        }
        boolean z2 = this.f4554h;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (str2 == null || (pairD = oc6.d(ox3Var)) == null) {
            z = false;
        } else {
            int iIntValue = ((Integer) pairD.first).intValue();
            int iIntValue2 = ((Integer) pairD.second).intValue();
            if ("video/dolby-vision".equals(ox3Var.l)) {
                if ("video/avc".equals(str3)) {
                    iIntValue2 = 0;
                    iIntValue = 8;
                } else if ("video/hevc".equals(str3)) {
                    iIntValue2 = 0;
                    iIntValue = 2;
                }
            }
            if (z2 || iIntValue == 42) {
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                z = false;
                if (iya.a <= 23 && MimeTypes.VIDEO_VP9.equals(str3) && codecProfileLevelArr.length == 0) {
                    int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    if (iIntValue3 >= 180000000) {
                        i2 = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i2 = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i2 = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i2 = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i2 = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i2 = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i2 = 16;
                    } else if (iIntValue3 >= 3600000) {
                        i2 = 8;
                    } else if (iIntValue3 >= 1800000) {
                        i2 = 4;
                    } else {
                        i2 = iIntValue3 >= 800000 ? 2 : 1;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i2;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                int length = codecProfileLevelArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        StringBuilder sbO = js1.o("codec.profileLevel, ", str2, ", ");
                        sbO.append(this.c);
                        f(sbO.toString());
                        return false;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i5];
                    if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                        if (!"video/hevc".equals(str3) || 2 != iIntValue) {
                            break;
                        }
                        String str4 = iya.b;
                        if (!"sailfish".equals(str4) && !"marlin".equals(str4)) {
                            break;
                        }
                    }
                    i5++;
                }
            } else {
                z = false;
            }
        }
        if (z2) {
            if (i4 <= 0 || i3 <= 0) {
                return true;
            }
            if (iya.a >= 21) {
                return e(i4, i3, ox3Var.s);
            }
            boolean z3 = i4 * i3 <= oc6.i() ? true : z;
            if (!z3) {
                f("legacyFrameSize, " + i4 + "x" + i3);
            }
            return z3;
        }
        int i6 = iya.a;
        if (i6 < 21) {
            return true;
        }
        int i7 = ox3Var.z;
        if (i7 != -1) {
            if (codecCapabilities == null) {
                f("sampleRate.caps");
                return z;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                f("sampleRate.aCaps");
                return z;
            }
            if (!audioCapabilities.isSampleRateSupported(i7)) {
                f("sampleRate.support, " + i7);
                return z;
            }
        }
        int i8 = ox3Var.y;
        if (i8 == -1) {
            return true;
        }
        if (codecCapabilities == null) {
            f("channelCount.caps");
            return z;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            f("channelCount.aCaps");
            return z;
        }
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((i6 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str3) && !MimeTypes.AUDIO_AMR_NB.equals(str3) && !MimeTypes.AUDIO_AMR_WB.equals(str3) && !MimeTypes.AUDIO_AAC.equals(str3) && !MimeTypes.AUDIO_VORBIS.equals(str3) && !MimeTypes.AUDIO_OPUS.equals(str3) && !MimeTypes.AUDIO_RAW.equals(str3) && !MimeTypes.AUDIO_FLAC.equals(str3) && !MimeTypes.AUDIO_ALAW.equals(str3) && !MimeTypes.AUDIO_MLAW.equals(str3) && !MimeTypes.AUDIO_MSGSM.equals(str3))) {
            if (MimeTypes.AUDIO_AC3.equals(str3)) {
                maxInputChannelCount = 6;
            } else {
                maxInputChannelCount = MimeTypes.AUDIO_E_AC3.equals(str3) ? 16 : 30;
            }
            hw6.u0();
        }
        if (maxInputChannelCount >= i8) {
            return true;
        }
        f("channelCount.support, " + i8);
        return z;
    }

    public final boolean d(ox3 ox3Var) {
        if (this.f4554h) {
            return this.e;
        }
        Pair pairD = oc6.d(ox3Var);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    public final boolean e(int i2, int i3, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            f("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            f("sizeAndRate.vCaps");
            return false;
        }
        if (iya.a >= 29) {
            int iA = wb6.a(videoCapabilities, i2, i3, d);
            if (iA != 2) {
                if (iA == 1) {
                    StringBuilder sbM = jl5.m(i2, i3, "sizeAndRate.cover, ", "x", "@");
                    sbM.append(d);
                    f(sbM.toString());
                    return false;
                }
                if (!a(videoCapabilities, i2, i3, d)) {
                    if (i2 < i3) {
                    }
                    StringBuilder sbM2 = jl5.m(i2, i3, "sizeAndRate.support, ", "x", "@");
                    sbM2.append(d);
                    f(sbM2.toString());
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i2, i3, d)) {
            if (i2 < i3 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.a) && "mcv5a".equals(iya.b)) || !a(videoCapabilities, i3, i2, d))) {
                StringBuilder sbM3 = jl5.m(i2, i3, "sizeAndRate.support, ", "x", "@");
                sbM3.append(d);
                f(sbM3.toString());
                return false;
            }
            jl5.m(i2, i3, "sizeAndRate.rotated, ", "x", "@").append(d);
            int i4 = iya.a;
            hw6.V();
            return true;
        }
        return true;
    }

    public final void f(String str) {
        int i2 = iya.a;
        hw6.V();
    }

    public final String toString() {
        return this.a;
    }
}
