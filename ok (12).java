package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok extends com.bytedance.ycx.zb<ea> {
    @Override // com.bytedance.ycx.zb
    public String dj() {
        return "stats_log_event";
    }

    @Override // com.bytedance.ycx.zb
    public int fby() {
        return sya.ycx().zb().lt;
    }

    @Override // com.bytedance.ycx.zb
    public long jc() {
        return sya.ycx().zb().fby;
    }

    @Override // com.bytedance.ycx.zb
    public int jw() {
        return sya.ycx().zb().ul;
    }

    @Override // com.bytedance.ycx.zb
    public boolean lt() {
        return zb.zb();
    }

    @Override // com.bytedance.ycx.zb
    public long lud() {
        return sya.ycx().zb().sya;
    }

    @Override // com.bytedance.ycx.zb
    public com.bytedance.ycx.sya.InterfaceC0154sya ul() {
        return zb.ycx();
    }

    @Override // com.bytedance.ycx.zb
    public long ycx() {
        return sya.ycx().zb().ycx;
    }

    @Override // com.bytedance.ycx.zb
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public ea ycx(String str, byte[] bArr, int i2, int i3) {
        ea eaVar;
        try {
            eaVar = new ea(str, new JSONObject(new String(bArr, StandardCharsets.UTF_8)));
            try {
                eaVar.ycx(i2);
                eaVar.zb(i3);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            eaVar = null;
        }
        if (eaVar == null) {
            return null;
        }
        try {
            JSONObject jSONObjectSya = eaVar.sya();
            String strOptString = jSONObjectSya.optString("event_extra");
            JSONObject jSONObject = !TextUtils.isEmpty(strOptString) ? new JSONObject(strOptString) : new JSONObject();
            jSONObject.putOpt("_reqc", Integer.valueOf(eaVar.lud()));
            jSONObjectSya.putOpt("event_extra", jSONObject.toString());
        } catch (Throwable unused3) {
        }
        return eaVar;
    }

    @Override // com.bytedance.ycx.zb
    public void ycx(ArrayList<ea> arrayList, com.bytedance.ycx.sya.zb<ea> zbVar) {
        dj.zb(arrayList, zbVar);
    }

    @Override // com.bytedance.ycx.zb
    public int zb() {
        return sya.ycx().zb().zb;
    }
}
