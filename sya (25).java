package com.bytedance.sdk.openadsdk.component.reward.zb;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.fby;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends zb {
    public sya(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar);
    }

    public static boolean ycx(tn tnVar) {
        htf.sya(tnVar);
        return htf.sya(tnVar);
    }

    private void zb(fby fbyVar) {
        if (fbyVar == null) {
            return;
        }
        Context context = fbyVar.getContext();
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setOrientation(1);
        fbyVar.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar.setId(wie.kgy);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        ludVar.addView(syaVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar2.setId(wie.ok);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        syaVar.addView(syaVar2, layoutParams2);
        syaVar2.addView(zb.ycx(context));
        if (this.zb.pk() != 3 && this.zb.pk() != 5) {
            com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
            djVar.setId(wie.cf);
            djVar.setVisibility(8);
            djVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.dj.ycx());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dc.zb(context, 28.0f), dc.zb(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = dc.zb(context, 20.0f);
            layoutParams3.bottomMargin = dc.zb(context, 10.0f);
            syaVar.addView(djVar, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar3 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar3.setId(wie.thx);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        ludVar.addView(syaVar3, layoutParams4);
        syaVar3.addView(dj.ycx(context, this.ycx.zb));
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar3, this.zb);
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean dj() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean lud() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(fby fbyVar) {
        zb(fbyVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void lt() {
    }
}
