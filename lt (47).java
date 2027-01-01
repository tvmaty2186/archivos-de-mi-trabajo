package com.bytedance.sdk.component.adexpress.dynamic.lud;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.util.TTConst;
import defpackage.ij6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private static HashMap<String, String> ul;
    private ycx dj;
    private com.bytedance.sdk.component.adexpress.dynamic.dj.dj lt;
    private sya lud;
    private com.bytedance.sdk.component.adexpress.dynamic.dj.sya sya;
    private JSONObject ycx;
    private JSONObject zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        boolean sya;
        float ycx;
        float zb;

        public static ycx ycx(JSONObject jSONObject) {
            ycx ycxVar = new ycx();
            if (jSONObject != null) {
                ycxVar.ycx = (float) jSONObject.optDouble(TJAdUnitConstants.String.WIDTH);
                ycxVar.zb = (float) jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT);
                ycxVar.sya = jSONObject.optBoolean("isLandscape");
            }
            return ycxVar;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        ul = map;
        map.put("subtitle", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
        ul.put("source", "source|app.app_name");
        ul.put("screenshot", "dynamic_creative.screenshot");
    }

    public lt(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.ycx = jSONObject;
        this.zb = jSONObject2;
        this.sya = new com.bytedance.sdk.component.adexpress.dynamic.dj.sya(jSONObject2);
        this.dj = ycx.ycx(jSONObject3);
        this.lt = com.bytedance.sdk.component.adexpress.dynamic.dj.dj.ycx(jSONObject4);
    }

    private void zb(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        com.bytedance.sdk.component.adexpress.dynamic.dj.sya syaVar;
        Object objYcx;
        Object objYcx2;
        Object objYcx3;
        Object objYcx4;
        if (fbyVar == null || (syaVar = this.sya) == null || (objYcx = syaVar.ycx("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objYcx);
        if (TextUtils.isEmpty(strValueOf) || (objYcx2 = this.sya.ycx("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objYcx2);
        if (TextUtils.isEmpty(strValueOf2) || (objYcx3 = this.sya.ycx(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION)) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objYcx3);
        if (TextUtils.isEmpty(strValueOf3) || (objYcx4 = this.sya.ycx(RewardPlus.ICON)) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objYcx4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objYcx5 = this.sya.ycx("app.app_name");
        Object objYcx6 = this.sya.ycx("source");
        if (objYcx5 == null && objYcx6 == null) {
            return;
        }
        if (objYcx5 == null) {
            objYcx5 = objYcx6;
        }
        String strValueOf5 = String.valueOf(objYcx5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        fbyVar.ycx("imageUrl", strValueOf);
        fbyVar.ycx("title", strValueOf2);
        fbyVar.ycx(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, strValueOf3);
        fbyVar.ycx(RewardPlus.ICON, strValueOf4);
        fbyVar.ycx("app_name", strValueOf5);
        fbyVar.ycx(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.dj.fby ycx(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        jw.ycx(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectYcx = jw.ycx(strOptString, jw.ycx(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar = new com.bytedance.sdk.component.adexpress.dynamic.dj.fby();
        if (TextUtils.isEmpty(strOptString2)) {
            fbyVar.zb(String.valueOf(fbyVar.hashCode()));
        } else {
            fbyVar.zb(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            zb(fbyVar);
            fbyVar.sya((float) jSONObjectOptJSONObject.optDouble("x"));
            fbyVar.dj((float) jSONObjectOptJSONObject.optDouble("y"));
            fbyVar.lud((float) jSONObjectOptJSONObject.optDouble(TJAdUnitConstants.String.WIDTH));
            fbyVar.lt((float) jSONObjectOptJSONObject.optDouble(TJAdUnitConstants.String.HEIGHT));
            fbyVar.ul(jSONObjectOptJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.dj.lud ludVar = new com.bytedance.sdk.component.adexpress.dynamic.dj.lud();
            ludVar.ycx(strOptString);
            ludVar.zb(jSONObjectOptJSONObject.optString("data"));
            ludVar.sya(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarYcx = com.bytedance.sdk.component.adexpress.dynamic.dj.lt.ycx(jSONObjectOptJSONObject);
            ludVar.ycx(ltVarYcx);
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarYcx2 = com.bytedance.sdk.component.adexpress.dynamic.dj.lt.ycx(jSONObjectYcx);
            if (ltVarYcx2 == null) {
                ludVar.zb(ltVarYcx);
            } else {
                ludVar.zb(ltVarYcx2);
            }
            ycx(ltVarYcx);
            ycx(ltVarYcx2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.zb) != null) {
                ycx(ludVar, jSONObject2.optInt("image_mode"));
            }
            String strZb = ludVar.zb();
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = ludVar.lud();
            if (ul.containsKey(strZb) && !ltVarLud.duz()) {
                ltVarLud.htf(ul.get(strZb));
            }
            String strSya = ltVarLud.duz() ? ludVar.sya() : ycx(ludVar.sya());
            if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                if (TextUtils.equals(strZb, "star") || TextUtils.equals(strZb, "text_star")) {
                    strSya = ycx("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(strZb, "score-count") || TextUtils.equals(strZb, "score-count-type-1") || TextUtils.equals(strZb, "score-count-type-2")) {
                    strSya = ycx("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(strZb) && ltVarYcx.liq()) {
                    strSya = ycx("image.0.url");
                }
            }
            if (TextUtils.isEmpty(ycx()) || !(TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                ludVar.zb(strSya);
            } else {
                StringBuilder sbS = ij6.s(strSya, "adx:");
                sbS.append(ycx());
                ludVar.zb(sbS.toString());
            }
            fbyVar.ycx(ludVar);
        }
        return fbyVar;
    }

    private void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        int iYcx;
        if (fbyVar == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya() != null) {
            iYcx = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().dy();
        } else {
            iYcx = com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx());
        }
        int iZb = com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), iYcx);
        ycx ycxVar = this.dj;
        float fMin = ycxVar.sya ? ycxVar.ycx : Math.min(ycxVar.ycx, iZb);
        if (this.dj.zb == 0.0f) {
            fbyVar.lud(fMin);
            fbyVar.jc().lud().jc(TTConst.TRACK_TYPE_AUTO);
            fbyVar.lt(0.0f);
            return;
        }
        fbyVar.lud(fMin);
        int iZb2 = com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx()));
        ycx ycxVar2 = this.dj;
        boolean z = ycxVar2.sya;
        float fMin2 = ycxVar2.zb;
        if (!z) {
            fMin2 = Math.min(fMin2, iZb2);
        }
        fbyVar.lt(fMin2);
        fbyVar.jc().lud().jc("fixed");
    }

    public com.bytedance.sdk.component.adexpress.dynamic.dj.fby ycx(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.lt != null) {
                sya syaVar = new sya();
                this.lud = syaVar;
                JSONObject jSONObjectYcx = syaVar.ycx(this.lt.ycx, iOptInt, jSONObject);
                if (jSONObjectYcx != null) {
                    jSONObject = jSONObjectYcx;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVarYcx = ycx(jSONObject);
        fbyVarYcx.ycx(fbyVar);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            fbyVarYcx.ycx((List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>) null);
            return fbyVarYcx;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i2);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = fbyVarYcx.jc().lud().bh();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i3 = 0; i3 < length; i3++) {
                    com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVarYcx2 = ycx(jSONArrayOptJSONArray2.optJSONObject(i3), fbyVarYcx);
                    if (com.bytedance.sdk.component.adexpress.dj.zb() && "skip-with-time".equals(fbyVarYcx.jc().zb()) && !TJAdUnitConstants.String.TRANSPARENT.equals(fbyVarYcx.tn()) && !TextUtils.isEmpty(fbyVarYcx.tn())) {
                        fbyVarYcx2.sya(fbyVarYcx.tn());
                    }
                    arrayList.add(fbyVarYcx2);
                    arrayList3.add(fbyVarYcx2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            fbyVarYcx.ycx(arrayList);
        }
        if (arrayList2.size() > 0) {
            fbyVarYcx.zb(arrayList2);
        }
        return fbyVarYcx;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.dj.fby ycx(double d, int i2, double d2, String str, ry ryVar) {
        JSONObject jSONObject;
        this.sya.ycx();
        try {
            jSONObject = new JSONObject(this.lt.zb);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f/cjlA61auuBU9hImDiuLlfvOZAR", "UuArmQKobOOZRNZQhRKMKULhOIE=", 76);
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVarYcx = ycx(dj.ycx(this.ycx, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.dj.fby) null);
        ycx(fbyVarYcx);
        lud ludVar = new lud(d, i2, d2, str, ryVar);
        lud.ycx ycxVar = new lud.ycx();
        ycx ycxVar2 = this.dj;
        ycxVar.ycx = ycxVar2.ycx;
        ycxVar.zb = ycxVar2.zb;
        ycxVar.sya = 0.0f;
        ludVar.ycx(ycxVar);
        ludVar.ycx(fbyVarYcx, 0.0f, 0.0f);
        ludVar.ycx();
        com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar = ludVar.ycx;
        if (zbVar.dj == 65536.0f) {
            return null;
        }
        return zbVar.lt;
    }

    private void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.lud ludVar, int i2) {
        int iLastIndexOf;
        if (i2 != 5 && i2 != 15 && i2 != 50 && i2 != 154) {
            ludVar.ycx("image");
            String strYcx = jw.ycx("image");
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = ludVar.lud();
            ltVarLud.htf(strYcx);
            ludVar.ul().htf(strYcx);
            String strYcx2 = jw.ycx("image", "clickArea");
            if (!TextUtils.isEmpty(strYcx2)) {
                ltVarLud.syc(strYcx2);
                ludVar.ul().syc(strYcx2);
            }
            JSONObject jSONObjectCu = ltVarLud.cu();
            if (jSONObjectCu != null) {
                ltVarLud.tn(jSONObjectCu.optString("imageLottieTosPath"));
                ltVarLud.ok(jSONObjectCu.optBoolean("animationsLoop"));
                ltVarLud.hf(jSONObjectCu.optInt("lottieAppNameMaxLength"));
                ltVarLud.bhi(jSONObjectCu.optInt("lottieAdDescMaxLength"));
                ltVarLud.tru(jSONObjectCu.optInt("lottieAdTitleMaxLength"));
            }
            ludVar.zb(strYcx);
            if (strYcx != null && (iLastIndexOf = strYcx.lastIndexOf(".")) > 0) {
                String strSubstring = strYcx.substring(0, iLastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(TJAdUnitConstants.String.WIDTH, ycx(strSubstring.concat(".width")));
                    jSONObject.put(TJAdUnitConstants.String.HEIGHT, ycx(strSubstring.concat(".height")));
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f/cjlA61auuBU9hImDiuLlfvOZAR", "S/wilgaveu6NS9BYuhikLVTMOJEEuX0=", 394);
                }
                ludVar.sya(jSONObject.toString());
            }
            ltVarLud.hfd();
            return;
        }
        ludVar.ycx("video");
        String strYcx3 = jw.ycx("video");
        ludVar.lud().htf(strYcx3);
        String strYcx4 = jw.ycx("video", "clickArea");
        if (!TextUtils.isEmpty(strYcx4)) {
            ludVar.lud().syc(strYcx4);
            ludVar.ul().syc(strYcx4);
        }
        ludVar.ul().htf(strYcx3);
        ludVar.zb(strYcx3);
        ludVar.lud().skm();
    }

    private String ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.sya.zb(str2)) {
                String strValueOf = String.valueOf(this.sya.ycx(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private String ycx() {
        Object objYcx;
        com.bytedance.sdk.component.adexpress.dynamic.dj.sya syaVar = this.sya;
        return (syaVar == null || (objYcx = syaVar.ycx("adx_name")) == null) ? "" : String.valueOf(objYcx);
    }

    private void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVar) {
        if (ltVar == null) {
            return;
        }
        String strAv = ltVar.av();
        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
            String strSya = com.bytedance.sdk.component.adexpress.dj.ul.sya(com.bytedance.sdk.component.adexpress.dj.ycx());
            if ("zh".equals(strSya)) {
                strSya = "cn";
            }
            if (!TextUtils.isEmpty(strSya) && ltVar.lt() != null) {
                String strOptString = ltVar.lt().optString(strSya);
                if (!TextUtils.isEmpty(strOptString)) {
                    strAv = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strAv)) {
            return;
        }
        int iIndexOf = strAv.indexOf("{{");
        int iIndexOf2 = strAv.indexOf("}}");
        if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 >= iIndexOf) {
            String strYcx = ycx(strAv.substring(iIndexOf + 2, iIndexOf2));
            StringBuilder sb = new StringBuilder(strAv.substring(0, iIndexOf));
            if (!TextUtils.isEmpty(strYcx)) {
                sb.append(strYcx);
            }
            sb.append(strAv.substring(iIndexOf2 + 2));
            ltVar.ok(sb.toString());
            return;
        }
        ltVar.ok(strAv);
    }
}
