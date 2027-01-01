package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.config.AppConstants;
import io.bidmachine.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yb6 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4619i;

    public yb6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.f4618h = z6;
        this.f4619i = rk6.o(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(jya.f(i2, widthAlignment) * widthAlignment, jya.f(i3, heightAlignment) * heightAlignment);
        int i4 = point.x;
        int i5 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i4, i5) : videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    public static yb6 i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        if (codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z5 = false;
        } else {
            if (jya.a <= 22) {
                String str4 = Build.MODEL;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z5 = false;
                }
            }
            z5 = true;
        }
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z7 = z4 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (jya.a < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z6 = false;
        } else {
            String str5 = Build.MANUFACTURER;
            if (str5.equals("Xiaomi") || str5.equals(AppConstants.BRAND_NAME_OPPO)) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        return new yb6(str, str2, str3, codecCapabilities, z, z2, z3, z5, z7, z6);
    }

    public final n42 b(b bVar, b bVar2) {
        b bVar3;
        b bVar4;
        String str = bVar.n;
        pd1 pd1Var = bVar.B;
        String str2 = bVar2.n;
        pd1 pd1Var2 = bVar2.B;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.f4619i) {
            if (bVar.x != bVar2.x) {
                i2 |= 1024;
            }
            if (!this.e && (bVar.u != bVar2.u || bVar.v != bVar2.v)) {
                i2 |= 512;
            }
            if ((!pd1.e(pd1Var) || !pd1.e(pd1Var2)) && !Objects.equals(pd1Var, pd1Var2)) {
                i2 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !bVar.b(bVar2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new n42(this.a, bVar, bVar2, bVar.b(bVar2) ? 3 : 2, 0);
            }
            bVar3 = bVar;
            bVar4 = bVar2;
        } else {
            bVar3 = bVar;
            bVar4 = bVar2;
            if (bVar3.D != bVar4.D) {
                i2 |= 4096;
            }
            if (bVar3.E != bVar4.E) {
                i2 |= 8192;
            }
            if (bVar3.F != bVar4.F) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && MimeTypes.AUDIO_AAC.equals(str3)) {
                Pair pairD = nc6.d(bVar3);
                Pair pairD2 = nc6.d(bVar4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new n42(this.a, bVar3, bVar4, 3, 0);
                    }
                }
            }
            if (!bVar3.b(bVar4)) {
                i2 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new n42(this.a, bVar3, bVar4, 1, 0);
            }
        }
        return new n42(this.a, bVar3, bVar4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x015b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:81:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:86:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x0139  */
    public final boolean c(b bVar, boolean z) {
        int iIntValue;
        int iIntValue2;
        boolean zEquals;
        int i2;
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int length;
        int i3;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        int iIntValue3;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pairD = nc6.d(bVar);
        String str2 = bVar.n;
        String str3 = this.c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strP = rk6.p(str3);
            if (!strP.equals("video/mv-hevc")) {
                if (strP.equals("video/hevc")) {
                    String strR = ofa.r(bVar.q);
                    if (strR == null) {
                        pairD = null;
                    } else {
                        String strTrim = strR.trim();
                        int i4 = jya.a;
                        pairD = wb1.b(strR, strTrim.split("\\.", -1), bVar.B);
                    }
                }
                if (pairD != null) {
                    iIntValue = ((Integer) pairD.first).intValue();
                    iIntValue2 = ((Integer) pairD.second).intValue();
                    zEquals = "video/dolby-vision".equals(str2);
                    i2 = 8;
                    str = this.b;
                    if (zEquals) {
                        str.getClass();
                        switch (str) {
                            case "video/av01":
                            case "video/hevc":
                                iIntValue = 2;
                                break;
                            case "video/avc":
                                iIntValue = 8;
                                break;
                        }
                        iIntValue2 = 0;
                    }
                    if (this.f4619i) {
                        codecCapabilities = this.d;
                        if (codecCapabilities != null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        } else {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (jya.a <= 23) {
                            if (codecCapabilities != null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = 0;
                            }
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
                            } else if (iIntValue3 < 3600000) {
                                if (iIntValue3 >= 1800000) {
                                    i2 = 4;
                                } else if (iIntValue3 >= 800000) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                }
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = new MediaCodecInfo.CodecProfileLevel();
                            codecProfileLevel2.profile = 1;
                            codecProfileLevel2.level = i2;
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel2};
                        }
                        length = codecProfileLevelArr.length;
                        for (i3 = 0; i3 < length; i3++) {
                            codecProfileLevel = codecProfileLevelArr[i3];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        h("codec.profileLevel, " + bVar.k + ", " + str3);
                        return false;
                    }
                    codecCapabilities = this.d;
                    if (codecCapabilities != null) {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    } else {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    }
                    if (jya.a <= 23) {
                        if (codecCapabilities != null) {
                            iIntValue3 = 0;
                        } else {
                            iIntValue3 = 0;
                        }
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
                        } else if (iIntValue3 < 3600000) {
                            if (iIntValue3 >= 1800000) {
                                i2 = 4;
                            } else if (iIntValue3 >= 800000) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                        }
                        MediaCodecInfo.CodecProfileLevel codecProfileLevel3 = new MediaCodecInfo.CodecProfileLevel();
                        codecProfileLevel3.profile = 1;
                        codecProfileLevel3.level = i2;
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel3};
                    }
                    length = codecProfileLevelArr.length;
                    while (i3 < length) {
                        codecProfileLevel = codecProfileLevelArr[i3];
                        if (codecProfileLevel.profile != iIntValue) {
                        }
                    }
                    h("codec.profileLevel, " + bVar.k + ", " + str3);
                    return false;
                }
            }
        } else if (pairD != null) {
            iIntValue = ((Integer) pairD.first).intValue();
            iIntValue2 = ((Integer) pairD.second).intValue();
            zEquals = "video/dolby-vision".equals(str2);
            i2 = 8;
            str = this.b;
            if (zEquals) {
                str.getClass();
                switch (str) {
                    case -1662735862:
                        if (str.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1)) {
                        }
                        break;
                    case -1662541442:
                        if (str.equals("video/hevc")) {
                        }
                        break;
                    case 1331836730:
                        if (str.equals("video/avc")) {
                        }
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                    Method dump skipped, instruction units count: 402
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.yb6.c(io.bidmachine.media3.common.b, boolean):boolean");
            }

            public final boolean d(b bVar) {
                return (Objects.equals(bVar.n, MimeTypes.AUDIO_FLAC) && bVar.F == 22 && jya.a < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
            }

            public final boolean e(b bVar) {
                int i2;
                int i3;
                String str = bVar.n;
                String str2 = this.b;
                if ((!str2.equals(str) && !str2.equals(nc6.b(bVar))) || !c(bVar, true) || !d(bVar)) {
                    return false;
                }
                if (this.f4619i) {
                    int i4 = bVar.u;
                    if (i4 > 0 && (i3 = bVar.v) > 0) {
                        return g(i4, i3, bVar.w);
                    }
                } else {
                    int i5 = bVar.E;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                    if (i5 != -1) {
                        if (codecCapabilities == null) {
                            h("sampleRate.caps");
                            return false;
                        }
                        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities == null) {
                            h("sampleRate.aCaps");
                            return false;
                        }
                        if (!audioCapabilities.isSampleRateSupported(i5)) {
                            h("sampleRate.support, " + i5);
                            return false;
                        }
                    }
                    int i6 = bVar.D;
                    if (i6 != -1) {
                        if (codecCapabilities == null) {
                            h("channelCount.caps");
                            return false;
                        }
                        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities2 == null) {
                            h("channelCount.aCaps");
                            return false;
                        }
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((jya.a < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                i2 = 6;
                            } else {
                                i2 = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                            }
                            StringBuilder sbL = v10.l(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.a, ", [", " to ");
                            sbL.append(i2);
                            sbL.append("]");
                            te6.J0(sbL.toString());
                            maxInputChannelCount = i2;
                        }
                        if (maxInputChannelCount < i6) {
                            h("channelCount.support, " + i6);
                            return false;
                        }
                    }
                }
                return true;
            }

            public final boolean f(b bVar) {
                if (this.f4619i) {
                    return this.e;
                }
                Pair pairD = nc6.d(bVar);
                return pairD != null && ((Integer) pairD.first).intValue() == 42;
            }

            /* JADX WARN: Code duplicated, block: B:28:0x0053 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:29:0x0055  */
            public final boolean g(int i2, int i3, double d) {
                String str;
                Boolean bool;
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (codecCapabilities == null) {
                    h("sizeAndRate.caps");
                    return false;
                }
                MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
                if (videoCapabilities == null) {
                    h("sizeAndRate.vCaps");
                    return false;
                }
                int i4 = jya.a;
                if (i4 >= 29) {
                    int iA = (i4 < 29 || ((bool = hw6.e) != null && bool.booleanValue())) ? 0 : nk.a(videoCapabilities, i2, i3, d);
                    if (iA != 2) {
                        if (iA == 1) {
                            StringBuilder sbM = jl5.m(i2, i3, "sizeAndRate.cover, ", "x", "@");
                            sbM.append(d);
                            h(sbM.toString());
                            return false;
                        }
                        if (!a(videoCapabilities, i2, i3, d)) {
                            if (i2 < i3) {
                                str = this.a;
                                if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                                    StringBuilder sbM2 = jl5.m(i2, i3, "sizeAndRate.rotated, ", "x", "@");
                                    sbM2.append(d);
                                    StringBuilder sbO = dv9.o("AssumedSupport [", sbM2.toString(), "] [", str, ", ");
                                    sbO.append(this.b);
                                    sbO.append("] [");
                                    sbO.append(jya.b);
                                    sbO.append("]");
                                    te6.W(sbO.toString());
                                    return true;
                                }
                                StringBuilder sbM3 = jl5.m(i2, i3, "sizeAndRate.rotated, ", "x", "@");
                                sbM3.append(d);
                                StringBuilder sbO2 = dv9.o("AssumedSupport [", sbM3.toString(), "] [", str, ", ");
                                sbO2.append(this.b);
                                sbO2.append("] [");
                                sbO2.append(jya.b);
                                sbO2.append("]");
                                te6.W(sbO2.toString());
                                return true;
                            }
                            StringBuilder sbM4 = jl5.m(i2, i3, "sizeAndRate.support, ", "x", "@");
                            sbM4.append(d);
                            h(sbM4.toString());
                            return false;
                        }
                    }
                } else if (!a(videoCapabilities, i2, i3, d)) {
                    if (i2 < i3) {
                        str = this.a;
                        if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i3, i2, d)) {
                            StringBuilder sbM5 = jl5.m(i2, i3, "sizeAndRate.rotated, ", "x", "@");
                            sbM5.append(d);
                            StringBuilder sbO3 = dv9.o("AssumedSupport [", sbM5.toString(), "] [", str, ", ");
                            sbO3.append(this.b);
                            sbO3.append("] [");
                            sbO3.append(jya.b);
                            sbO3.append("]");
                            te6.W(sbO3.toString());
                            return true;
                        }
                    }
                    StringBuilder sbM6 = jl5.m(i2, i3, "sizeAndRate.support, ", "x", "@");
                    sbM6.append(d);
                    h(sbM6.toString());
                    return false;
                }
                return true;
            }

            public final void h(String str) {
                StringBuilder sbO = js1.o("NoSupport [", str, "] [");
                sbO.append(this.a);
                sbO.append(", ");
                sbO.append(this.b);
                sbO.append("] [");
                sbO.append(jya.b);
                sbO.append("]");
                te6.W(sbO.toString());
            }

            public final String toString() {
                return this.a;
            }
        }
