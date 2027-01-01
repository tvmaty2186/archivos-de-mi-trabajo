package com.bytedance.sdk.openadsdk.core.xkz;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private String dj;
    private double fby;
    private int jc;
    private int jw;
    private String lt;
    private String lud;
    private String ok;
    sya sya;
    private String ul;
    zb zb;
    final com.bytedance.sdk.openadsdk.core.model.dj ycx = new com.bytedance.sdk.openadsdk.core.model.dj();
    private String ea = "VAST_ACTION_BUTTON";

    public static ycx ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ycx ycxVar = new ycx();
        dj djVarYcx = ycxVar.ycx.ycx();
        if (djVarYcx == null) {
            djVarYcx = new dj();
            ycxVar.ycx.ycx(djVarYcx);
        }
        djVarYcx.ycx(jSONObject.optJSONObject("videoTrackers"));
        ycxVar.zb = zb.ycx(jSONObject.optJSONObject("vastIcon"));
        ycxVar.sya = sya.zb(jSONObject.optJSONObject("endCard"));
        ycxVar.dj = jSONObject.optString("title");
        ycxVar.lud = jSONObject.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
        ycxVar.lt = jSONObject.optString("clickThroughUrl");
        ycxVar.ul = jSONObject.optString("videoUrl");
        ycxVar.fby = jSONObject.optDouble("videDuration");
        ycxVar.jw = jSONObject.optInt("videoWidth");
        ycxVar.jw = jSONObject.optInt("videoHeight");
        Set<jc> setZb = ycxVar.ycx.zb();
        if (setZb == null) {
            setZb = new HashSet<>();
            ycxVar.ycx.ycx(setZb);
        }
        setZb.addAll(jc.ycx(jSONObject.optJSONArray("viewabilityVendor")));
        return ycxVar;
    }

    public String dj() {
        return this.dj;
    }

    public int ea() {
        return this.jc;
    }

    public double fby() {
        return this.fby;
    }

    public int jc() {
        return this.jw;
    }

    public String jw() {
        sya syaVar;
        String str = this.lt;
        if (!TextUtils.isEmpty(this.ok)) {
            String str2 = this.ok;
            this.ok = null;
            return str2;
        }
        String str3 = this.ea;
        str3.getClass();
        if (str3.equals("VAST_ICON")) {
            zb zbVar = this.zb;
            if (zbVar != null && !TextUtils.isEmpty(zbVar.fby)) {
                str = this.zb.fby;
            }
        } else if (str3.equals("VAST_END_CARD") && (syaVar = this.sya) != null && !TextUtils.isEmpty(syaVar.fby)) {
            str = this.sya.fby;
        }
        this.ea = "VAST_ACTION_BUTTON";
        return str;
    }

    public String lt() {
        return this.lt;
    }

    public String lud() {
        return this.lud;
    }

    public Set<jc> ok() {
        return this.ycx.zb();
    }

    public com.bytedance.sdk.openadsdk.core.model.dj ry() {
        return this.ycx;
    }

    public sya sya() {
        return this.sya;
    }

    public String ul() {
        return this.ul;
    }

    public zb zb() {
        return this.zb;
    }

    public void dj(String str) {
        this.ul = str;
    }

    public void lt(String str) {
        this.ok = str;
    }

    public void lud(String str) {
        this.ea = str;
    }

    public void sya(String str) {
        this.lt = str;
    }

    public void zb(String str) {
        this.lud = str;
    }

    public void zb(int i2) {
        this.jc = i2;
    }

    public void ycx(zb zbVar) {
        if (zbVar != null) {
            zbVar.ycx(this.ul);
        }
        this.zb = zbVar;
    }

    public void ycx(sya syaVar) {
        if (syaVar != null) {
            syaVar.ycx(this.ul);
        }
        this.sya = syaVar;
    }

    public void ycx(String str) {
        this.dj = str;
    }

    public void ycx(double d) {
        this.fby = d;
    }

    public dj ycx() {
        return this.ycx.ycx();
    }

    public void ycx(tn tnVar) {
        this.ycx.ycx(tnVar);
        zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.ycx(tnVar);
        }
        sya syaVar = this.sya;
        if (syaVar != null) {
            syaVar.ycx(tnVar);
        }
    }

    public void ycx(int i2) {
        this.jw = i2;
    }

    public void ycx(Set<jc> set) {
        this.ycx.zb(set);
    }
}
