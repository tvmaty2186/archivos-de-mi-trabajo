package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.R;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private TTAdDislikeToast sya;
    private final zb ycx;
    private com.bytedance.sdk.openadsdk.common.wie zb;

    public dj(zb zbVar) {
        this.ycx = zbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        this.ycx.uh.set(true);
        this.ycx.nji.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() {
        TTAdDislikeToast tTAdDislikeToast = this.sya;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lud() {
        zb zbVar = this.ycx;
        if (zbVar.fby < 0 || !zbVar.uh.getAndSet(false)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
        zb zbVar2 = this.ycx;
        messageObtain.arg1 = zbVar2.fby;
        zbVar2.nji.sendMessage(messageObtain);
    }

    private void zb(final com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        if (this.zb == null) {
            zb zbVar2 = this.ycx;
            com.bytedance.sdk.openadsdk.common.wie wieVar = new com.bytedance.sdk.openadsdk.common.wie(zbVar2.yzp, zbVar2.zb);
            this.zb = wieVar;
            wieVar.setCallback(new com.bytedance.sdk.openadsdk.common.wie.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.dj.1
                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void ycx(View view) {
                    dj.this.ycx.jc.set(true);
                    if (dj.this.ycx.dv != null) {
                        dj.this.ycx.dv.ycx("feedback");
                    }
                    String str = "landing_page";
                    if (!com.bytedance.sdk.openadsdk.core.model.htf.zb(dj.this.ycx.zb) && !com.bytedance.sdk.openadsdk.core.model.htf.dj(dj.this.ycx.zb) && !com.bytedance.sdk.openadsdk.core.model.htf.ul(dj.this.ycx.zb) && !com.bytedance.sdk.openadsdk.core.model.htf.fby(dj.this.ycx.zb)) {
                        if (!dj.this.ycx.jw.get()) {
                            str = "video_player";
                        } else if (av.zb(dj.this.ycx.zb)) {
                            str = "playable";
                        } else if (!dj.this.ycx.zb.kt()) {
                            str = CampaignEx.JSON_NATIVE_VIDEO_ENDCARD;
                        }
                    }
                    dj.this.zb.setDislikeSource(str);
                    if (dj.this.ycx.thx.dj) {
                        if (dj.this.ycx.dv != null) {
                            dj.this.ycx.dv.ycx(8, false);
                            return;
                        }
                        return;
                    }
                    zbVar.xkz();
                    if (dj.this.ycx.thx.lt()) {
                        dj.this.ycx.thx.wwx();
                    }
                    if (dj.this.sya()) {
                        dj.this.ycx.uu.nji().zb(dj.this.ycx.uu, 2);
                    }
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(dj.this.ycx.zb, 8);
                    dj.this.ycx.tn.lt();
                    dj.this.ycx.tn.fby();
                    if (dj.this.ycx.giw != null) {
                        dj.this.ycx.giw.zb();
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.htf.lud(dj.this.ycx.zb)) {
                        com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar = dj.this.ycx.kgy;
                        if (zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.ul) {
                            dj.this.dj();
                        } else if (eaVar != null) {
                            eaVar.pmi();
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void zb(View view) {
                    dj.this.ycx.jc.set(false);
                    if (dj.this.ycx.dv != null) {
                        dj.this.ycx.dv.zb("feedback");
                    }
                    boolean z = dj.this.ycx.thx.dj;
                    dj djVar = dj.this;
                    if (z) {
                        if (djVar.ycx.dv != null) {
                            dj.this.ycx.dv.ycx(0, true);
                            return;
                        }
                        return;
                    }
                    djVar.ycx.thx.ycx(zbVar);
                    if (dj.this.ycx.thx.jw()) {
                        dj.this.ycx.thx.thx();
                    }
                    if (dj.this.sya()) {
                        dj.this.ycx.uu.nji().zb(dj.this.ycx.uu, 1);
                    }
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(dj.this.ycx.zb, 4);
                    dj.this.ycx.tn.ycx(0);
                    dj.this.ycx.tn.lud();
                    if (dj.this.ycx.giw != null) {
                        dj.this.ycx.giw.ycx();
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.htf.lud(dj.this.ycx.zb)) {
                        com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar = dj.this.ycx.kgy;
                        if (zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.ul) {
                            dj.this.lud();
                        } else if (eaVar != null) {
                            eaVar.dy();
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void ycx(FilterWord filterWord) {
                    if (dj.this.ycx.ea.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    dj.this.ycx.ea.set(true);
                    if (dj.this.ycx.uu != null) {
                        dj.this.ycx.uu.nji().sya(true);
                    }
                    dj.this.lt();
                }
            });
            ((FrameLayout) this.ycx.yzp.findViewById(R.id.content)).addView(this.zb);
        }
        if (this.sya == null) {
            this.sya = new TTAdDislikeToast(this.ycx.yzp);
            ((FrameLayout) this.ycx.yzp.findViewById(R.id.content)).addView(this.sya);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        if (this.ycx.yzp.isFinishing()) {
            return;
        }
        zb zbVar2 = this.ycx;
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar2 = zbVar2.uu;
        boolean z = (fbyVar2 instanceof com.bytedance.sdk.openadsdk.activity.single.lud) && ((com.bytedance.sdk.openadsdk.activity.single.lud) fbyVar2).ycx;
        if (zbVar2.ea.get() || !((fbyVar = this.ycx.uu) == null || !fbyVar.nji().hf() || z)) {
            if (this.sya == null) {
                this.sya = new TTAdDislikeToast(this.ycx.yzp);
                ((FrameLayout) this.ycx.yzp.findViewById(R.id.content)).addView(this.sya);
            }
            this.sya.show(TTAdDislikeToast.getDislikeTip());
            this.ycx.ea.set(true);
            return;
        }
        if (this.zb == null) {
            try {
                zb(zbVar);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNUnx2pI17DLJsCu2zV", "SOYigie1esuJQdJ5hRCsJ1w=", 63);
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.wie wieVar = this.zb;
        if (wieVar != null) {
            wieVar.ycx();
        }
        zb zbVar3 = this.ycx;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = zbVar3.dv;
        if (jwVar != null) {
            com.bytedance.sdk.openadsdk.component.dj.ycx.ycx(zbVar3.zb, jwVar.ea());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sya() {
        return this.ycx.wk;
    }

    public void zb() {
        TTAdDislikeToast tTAdDislikeToast = this.sya;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    public void ycx() {
        TTAdDislikeToast tTAdDislikeToast = this.sya;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
