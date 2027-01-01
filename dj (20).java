package com.bytedance.sdk.openadsdk.component.reward.zb;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.ea;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.xkz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends zb {
    public dj(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar);
    }

    private static ImageView sya(Context context) {
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        djVar.setScaleType(ImageView.ScaleType.FIT_XY);
        djVar.setImageResource(wwx.dj(context, "tt_up_slide"));
        djVar.setId(wie.dv);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dc.zb(context, 18.0f), dc.zb(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = dc.zb(context, 45.0f);
        djVar.setLayoutParams(layoutParams);
        return djVar;
    }

    public static void ycx(FrameLayout frameLayout, tn tnVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setOrientation(1);
        frameLayout.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar.setId(wie.kgy);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ludVar.addView(syaVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar2.setId(wie.ok);
        syaVar.addView(syaVar2, new FrameLayout.LayoutParams(-1, -1));
        syaVar2.addView(zb.ycx(context));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar3 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar3.setId(wie.uh);
        syaVar3.setVisibility(8);
        syaVar3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        syaVar2.addView(syaVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        djVar.setId(wie.htf);
        djVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        syaVar3.addView(djVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar4 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar4.setId(wie.thx);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        ludVar.addView(syaVar4, layoutParams3);
        syaVar4.addView(ycx(context, tnVar));
        LinearLayout linearLayoutZb = zb(context);
        linearLayoutZb.setBackgroundColor(Color.parseColor("#70161823"));
        syaVar4.addView(linearLayoutZb);
        linearLayoutZb.addView(sya(context));
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar4, tnVar);
    }

    public static void zb(FrameLayout frameLayout, tn tnVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar.setId(wie.thx);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = dc.zb(pmi.ycx(), 58.0f);
        frameLayout.addView(syaVar, layoutParams);
        syaVar.addView(ycx(context, tnVar));
        LinearLayout linearLayoutZb = zb(context);
        linearLayoutZb.setBackgroundColor(Color.parseColor("#99161823"));
        syaVar.addView(linearLayoutZb);
        linearLayoutZb.addView(sya(context));
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar2.setId(wie.kgy);
        frameLayout.addView(syaVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar3 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar3.setId(wie.ok);
        syaVar2.addView(syaVar3, new FrameLayout.LayoutParams(-1, -1));
        syaVar3.addView(zb.ycx(context));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar4 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar4.setId(wie.uh);
        syaVar4.setVisibility(8);
        syaVar4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        syaVar3.addView(syaVar4, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        djVar.setId(wie.htf);
        djVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        syaVar4.addView(djVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.lud.ycx(syaVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean dj() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ea() {
        ea eaVar;
        htf htfVar;
        if (htf.zb(this.ycx.zb) && (eaVar = this.ycx.kgy) != null && (htfVar = eaVar.dy) != null) {
            boolean zDj = htfVar.dj();
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            if (zDj) {
                zbVar.kgy.sya(0);
                this.ycx.ry.set(true);
            } else {
                zbVar.xkz.set(true);
                ycx(true, false, true, 80);
            }
        }
        if (htf.dj(this.ycx.zb) || htf.fby(this.ycx.zb)) {
            ycx(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean lud() {
        if (htf.zb(this.ycx.zb)) {
            return true;
        }
        return (htf.dj(this.ycx.zb) || htf.fby(this.ycx.zb)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public RFEndCardBackUpLayout ul() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void lt() {
    }

    private static LinearLayout zb(Context context) {
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setId(wie.tn);
        ludVar.setOrientation(1);
        ludVar.setVisibility(8);
        ludVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return ludVar;
    }

    public static void ycx(tn tnVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (htf.zb(tnVar)) {
            ycx(frameLayout, tnVar);
        } else if (!htf.dj(tnVar) && !htf.fby(tnVar)) {
            zb.ycx(frameLayout, zbVar);
        } else {
            zb(frameLayout, tnVar);
        }
    }

    public static boolean ycx(tn tnVar) {
        return htf.zb(tnVar) || htf.dj(tnVar) || htf.fby(tnVar);
    }

    public static fby ycx(Context context, tn tnVar) {
        fby fbyVarZb = com.bytedance.sdk.openadsdk.xkz.sya.ycx().zb(tnVar);
        if (fbyVarZb != null) {
            fbyVarZb.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) fbyVarZb.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(fbyVarZb);
            }
        } else {
            fbyVarZb = new fby(context, true, fby.sya.LANDING_PAGE_DIRECT);
            fbyVarZb.setLayerType(2, null);
        }
        dc.ycx((View) fbyVarZb, 0);
        fbyVarZb.setId(wie.wwx);
        fbyVarZb.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return fbyVarZb;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVar) {
        ycx(this.zb, fbyVar, this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(FrameLayout frameLayout) {
        if (!htf.dj(this.ycx.zb) || this.ycx.zb.xym()) {
            return;
        }
        thx thxVarOty = this.ycx.zb.oty();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        xkz xkzVar = zbVar.giw;
        if (xkzVar == null || thxVarOty == null) {
            return;
        }
        xkzVar.ycx(zbVar, thxVarOty.zb() * 1000);
    }
}
