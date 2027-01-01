package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailActivity;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.facebook.react.views.text.TextTransform;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.common.VictorNoticeData;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import io.bidmachine.rendering.model.PrivacySheetParams$ActionType;
import java.io.EOFException;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.b;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f6c implements an9 {
    public static volatile vb0 a;
    public static final int[] b = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] c = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] d = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[][] e = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{TiffUtil.TIFF_TAG_ORIENTATION, TTAdConstant.STYLE_SIZE_RADIO_9_16, 232, 755, CommonGatewayClient.CODE_599, 524, EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 295, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 442, 428, 295, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, 263, 147, 593, 800, 571, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_LURL_VALUE, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 231, 390, 685, 330, 63, TTAdConstant.IMAGE_LIST_SIZE_CODE}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, MBSupportMuteAdType.INTERSTITIAL_VIDEO, 107, 505, 733, 877, 381, EventTypeExtended.EVENT_TYPE_EXTENDED_EXPAND_VALUE, 723, 476, 462, 172, 430, EventTypeExtended.EVENT_TYPE_EXTENDED_REWIND_VALUE, 858, 822, 543, 376, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 158, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, TTAdConstant.VIDEO_COVER_URL_CODE, 822, 93, 217, 208, 928, 244, 583, 620, 246, 148, 447, 631, 292, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_WIN_VALUE, 490, 704, 516, 258, 457, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_IMPRESSION_VALUE, 594, 723, 674, 292, 272, 96, 684, 432, 686, EventTypeExtended.EVENT_TYPE_EXTENDED_UNMUTE_VALUE, 860, 569, 193, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 129, 186, 236, MBSupportMuteAdType.INTERSTITIAL_VIDEO, 192, 775, 278, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, 507, 48, 228, 821, 808, 898, 784, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_DISMISSING_VALUE, 627, 378, 382, 262, 380, EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE, 754, 336, 89, EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE, 87, 432, 670, EventTypeExtended.EVENT_TYPE_EXTENDED_CREATIVE_VIEW_VALUE, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_VALUE, 34, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 330, 539, 297, 827, 865, 37, 517, 834, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 550, 86, EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_EXPIRED_VALUE, 786, 138, 720, 858, 194, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, 913, 275, 190, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 540, 913, EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE, Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE, 799, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 439, TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE, 592, 668, 353, 859, 370, 694, 325, PsExtractor.VIDEO_STREAM_MASK, 216, 257, 284, 549, 209, 884, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 70, 329, 793, 490, TiffUtil.TIFF_TAG_ORIENTATION, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, EventTypeExtended.EVENT_TYPE_EXTENDED_LURL_VALUE, 712, 19, 358, 399, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_WIN_VALUE, 103, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_INVALIDATED_VALUE, 90, 2, 290, 743, 199, 655, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_FINISHED_VALUE, 329, 49, EventTypeExtended.EVENT_TYPE_EXTENDED_NURL_VALUE, 580, 355, 588, 188, 462, 10, 134, 628, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 479, 130, 739, 71, 263, Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 374, 601, 192, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 142, 673, 687, 234, 722, 384, 177, 752, EventTypeExtended.EVENT_TYPE_EXTENDED_SKIP_VALUE, 640, 455, 193, 689, 707, EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_LOSS_VALUE, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 49, 795, 32, 144, 500, 238, 836, 394, 280, 566, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, EventTypeExtended.EVENT_TYPE_EXTENDED_REWIND_VALUE, 441, 180, 791, 893, 754, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 383, 228, 749, 760, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 54, 297, 134, 54, 834, 299, 922, 191, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_PAID_VALUE, 532, EventTypeExtended.EVENT_TYPE_EXTENDED_REWIND_VALUE, 829, PsExtractor.PRIVATE_STREAM_1, 20, 167, 29, 872, 449, 83, TTAdConstant.AD_ID_IS_NULL_CODE, 41, 656, 505, 579, 481, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, CommonGatewayClient.CODE_599, 428, 207, TTAdConstant.IMAGE_LIST_CODE, 574, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 498, 285, 380, 350, 492, 197, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, 520, 435, 543, 203, TTAdConstant.STYLE_SIZE_RADIO_2_3, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, TTAdConstant.DOWNLOAD_URL_CODE, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 272, 383, 800, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, MBSupportMuteAdType.INTERSTITIAL_VIDEO, 536, 561, 76, 653, 899, 729, 567, 744, 390, EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE, 192, 516, 258, PsExtractor.VIDEO_STREAM_MASK, 518, 794, 395, 768, 848, 51, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 384, 168, 190, 826, 328, 596, 786, 303, 570, 381, TTAdConstant.VIDEO_COVER_URL_CODE, 641, 156, 237, 151, CommonGatewayClient.CODE_TOO_MANY_REQUESTS, 531, 207, 676, 710, 89, 168, Sdk.SDKError.Reason.AD_EXPIRED_VALUE, TTAdConstant.AD_ID_IS_NULL_CODE, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_LOADED_VALUE, 452, 167, 342, 244, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 35, 463, 651, 51, 699, 591, 452, 578, 37, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 298, 332, 552, 43, 427, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, 777, 475, 850, 764, 364, 578, 911, 283, 711, 472, 420, 245, 288, 594, 394, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, 327, 589, 777, 699, 688, 43, TTAdConstant.DOWNLOAD_URL_CODE, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_DISMISSING_VALUE, 713, 159, 672, 729, 624, 59, 193, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 158, 209, 563, 564, 343, 693, 109, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE, 563, 365, 181, 772, 677, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, 248, 353, 708, TTAdConstant.IMAGE_LIST_SIZE_CODE, 579, 870, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE, 841, 632, 860, 289, 536, 35, 777, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE, 586, 424, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, 184, 45, 787, 680, 18, 66, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 369, 54, 492, 228, EventTypeExtended.EVENT_TYPE_EXTENDED_COLLAPSE_VALUE, 830, 922, 437, 519, 644, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_EXPIRED_VALUE, 789, 420, Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 441, 207, 300, 892, 827, 141, 537, 381, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE, 56, 252, 341, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, 756, 665, 397, 808, 851, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE, 473, 795, 378, 31, 647, 915, 459, EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_WIN_VALUE, 590, 731, 425, 216, 548, 249, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 881, 699, 535, 673, 782, 210, 815, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_EXPIRED_VALUE, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, 422, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_IMPRESSION_VALUE, 817, 187, 62, 16, 425, 535, 336, 286, 437, 375, 273, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 296, 183, 923, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, 424, 242, 749, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 54, 669, Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE, 486, 721, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 46, 656, 447, 171, EventTypeExtended.EVENT_TYPE_EXTENDED_CREATIVE_VIEW_VALUE, 464, 190, 531, 297, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, TTAdConstant.IMAGE_CODE, 877, 669, 141, 919, 45, 780, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 164, 332, 899, 165, 726, 600, 325, 498, 655, 357, 752, 768, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 849, 647, 63, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, 863, 251, 366, Sdk.SDKError.Reason.AD_EXPIRED_VALUE, 282, 738, 675, TTAdConstant.IMAGE_LIST_SIZE_CODE, 389, 244, 31, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 303, 263}};
    public static final Object f = new Object();
    public static volatile xo g;

    public static /* synthetic */ void A(ImageView imageView, String str, Integer num, Integer num2, Float f2, Pair pair, boolean z, Integer num3, int i2) {
        Boolean bool = Boolean.TRUE;
        Integer num4 = (i2 & 8) != 0 ? null : num2;
        Float f3 = (i2 & 16) != 0 ? null : f2;
        if ((i2 & 32) != 0) {
            bool = Boolean.FALSE;
        }
        z(imageView, str, num, num4, f3, bool, (i2 & 64) != 0 ? null : pair, (i2 & 128) == 0, (i2 & 256) == 0, (i2 & 512) != 0 ? false : z, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : num3);
    }

    public static TypedArray B(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static final HashMap C(String str, Serializable serializable) {
        return b.f(new Pair(str, serializable));
    }

    public static final HashMap D(String str, Serializable serializable, String str2, Serializable serializable2, String str3, Serializable serializable3) {
        return b.f(new Pair(str, serializable), new Pair(str2, serializable2), new Pair(str3, serializable3));
    }

    public static final HashMap E(String str, String str2) {
        return b.f(new Pair("bubbled", str), new Pair("captured", str2));
    }

    public static final h78 H(String str) {
        Object objH;
        PrivacySheetParams$ActionType privacySheetParams$ActionType;
        Object objM806constructorimpl;
        Bitmap bitmap;
        byte[] bArrDecode;
        str.getClass();
        try {
            px8 px8Var = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("title");
            strOptString.getClass();
            String strOptString2 = jSONObject.optString("subtitle");
            strOptString2.getClass();
            String strOptString3 = jSONObject.optString("footer_title");
            strOptString3.getClass();
            String strOptString4 = jSONObject.optString("footer_text");
            strOptString4.getClass();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONArray jSONArray = jSONArrayOptJSONArray;
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                jSONObject2.getClass();
                String strOptString5 = jSONObject2.optString("type");
                strOptString5.getClass();
                PrivacySheetParams$ActionType[] privacySheetParams$ActionTypeArrValues = PrivacySheetParams$ActionType.values();
                int length2 = privacySheetParams$ActionTypeArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        privacySheetParams$ActionType = null;
                        break;
                    }
                    PrivacySheetParams$ActionType privacySheetParams$ActionType2 = privacySheetParams$ActionTypeArrValues[i3];
                    if (d.q(privacySheetParams$ActionType2.name(), strOptString5, true)) {
                        privacySheetParams$ActionType = privacySheetParams$ActionType2;
                        break;
                    }
                    i3++;
                }
                if (privacySheetParams$ActionType != null) {
                    String strOptString6 = jSONObject2.optString("title");
                    strOptString6.getClass();
                    String strOptString7 = jSONObject2.optString("data");
                    strOptString7.getClass();
                    String strOptString8 = jSONObject2.optString(RewardPlus.ICON);
                    strOptString8.getClass();
                    if (StringsKt.V(strOptString8)) {
                        strOptString8 = null;
                    }
                    if (strOptString8 != null) {
                        try {
                            px8 px8Var2 = Result.Companion;
                            byte[] bytes = strOptString8.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            try {
                                bArrDecode = Base64.decode(bytes, 2);
                            } catch (Throwable unused) {
                                bArrDecode = null;
                            }
                            try {
                                objM806constructorimpl = Result.m806constructorimpl(bArrDecode == null ? null : BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                            } catch (Throwable th) {
                                th = th;
                                px8 px8Var3 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (Result.m812isFailureimpl(objM806constructorimpl)) {
                            objM806constructorimpl = null;
                        }
                        bitmap = (Bitmap) objM806constructorimpl;
                    } else {
                        bitmap = null;
                    }
                    arrayList.add(new g78(privacySheetParams$ActionType, strOptString6, strOptString7, bitmap));
                }
            }
            objH = Result.m806constructorimpl(new h78(strOptString, strOptString2, arrayList, strOptString3, strOptString4));
        } catch (Throwable th3) {
            px8 px8Var4 = Result.Companion;
            objH = y02.h(th3);
        }
        return (h78) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public static uj6 I(di3 di3Var, boolean z) {
        kd4 kd4Var = z ? null : pr4.k;
        gl7 gl7Var = new gl7(10);
        uj6 uj6VarK0 = null;
        int i2 = 0;
        while (true) {
            try {
                di3Var.peekFully(gl7Var.a, 0, 10);
                gl7Var.F(0);
                if (gl7Var.w() != 4801587) {
                    break;
                }
                gl7Var.G(3);
                int iS = gl7Var.s();
                int i3 = iS + 10;
                if (uj6VarK0 == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(gl7Var.a, 0, bArr, 0, 10);
                    di3Var.peekFully(bArr, 10, iS);
                    uj6VarK0 = new pr4(kd4Var).k0(i3, bArr);
                } else {
                    di3Var.advancePeekPosition(iS);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        di3Var.resetPeekPosition();
        di3Var.advancePeekPosition(i2);
        if (uj6VarK0 == null || uj6VarK0.a.length == 0) {
            return null;
        }
        return uj6VarK0;
    }

    public static final List J(n29 n29Var) {
        int iK = ki1.k(n29Var, "id");
        int iK2 = ki1.k(n29Var, "seq");
        int iK3 = ki1.k(n29Var, "from");
        int iK4 = ki1.k(n29Var, TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO);
        ListBuilder listBuilderA = a.a();
        while (n29Var.N()) {
            listBuilderA.add(new fx3((int) n29Var.getLong(iK), (int) n29Var.getLong(iK2), n29Var.t0(iK3), n29Var.t0(iK4)));
        }
        return CollectionsKt.h0(listBuilderA.build());
    }

    public static final y6a K(boolean z, String str, g29 g29Var) {
        n29 n29VarO = g29Var.O("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iK = ki1.k(n29VarO, "seqno");
            int iK2 = ki1.k(n29VarO, BidResponsedEx.KEY_CID);
            int iK3 = ki1.k(n29VarO, "name");
            int iK4 = ki1.k(n29VarO, CampaignEx.JSON_KEY_DESC);
            if (iK != -1 && iK2 != -1 && iK3 != -1 && iK4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (n29VarO.N()) {
                    if (((int) n29VarO.getLong(iK2)) >= 0) {
                        int i2 = (int) n29VarO.getLong(iK);
                        String strT0 = n29VarO.t0(iK3);
                        String str2 = n29VarO.getLong(iK4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i2), strT0);
                        linkedHashMap2.put(Integer.valueOf(i2), str2);
                    }
                }
                List listI0 = CollectionsKt.i0(linkedHashMap.entrySet(), new se7(28));
                ArrayList arrayList = new ArrayList(dd1.o(listI0, 10));
                Iterator it = listI0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listQ0 = CollectionsKt.q0(arrayList);
                List listI1 = CollectionsKt.i0(linkedHashMap2.entrySet(), new se7(29));
                ArrayList arrayList2 = new ArrayList(dd1.o(listI1, 10));
                Iterator it2 = listI1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                y6a y6aVar = new y6a(str, listQ0, CollectionsKt.q0(arrayList2), z);
                abc.t(n29VarO, null);
                return y6aVar;
            }
            abc.t(n29VarO, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public static b72 L(gl7 gl7Var) {
        gl7Var.G(1);
        int iW = gl7Var.w();
        long j = ((long) gl7Var.b) + ((long) iW);
        int i2 = iW / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jN = gl7Var.n();
            if (jN == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jN;
            jArrCopyOf2[i3] = gl7Var.n();
            gl7Var.G(2);
        }
        gl7Var.G((int) (j - ((long) gl7Var.b)));
        return new b72(14, jArrCopyOf, jArrCopyOf2);
    }

    public static final void M(String str, Map map) {
        String str2;
        Unit unit;
        str.getClass();
        map.getClass();
        if (map.isEmpty()) {
            str2 = str;
        } else {
            str2 = str + " " + map;
        }
        zy5.a.f("CMSRN", str2);
        try {
            px8 px8Var = Result.Companion;
            xo xoVar = g;
            if (xoVar != null) {
                xoVar.invoke(str, map);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public static void N(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static void O(String str) {
        throw new IllegalArgumentException(do3.j("Unsupported type: ", str, ". ", yz0.h("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    public static final void P(PlayInfo playInfo, Integer num) {
        List<PlayMapInfo> multiMap;
        playInfo.getClass();
        Integer multiBit = playInfo.getMultiBit();
        PlayMapInfo playMapInfo = null;
        Object obj = null;
        playMapInfo = null;
        if ((multiBit != null ? multiBit.intValue() : 0) >= 1 && (multiMap = playInfo.getMultiMap()) != null) {
            for (Object obj2 : multiMap) {
                if (((PlayMapInfo) obj2).getDpi() == (num == null ? Integer.valueOf(playInfo.getMultiDpi()) : num).intValue()) {
                    obj = obj2;
                    break;
                }
            }
            playMapInfo = (PlayMapInfo) obj;
        }
        playInfo.setCurrentMapInfo(playMapInfo);
    }

    public static Object Q(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        j2b.h(dv9.l(dv9.o("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    public static void R(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static final long c(int i2) {
        long j = ((long) i2) << 32;
        int i3 = nl5.k;
        return j;
    }

    public static vb0 d() {
        vb0 vb0Var;
        vb0 vb0Var2 = a;
        if (vb0Var2 != null) {
            return vb0Var2;
        }
        synchronized (f6c.class) {
            try {
                vb0Var = a;
                if (vb0Var == null) {
                    vb0Var = new vb0();
                    a = vb0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return vb0Var;
    }

    public static final boolean e(c cVar) {
        return androidx.compose.ui.semantics.b.a(cVar.f(), androidx.compose.ui.semantics.d.f166i) == null;
    }

    public static final l86 f(Matcher matcher, int i2, CharSequence charSequence) {
        if (matcher.find(i2)) {
            return new l86(matcher, charSequence);
        }
        return null;
    }

    public static final l86 g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new l86(matcher, charSequence);
        }
        return null;
    }

    public static final int h(Set set) {
        Iterator it = set.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((RegexOption) it.next()).getValue();
        }
        return value;
    }

    public static ul6 i(JSONObject jSONObject) {
        float[] fArr;
        float[] fArr2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("use_case");
            String string2 = jSONObject.getString("asset_uri");
            String strOptString = jSONObject.optString("rules_uri", null);
            int i2 = jSONObject.getInt("version_id");
            wl6 wl6Var = wl6.a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            Set set = st1.a;
            if (set.contains(wl6.class)) {
                fArr2 = null;
            } else {
                try {
                    if (set.contains(wl6Var) || jSONArray == null) {
                        fArr = null;
                        fArr2 = fArr;
                    } else {
                        try {
                            fArr = new float[jSONArray.length()];
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                try {
                                    String string3 = jSONArray.getString(i3);
                                    string3.getClass();
                                    fArr[i3] = Float.parseFloat(string3);
                                } catch (JSONException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            st1.a(wl6Var, th);
                            fArr = null;
                        }
                        fArr2 = fArr;
                    }
                } catch (Throwable th2) {
                    st1.a(wl6.class, th2);
                    fArr2 = null;
                }
            }
            string.getClass();
            string2.getClass();
            return new ul6(string, string2, strOptString, i2, fArr2);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static bv3 j(Context context) {
        ProviderInfo providerInfo;
        oc2 oc2Var;
        ApplicationInfo applicationInfo;
        int i2 = 7;
        ck6 t72Var = Build.VERSION.SDK_INT >= 28 ? new t72(i2) : new ck6(i2);
        PackageManager packageManager = context.getPackageManager();
        abc.q(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            oc2Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrM = t72Var.m(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrM) {
                    arrayList.add(signature.toByteArray());
                }
                oc2Var = new oc2(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                oc2Var = null;
            }
        }
        if (oc2Var == null) {
            return null;
        }
        return new bv3(new av3(context, oc2Var));
    }

    public static void k(ul6 ul6Var, ArrayList arrayList) {
        File[] fileArrListFiles;
        String str = ul6Var.a;
        int i2 = ul6Var.d;
        File fileK = oya.k();
        if (fileK != null && (fileArrListFiles = fileK.listFiles()) != null && fileArrListFiles.length != 0) {
            String str2 = str + '_' + i2;
            for (File file : fileArrListFiles) {
                String name = file.getName();
                name.getClass();
                if (d.y(name, str, false) && !d.y(name, str2, false)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i2;
        String str4 = ul6Var.b;
        kw3 kw3Var = new kw3(arrayList, 17);
        File file2 = new File(oya.k(), str3);
        if (str4 == null || file2.exists()) {
            kw3Var.b(file2);
        } else {
            new pl3(str4, file2, kw3Var).execute(new String[0]);
        }
    }

    public static final l79 l(int i2, ArrayList arrayList) {
        arrayList.getClass();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((l79) arrayList.get(i3)).a == i2) {
                return (l79) arrayList.get(i3);
            }
        }
        return null;
    }

    public static final e m(e eVar, Function1 function1) {
        for (e eVarJ = eVar.j(); eVarJ != null; eVarJ = eVarJ.j()) {
            if (((Boolean) function1.invoke(eVarJ)).booleanValue()) {
                return eVarJ;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static cf4 n(HallBookBean hallBookBean) {
        List listQ0;
        bf4 bf4Var;
        HallBannerInfo hallPic;
        hallBookBean.getClass();
        String book_pic = hallBookBean.getBook_pic();
        String static_pic = hallBookBean.getStatic_pic();
        String gif_pic = hallBookBean.getGif_pic();
        String title = hallBookBean.getTitle();
        String book_title = hallBookBean.getBook_title();
        String special_desc = hallBookBean.getSpecial_desc();
        List<String> theme = hallBookBean.getTheme();
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        long read_count = hallBookBean.getRead_count();
        long score = hallBookBean.getScore();
        int chapter_index = hallBookBean.getChapter_index();
        int chapter_count = hallBookBean.getChapter_count();
        int readEpisode = hallBookBean.getReadEpisode();
        int read_progress = hallBookBean.getRead_progress();
        long read_sec = hallBookBean.getRead_sec();
        long duration = hallBookBean.getDuration();
        int display_type = hallBookBean.getDisplay_type();
        int display_continue = hallBookBean.getDisplay_continue();
        int iIs_preview = hallBookBean.is_preview();
        long online_at = hallBookBean.getOnline_at();
        String online_at_timeline_text = hallBookBean.getOnline_at_timeline_text();
        int set_remind = hallBookBean.getSet_remind();
        int free_status = hallBookBean.getFree_status();
        String free_date = hallBookBean.getFree_date();
        int get_coupon_status = hallBookBean.getGet_coupon_status();
        String trailer_bookshelf_color = hallBookBean.getTrailer_bookshelf_color();
        List<TagBean> tag_list = hallBookBean.getTag_list();
        RankTag rank_tag = hallBookBean.getRank_tag();
        String copywriting = hallBookBean.getCopywriting();
        int book_type = hallBookBean.getBook_type();
        int item_type = hallBookBean.getItem_type();
        List<HallActorRankBean> actor_rank_list = hallBookBean.getActor_rank_list();
        Object pl9Var = null;
        if (actor_rank_list == null) {
            listQ0 = null;
        } else {
            if (hallBookBean.getContent_type() != 2) {
                actor_rank_list = null;
            }
            if (actor_rank_list != null) {
                listQ0 = CollectionsKt.q0(actor_rank_list);
            } else {
                listQ0 = null;
            }
        }
        Integer numValueOf = Integer.valueOf(hallBookBean.getRanking_rule());
        List list = listQ0;
        if (hallBookBean.getContent_type() != 2) {
            numValueOf = null;
        }
        Integer ranking_period = hallBookBean.getContent_type() == 2 ? hallBookBean.getRanking_period() : null;
        PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
        zxa zxaVar = userPreference == null ? null : new zxa(userPreference.getScene(), userPreference.getTitle(), userPreference.getDesc(), userPreference.getTasteProfile(), userPreference.getSplitGroup());
        HallBookSeries series = hallBookBean.getSeries();
        if (series == null) {
            bf4Var = null;
        } else {
            boolean z = hallBookBean.getItem_type() == 6;
            bf4Var = new bf4(z ? null : series.getGradient_list(), z ? series.getList_gradient_list() : null, z ? null : series.getBk_color(), series.getName(), series.getTitle(), hallBookBean.getItem_type() == 6 ? series.getSort_name() : null, series.getId(), hya.k0(series), z ? hya.l0(series) : EmptyList.INSTANCE);
        }
        dr7 dr7VarZ = lu0.z(hallBookBean);
        if (hallBookBean.getItem_type() == 4 && (hallPic = hallBookBean.getHallPic()) != null) {
            String pic = hallPic.getPic();
            int jump_type = hallPic.getJump_type();
            int app_page = hallPic.getApp_page();
            BannerJumpParam jump_param = hallPic.getJump_param();
            pl9Var = new pl9(pic, jump_type, app_page, jump_param != null ? BannerJumpParam.copy$default(jump_param, 0, null, null, null, null, null, null, 0L, 0L, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, 4194303, null) : null);
        }
        return new cf4(book_pic, static_pic, gif_pic, title, book_title, special_desc, theme, book_mark, read_count, score, chapter_index, chapter_count, readEpisode, read_progress, read_sec, duration, display_type, display_continue, iIs_preview, online_at, online_at_timeline_text, set_remind, free_status, free_date, get_coupon_status, trailer_bookshelf_color, tag_list, rank_tag, copywriting, book_type, item_type, list, numValueOf, ranking_period, zxaVar, bf4Var, dr7VarZ, pl9Var, hya.X(hallBookBean) ? hya.h0(hallBookBean.getRank_list()) : EmptyList.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static e9a o(j56 j56Var) {
        Collection collectionL0;
        TextTransform textTransform;
        j56Var.getClass();
        e9a e9aVar = new e9a();
        e9aVar.a = Float.NaN;
        e9aVar.c = true;
        e9aVar.d = Float.NaN;
        e9aVar.f = Float.NaN;
        e9aVar.g = -1;
        e9aVar.f2668h = -1.0f;
        e9aVar.f2669i = -1.0f;
        e9aVar.j = Float.NaN;
        e9aVar.k = TextTransform.NONE;
        e9aVar.p = -1;
        e9aVar.q = -1;
        e9aVar.u = 0;
        e9aVar.y = 1426063360;
        Iterator it = j56Var.iterator();
        while (it.hasNext()) {
            i56 i56Var = (i56) it.next();
            switch (i56Var.getKey()) {
                case 0:
                    Integer numValueOf = Integer.valueOf(i56Var.getIntValue());
                    e9aVar.b = true;
                    e9aVar.t = numValueOf;
                    break;
                case 1:
                    Integer numValueOf2 = Integer.valueOf(i56Var.getIntValue());
                    e9aVar.e = true;
                    e9aVar.u = numValueOf2;
                    break;
                case 2:
                    e9aVar.f = (float) i56Var.getDoubleValue();
                    break;
                case 3:
                    e9aVar.r = i56Var.getStringValue();
                    break;
                case 4:
                    e9aVar.b((float) i56Var.getDoubleValue());
                    break;
                case 6:
                    e9aVar.q = iw6.R(i56Var.getStringValue());
                    break;
                case 7:
                    e9aVar.p = iw6.P(i56Var.getStringValue());
                    break;
                case 8:
                    j56 j56VarB = i56Var.b();
                    if (j56VarB.getC() == 0) {
                        e9aVar.s = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = j56VarB.iterator();
                        while (it2.hasNext()) {
                            String stringValue = ((i56) it2.next()).getStringValue();
                            switch (stringValue.hashCode()) {
                                case -1983120972:
                                    if (stringValue.equals("stylistic-thirteen")) {
                                        arrayList.add("'ss13'");
                                    }
                                    break;
                                case -1933522176:
                                    if (stringValue.equals("stylistic-fifteen")) {
                                        arrayList.add("'ss15'");
                                    }
                                    break;
                                case -1534462052:
                                    if (stringValue.equals("stylistic-eighteen")) {
                                        arrayList.add("'ss18'");
                                    }
                                    break;
                                case -1195362251:
                                    if (stringValue.equals("proportional-nums")) {
                                        arrayList.add("'pnum'");
                                    }
                                    break;
                                case -1061392823:
                                    if (stringValue.equals("lining-nums")) {
                                        arrayList.add("'lnum'");
                                    }
                                    break;
                                case -771984547:
                                    if (stringValue.equals("tabular-nums")) {
                                        arrayList.add("'tnum'");
                                    }
                                    break;
                                case -659678800:
                                    if (stringValue.equals("oldstyle-nums")) {
                                        arrayList.add("'onum'");
                                    }
                                    break;
                                case 296506098:
                                    if (stringValue.equals("stylistic-eight")) {
                                        arrayList.add("'ss08'");
                                    }
                                    break;
                                case 309330544:
                                    if (stringValue.equals("stylistic-seven")) {
                                        arrayList.add("'ss07'");
                                    }
                                    break;
                                case 310339585:
                                    if (stringValue.equals("stylistic-three")) {
                                        arrayList.add("'ss03'");
                                    }
                                    break;
                                case 604478526:
                                    if (stringValue.equals("stylistic-eleven")) {
                                        arrayList.add("'ss11'");
                                    }
                                    break;
                                case 979426287:
                                    if (stringValue.equals("stylistic-five")) {
                                        arrayList.add("'ss05'");
                                    }
                                    break;
                                case 979432035:
                                    if (stringValue.equals("stylistic-four")) {
                                        arrayList.add("'ss04'");
                                    }
                                    break;
                                case 979664367:
                                    if (stringValue.equals("stylistic-nine")) {
                                        arrayList.add("'ss09'");
                                    }
                                    break;
                                case 1001434505:
                                    if (stringValue.equals("stylistic-one")) {
                                        arrayList.add("'ss01'");
                                    }
                                    break;
                                case 1001438213:
                                    if (stringValue.equals("stylistic-six")) {
                                        arrayList.add("'ss06'");
                                    }
                                    break;
                                case 1001439040:
                                    if (stringValue.equals("stylistic-ten")) {
                                        arrayList.add("'ss10'");
                                    }
                                    break;
                                case 1001439599:
                                    if (stringValue.equals("stylistic-two")) {
                                        arrayList.add("'ss02'");
                                    }
                                    break;
                                case 1030714463:
                                    if (stringValue.equals("stylistic-sixteen")) {
                                        arrayList.add("'ss16'");
                                    }
                                    break;
                                case 1044065430:
                                    if (stringValue.equals("stylistic-twelve")) {
                                        arrayList.add("'ss12'");
                                    }
                                    break;
                                case 1044067310:
                                    if (stringValue.equals("stylistic-twenty")) {
                                        arrayList.add("'ss20'");
                                    }
                                    break;
                                case 1183323111:
                                    if (stringValue.equals("small-caps")) {
                                        arrayList.add("'smcp'");
                                    }
                                    break;
                                case 1463562569:
                                    if (stringValue.equals("stylistic-nineteen")) {
                                        arrayList.add("'ss19'");
                                    }
                                    break;
                                case 1648446397:
                                    if (stringValue.equals("stylistic-fourteen")) {
                                        arrayList.add("'ss14'");
                                    }
                                    break;
                                case 2097122634:
                                    if (stringValue.equals("stylistic-seventeen")) {
                                        arrayList.add("'ss17'");
                                    }
                                    break;
                            }
                        }
                        e9aVar.s = TextUtils.join(", ", arrayList);
                    }
                    break;
                case 9:
                    boolean zA = i56Var.a();
                    if (zA != e9aVar.c) {
                        e9aVar.c = zA;
                        e9aVar.b(e9aVar.f2668h);
                        e9aVar.c(e9aVar.f2669i);
                    }
                    break;
                case 10:
                    e9aVar.j = (float) i56Var.getDoubleValue();
                    break;
                case 11:
                    e9aVar.c((float) i56Var.getDoubleValue());
                    break;
                case 15:
                    String stringValue2 = i56Var.getStringValue();
                    e9aVar.l = false;
                    e9aVar.m = false;
                    List<String> listSplit = new Regex("-").split(stringValue2, 0);
                    if (!listSplit.isEmpty()) {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                if (listIterator.previous().length() != 0) {
                                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                                    break;
                                }
                            } else {
                                collectionL0 = EmptyList.INSTANCE;
                            }
                        }
                    } else {
                        collectionL0 = EmptyList.INSTANCE;
                    }
                    for (String str : (String[]) collectionL0.toArray(new String[0])) {
                        if (TtmlNode.UNDERLINE.equals(str)) {
                            e9aVar.l = true;
                        } else if ("strikethrough".equals(str)) {
                            e9aVar.m = true;
                        }
                    }
                    break;
                case 18:
                    float doubleValue = (float) i56Var.getDoubleValue();
                    if (doubleValue != e9aVar.x) {
                        e9aVar.x = doubleValue;
                    }
                    break;
                case 19:
                    int intValue = i56Var.getIntValue();
                    if (intValue != e9aVar.y) {
                        e9aVar.y = intValue;
                    }
                    break;
                case 20:
                    e9aVar.v = jr0.U((float) i56Var.getDoubleValue());
                    break;
                case 21:
                    e9aVar.w = jr0.U((float) i56Var.getDoubleValue());
                    break;
                case 23:
                    String stringValue3 = i56Var.getStringValue();
                    int iHashCode = stringValue3.hashCode();
                    if (iHashCode != -1038130864) {
                        if (iHashCode != 107498) {
                            if (iHashCode != 113258 || !stringValue3.equals("rtl")) {
                                xi3.o("ReactNative", "Invalid layoutDirection: ".concat(stringValue3));
                            }
                        } else if (!stringValue3.equals("ltr")) {
                            xi3.o("ReactNative", "Invalid layoutDirection: ".concat(stringValue3));
                        }
                    } else if (!stringValue3.equals(AdError.UNDEFINED_DOMAIN)) {
                        xi3.o("ReactNative", "Invalid layoutDirection: ".concat(stringValue3));
                    }
                    break;
                case 24:
                    String stringValue4 = i56Var.getStringValue();
                    ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
                    e9aVar.n = wg8.b(stringValue4);
                    break;
                case 26:
                    e9aVar.o = (ReactAccessibilityDelegate$Role) ReactAccessibilityDelegate$Role.getEntries().get(i56Var.getIntValue());
                    break;
                case 27:
                    String stringValue5 = i56Var.getStringValue();
                    switch (stringValue5) {
                        case "capitalize":
                            textTransform = TextTransform.CAPITALIZE;
                            break;
                        case "lowercase":
                            textTransform = TextTransform.LOWERCASE;
                            break;
                        case "none":
                            textTransform = TextTransform.NONE;
                            break;
                        case "uppercase":
                            textTransform = TextTransform.UPPERCASE;
                            break;
                        default:
                            xi3.o("ReactNative", "Invalid textTransform: ".concat(stringValue5));
                            textTransform = TextTransform.NONE;
                            break;
                    }
                    e9aVar.k = textTransform;
                    break;
                case 29:
                    float doubleValue2 = (float) i56Var.getDoubleValue();
                    if (doubleValue2 != e9aVar.d) {
                        e9aVar.d = doubleValue2;
                        e9aVar.b(e9aVar.f2668h);
                        e9aVar.c(e9aVar.f2669i);
                    }
                    break;
            }
        }
        return e9aVar;
    }

    public static PendingIntent p(Context context, int i2, Intent intent) {
        return PendingIntent.getActivity(context, i2, intent, 201326592);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    public static final void q(Region region, c cVar, LinkedHashMap linkedHashMap, c cVar2) {
        bp8 bp8VarL;
        e eVar;
        ua9 ua9VarB;
        int i2 = cVar.f;
        e eVar2 = cVar2.g;
        int i3 = cVar2.f;
        boolean z = (eVar2.t && eVar2.q()) ? false : true;
        if (!region.isEmpty() || i3 == i2) {
            if (!z || cVar2.c) {
                ua9 ua9Var = cVar2.a;
                if (cVar2.e.b && (ua9VarB = sa2.B(cVar2.g)) != null) {
                    ua9Var = ua9VarB;
                }
                if (!ua9Var.d) {
                    bp8VarL = bp8.e;
                    break;
                }
                Object objA = androidx.compose.ui.semantics.b.a(((va9) ua9Var.b).b, sa9.b);
                f fVar = ua9Var.a;
                if (objA == null) {
                    bp8VarL = lu0.l(fVar);
                } else {
                    if (!fVar.Z()) {
                        bp8VarL = bp8.e;
                        break;
                    }
                    f fVarY = lu0.y(fVar);
                    rr6 rr6Var = fVar.r;
                    if (rr6Var == null) {
                        rr6Var = new rr6();
                        rr6Var.b = 0.0f;
                        rr6Var.c = 0.0f;
                        rr6Var.d = 0.0f;
                        rr6Var.e = 0.0f;
                        fVar.r = rr6Var;
                    }
                    long jH = fVar.H(fVar.R());
                    rr6Var.b = -mm9.d(jH);
                    rr6Var.c = -mm9.b(jH);
                    rr6Var.d = mm9.d(jH) + fVar.g();
                    rr6Var.e = mm9.b(jH) + ((int) (fVar.c & 4294967295L));
                    while (true) {
                        if (fVar == fVarY) {
                            bp8VarL = new bp8(rr6Var.b, rr6Var.c, rr6Var.d, rr6Var.e);
                            break;
                        }
                        fVar.h0(rr6Var, false, true);
                        if (rr6Var.b()) {
                            bp8VarL = bp8.e;
                            break;
                        } else {
                            fVar = fVar.f;
                            fVar.getClass();
                        }
                    }
                }
                Rect rectH0 = in7.H0(bp8VarL);
                Region region2 = new Region();
                region2.set(rectH0);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (region2.op(region, region2, Region.Op.INTERSECT)) {
                    Integer numValueOf = Integer.valueOf(i3);
                    Rect bounds = region2.getBounds();
                    bounds.getClass();
                    linkedHashMap.put(numValueOf, new wa9(cVar2, bounds));
                    List listE = cVar2.e(false);
                    for (int size = listE.size() - 1; -1 < size; size--) {
                        q(region, cVar, linkedHashMap, (c) listE.get(size));
                    }
                    region.op(rectH0, region, Region.Op.REVERSE_DIFFERENCE);
                    return;
                }
                if (cVar2.c) {
                    c cVarG = cVar2.g();
                    linkedHashMap.put(Integer.valueOf(i3), new wa9(cVar2, in7.H0((cVarG == null || (eVar = cVarG.g) == null || !eVar.t) ? new bp8(0.0f, 0.0f, 10.0f, 10.0f) : cVarG.d())));
                } else if (i3 == -1) {
                    Integer numValueOf2 = Integer.valueOf(i3);
                    Rect bounds2 = region2.getBounds();
                    bounds2.getClass();
                    linkedHashMap.put(numValueOf2, new wa9(cVar2, bounds2));
                }
            }
        }
    }

    public static int r(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId != 0 ? i2 : i3;
    }

    public static VictorNoticeDialog s(int i2, VictorNoticeData victorNoticeData) {
        victorNoticeData.getClass();
        VictorNoticeDialog victorNoticeDialog = new VictorNoticeDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("show_time", i2);
        bundle.putSerializable("message_data", victorNoticeData);
        victorNoticeDialog.setArguments(bundle);
        return victorNoticeDialog;
    }

    public static ColorStateList t(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") == null) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i2 = typedValue.type;
        if (i2 == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i2 >= 28 && i2 <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = yd1.a;
        try {
            return yd1.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e2) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
            return null;
        }
    }

    public static wj1 u(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        wj1 wj1VarB;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new wj1((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                wj1VarB = wj1.b(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                wj1VarB = null;
            }
            if (wj1VarB != null) {
                return wj1VarB;
            }
        }
        return new wj1((Shader) null, (ColorStateList) null, 0);
    }

    public static int v(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2, int i3) {
        return !x(xmlPullParser, str) ? i3 : typedArray.getInt(i2, i3);
    }

    public static final UrlTypeInfo w(PlayInfo playInfo) {
        playInfo.getClass();
        Integer multiBit = playInfo.getMultiBit();
        if ((multiBit != null ? multiBit.intValue() : 0) < 1) {
            String bitrate = playInfo.getBitrate();
            if (bitrate == null) {
                bitrate = "";
            }
            String encode = playInfo.getEncode();
            return new UrlTypeInfo(bitrate, encode != null ? encode : "", Integer.valueOf(playInfo.getDpi()));
        }
        Object multiBit2 = playInfo.getMultiBit();
        if (multiBit2 == null) {
            multiBit2 = "";
        }
        String string = multiBit2.toString();
        String encode2 = playInfo.getEncode();
        return new UrlTypeInfo(string, encode2 != null ? encode2 : "", Integer.valueOf(playInfo.getMultiDpi()));
    }

    public static boolean x(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static void y(Context context, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, Boolean bool) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) NovelBookDetailActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("book_id", str2);
        intent.putExtra("shelf_id", num);
        intent.putExtra("play_trace_id", str3);
        intent.putExtra("report_info", str4);
        intent.putExtra(RequestParameters.POSITION, str5);
        intent.putExtra("hall_data_id", num2);
        intent.putExtra("first_channel_id", num3);
        intent.putExtra("second_channel_id", str6);
        intent.putExtra("is_from_deeplink", bool);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(ImageView imageView, String str, Integer num, Integer num2, Float f2, Boolean bool, Pair pair, boolean z, boolean z2, boolean z3, Integer num3) {
        try {
            px8 px8Var = Result.Companion;
            Object objCopy$default = null;
            if (imageView != null) {
                int iIntValue = num.intValue();
                Integer num4 = (num3 == null || num3.intValue() < 0) ? null : num3;
                if (num4 != null) {
                    ImageProcessOptions imageProcessOptions = new ImageProcessOptions(num4, null, null, 6, null);
                    objCopy$default = ImageProcessOptions.copy$default(imageProcessOptions, null, imageProcessOptions.getQuality(), imageProcessOptions.getFormat(), 1, null);
                }
                ImageProcessOptions imageProcessOptions2 = objCopy$default;
                if (Intrinsics.b(bool, Boolean.TRUE)) {
                    Set set = x94.a;
                    x94.c(str, imageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), pair, z, z2, z3, imageProcessOptions2, 432);
                } else if (f2 == null || f2.floatValue() <= 0.0f) {
                    Set set2 = x94.a;
                    x94.g(str, imageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), null, pair, z, z2, z3, imageProcessOptions2, 2256);
                } else {
                    Set set3 = x94.a;
                    int iA = z69.a(f2.floatValue());
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                    x94.m(str, imageView, iA, numValueOf, Integer.valueOf(iIntValue), null, null, pair, z, z2, z3, imageProcessOptions2, 864);
                }
                objCopy$default = Unit.a;
            }
            Result.m806constructorimpl(objCopy$default);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public abstract void F(Throwable th);

    public abstract void G(ve9 ve9Var);

    @Override // defpackage.an9
    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }
}
