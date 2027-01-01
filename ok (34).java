package com.bytedance.adsdk.ugeno.lud;

import android.net.Uri;
import android.text.TextUtils;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.im.core.IMMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ok {
    public static lt.ycx ycx(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        lt.ycx ycxVar = new lt.ycx();
        String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(str, jSONObject);
        if (strYcx.contains(SubSlotAdStatusManager.SPLIT_S)) {
            strYcx = strYcx.replace(SubSlotAdStatusManager.SPLIT_S, "%23");
        }
        Uri uri = Uri.parse(strYcx);
        if (uri == null) {
            return null;
        }
        ycxVar.sya(strYcx);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            ycxVar.ycx(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        ycxVar.zb(authority);
        ycxVar.dj(ycxVar.ycx() + "://" + ycxVar.zb());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, com.bytedance.adsdk.ugeno.dj.zb.ycx(uri.getQueryParameter(str2), jSONObject));
            }
        }
        ycxVar.ycx(map);
        return ycxVar;
    }

    public static lt.ycx ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        lt.ycx ycxVar = new lt.ycx();
        String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("protocol"), jSONObject2);
        ycxVar.zb(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("name"), jSONObject2));
        if (TextUtils.isEmpty(strYcx)) {
            ycxVar.ycx(IMMessage.ROUTE_GLOBAL);
        } else {
            ycxVar.ycx(strYcx);
        }
        ycxVar.dj(ycxVar.ycx() + "://" + ycxVar.zb());
        ycxVar.sya(String.valueOf(jSONObject.hashCode()));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("args");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObjectOptJSONObject.opt(next), jSONObject2));
            }
        }
        ycxVar.ycx(map);
        return ycxVar;
    }
}
