package com.bytedance.sdk.component.adexpress.dynamic.lud;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.bytedance.sdk.component.utils.wwx;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ea {
    private static final Set<String> ycx = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String zb;

    /* JADX WARN: Code duplicated, block: B:234:0x0468  */
    /* JADX WARN: Code duplicated, block: B:237:0x0477 A[Catch: Exception -> 0x0489, TryCatch #3 {Exception -> 0x0489, blocks: (B:235:0x046c, B:237:0x0477, B:242:0x0482), top: B:301:0x046c, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0481  */
    /* JADX WARN: Code duplicated, block: B:246:0x048b A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [com.bytedance.sdk.component.adexpress.dynamic.lud.zb$sya] */
    public static zb.sya ycx(String str, String str2, String str3, boolean z, boolean z2, int i2, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, double d, int i3, double d2, String str4, ry ryVar) {
        int i4;
        int i5;
        zb.sya syaVar;
        int i6;
        float f;
        float f2;
        float f3;
        zb.sya syaVarYcx;
        int i7;
        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud;
        String strOptString = str;
        String strDj = ryVar.dj();
        int iUl = ryVar.ul();
        if (com.bytedance.sdk.component.adexpress.dj.zb() && i3 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new zb.sya(0.0f, 0.0f);
        }
        zb.sya syaVar2 = new zb.sya();
        if (strOptString.startsWith("<svg") || ycx.contains(str2)) {
            try {
                if (!"close".equals(str2)) {
                    if (com.bytedance.sdk.component.adexpress.dj.zb() && "close-fill".equals(str2)) {
                    }
                    syaVar2.ycx = 10.0f;
                    syaVar2.zb = 10.0f;
                    return syaVar2;
                }
                float fOptDouble = (float) new JSONObject(str3).optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                syaVar2.ycx = fOptDouble;
                syaVar2.zb = fOptDouble;
                return syaVar2;
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", 65);
            }
        } else {
            if ("logo".equals(str2)) {
                if (!com.bytedance.sdk.component.adexpress.dj.zb() && ((!TextUtils.isEmpty(strOptString) && strOptString.contains("adx:")) || zb())) {
                    return zb() ? ycx(syaVar2, strOptString, str3, zb) : ycx(syaVar2, strOptString, str3, "");
                }
                syaVar2.ycx = "union".equals(strOptString) ? 14.0f : 20.0f;
                syaVar2.zb = 10.0f;
                if (!com.bytedance.sdk.component.adexpress.dj.zb()) {
                    return syaVar2;
                }
                String strTru = ryVar.tru();
                if ("union".equals(strOptString) && TextUtils.isEmpty(strTru)) {
                    syaVar2.ycx = 0.0f;
                }
                String strI = do3.i(str2, strOptString);
                float fZb = (float) zb(str3);
                if (strI.contains("logoad")) {
                    String strBhi = ryVar.bhi();
                    if (!TextUtils.isEmpty(strBhi)) {
                        return ycx(strBhi, str3);
                    }
                    syaVar2.ycx = 0.0f;
                }
                syaVar2.zb = fZb;
                return syaVar2;
            }
            if ("development-name".equals(str2)) {
                strOptString = wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_text_privacy_development") + strOptString;
            }
            if ("app-version".equals(str2)) {
                strOptString = wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_text_privacy_app_version") + strOptString;
            }
            if ("score-count".equals(str2)) {
                try {
                    i4 = Integer.parseInt(strOptString);
                } catch (NumberFormatException e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
                    i4 = 0;
                }
                if (com.bytedance.sdk.component.adexpress.dj.zb() && i4 < 0) {
                    return new zb.sya(0.0f, 0.0f);
                }
                return ycx("(" + String.format(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_comment_num"), Integer.valueOf(i4)) + ")", str3);
            }
            if ("score-count-type-2".equals(str2)) {
                try {
                    i5 = Integer.parseInt(strOptString);
                } catch (NumberFormatException e3) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
                    i5 = 0;
                }
                if (com.bytedance.sdk.component.adexpress.dj.zb() && i5 < 0) {
                    return new zb.sya(0.0f, 0.0f);
                }
                return ycx("(" + String.format(new DecimalFormat("###,###,###").format(i5), Integer.valueOf(i5)) + ")", str3);
            }
            if ("feedback-dislike".equals(str2) && com.bytedance.sdk.component.adexpress.dj.zb()) {
                zb.sya syaVar3 = new zb.sya();
                float fZb2 = (float) zb(str3);
                syaVar3.ycx = fZb2;
                syaVar3.zb = fZb2;
                return syaVar3;
            }
            if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
                if (!ryVar.ycx() || !com.bytedance.sdk.component.adexpress.dj.lt.zb(strDj)) {
                    return d < 10.0d ? ycx("0S", str3) : ycx("00S", str3);
                }
                if (((int) (d + 0.5d)) - iUl < 10) {
                    return com.bytedance.sdk.component.adexpress.dj.zb() ? ycx("0s", str3) : ycx(String.format(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_full_skip"), MBridgeConstans.ENDCARD_URL_TYPE_PL), str3);
                }
                return com.bytedance.sdk.component.adexpress.dj.zb() ? ycx("00s", str3) : ycx(String.format(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_full_skip"), "00"), str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
                return ycx("| " + wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_screen_skip_tx"), str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
                return ycx("| ".concat(String.format(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_full_skip_count_down"), "00")), str3);
            }
            if ("skip-with-time-skip-btn".equals(str2)) {
                zb.sya syaVarYcx2 = ycx("| " + wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_screen_skip_tx"), str3);
                if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                    try {
                        syaVarYcx2.zb = (float) ((((double) syaVarYcx2.zb) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", 190);
                    }
                    syaVarYcx2.ycx = syaVarYcx2.zb;
                }
                return syaVarYcx2;
            }
            if ("skip".equals(str2)) {
                return ycx(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_screen_skip_tx"), str3);
            }
            if ("timedown".equals(str2)) {
                return ycx("0.0", str3);
            }
            if ("text_star".equals(str2)) {
                return (!com.bytedance.sdk.component.adexpress.dj.zb() || (d2 >= 0.0d && d2 <= 5.0d)) ? ycx("0.0", str3) : new zb.sya(0.0f, 0.0f);
            }
            if (TextUtils.equals("privacy-detail", str2)) {
                return ycx("Permission list | Privacy policy", str3);
            }
            if ("arrowButton".equals(str2)) {
                return ycx("Download", str3);
            }
            if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.dj.zb() && TextUtils.isEmpty(strOptString) && (ltVarLud = fbyVar.jc().lud()) != null) {
                strOptString = ltVarLud.sg() != null ? fbyVar.jc().lud().sg().optString(com.bytedance.sdk.component.adexpress.dj.ul.sya(com.bytedance.sdk.component.adexpress.dj.ycx())) : "";
            }
            if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && !(com.bytedance.sdk.component.adexpress.dj.zb() && "open_ad".equals(strDj))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
                return ycx(strOptString, str3);
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                int length = strOptString.length();
                float fOptDouble2 = (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                float fOptDouble3 = (float) jSONObject.optDouble("letterSpacing");
                float fOptDouble4 = (float) jSONObject.optDouble("lineHeight");
                float fOptDouble5 = (float) jSONObject.optDouble("maxWidth");
                float f4 = ((fOptDouble2 + fOptDouble3) * length) - fOptDouble3;
                ?? Equals = "muted".equals(str2);
                try {
                    if (Equals != 0) {
                        syaVar2.ycx = fOptDouble2;
                        syaVar2.zb = fOptDouble2;
                        return syaVar2;
                    }
                    Equals = syaVar2;
                    if ("star".equals(str2)) {
                        if (com.bytedance.sdk.component.adexpress.dj.zb() && (d2 < 0.0d || d2 > 4617315517961601024 || i3 != 4)) {
                            return new zb.sya(0.0f, 0.0f);
                        }
                        zb.sya syaVarYcx3 = ycx("str", str3);
                        syaVarYcx3.ycx = fOptDouble2 * 5.0f;
                        return syaVarYcx3;
                    }
                    if (RewardPlus.ICON.equals(str2)) {
                        Equals.ycx = fOptDouble2;
                        Equals.zb = fOptDouble2;
                        return Equals;
                    }
                    if (!z) {
                        i6 = i2;
                        f = f4;
                        f2 = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                        if (f <= fOptDouble5) {
                            f3 = f;
                        }
                        if ("title".equals(str2) || (com.bytedance.sdk.component.adexpress.dj.zb() && "open_ad".equals(strDj) && "source".equals(str2))) {
                            try {
                                syaVarYcx = ycx(strOptString.replace('\n', ' '), str3, false);
                                if (!z) {
                                    return syaVarYcx;
                                }
                                i7 = ((int) (f / fOptDouble5)) + 1;
                                if (z2 || i7 < i6) {
                                    i6 = i7;
                                }
                                syaVarYcx.zb *= i6;
                                return syaVarYcx;
                            } catch (Exception e4) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
                            }
                        }
                        Equals.ycx = f3;
                        Equals.zb = f2;
                        return Equals;
                    }
                    int i8 = ((int) (f4 / fOptDouble5)) + 1;
                    i6 = i2;
                    if (z2 && i8 >= i6) {
                        i8 = i6;
                    }
                    f = f4;
                    f2 = (float) (((double) (fOptDouble2 * fOptDouble4 * i8)) * 1.2d);
                    f3 = fOptDouble5;
                    if ("title".equals(str2)) {
                        syaVarYcx = ycx(strOptString.replace('\n', ' '), str3, false);
                        if (!z) {
                            return syaVarYcx;
                        }
                        i7 = ((int) (f / fOptDouble5)) + 1;
                        if (z2) {
                            i6 = i7;
                        } else {
                            i6 = i7;
                        }
                        syaVarYcx.zb *= i6;
                        return syaVarYcx;
                    }
                    syaVarYcx = ycx(strOptString.replace('\n', ' '), str3, false);
                    if (!z) {
                        return syaVarYcx;
                    }
                    i7 = ((int) (f / fOptDouble5)) + 1;
                    if (z2) {
                        i6 = i7;
                    } else {
                        i6 = i7;
                    }
                    syaVarYcx.zb *= i6;
                    return syaVarYcx;
                    Equals.ycx = f3;
                    Equals.zb = f2;
                    return Equals;
                } catch (JSONException e5) {
                    e = e5;
                    syaVar = Equals;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5uQKlZtKUf9lUmCKpMl4=", Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
                    return syaVar;
                }
            } catch (JSONException e6) {
                e = e6;
                syaVar = syaVar2;
            }
        }
    }

    public static int[] zb(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.dj.ycx());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffeYed5HiQ==", 398);
            return new int[]{0, 0};
        }
    }

    public static double zb(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffSJUNJ/lSK0MVfr", 376);
            return 0.0d;
        }
    }

    public static boolean zb() {
        return !TextUtils.isEmpty(zb);
    }

    public static String ycx(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static zb.sya ycx(zb.sya syaVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            syaVar.ycx = 0.0f;
            syaVar.zb = 0.0f;
            return syaVar;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = ycx(str);
        }
        if (TextUtils.isEmpty(str3)) {
            syaVar.ycx = 0.0f;
            syaVar.zb = 0.0f;
            return syaVar;
        }
        return ycx(str3, str2);
    }

    public static zb.sya ycx(String str, String str2) {
        return ycx(str, str2, false);
    }

    public static zb.sya ycx(String str, String str2, boolean z) {
        zb.sya syaVar = new zb.sya();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrYcx = ycx(str, (float) zb(str2), z);
            syaVar.ycx = iArrYcx[0];
            syaVar.zb = iArrYcx[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) != 0.0d) {
                return syaVar;
            }
            syaVar.zb = 0.0f;
            return syaVar;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "d+80mhaoXMmJXuRUlhSVPFLiPg==", "XOs5oQakffSJUNJ/lSK0MVfr", 367);
            return syaVar;
        }
    }

    public static int[] ycx(String str, float f, boolean z) {
        int[] iArrZb = zb(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), iArrZb[0]), com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), iArrZb[1])};
    }

    public static String ycx() {
        return zb;
    }
}
