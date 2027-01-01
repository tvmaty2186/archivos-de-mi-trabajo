package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    public static void ycx(FrameLayout frameLayout, tn tnVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.lt.ul ulVar = new com.bytedance.sdk.openadsdk.core.lt.ul(context);
        ulVar.setId(wie.oty);
        ulVar.setBackgroundColor(Color.parseColor("#F8F8F8"));
        frameLayout.addView(ulVar, new FrameLayout.LayoutParams(-1, -1));
        View okVar = new com.bytedance.sdk.openadsdk.common.ok(context);
        okVar.setId(wie.hf);
        ulVar.addView(okVar, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setId(wie.tru);
        ludVar.setOrientation(1);
        ludVar.setVisibility(8);
        ludVar.setGravity(1);
        ludVar.setId(wie.yzp);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        ulVar.addView(ludVar, layoutParams);
        pmi pmiVar = new pmi(context);
        pmiVar.setId(wie.av);
        ludVar.addView(pmiVar, new LinearLayout.LayoutParams(dc.zb(context, 80.0f), dc.zb(context, 80.0f)));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar.setId(wie.rmf);
        fbyVar.setTextColor(Color.parseColor("#161823"));
        fbyVar.setTextSize(2, 24.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = dc.zb(context, 12.0f);
        ludVar.addView(fbyVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar2.setId(wie.aeu);
        fbyVar2.setGravity(17);
        fbyVar2.setTextColor(Color.parseColor("#80161823"));
        fbyVar2.setTextSize(2, 16.0f);
        fbyVar2.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        int iZb = dc.zb(context, 60.0f);
        layoutParams3.leftMargin = iZb;
        layoutParams3.rightMargin = iZb;
        layoutParams3.setMarginStart(iZb);
        layoutParams3.setMarginEnd(layoutParams3.rightMargin);
        layoutParams3.topMargin = dc.zb(context, 8.0f);
        ludVar.addView(fbyVar2, layoutParams3);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar3.setId(wie.xz);
        fbyVar3.setGravity(17);
        fbyVar3.setTextColor(-1);
        fbyVar3.setText(wwx.ycx(context, "tt_video_mobile_go_detail"));
        fbyVar3.setBackground(com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(dc.zb(context, 255.0f), dc.zb(context, 44.0f));
        layoutParams4.topMargin = dc.zb(context, 32.0f);
        ludVar.addView(fbyVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar4 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar4.setId(wie.bhi);
        fbyVar4.setGravity(17);
        fbyVar4.setTextColor(-16777216);
        fbyVar4.setText("Sorry,this AD fails to load...");
        fbyVar4.setVisibility(8);
        fbyVar4.setGravity(1);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(13);
        ulVar.addView(fbyVar4, layoutParams5);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, tnVar);
        viewCreatePAGLogoViewByMaterial.setId(wie.rmy);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, dc.zb(context, 14.0f));
        layoutParams6.addRule(12);
        int iZb2 = dc.zb(context, 16.0f);
        layoutParams6.leftMargin = iZb2;
        layoutParams6.setMarginStart(iZb2);
        layoutParams6.bottomMargin = dc.zb(context, 20.0f);
        ulVar.addView(viewCreatePAGLogoViewByMaterial, layoutParams6);
    }

    public static void ycx(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        View djVar = new dj(context);
        djVar.setId(wie.xkz);
        djVar.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        frameLayout.addView(djVar, layoutParams);
        View ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setId(wie.syc);
        ludVar.setVisibility(8);
        frameLayout.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        View fbyVar = new com.bytedance.sdk.component.jw.fby(context, true, com.bytedance.sdk.component.jw.fby.sya.ENDCARD);
        fbyVar.setLayerType(2, null);
        fbyVar.setVisibility(4);
        fbyVar.setId(wie.dy);
        frameLayout.addView(fbyVar, new FrameLayout.LayoutParams(-1, -1));
        View frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(wie.wie);
        frameLayout2.setVisibility(4);
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(new RFEndCardBackUpLayout(context), new FrameLayout.LayoutParams(-1, -1));
    }
}
