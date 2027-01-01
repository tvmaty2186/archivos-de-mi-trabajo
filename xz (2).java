package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xz {
    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, Double d, String str, String str2) {
        if (tnVar == null || tnVar.ab() == null) {
            return;
        }
        Map<String, Object> mapAb = tnVar.ab();
        try {
            Object obj = tnVar.ab().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapAb.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(strReplace);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b9oOmQq5Z9OiQ9NZhR+nHU/nIQ==", "Ses9mhGoRciTWQ==", 72);
            com.bytedance.sdk.component.utils.htf.sya("report Loss error", new Object[0]);
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, Double d) {
        if (tnVar == null || tnVar.ab() == null) {
            return;
        }
        Map<String, Object> mapAb = tnVar.ab();
        try {
            Object obj = tnVar.ab().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapAb.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(strReplace);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b9oOmQq5Z9OiQ9NZhR+nHU/nIQ==", "Ses9mhGoXs6O", 38);
            com.bytedance.sdk.component.utils.htf.sya("report Win error", new Object[0]);
        }
    }
}
