package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.jc.uh;
import com.bytedance.sdk.openadsdk.core.model.dy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ry;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw extends com.bytedance.sdk.openadsdk.core.jc.ycx implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya {
    private long dy;
    private thx ok;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ry;
    private String syc;
    private PAGBannerAdWrapperListener wie;
    private com.bytedance.sdk.openadsdk.core.syc.zb.lt xkz;
    public boolean ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public PAGLogoView dj;
        public com.bytedance.sdk.openadsdk.core.lt.dj lud;
        public com.bytedance.sdk.openadsdk.core.lt.dj sya;
        public FrameLayout ycx;
        public ry zb;

        private ycx() {
        }
    }

    public jw(@NonNull Context context) {
        super(context);
        this.ycx = true;
        this.zb = context;
    }

    private void lud() {
        uh uhVarYcx = zb.ycx(this.ok.getExpectExpressWidth(), this.ok.getExpectExpressHeight());
        if (this.ok.getExpectExpressWidth() <= 0 || this.ok.getExpectExpressHeight() <= 0) {
            int iDj = dc.dj(this.zb);
            this.ul = iDj;
            this.fby = Float.valueOf(iDj / uhVarYcx.zb).intValue();
        } else {
            this.ul = dc.zb(this.zb, this.ok.getExpectExpressWidth());
            this.fby = dc.zb(this.zb, this.ok.getExpectExpressHeight());
        }
        int i2 = this.ul;
        if (i2 > 0 && i2 > dc.dj(this.zb)) {
            float fDj = dc.dj(this.zb) / this.ul;
            this.ul = dc.dj(this.zb);
            this.fby = Float.valueOf(this.fby * fDj).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.ul, this.fby);
        }
        layoutParams.width = this.ul;
        layoutParams.height = this.fby;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        ycx(uhVarYcx);
    }

    private void ycx(uh uhVar) {
        View view;
        tn tnVar = this.sya;
        if (tnVar != null) {
            int iPk = tnVar.pk();
            ycx ycxVarZb = zb(uhVar);
            if (ycxVarZb == null || (view = ycxVarZb.ycx) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.lt.dj djVar = ycxVarZb.sya;
            PAGLogoView pAGLogoView = ycxVarZb.dj;
            com.bytedance.sdk.openadsdk.core.lt.dj djVar2 = ycxVarZb.lud;
            if (djVar2 != null && this.sya.dv()) {
                dc.ycx((View) djVar2, 0);
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx((int) dc.ycx(pmi.ycx(), 11.0f, true), djVar2, this.sya);
            }
            com.bytedance.sdk.openadsdk.core.syc.zb.lt videoView = getVideoView();
            if (videoView != null) {
                this.xkz = videoView;
                videoView.setVideoAdLoadListener(this);
                this.xkz.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(djVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(djVar2, friendlyObstructionPurpose));
                this.xkz.ycx(arrayList);
                this.xkz.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.jw.1
                    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx
                    public void ycx(View view2, int i2) {
                        if (jw.this.wie != null) {
                            jw.this.wie.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.jw.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                            IABLandingPageActivity.ycx(((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).zb, ((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).sya, ((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).lt);
                        } else {
                            TTWebsiteActivity.ycx(((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).zb, ((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).sya, ((com.bytedance.sdk.openadsdk.core.jc.ycx) jw.this).lt);
                        }
                    }
                });
            }
            if (djVar != null) {
                djVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.jw.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        jw.this.ycx();
                    }
                });
            }
            ry ryVar = ycxVarZb.zb;
            tn tnVar2 = this.sya;
            if (tnVar2 != null && tnVar2.rg() != null && ryVar != null) {
                int iJc = this.sya.rg().jc();
                float fEa = this.sya.rg().ea();
                if (iJc > 0 && fEa > 0.0f) {
                    ryVar.setRatio(iJc / fEa);
                } else if (iPk == 15) {
                    ryVar.setRatio(0.5625f);
                } else if (iPk == 5) {
                    ryVar.setRatio(1.7777778f);
                } else {
                    ryVar.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ryVar != null) {
                ryVar.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            ycx((View) videoView, true);
            ycx((View) this, true);
            ycx(ryVar);
        }
    }

    private ycx zb(uh uhVar) {
        ycx ycxVar = new ycx();
        ycxVar.ycx = new FrameLayout(this.zb);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        ycxVar.ycx.setLayoutParams(layoutParams);
        ycxVar.zb = new ry(this.zb);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        ycxVar.zb.setLayoutParams(layoutParams2);
        ycxVar.ycx.addView(ycxVar.zb);
        int iZb = dc.zb(this.zb, 5.0f);
        if (uhVar == null || uhVar.ycx != 1) {
            ycxVar.sya = com.bytedance.sdk.openadsdk.core.widget.ul.zb(getContext());
        } else {
            ycxVar.sya = com.bytedance.sdk.openadsdk.core.widget.ul.ycx(getContext());
        }
        ycxVar.sya.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388613;
        layoutParams3.setMargins(iZb, iZb, iZb, iZb);
        ycxVar.sya.setLayoutParams(layoutParams3);
        ycxVar.ycx.addView(ycxVar.sya);
        ycxVar.dj = PAGLogoView.createPAGLogoViewByMaterial(this.zb, this.sya);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iZb, iZb, iZb, iZb);
        ycxVar.dj.setLayoutParams(layoutParams4);
        ycxVar.ycx.addView(ycxVar.dj);
        ycxVar.lud = new com.bytedance.sdk.openadsdk.core.lt.dj(this.zb);
        int iZb2 = dc.zb(this.zb, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iZb2, iZb2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iZb;
        layoutParams5.bottomMargin = iZb;
        ycxVar.lud.setVisibility(8);
        ycxVar.lud.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ycxVar.lud.setLayoutParams(layoutParams5);
        ycxVar.ycx.addView(ycxVar.lud);
        return ycxVar;
    }

    public long getVideoProgress() {
        return this.dy;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.wie = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.syc = str;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void j_() {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void k_() {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void l_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx(View view, int i2, dy dyVar) {
        thx thxVar = this.ok;
        if (thxVar != null) {
            thxVar.ycx(view, i2, dyVar);
            com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.xkz;
            if (ltVar == null || ltVar.getNativeVideoController() == null) {
                return;
            }
            this.xkz.getNativeVideoController().ifb();
        }
    }

    public void ycx(tn tnVar, thx thxVar, com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar) {
        setBackgroundColor(-16777216);
        this.sya = tnVar;
        this.ok = thxVar;
        this.ry = syaVar;
        this.lt = "banner_ad";
        thxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        lud();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj
    public void ycx(int i2, int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.lud;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.sya.sya syaVar = this.dj;
        if (syaVar != null) {
            syaVar.ycx();
        } else {
            TTDelegateActivity.ycx(this.sya, this.syc);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void ycx(long j, long j2) {
        this.dy = j;
    }
}
