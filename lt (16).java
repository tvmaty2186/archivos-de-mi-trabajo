package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.app.Activity;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.component.reward.ok;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.facebook.AccessToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt implements ok.ycx {
    private Activity dj;
    private long fby;
    private com.bytedance.sdk.openadsdk.component.reward.sya.lt jw;
    private String lt;
    private String lud;
    private tn sya;
    private int ul;
    private final AtomicBoolean ycx = new AtomicBoolean(false);
    private final AtomicInteger zb = new AtomicInteger(0);

    public lt(tn tnVar, Activity activity, String str, String str2) {
        this.sya = tnVar;
        this.dj = activity;
        this.lud = str;
        this.lt = str2;
    }

    private JSONObject ycx(tn tnVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, tnVar.sg());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, tnVar.bh());
            jSONObject.put("network", pmi.sya(this.dj.getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iRow = tnVar.row();
            String strDj = "unKnow";
            if (iRow == 2) {
                strDj = oby.zb();
            } else if (iRow == 1) {
                strDj = oby.dj();
            }
            jSONObject.put("user_agent", strDj);
            JSONObject jSONObjectPu = tnVar.pu();
            if (jSONObjectPu != null) {
                jSONObjectPu.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            }
            jSONObject.put("extra", jSONObjectPu);
            jSONObject.put("media_extra", this.lt);
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
            jSONObject.put("video_duration", zbVarCi != null ? zbVarCi.lt() : 0.0d);
            jSONObject.put("play_start_ts", this.fby);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            jSONObject.put("duration", this.ul);
            jSONObject.put(AccessToken.USER_ID_KEY, this.lud);
            jSONObject.put("trans_id", tru.ycx().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmAKyaMCFWA==", "buAkkxqObNCBWNNriQOpLkLDLJsCu2zV", "WfskmQeKbNWJTM5/gxW5", 177);
            htf.ycx("RewardFullRewardManager", "", th);
            return null;
        }
    }

    public void zb() {
        tn tnVar = this.sya;
        if (tnVar == null || !tnVar.dc()) {
            return;
        }
        this.ycx.set(true);
    }

    public void ycx() {
        if (this.sya != null && this.ycx.get()) {
            this.sya.jw(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ok.ycx
    public void ycx(int i2, boolean z) {
        if (this.ycx.get()) {
            return;
        }
        ycx(0L, 0, this.sya, 13);
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.lt ltVar) {
        this.jw = ltVar;
    }

    public void ycx(long j, int i2, final tn tnVar, final int i3) {
        this.ul = i2;
        this.fby = j;
        if (this.ycx.get()) {
            return;
        }
        this.ycx.set(true);
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().wie(String.valueOf(this.sya.ksy()))) {
            this.zb.set(1);
            com.bytedance.sdk.openadsdk.component.reward.sya.lt ltVar = this.jw;
            if (ltVar != null) {
                if (tnVar == null) {
                    tnVar = this.sya;
                }
                tn tnVar2 = tnVar;
                ltVar.zb(true, tnVar2.bh(), tnVar2.sg(), 0, "", i3, tnVar2);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(ycx(tnVar), new com.bytedance.sdk.openadsdk.core.tn.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt.1
            @Override // com.bytedance.sdk.openadsdk.core.tn.zb
            public void ycx(dv.zb zbVar) {
                boolean z = zbVar.zb;
                int iYcx = zbVar.sya.ycx();
                String strZb = zbVar.sya.zb();
                if (lt.this.jw != null) {
                    lt.this.jw.zb(zbVar.zb, iYcx, strZb, 0, "", i3, tnVar);
                }
                lt.this.zb.set(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.tn.zb
            public void ycx(int i4, String str) {
                if (lt.this.jw != null) {
                    lt.this.jw.zb(false, 0, "", i4, str, i3, tnVar);
                }
                lt.this.zb.set(2);
            }
        });
    }
}
