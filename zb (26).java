package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.core.jc.jc;
import com.bytedance.sdk.openadsdk.core.jc.jw;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya {
    private final com.bytedance.sdk.openadsdk.component.lt.zb ry;
    private boolean syc;
    private com.bytedance.sdk.openadsdk.component.jw.zb xkz;

    public zb(Activity activity, tn tnVar, FrameLayout frameLayout, ycx ycxVar, int i2, boolean z, com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar2, com.bytedance.sdk.openadsdk.component.lt.zb zbVar) {
        super(activity, tnVar, frameLayout, ycxVar, i2, z, ycxVar2);
        this.ry = zbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void dj() {
        super.dj();
        com.bytedance.sdk.openadsdk.component.jw.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void lt() {
        com.bytedance.sdk.openadsdk.component.jw.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.uh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public int lud() {
        return this.xkz.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void sya() {
        this.xkz.thx();
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void ycx(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        float[] fArrYcx = com.bytedance.sdk.openadsdk.core.jc.zb.ycx.sya(this.ycx) ? ok.ycx(this.ycx, this.ul, true) : ok.ycx(this.ul, this.ycx, this.zb);
        com.bytedance.sdk.openadsdk.component.jw.zb zbVar = new com.bytedance.sdk.openadsdk.component.jw.zb(this.ycx, this.zb, new AdSlot.Builder().setCodeId(String.valueOf(this.zb.ksy())).setExpressViewAcceptedSize(fArrYcx[0], fArrYcx[1]).build(), "open_ad", this.lud, this.ry, this.ok);
        this.xkz = zbVar;
        zbVar.setTopListener(this.lud);
        this.xkz.setExpressVideoListenerProxy(this.lud);
        this.xkz.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.zb.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i2) {
                zb.this.lud.lud();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                boolean zTn = zb.this.xkz.tn();
                zb zbVar2 = zb.this;
                if (zTn) {
                    zbVar2.syc = true;
                    zb zbVar3 = zb.this;
                    zb.super.ycx((ViewGroup) zbVar3.dj);
                    zb.super.zb();
                    zb.super.sya();
                    return;
                }
                boolean zAeu = zbVar2.zb.aeu();
                zb zbVar4 = zb.this;
                if (zAeu) {
                    zbVar4.lud.dj();
                    return;
                }
                if (!zbVar4.sya) {
                    zbVar4.lud.dj();
                    return;
                }
                boolean zYcx = zbVar4.ycx(zbVar4.xkz.getVideoFrameLayout());
                zb zbVar5 = zb.this;
                if (!zYcx) {
                    zbVar5.lud.lud();
                } else {
                    zbVar5.xkz.setVideoManager(zb.this.fby());
                    zb.this.lud.dj();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i2) {
            }
        });
        this.zb.thx(1);
        if (com.bytedance.sdk.openadsdk.core.jc.zb.ycx.sya(this.ycx)) {
            layoutParams = new FrameLayout.LayoutParams(dc.zb(this.ycx, fArrYcx[0]), dc.zb(this.ycx, fArrYcx[1]));
            layoutParams.gravity = 17;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        this.dj.addView(this.xkz, layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void zb() {
        jc jcVarYcx = com.bytedance.sdk.openadsdk.component.ycx.zb.ycx(this.zb, this.ycx, this.ok, this.xkz);
        jcVarYcx.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.zb.2
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                zb.this.lud.lt();
            }
        });
        this.xkz.setClickListener(jcVarYcx);
        jw jwVarZb = com.bytedance.sdk.openadsdk.component.ycx.zb.zb(this.zb, this.ycx, this.ok, this.xkz);
        this.xkz.setClickCreativeListener(jwVarZb);
        jwVarZb.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.zb.3
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                zb.this.lud.lt();
            }
        });
        this.xkz.setBackupListener(new com.bytedance.sdk.component.adexpress.zb.sya() { // from class: com.bytedance.sdk.openadsdk.component.zb.4
            @Override // com.bytedance.sdk.component.adexpress.zb.sya
            public boolean ycx(ViewGroup viewGroup, int i2) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i2);
                sb.append("]");
                try {
                    ((thx) viewGroup).wwx();
                    new com.bytedance.sdk.openadsdk.component.jw.ycx(zb.this.ycx).ycx((thx) zb.this.xkz);
                    return true;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "ev49uhO5Z+aEb89NnhSzO3bvI5QEuXuD1A==", "Uv0YhgaeaMSLX8c=", 158);
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    public com.bytedance.sdk.openadsdk.component.jw.zb ycx() {
        return this.xkz;
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public void ycx(int i2, boolean z) {
        super.ycx(i2, z);
        com.bytedance.sdk.openadsdk.component.jw.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.setTime(String.valueOf(i2), (int) (this.ok.sya() / 1000), i2, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.sya
    public JSONObject ycx(JSONObject jSONObject) {
        return this.xkz.ycx(jSONObject, this.zb);
    }

    public void ycx(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.jw.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.ycx(j, j2);
        }
    }
}
