package com.bytedance.sdk.openadsdk.tn.ycx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.tn.dy;
import com.bytedance.sdk.openadsdk.tn.fby;
import com.bytedance.sdk.openadsdk.tn.lt;
import com.bytedance.sdk.openadsdk.tn.zb;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Hashtable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static Boolean ycx;

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap sya(String str) {
        int color;
        int color2;
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(lt.CHARACTER_SET, C.UTF8_NAME);
            hashtable.put(lt.ERROR_CORRECTION, fby.L);
            hashtable.put(lt.MARGIN, 1);
            int iYcx = ((ycx(str.getBytes(C.UTF8_NAME).length) - 1) * 4) + 22;
            int i2 = iYcx > 60 ? 60 : iYcx;
            zb zbVarYcx = new dy().ycx(str, i2, i2, hashtable);
            int[] iArr = new int[i2 * i2];
            JSONObject jSONObject = (JSONObject) lud.ycx("water_mark_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (jSONObject != null) {
                color = Color.parseColor(jSONObject.optString("fg_color", "#FF000000"));
                color2 = Color.parseColor(jSONObject.optString("bg_color", "#FFFFFFFF"));
            } else {
                color = -16777216;
                color2 = -1;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    iArr[(i3 * i2) + i4] = zbVarYcx.ycx(i4, i3) ? color : color2;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i2);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf62OAF7Vl1A==", "atwOmge5TsKOT8VcmBSVPFLiPg==", "XOsjkBG9fcKxePRSiBQ=", Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
            htf.sya("QRCodeGenerateUtils", "generateQRCode error: " + th.getMessage());
            return null;
        }
    }

    private static int ycx(int i2) {
        int[] iArr = {17, 32, 53, 78, 106, 134, 154, 192, 230, 271, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 367, 425, 458, 520, 586, 644, 718, 792, 858, 929, 1003, 1091, 1171, 1273, 1367, 1465, 1528, 1628, 1732, 1840, 1952, 2068, 2188, 2303, 2431, 2563, 2699, 2809, 2953};
        for (int i3 = 0; i3 < 40; i3++) {
            if (iArr[i3] >= i2) {
                return i3 + 1;
            }
        }
        return 40;
    }

    public static int zb() {
        JSONObject jSONObject = (JSONObject) lud.ycx("water_mark_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
        if (jSONObject == null) {
            return 10;
        }
        return jSONObject.optInt("upload_count", 10);
    }

    public static void ycx(final Context context, final View view, final String str) {
        if (!ycx() || view == null || TextUtils.isEmpty(str)) {
            return;
        }
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("add_qr_code") { // from class: com.bytedance.sdk.openadsdk.tn.ycx.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Bitmap bitmapSya = ycx.sya(str);
                    if (bitmapSya == null) {
                        return;
                    }
                    JSONObject jSONObject = (JSONObject) lud.ycx("water_mark_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
                    final float fOptDouble = jSONObject == null ? 0.5f : (float) jSONObject.optDouble("alpha", 0.5d);
                    view.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.tn.ycx.ycx.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ImageView imageView = new ImageView(context);
                            imageView.setImageBitmap(bitmapSya);
                            imageView.setAlpha(fOptDouble);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.gravity = 85;
                            layoutParams.setMargins(0, 0, 2, 2);
                            View view2 = view;
                            if (view2 instanceof ViewGroup) {
                                ((ViewGroup) view2).addView(imageView, layoutParams);
                            }
                        }
                    });
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf62OAF7Vl1A==", "atwOmge5TsKOT8VcmBSVPFLiPtFS", "Sfsj", 87);
                    htf.sya("QRCodeGenerateUtils", "addQRCode error: " + th.getMessage());
                }
            }
        });
    }

    public static String ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.xkz.ycx.ycx.ycx.ycx(str, "");
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf62OAF7Vl1A==", "atwOmge5TsKOT8VcmBSVPFLiPg==", "XOs5sA2/e96QXuVYnQSlO0/HKQ==", 164);
            htf.sya("QRCodeGenerateUtils", "getEncryptRequestId error: " + th.getMessage());
            return null;
        }
    }

    public static boolean ycx() {
        if (ycx == null) {
            JSONObject jSONObject = (JSONObject) lud.ycx("water_mark_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (jSONObject == null) {
                return false;
            }
            ycx = Boolean.valueOf(jSONObject.optInt("enable", 0) == 1);
        }
        return ycx.booleanValue();
    }
}
