package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul {
    private JSONObject dj;
    private float fby;
    private boolean jc;
    private float jw;
    private JSONObject lt;
    private String lud;
    private String sya;
    private boolean ul;
    private JSONObject ycx;
    private JSONObject zb;

    public ul(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.jc = true;
        if (jSONObject != null) {
            if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.ycx = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            } else {
                this.ycx = jSONObject.optJSONObject("main_template");
            }
            this.zb = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has("meta") ? jSONObject.optJSONObject("meta") : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has(TtmlNode.TAG_BODY)) {
                    this.ul = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.sya = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.sya = "3.0";
                    }
                } else {
                    this.sya = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.lud = jSONObjectOptJSONObject.optString("adType");
                }
                if (jSONObjectOptJSONObject.has("gestureThrough")) {
                    this.jc = com.bytedance.adsdk.ugeno.fby.sya.ycx(jSONObjectOptJSONObject.optString("gestureThrough"), true);
                }
            } else if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.sya = "3.0";
                this.ul = true;
            }
            this.dj = jSONObject2;
            this.lt = jSONObject3;
        }
    }

    public static boolean dj(ycx ycxVar) {
        return (ycxVar == null || ycxVar.sya == null) ? false : true;
    }

    private ycx lud() {
        if (!dj()) {
            return ycx(this.ycx, (ycx) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put(TJAdUnitConstants.String.CLICKABLE, false);
            jSONObject.put(TJAdUnitConstants.String.WIDTH, "match_parent");
            jSONObject.put(TJAdUnitConstants.String.HEIGHT, "wrap_content");
            float f = this.fby;
            if (f > 0.0f) {
                jSONObject.put(TJAdUnitConstants.String.WIDTH, f);
            }
            float f2 = this.jw;
            if (f2 > 0.0f) {
                jSONObject.put(TJAdUnitConstants.String.HEIGHT, f2);
            }
            JSONObject jSONObject2 = this.dj;
            if (jSONObject2 != null) {
                String strOptString = jSONObject2.optString("xSize");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    if (jSONObject3.optInt(TJAdUnitConstants.String.WIDTH) > 0) {
                        jSONObject.put(TJAdUnitConstants.String.WIDTH, jSONObject3.optInt(TJAdUnitConstants.String.WIDTH));
                    }
                    if (jSONObject3.optInt(TJAdUnitConstants.String.HEIGHT) > 0) {
                        jSONObject.put(TJAdUnitConstants.String.HEIGHT, jSONObject3.optInt(TJAdUnitConstants.String.HEIGHT));
                    }
                }
            }
        } catch (JSONException unused) {
        }
        ycx ycxVar = new ycx();
        ycxVar.zb = "View";
        ycxVar.ycx = "virtualNode";
        ycxVar.sya = jSONObject;
        ycxVar.lt = null;
        ycxVar.ul = this.sya;
        ycxVar.jw = this.jc;
        ycxVar.fby = this.lud;
        ycxVar.ycx(ycx(this.ycx, ycxVar));
        return ycxVar;
    }

    private ycx ycx(JSONObject jSONObject, ycx ycxVar) {
        ycx ycxVarYcx;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.has("type") ? jSONObject.optString("type") : jSONObject.optString("name");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        ycx ycxVar2 = new ycx();
        ycxVar2.ycx = strOptString2;
        if (this.ul && TextUtils.equals("Video", strOptString)) {
            ycxVar2.zb = strOptString + "V3";
        } else {
            ycxVar2.zb = strOptString;
        }
        ycxVar2.sya = jSONObject2;
        ycxVar2.lt = ycxVar;
        ycxVar2.ul = this.sya;
        ycxVar2.jw = this.jc;
        ycxVar2.fby = this.lud;
        if (jSONObject2.has("i18n")) {
            ycxVar2.dj = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            ycx(jSONObject, ycxVar2.sya);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i2 = 0;
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                String strOptString3 = jSONObject.has("type") ? jSONObject.optString("type") : jSONObject.optString("name");
                String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObjectOptJSONObject.optString("id"), this.dj);
                if (TextUtils.equals(strOptString3, "Template")) {
                    JSONObject jSONObject3 = this.zb;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strYcx);
                        ycxVarYcx = ycx(jSONObjectOptJSONObject, ycxVar2);
                    } else {
                        ycxVarYcx = null;
                    }
                } else {
                    ycxVarYcx = ycx(jSONObjectOptJSONObject, ycxVar2);
                }
                if (ycxVarYcx != null) {
                    ycxVarYcx.zb(zb(ycxVarYcx));
                    ycxVarYcx.ycx(ycx(ycxVarYcx));
                }
                if (sya(ycxVarYcx)) {
                    i2++;
                    ycxVar2.zb(ycxVarYcx);
                } else if (ycxVarYcx != null) {
                    ycxVar2.ycx(i3 - i2, ycxVarYcx);
                }
            }
        }
        return ycxVar2;
    }

    public List<ycx> sya() {
        if (this.zb == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.zb.keys();
        while (itKeys.hasNext()) {
            ycx ycxVarYcx = ycx(this.zb.optJSONObject(itKeys.next()), (ycx) null);
            if (ycxVarYcx != null) {
                arrayList.add(ycxVarYcx);
            }
        }
        return arrayList;
    }

    public boolean zb(ycx ycxVar) {
        JSONObject jSONObjectLud;
        if (ycxVar == null || (jSONObjectLud = ycxVar.lud()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectLud.optString(TJAdUnitConstants.String.HEIGHT), "match_parent");
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private JSONObject dj;
        private boolean ea;
        private String fby;
        private boolean jc;
        private boolean jw;
        private ycx lt;
        private LinkedList<ycx> lud;
        private JSONObject sya;
        private String ul;
        private String ycx;
        private String zb;

        public List<ycx> lt() {
            return this.lud;
        }

        public JSONObject lud() {
            return this.sya;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UGNode{id='");
            sb.append(this.ycx);
            sb.append("', name='");
            return dv9.l(sb, this.zb, "'}");
        }

        public JSONObject ul() {
            return this.dj;
        }

        public void ycx(ycx ycxVar) {
            if (this.lud == null) {
                this.lud = new LinkedList<>();
            }
            this.lud.add(ycxVar);
        }

        public void zb(ycx ycxVar) {
            if (this.lud == null) {
                this.lud = new LinkedList<>();
            }
            this.lud.addLast(ycxVar);
        }

        public String dj() {
            return this.zb;
        }

        public boolean sya() {
            return this.jw;
        }

        public String zb() {
            return this.ul;
        }

        public void zb(boolean z) {
            this.ea = z;
        }

        public String ycx() {
            return this.ycx;
        }

        public void ycx(String str) {
            this.zb = str;
        }

        public void ycx(boolean z) {
            this.jc = z;
        }

        public void ycx(int i2, ycx ycxVar) {
            if (this.lud == null) {
                this.lud = new LinkedList<>();
            }
            this.lud.add(i2, ycxVar);
        }
    }

    public boolean dj() {
        return this.ul;
    }

    public String zb() {
        return this.sya;
    }

    public boolean sya(ycx ycxVar) {
        JSONObject jSONObjectLud;
        if (ycxVar == null || (jSONObjectLud = ycxVar.lud()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectLud.optString(RequestParameters.POSITION), "absolute");
    }

    public ul(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public void ycx(float f, float f2) {
        this.fby = f;
        this.jw = f2;
    }

    public ycx ycx() {
        return lud();
    }

    public boolean ycx(ycx ycxVar) {
        JSONObject jSONObjectLud;
        if (ycxVar == null || (jSONObjectLud = ycxVar.lud()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectLud.optString(TJAdUnitConstants.String.WIDTH), "match_parent");
    }

    private void ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.lt == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.lt.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.fby.zb.ycx(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }
}
