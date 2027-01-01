package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private String ea;
    private wwx jc;
    private int jw;
    private oty lt;
    private tn lud;
    private tn ok;
    private String sya;
    private String ycx;
    private int zb;
    private List<tn> dj = new ArrayList();
    private JSONObject ul = new JSONObject();
    private volatile boolean fby = false;

    public static Map<String, tn> ycx(ycx ycxVar) {
        if (ycxVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (tn tnVar : ycxVar.lud()) {
            if (!TextUtils.isEmpty(tnVar.dw())) {
                map.put(tnVar.dw(), tnVar);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public static ycx zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            ycx ycxVar = new ycx();
            ycxVar.ycx(wwx.ycx(jSONObject.optJSONObject("loop_config")));
            ycxVar.zb(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    tn tnVarYcx = com.bytedance.sdk.openadsdk.core.zb.ycx(jSONArrayOptJSONArray.optJSONObject(i2), (AdSlot) null, (tru) null, ycxVar, i2);
                    if (tnVarYcx != null) {
                        arrayList.add(tnVarYcx);
                    }
                }
                ycxVar.ycx(arrayList);
            }
            ycxVar.ycx(jSONObject.optString("request_id", ""));
            String strOptString = jSONObject.optString("multi_ad_config");
            if (!TextUtils.isEmpty(strOptString)) {
                ycxVar.ycx(oty.ycx(strOptString));
            }
            return ycxVar;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "euoEmwWz", "XfwimCmvZsk=", 201);
            com.bytedance.sdk.component.utils.htf.ycx("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public int dj() {
        return this.zb;
    }

    public oty ea() {
        return this.lt;
    }

    public wwx fby() {
        return this.jc;
    }

    public tn jc() {
        return this.ok;
    }

    public boolean jw() {
        return this.jw == 1;
    }

    public boolean lt() {
        List<tn> list = this.dj;
        return list != null && list.size() > 0;
    }

    public List<tn> lud() {
        return this.dj;
    }

    public String ok() {
        return this.ea;
    }

    public tn ry() {
        return this.lud;
    }

    public String sya() {
        tn tnVarUl = ul();
        return tnVarUl != null ? tnVarUl.ac() : "";
    }

    public tn ul() {
        if (this.dj.size() > 0) {
            return this.dj.get(0);
        }
        return null;
    }

    public void sya(String str) {
        this.ea = str;
    }

    public void ycx(JSONObject jSONObject) {
        this.ul = jSONObject;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(int i2) {
        this.zb = i2;
    }

    public void ycx(tn tnVar) {
        this.dj.add(tnVar);
        if (this.ok == null) {
            this.ok = tnVar;
        }
    }

    public void ycx(List<tn> list) {
        this.dj = list;
        if (list.isEmpty()) {
            return;
        }
        this.ok = list.get(0);
    }

    public JSONObject ycx() {
        return this.ul;
    }

    public void ycx(wwx wwxVar) {
        this.jc = wwxVar;
    }

    public void ycx(oty otyVar) {
        this.lt = otyVar;
    }

    public void zb(String str) {
        this.sya = str;
    }

    public void zb(int i2) {
        this.jw = i2;
    }

    public String zb() {
        return this.ycx;
    }

    public void zb(tn tnVar) {
        this.lud = tnVar;
    }
}
