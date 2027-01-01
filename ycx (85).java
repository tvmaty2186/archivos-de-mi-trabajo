package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.ycx.zb<jw> {
    @Override // com.bytedance.ycx.zb
    public String dj() {
        return "app_log_event";
    }

    @Override // com.bytedance.ycx.zb
    public int fby() {
        return sya.ycx().ycx().lt;
    }

    @Override // com.bytedance.ycx.zb
    public long jc() {
        return sya.ycx().ycx().fby;
    }

    @Override // com.bytedance.ycx.zb
    public int jw() {
        return sya.ycx().ycx().ul;
    }

    @Override // com.bytedance.ycx.zb
    public boolean lt() {
        return zb.zb();
    }

    @Override // com.bytedance.ycx.zb
    public long lud() {
        return sya.ycx().ycx().sya;
    }

    @Override // com.bytedance.ycx.zb
    public com.bytedance.ycx.sya.InterfaceC0154sya ul() {
        return zb.ycx();
    }

    @Override // com.bytedance.ycx.zb
    public long ycx() {
        return sya.ycx().ycx().ycx;
    }

    @Override // com.bytedance.ycx.zb
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public jw ycx(String str, byte[] bArr, int i2, int i3) {
        jw jwVar;
        try {
            jwVar = new jw(str, new JSONObject(new String(bArr, StandardCharsets.UTF_8)));
            try {
                jwVar.ycx(i2);
                jwVar.zb(i3);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jwVar = null;
        }
        if (jwVar == null) {
            return null;
        }
        try {
            JSONObject jSONObjectSya = jwVar.sya();
            String strOptString = jSONObjectSya.optString("ad_extra_data");
            JSONObject jSONObject = !TextUtils.isEmpty(strOptString) ? new JSONObject(strOptString) : new JSONObject();
            String strOptString2 = jSONObject.optString("pag_json_data");
            JSONObject jSONObject2 = !TextUtils.isEmpty(strOptString2) ? new JSONObject(strOptString2) : new JSONObject();
            jSONObject2.putOpt("_reqc", Integer.valueOf(jwVar.lud()));
            jSONObject.putOpt("pag_json_data", jSONObject2.toString());
            jSONObjectSya.putOpt("ad_extra_data", jSONObject.toString());
        } catch (Throwable unused3) {
        }
        return jwVar;
    }

    @Override // com.bytedance.ycx.zb
    public void ycx(ArrayList<jw> arrayList, com.bytedance.ycx.sya.zb<jw> zbVar) {
        dj.ycx(arrayList, zbVar);
    }

    @Override // com.bytedance.ycx.zb
    public int zb() {
        return sya.ycx().ycx().zb;
    }
}
