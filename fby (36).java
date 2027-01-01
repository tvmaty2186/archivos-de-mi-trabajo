package com.bytedance.sdk.component.adexpress.dynamic.dj;

import android.text.TextUtils;
import defpackage.jl5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby {
    private float dj;
    private fby ea;
    private float fby;
    private List<fby> jc;
    private lud jw;
    private float lt;
    private float lud;
    private List<List<fby>> ok;
    private String ry;
    private float sya;
    private float ul;
    private boolean xkz;
    private String ycx;
    private float zb;
    private Map<String, String> syc = new HashMap();
    private Map<Integer, String> dy = new HashMap();

    public float dj() {
        return this.dj;
    }

    public boolean dv() {
        return this.jw.lud().ufy() < 0 || this.jw.lud().nzi() < 0 || this.jw.lud().xf() < 0 || this.jw.lud().tx() < 0;
    }

    public float dy() {
        lt ltVarLud = this.jw.lud();
        return (ltVarLud.ok() * 2.0f) + ltVarLud.xkz() + ltVarLud.wie() + xkz();
    }

    public List<fby> ea() {
        return this.jc;
    }

    public float fby() {
        return this.lt;
    }

    public Map<String, String> htf() {
        return this.syc;
    }

    public lud jc() {
        return this.jw;
    }

    public float jw() {
        return this.ul;
    }

    public float lt() {
        return this.zb;
    }

    public float lud() {
        return this.lud;
    }

    public fby ok() {
        return this.ea;
    }

    public boolean pmi() {
        List<fby> list = this.jc;
        return list == null || list.size() <= 0;
    }

    public int ry() {
        lt ltVarLud = this.jw.lud();
        return ltVarLud.bba() + ltVarLud.zr();
    }

    public void sya(String str) {
        this.jw.lud().lt(str);
    }

    public float syc() {
        lt ltVarLud = this.jw.lud();
        return (ltVarLud.ok() * 2.0f) + ltVarLud.dy() + ltVarLud.syc() + ry();
    }

    public void thx() {
        List<List<fby>> list = this.ok;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<fby> list2 : this.ok) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.ok = arrayList;
    }

    public String tn() {
        return this.jw.lud().tn();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DynamicLayoutUnit{id='");
        sb.append(this.ycx);
        sb.append("', x=");
        sb.append(this.zb);
        sb.append(", y=");
        sb.append(this.sya);
        sb.append(", width=");
        sb.append(this.lt);
        sb.append(", height=");
        sb.append(this.ul);
        sb.append(", remainWidth=");
        sb.append(this.fby);
        sb.append(", rootBrick=");
        sb.append(this.jw);
        sb.append(", childrenBrickUnits=");
        return jl5.k(sb, this.jc, '}');
    }

    public boolean uh() {
        return this.xkz;
    }

    public float ul() {
        return this.sya;
    }

    public List<List<fby>> wie() {
        return this.ok;
    }

    public boolean wwx() {
        return TextUtils.equals(this.jw.lud().bhi(), "flex");
    }

    public int xkz() {
        lt ltVarLud = this.jw.lud();
        return ltVarLud.rl() + ltVarLud.xym();
    }

    public void ycx(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    this.dy.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImCSuIU8=", "SOs5twSRaNOFWN5cgDKlJk/rP7YCsGrkj0bYTw==", 54);
            }
        }
    }

    public Map<Integer, String> zb() {
        return this.dy;
    }

    public void dj(float f) {
        this.sya = f;
    }

    public void lt(float f) {
        this.ul = f;
    }

    public void lud(float f) {
        this.lt = f;
    }

    public void ul(float f) {
        this.fby = f;
    }

    public void zb(String str) {
        this.ycx = str;
    }

    public void zb(float f) {
        this.lud = f;
    }

    public void zb(List<List<fby>> list) {
        this.ok = list;
    }

    public void sya(float f) {
        this.zb = f;
    }

    public String sya() {
        return this.ycx;
    }

    public void ycx(String str) {
        this.ry = str;
    }

    public String ycx() {
        return this.ry;
    }

    public void ycx(float f) {
        this.dj = f;
    }

    public void ycx(lud ludVar) {
        this.jw = ludVar;
    }

    public void ycx(List<fby> list) {
        this.jc = list;
    }

    public void ycx(fby fbyVar) {
        this.ea = fbyVar;
    }

    public void ycx(boolean z) {
        this.xkz = z;
    }

    public void ycx(String str, String str2) {
        this.syc.put(str, str2);
    }

    public String ycx(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.jw.zb());
        sb.append(":");
        sb.append(this.ycx);
        if (this.jw.lud() != null) {
            sb.append(":");
            sb.append(this.jw.lud().ci());
        }
        return jl5.j(sb, ":", i2);
    }
}
