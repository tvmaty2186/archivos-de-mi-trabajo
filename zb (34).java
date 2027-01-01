package com.bytedance.sdk.openadsdk.component.reward.zb;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.activity.single.fby;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.ea;
import com.bytedance.sdk.openadsdk.component.reward.view.jw;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ry;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ok;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.xkz;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb extends ycx {
    protected com.bytedance.sdk.openadsdk.core.sya.lud ea;
    public com.bytedance.sdk.openadsdk.core.widget.zb ok;
    private com.bytedance.sdk.openadsdk.ry.ul ry;

    public zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar);
    }

    private void dj(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        ry ryVar = zbVar.xz;
        if (ryVar != null) {
            ryVar.dj();
        }
    }

    private void sya(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        ea eaVar = zbVar.kgy;
        if (eaVar != null && eaVar.jc() != null) {
            zbVar.kgy.jc().performClick();
            return;
        }
        ea eaVar2 = zbVar.kgy;
        if (eaVar2 == null || eaVar2.ea() == null) {
            return;
        }
        zbVar.kgy.ea().performClick();
    }

    public abstract boolean dj();

    public void dv() {
        sya();
        if (!this.ycx.zb.wnd() && hf()) {
            oty();
        }
        if (hf()) {
            this.ycx.rmy.zb();
        }
        if (htf.dj(this.ycx.zb) || htf.fby(this.ycx.zb)) {
            this.jc.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        zbVar.kgy.ycx(zbVar.mp == 100.0f);
        wwx();
        lt();
    }

    public void dy() {
        int i2;
        if (this.ycx.jw.get() && this.ycx.pmi.getAndSet(false) && ((i2 = this.ycx.ul) >= 0 || i2 == -1)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            messageObtain.arg1 = zbVar.ul;
            zbVar.nji.sendMessage(messageObtain);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        if (zbVar2.fby <= 0 || !zbVar2.uh.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
        messageObtain2.arg1 = zbVar3.fby;
        zbVar3.nji.sendMessage(messageObtain2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x010d  */
    public View fby() {
        View viewCreatePAGLogoViewByMaterial;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this.ycx.yzp);
        syaVar.setId(wie.msc);
        View viewZb = com.bytedance.sdk.openadsdk.core.widget.ul.zb(this.ycx.yzp);
        viewZb.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = dc.zb(this.ycx.yzp, 20.0f);
        layoutParams.rightMargin = dc.zb(this.ycx.yzp, 16.0f);
        viewZb.setLayoutParams(layoutParams);
        viewZb.setContentDescription(wwx.ycx(this.ycx.yzp, "tt_ad_close_text"));
        viewZb.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.lt.dj djVarYcx = com.bytedance.sdk.openadsdk.core.widget.ul.ycx(this.ycx.yzp, syaVar);
        djVarYcx.setId(wie.ixr);
        djVarYcx.setContentDescription(wwx.ycx(this.ycx.yzp, "tt_close_backup_button_text"));
        fby fbyVar = this.ycx.uu;
        if (fbyVar == null || !fbyVar.nji().oty()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(zbVar.yzp, zbVar.zb);
            viewCreatePAGLogoViewByMaterial.setId(520093757);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, dc.zb(this.ycx.yzp, 14.0f));
            layoutParams2.gravity = 8388691;
            viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        } else {
            viewCreatePAGLogoViewByMaterial = null;
        }
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(this.ycx.yzp);
        djVar.setId(wie.gxx);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dc.zb(this.ycx.yzp, 32.0f), dc.zb(this.ycx.yzp, 14.0f));
        layoutParams3.gravity = 8388693;
        djVar.setLayoutParams(layoutParams3);
        djVar.setPadding(dc.zb(this.ycx.yzp, 9.0f), 0, dc.zb(this.ycx.yzp, 9.0f), 0);
        djVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (viewCreatePAGLogoViewByMaterial != null) {
            syaVar.addView(viewCreatePAGLogoViewByMaterial);
        }
        syaVar.addView(djVar);
        if (this.ycx.zb.xym()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            if (!zbVar2.sg || zbVar2.ycx != 1) {
                View syaVar2 = new com.bytedance.sdk.openadsdk.component.reward.top.sya(this.ycx.yzp);
                syaVar2.setId(wie.wnd);
                syaVar2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                syaVar.addView(syaVar2);
            }
        } else {
            View syaVar3 = new com.bytedance.sdk.openadsdk.component.reward.top.sya(this.ycx.yzp);
            syaVar3.setId(wie.wnd);
            syaVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            syaVar.addView(syaVar3);
        }
        syaVar.addView(viewZb);
        return syaVar;
    }

    public boolean hf() {
        return true;
    }

    public void htf() {
        if (!this.ycx.tn.ea() && pmi.dj().wwx(String.valueOf(this.ycx.lt)) == 1) {
            int iYcx = ycx(this.ycx);
            boolean zZb = zb(this.ycx);
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            if (zZb) {
                sya(zbVar);
            } else if (ycx(zbVar, iYcx)) {
                dj(this.ycx);
            }
        }
    }

    public void jc() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        zbVar.oty.ycx(zbVar, zbVar.dj);
        this.ycx.kgy.zb();
        this.ycx.rmy.ycx();
        if (!this.ycx.zb.wnd()) {
            this.ycx.rmf.ycx();
            this.ycx.aeu.ycx();
        }
        this.ycx.tn.ul();
        this.ycx.xz.ycx();
        if (av.lt(this.ycx.zb)) {
            this.ycx.kgy.dj();
            dc.ycx((View) this.ycx.rmf.fby(), 4);
        }
        if (htf.dj(this.ycx.zb) || htf.zb(this.ycx.zb) || htf.fby(this.ycx.zb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        ea eaVar = zbVar2.kgy;
        int iZb = dc.zb(zbVar2.oby, zbVar2.uf);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
        eaVar.ycx(iZb, dc.zb(zbVar3.oby, zbVar3.duz));
        this.ycx.wwx.ycx();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.ycx;
        if (zbVar4.dqs) {
            zbVar4.kgy.zb(0);
        }
    }

    public View jw() {
        com.bytedance.sdk.openadsdk.core.lt.ul ulVar;
        if (this.zb.zk() != 5) {
            ulVar = new com.bytedance.sdk.openadsdk.core.lt.ul(this.ycx.yzp);
            ulVar.setId(wie.qu);
        } else {
            ulVar = null;
        }
        Objects.toString(ulVar);
        return ulVar;
    }

    public abstract void lt();

    public abstract boolean lud();

    public void ok() {
        com.bytedance.sdk.openadsdk.core.widget.zb zbVar = this.ok;
        if (zbVar == null || !zbVar.isShowing()) {
            return;
        }
        this.ok.dismiss();
    }

    public final void oty() {
        if (this.ycx.yzp.isFinishing()) {
            return;
        }
        this.ycx.rmf.jc();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        String str = zbVar.dj ? "reward_endcard" : "fullscreen_endcard";
        zbVar.rmf.ycx(this.ry, str, zbVar.dwi);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        if (zbVar2.tx) {
            zbVar2.tn.ycx(zbVar2.yi);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
        zbVar3.rmf.ycx(str, zbVar3.dwi);
        this.ycx.rmf.lud();
    }

    public void pmi() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        if (zbVar == null) {
            return;
        }
        ea eaVar = zbVar.kgy;
        if (eaVar != null) {
            eaVar.wie();
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        boolean z = zbVar2.yi;
        zbVar2.av.ycx();
        DeviceUtils.ul();
        this.ycx.rmf.syc();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
        if (zbVar3.yi) {
            zbVar3.yzp.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.zb.zb.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zb.this.ycx.av.ycx() > 0) {
                        zb.this.ycx.av.ycx(false);
                    }
                }
            });
        }
    }

    public void ry() {
        if (this.ycx.ul()) {
            this.ycx.xz.lud();
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            boolean z = false;
            if (!zbVar.sg || !(zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.ycx)) {
                zbVar.kgy.ul(0);
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.pmi pmiVar = this.ycx.rmf;
            boolean z2 = pmiVar != null && pmiVar.htf();
            if (av.lt(this.ycx.zb) && !z2) {
                z = true;
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            if (zbVar2.giw != null) {
                if (zbVar2.xkz.get() || z) {
                    this.ycx.giw.dj();
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
                    zbVar3.giw.ycx(zbVar3, zbVar3.ul);
                }
            }
        }
    }

    public void syc() {
        if (this.ycx.uu != null || ((!av.zb(this.zb) && !av.sya(this.zb)) || (av.fby(this.zb) && this.ycx.rmf.bhi() && !this.ycx.rmf.aeu()))) {
            dy();
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        if (zbVar == null) {
            return;
        }
        if (zbVar.giw != null && !zbVar.jc.get()) {
            this.ycx.giw.ycx();
        }
        this.ycx.dj();
    }

    public void thx() {
        this.ycx.xz.sya();
        this.ycx.xz.lud(true);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public void tn() {
        if (!lud() && (this instanceof ul)) {
            this.ycx.hf.zb();
            return;
        }
        if (!this.jw.ycx(this.lud.syc(), false)) {
            this.ycx.thx.ea();
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            if (zbVar.sg) {
                fby fbyVar = zbVar.uu;
                if (fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
                    ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar).tn();
                } else {
                    ycx(com.bytedance.sdk.openadsdk.dj.zb.C0133zb.ycx);
                    com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar = this.lud;
                    wieVar.ycx(!wieVar.yzp() ? 1 : 0, 4);
                }
            } else {
                ycx(com.bytedance.sdk.openadsdk.dj.zb.C0133zb.ycx);
                com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar2 = this.lud;
                wieVar2.ycx(!wieVar2.yzp() ? 1 : 0, 4);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        tn tnVar = zbVar2.zb;
        if (tnVar == null || zbVar2.giw == null || !tnVar.uhs()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
        zbVar3.giw.ycx(zbVar3, zbVar3.thx.tru());
    }

    public void uh() {
        zb(false);
    }

    public RFEndCardBackUpLayout ul() {
        return new RFEndCardBackUpLayout(this.ycx.oby);
    }

    public void wie() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        if (zbVar == null) {
            return;
        }
        try {
            ea eaVar = zbVar.kgy;
            if (eaVar != null) {
                eaVar.pmi();
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            zbVar2.xym = false;
            boolean z = zbVar2.yi;
            if (!zbVar2.jc.get()) {
                this.ycx.thx.dy();
            }
            xkz();
            this.ycx.rmf.dy();
            this.ycx.tn.fby();
            this.ycx.uh.set(true);
            if (this.ycx.jw.get()) {
                this.ycx.pmi.set(true);
            }
            xkz xkzVar = this.ycx.giw;
            if (xkzVar != null) {
                xkzVar.zb();
            }
            this.ycx.lud();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBbk4Xg==", "aes6lBG4T9KMRvZZuAiwLQ==", "VOAdlBavbA==", 363);
        }
    }

    public void wwx() {
        this.ea = this.ycx.hf.sya();
    }

    public void xkz() {
        tru truVar = this.jc;
        if (truVar != null) {
            truVar.removeMessages(300);
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    public void ycx(Message message) {
        htf htfVar;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        int i2 = message.what;
        if (i2 == 1) {
            thx();
            return;
        }
        if (i2 == 300) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            if (zbVar.sg) {
                fby fbyVar = zbVar.uu;
                if (fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
                    ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar).tn();
                } else {
                    ycx(com.bytedance.sdk.openadsdk.dj.zb.C0133zb.zb);
                    com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar = this.ycx.thx;
                    wieVar.ycx(!wieVar.yzp() ? 1 : 0, 1 ^ (this.ycx.thx.yzp() ? 1 : 0));
                }
            } else {
                ycx(com.bytedance.sdk.openadsdk.dj.zb.C0133zb.zb);
                com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar2 = this.ycx.thx;
                wieVar2.ycx(!wieVar2.yzp() ? 1 : 0, 1 ^ (this.ycx.thx.yzp() ? 1 : 0));
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            jc.ycx(zbVar2.zb, "play_video_time_out", zbVar2.lud, (String) null);
            com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.ycx.zb.qye();
            if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                djVarYcx.ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.GENERAL_LINEAR_AD_ERROR);
            }
            ea eaVar = this.ycx.kgy;
            if (eaVar == null || (htfVar = eaVar.dy) == null) {
                return;
            }
            htfVar.ea();
            return;
        }
        if (i2 == 400) {
            this.ycx.thx.htf();
            ycx(false, true, false, 3);
            return;
        }
        if (i2 == 500) {
            if (!av.lud(this.ycx.zb)) {
                this.ycx.xz.sya(false);
            }
            com.bytedance.sdk.component.jw.fby fbyVarFby = this.ycx.rmf.fby();
            if (fbyVarFby != null && fbyVarFby.getWebView() != null) {
                fbyVarFby.ry();
                fbyVarFby.getWebView().resumeTimers();
            }
            if (this.ycx.rmf.fby() != null) {
                this.ycx.rmf.ycx(1.0f);
                this.ycx.kgy.ycx(1.0f);
            }
            if (!this.ycx.zb.um() && this.ycx.thx.lt() && this.ycx.syc.get()) {
                this.ycx.thx.htf();
                return;
            }
            return;
        }
        if (i2 == 600) {
            ry();
            return;
        }
        if (i2 == 700) {
            int i3 = message.arg1;
            if (this.ycx.pmi.get()) {
                return;
            }
            if (i3 <= 0) {
                this.jc.removeMessages(Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE);
                if (!av.ul(this.zb)) {
                    ry();
                    return;
                } else if (this.ycx.tn.zb() || !this.ycx.rmf.ry()) {
                    ry();
                    return;
                } else {
                    thx();
                    return;
                }
            }
            this.ycx.xz.zb();
            this.ycx.xz.ycx((CharSequence) ((i3 / 1000) + "s"));
            this.ycx.xz.lud(false);
            Message messageObtain = Message.obtain();
            messageObtain.what = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
            messageObtain.arg1 = i3 - 1000;
            this.ycx.ul -= 1000;
            this.jc.sendMessageDelayed(messageObtain, 1000L);
            return;
        }
        if (i2 == 800) {
            if (!av.zb(this.ycx.zb)) {
                this.ycx.xz.sya(false);
            }
            this.ycx.kgy.ycx(1.0f);
            if (!this.ycx.zb.um() && this.ycx.thx.lt() && this.ycx.syc.get()) {
                this.ycx.thx.htf();
                return;
            }
            return;
        }
        if (i2 == 900 && !this.ycx.uh.get()) {
            int i4 = message.arg1;
            double dDwi = this.ycx.thx.dwi();
            ycx(i4, (long) (1000.0d * dDwi));
            if (i4 <= 0) {
                this.jc.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
                ry();
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.ycx;
                fby fbyVar2 = zbVar3.uu;
                if (zbVar3.sg && (fbyVar2 instanceof com.bytedance.sdk.openadsdk.activity.single.ycx)) {
                    fbyVar2.nji().ycx(fbyVar2, new com.bytedance.sdk.openadsdk.activity.single.zb.lud(5, this.ycx));
                    return;
                }
                return;
            }
            this.ycx.xz.zb();
            this.ycx.xz.ycx((CharSequence) ((i4 / 1000) + "s"));
            this.ycx.xz.lud(false);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            int i5 = i4 - 1000;
            messageObtain2.arg1 = i5;
            this.ycx.fby = i5;
            this.jc.sendMessageDelayed(messageObtain2, 1000L);
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.ycx;
            if (zbVar4.sg) {
                fby fbyVar3 = zbVar4.uu;
                if (!(fbyVar3 instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) || dDwi <= 0.0d) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar3).ycx((float) (1.0d - (((double) (i4 / 1000.0f)) / dDwi)));
            }
        }
    }

    public abstract void ycx(FrameLayout frameLayout);

    public void zb(boolean z) {
        try {
            jw jwVar = this.ycx.dv;
            if (jwVar != null && !z) {
                jwVar.lt();
            }
            ea eaVar = this.ycx.kgy;
            if (eaVar != null) {
                eaVar.syc();
            }
            this.ycx.thx.kgy();
            if (!dj()) {
                this.ycx.jw.get();
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.pmi pmiVar = this.ycx.rmf;
            if (pmiVar != null) {
                pmiVar.ea();
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.jw jwVar2 = this.ycx.tn;
            if (jwVar2 != null) {
                jwVar2.sya(com.bytedance.sdk.openadsdk.component.reward.ycx.jw.ycx);
            }
            ea eaVar2 = this.ycx.kgy;
            if (eaVar2 != null) {
                eaVar2.ry();
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.lt ltVar = this.ycx.rmy;
            if (ltVar != null) {
                ltVar.sya();
            }
            xkz xkzVar = this.ycx.giw;
            if (xkzVar != null) {
                xkzVar.sya();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBbk4Xg==", "aes6lBG4T9KMRvZZuAiwLQ==", "VOAJkBCoe8iZ", CommonGatewayClient.CODE_TOO_MANY_REQUESTS);
        }
    }

    public void ea() {
    }

    private boolean zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        ea eaVar = zbVar.kgy;
        return eaVar != null && eaVar.jw();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.ycx
    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, tru truVar) {
        super.ycx(zbVar, truVar);
        if (this.ycx.zb.lt()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            if (zbVar2.wr) {
                zbVar2.rmf.ycx(false);
            }
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVar) {
        ycx(fbyVar, this.ycx);
    }

    public void ycx(boolean z, boolean z2, boolean z3, int i2) {
        this.ycx.rmy.ycx(z, z2, z3, this, i2);
    }

    private int ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (av.sya(zbVar.zb)) {
            return zbVar.zb.om();
        }
        boolean z = zbVar.dj;
        tn tnVar = zbVar.zb;
        return z ? tnVar.jxj() : tnVar.jvd();
    }

    private boolean ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, int i2) {
        if (i2 == -1) {
            return false;
        }
        boolean z = !zbVar.jw.get() || av.sya(zbVar.zb);
        com.bytedance.sdk.openadsdk.component.reward.ycx.wie wieVar = zbVar.thx;
        boolean z2 = wieVar != null && wieVar.xkz() >= ((long) i2) * 1000;
        com.bytedance.sdk.openadsdk.component.reward.ycx.jw jwVar = zbVar.tn;
        return z && (z2 || (jwVar != null && jwVar.dj()));
    }

    public void ycx(int i2) {
        this.lud.htf();
        ycx(false, true, false, i2);
        if (this.ycx.dj) {
            this.jw.zb(10000);
        }
    }

    private void ycx(long j, long j2) {
        long j3 = j2 - j;
        Activity activity = this.ycx.yzp;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).sya(j3, j2);
        }
    }

    public static void ycx(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        final com.bytedance.sdk.openadsdk.core.lt.dj djVar;
        Context context = frameLayout.getContext();
        if (zbVar.wr) {
            com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
            syaVar.setId(wie.ok);
            frameLayout.addView(syaVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutYcx = ycx(context);
            boolean zLud = tn.lud(zbVar.zb);
            tn tnVar = zbVar.zb;
            String strYcx = "";
            if (zLud) {
                com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
                if (zbVarCi != null) {
                    strYcx = zbVarCi.jc();
                }
            } else {
                List<com.bytedance.sdk.openadsdk.core.model.pmi> listCu = tnVar.cu();
                if (listCu != null && !listCu.isEmpty()) {
                    strYcx = listCu.get(0).ycx();
                }
            }
            if (TextUtils.isEmpty(strYcx)) {
                djVar = null;
            } else {
                djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
                int i2 = wie.hh;
                djVar.setId(i2);
                djVar.setTag(i2, strYcx);
                djVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutYcx.addView(djVar);
            }
            syaVar.addView(frameLayoutYcx);
            syaVar.addView(new ok(context), new FrameLayout.LayoutParams(-1, -1));
            View djVar2 = new com.bytedance.sdk.openadsdk.component.reward.view.dj(context);
            djVar2.setId(wie.xkz);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(djVar2, layoutParams);
            djVar2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.zb.zb.2
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = zbVar.ifb.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = zbVar.ifb.findViewById(wie.gxx);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = zbVar.ifb.findViewById(wie.ulm);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.lt.dj djVar3 = djVar;
                    if (djVar3 != null) {
                        ViewGroup.LayoutParams layoutParams5 = djVar3.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            djVar.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
            ludVar.setId(wie.syc);
            ludVar.setOrientation(1);
            ludVar.setVisibility(8);
            frameLayout.addView(ludVar, new FrameLayout.LayoutParams(-1, -1));
        }
        if (zbVar.dc) {
            View fbyVar = new com.bytedance.sdk.component.jw.fby(context, true, com.bytedance.sdk.component.jw.fby.sya.ENDCARD);
            fbyVar.setId(wie.dy);
            fbyVar.setLayerType(2, null);
            fbyVar.setVisibility(4);
            boolean zUl = htf.ul(zbVar.zb);
            boolean zRy = htf.ry(zbVar.zb);
            if (!zbVar.nzi && (zUl || zRy)) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.topMargin = dc.zb(zbVar.oby, 58.0f);
                frameLayout.addView(fbyVar, layoutParams2);
            } else {
                frameLayout.addView(fbyVar, new FrameLayout.LayoutParams(-1, -1));
            }
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(wie.wie);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (av.zb(zbVar.zb)) {
                View syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
                syaVar2.setId(wie.rdj);
                syaVar2.setVisibility(4);
                frameLayout.addView(syaVar2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public static FrameLayout ycx(Context context) {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(context);
        syaVar.setId(wie.ry);
        syaVar.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        syaVar.setLayoutParams(layoutParams);
        return syaVar;
    }
}
