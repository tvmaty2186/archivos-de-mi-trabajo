package defpackage;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.imageutils.TiffUtil;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nl5 {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f3731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f3732i;
    public static final long j;
    public static final /* synthetic */ int k = 0;

    static {
        f6c.c(0);
        f6c.c(1);
        f6c.c(2);
        f6c.c(3);
        a = f6c.c(4);
        jl5.p(259, 260, 261, 262, 263);
        jl5.p(280, 281, 282, 283, 5);
        f6c.c(6);
        b = f6c.c(19);
        c = f6c.c(20);
        d = f6c.c(21);
        e = f6c.c(22);
        f = f6c.c(23);
        jl5.p(268, 269, 270, 271, 24);
        jl5.p(25, 26, 27, 28, 7);
        jl5.p(8, 9, 10, 11, 12);
        jl5.p(13, 14, 15, 16, 81);
        jl5.p(69, 17, 70, 18, 29);
        jl5.p(30, 31, 32, 33, 34);
        jl5.p(35, 36, 37, 38, 39);
        jl5.p(40, 41, 42, 43, 44);
        jl5.p(45, 46, 47, 48, 49);
        jl5.p(50, 51, 52, 53, 54);
        jl5.p(55, 56, 57, 58, 59);
        f6c.c(60);
        g = f6c.c(61);
        f6c.c(62);
        f6c.c(63);
        f6c.c(64);
        f6c.c(65);
        f3731h = f6c.c(66);
        f6c.c(67);
        f6c.c(112);
        f3732i = f6c.c(111);
        jl5.p(113, 114, 115, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        jl5.p(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 120, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        jl5.p(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 277, 278, 279);
        jl5.p(68, 71, 72, 76, 73);
        jl5.p(74, 75, 77, 78, 79);
        jl5.p(80, 82, 83, 84, 92);
        jl5.p(93, 94, 95, 96, 97);
        jl5.p(98, 99, 100, 101, 102);
        jl5.p(103, 104, 105, 106, 107);
        jl5.p(108, 109, 110, 188, PsExtractor.PRIVATE_STREAM_1);
        jl5.p(190, 191, 192, 193, 194);
        jl5.p(195, 196, 197, 198, 199);
        jl5.p(200, 201, 202, 203, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        jl5.p(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 134, 135);
        jl5.p(136, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 138, 139, 140);
        jl5.p(141, 142, 143, 144, 145);
        jl5.p(146, 147, 148, 149, 150);
        jl5.p(151, 152, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 154, 155);
        f6c.c(156);
        f6c.c(157);
        f6c.c(158);
        f6c.c(159);
        j = f6c.c(160);
        jl5.p(161, 162, 163, 126, 127);
        jl5.p(85, 86, 130, 87, 88);
        jl5.p(89, 90, 128, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 129);
        jl5.p(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 272, 273, TiffUtil.TIFF_TAG_ORIENTATION, 275);
        jl5.p(91, 164, 165, 166, 167);
        jl5.p(168, 169, 170, 171, 172);
        jl5.p(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 174, 175, 176, 177);
        jl5.p(178, 179, 180, 181, 182);
        jl5.p(183, 184, 185, 186, 187);
        jl5.p(204, 205, 206, 207, 208);
        jl5.p(209, 210, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 212, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
        jl5.p(Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 215, 216, 217, 218);
        jl5.p(Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 224);
        jl5.p(276, 225, 229, 230, 231);
        jl5.p(232, 233, 234, 235, 236);
        jl5.p(237, 238, 239, PsExtractor.VIDEO_STREAM_MASK, 241);
        jl5.p(242, 243, 244, 245, 246);
        jl5.p(247, 248, 249, 250, 251);
        jl5.p(252, 253, 254, 255, 256);
        jl5.p(257, 258, 264, 265, 266);
        jl5.p(267, 284, 285, 286, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
        f6c.c(288);
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }
}
