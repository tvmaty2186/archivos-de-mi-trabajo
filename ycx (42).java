package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.sya.fby;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private zb dj;
    private com.bytedance.sdk.openadsdk.core.lt.dj sya;
    private ViewGroup ycx;
    private Context zb;

    public ycx(ViewGroup viewGroup, Context context) {
        this.ycx = viewGroup;
        this.zb = context;
        lud();
    }

    private void lud() {
        int iZb = dc.zb(this.zb, 24.0f);
        this.sya = com.bytedance.sdk.openadsdk.core.widget.ul.zb(this.zb);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = iZb;
        layoutParams.rightMargin = iZb;
        this.sya.setLayoutParams(layoutParams);
        this.sya.setVisibility(8);
        this.dj = new zb();
        int iFby = fby.fby();
        this.dj.ycx(iFby);
        this.dj.zb(iFby);
    }

    public void dj() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.zb();
        }
    }

    public void sya() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.ycx();
        }
    }

    public void ycx(final tn tnVar) {
        if (tnVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dy.dj.ycx("unify_web_close_backup", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.ycx.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                if (tnVar.nc() != null) {
                    jSONObject.put("tpl_id", tnVar.nc().ycx());
                }
                jSONObject.put("aid", tnVar.m336if());
                jSONObject.put(BidResponsedEx.KEY_CID, tnVar.zr());
                jSONObject.put("req_id", tnVar.ac());
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("unify_web_close_backup").zb(jSONObject.toString());
            }
        });
    }

    public void zb() {
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.sya;
        if (djVar != null) {
            djVar.setVisibility(0);
        }
    }

    public void ycx(View.OnClickListener onClickListener) {
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.sya;
        if (djVar != null) {
            djVar.setOnClickListener(onClickListener);
        }
    }

    public void ycx(zb.ycx ycxVar) {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.ycx(ycxVar);
        }
    }

    public void ycx() {
        ViewGroup viewGroup;
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = this.sya;
        if (djVar == null || (viewGroup = this.ycx) == null) {
            return;
        }
        viewGroup.addView(djVar);
    }
}
