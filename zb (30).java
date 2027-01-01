package com.bytedance.sdk.openadsdk.component.lud;

import defpackage.ij6;
import java.util.Comparator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static final Comparator<zb> ycx = new Comparator<zb>() { // from class: com.bytedance.sdk.openadsdk.component.lud.zb.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public int compare(zb zbVar, zb zbVar2) {
            return zbVar.lud() != zbVar2.lud() ? Long.compare(zbVar2.lud(), zbVar.lud()) : Long.compare(zbVar2.sya(), zbVar.sya());
        }
    };
    private final long dj;
    private final long lt;
    private final long lud;
    private final String sya;
    private final String ul;
    private final String zb;

    public zb(String str, String str2, long j, long j2, long j3, String str3) {
        this.zb = str;
        this.sya = str2;
        this.dj = j;
        this.lud = j2;
        this.lt = j3;
        this.ul = str3;
    }

    public long dj() {
        return this.lud;
    }

    public String lt() {
        return this.ul;
    }

    public long lud() {
        return this.lt;
    }

    public long sya() {
        return this.dj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdCache{mRit=");
        sb.append(this.zb);
        sb.append(", mExpireTime=");
        sb.append(this.dj);
        sb.append(", mCreateTime=");
        sb.append(this.lud);
        sb.append(", mPrice=");
        sb.append(this.lt);
        sb.append(", mReqId='");
        return ij6.i('}', this.ul, sb);
    }

    public JSONObject ycx() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("rit", this.zb);
            jSONObject.putOpt("material", this.sya);
            jSONObject.putOpt("expire_time", Long.valueOf(this.dj));
            jSONObject.putOpt("create_time", Long.valueOf(this.lud));
            jSONObject.putOpt("price", Long.valueOf(this.lt));
            jSONObject.putOpt("req_id", this.ul);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JkyIRP2w==", "b9oMhROTecKOa9N+jRKoLXXrOg==", "T+EHhgyy", 69);
            return jSONObject;
        }
    }

    public String zb() {
        return this.sya;
    }

    public static zb ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new zb(jSONObject.optString("rit"), jSONObject.optString("material"), jSONObject.optLong("expire_time"), jSONObject.optLong("create_time"), jSONObject.optLong("price"), jSONObject.optString("req_id"));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JkyIRP2w==", "b9oMhROTecKOa9N+jRKoLXXrOg==", "XfwimCmvZsk=", 54);
            return null;
        }
    }
}
