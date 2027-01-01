package com.bytedance.sdk.openadsdk.ok.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.dwi;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wwx extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("setStorageItem", "getStorageItem", "removeAllStorage", "removeStorageItem"));
    private com.bytedance.sdk.openadsdk.core.model.tn zb;

    public wwx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.zb = tnVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        String strEtw;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.zb;
        if (tnVar == null || (strEtw = tnVar.etw()) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1166163208:
                if (str.equals("getStorageItem")) {
                    b = 0;
                }
                break;
            case 541948222:
                if (str.equals("removeAllStorage")) {
                    b = 1;
                }
                break;
            case 1357067884:
                if (str.equals("setStorageItem")) {
                    b = 2;
                }
                break;
            case 1498706186:
                if (str.equals("removeStorageItem")) {
                    b = 3;
                }
                break;
        }
        switch (b) {
            case 0:
                String strOptString = jSONObject.optString(TJKeyValueStorageKt.KEY);
                if (TextUtils.isEmpty(strOptString) || !dwi.ycx().zb(strEtw, strOptString)) {
                    jSONObject2.put("code", "1");
                    return jSONObject2;
                }
                jSONObject2.put("value", dwi.ycx().ycx(strEtw, strOptString));
                jSONObject2.put("code", MBridgeConstans.ENDCARD_URL_TYPE_PL);
                return jSONObject2;
            case 1:
                dwi.ycx().ycx(strEtw);
                jSONObject2.put("code", MBridgeConstans.ENDCARD_URL_TYPE_PL);
                return jSONObject2;
            case 2:
                String strOptString2 = jSONObject.optString(TJKeyValueStorageKt.KEY);
                String strOptString3 = jSONObject.optString("value");
                if (strOptString2 == null) {
                    jSONObject2.put("code", "1");
                    return jSONObject2;
                }
                dwi.ycx().ycx(strEtw, strOptString2, strOptString3);
                jSONObject2.put("code", MBridgeConstans.ENDCARD_URL_TYPE_PL);
                return jSONObject2;
            case 3:
                String strOptString4 = jSONObject.optString(TJKeyValueStorageKt.KEY);
                if (TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.put("code", "1");
                    return jSONObject2;
                }
                jSONObject2.put("code", dwi.ycx().sya(strEtw, strOptString4) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        sycVar.ycx(ycx, new wwx(tnVar));
    }
}
