package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    public ArrayList<Integer> dj;
    public String lt;
    public AdSlot lud;
    public int sya = 1;
    public int ul;
    public String ycx;
    public int zb;

    public static void ycx(sya syaVar) {
        int iZb;
        if (syaVar == null || syaVar.dj() == null || (iZb = syaVar.zb()) >= 0 || iZb == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.dy.dj.ycx("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.model.sya.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", sya.this.sya());
                jSONObject.put("err_code", sya.this.zb());
                jSONObject.put("err_msg", sya.this.lt);
                jSONObject.put("ext_from", sya.this.ul);
                jSONObject.put("server_res_str", sya.this.ycx());
                if (sya.this.lud() != null && sya.this.lud().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) sya.this.lud()).toString());
                }
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("rd_client_custom_error").ycx(sya.this.dj().getDurationSlotType()).zb(jSONObject.toString());
            }
        });
    }

    public AdSlot dj() {
        return this.lud;
    }

    public ArrayList<Integer> lud() {
        return this.dj;
    }

    public int sya() {
        return this.sya;
    }

    public int zb() {
        return this.zb;
    }

    public void sya(int i2) {
        this.ul = i2;
    }

    public void zb(int i2) {
        this.sya = i2;
    }

    public void zb(String str) {
        this.lt = str;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(int i2) {
        this.zb = i2;
    }

    public void ycx(AdSlot adSlot) {
        this.lud = adSlot;
    }

    public void ycx(ArrayList<Integer> arrayList) {
        this.dj = arrayList;
    }

    public String ycx() {
        return this.ycx;
    }
}
