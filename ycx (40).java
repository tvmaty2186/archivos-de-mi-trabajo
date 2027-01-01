package com.bytedance.sdk.openadsdk.component.reward.zb;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.component.reward.view.ea;
import com.bytedance.sdk.openadsdk.component.reward.ycx.pmi;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ry;
import com.bytedance.sdk.openadsdk.component.reward.ycx.wie;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    protected int dj;
    protected final ry fby;
    protected tru jc;
    protected com.bytedance.sdk.openadsdk.core.syc.dj.zb jw;
    protected final ea lt;
    protected final wie lud;
    protected int sya;
    protected final pmi ul;
    protected com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;
    protected tn zb;

    public ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.ycx = zbVar;
        this.zb = zbVar.zb;
        this.sya = zbVar.uf;
        this.dj = zbVar.duz;
        this.lud = zbVar.thx;
        this.lt = zbVar.kgy;
        this.ul = zbVar.rmf;
        this.fby = zbVar.xz;
    }

    public void sya() {
        if (av.zb(this.ycx.zb) && DeviceUtils.ul() == 0) {
            this.ycx.yi = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        zbVar.xz.zb(zbVar.yi);
    }

    public void ycx(boolean z) {
        if (this.ycx.jw.get()) {
            return;
        }
        tn tnVar = this.zb;
        if (tnVar != null && tnVar.uhs()) {
            this.fby.sya(false);
            this.fby.ycx(true);
            this.ycx.kgy.sya(8);
            this.ycx.kgy.lud(8);
            return;
        }
        ry ryVar = this.fby;
        if (z) {
            ryVar.ycx(this.ycx.zb.kfb());
            if (ycx()) {
                this.fby.sya(true);
            }
            if (ycx() || ((this instanceof ul) && this.ycx.zb.lt())) {
                this.fby.dj(true);
            } else {
                this.fby.lud();
                this.ycx.kgy.ul(0);
            }
        } else {
            ryVar.sya(false);
            this.fby.ycx(false);
            this.fby.dj(false);
            this.ycx.kgy.ul(8);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        if (!z) {
            zbVar.kgy.sya(4);
            this.ycx.kgy.dj(8);
            this.ycx.kgy.lud(8);
        } else if (zbVar.mp != com.bytedance.sdk.openadsdk.component.reward.view.sya.ycx) {
            zbVar.kgy.sya(8);
            this.ycx.kgy.lud(8);
        } else {
            zbVar.kgy.sya(0);
            this.ycx.kgy.dj(0);
            this.ycx.kgy.lud(0);
        }
    }

    public boolean zb() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        boolean z = zbVar.uu == null;
        boolean zUl = zbVar.thx.ul();
        boolean z2 = htf.sya(this.ycx.zb) || !tn.lud(this.ycx.zb);
        if (z && zUl && z2) {
            return false;
        }
        boolean zZb = htf.zb(this.ycx.zb);
        boolean z3 = this.ycx.dy.get();
        if (zZb && z3) {
            FrameLayout frameLayoutLt = this.ycx.kgy.lt();
            frameLayoutLt.setVisibility(4);
            frameLayoutLt.setVisibility(0);
            return false;
        }
        boolean z4 = this.ycx.jw.get();
        boolean z5 = this.ycx.jc.get();
        if (z4 || z5) {
            return false;
        }
        return this.ycx.thx.jw() || this.ycx.thx.aeu();
    }

    public boolean ycx() {
        return this.ycx.zb.wnd() || this.ycx.zb.pk() == 15 || this.ycx.zb.pk() == 5 || this.ycx.zb.pk() == 50;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, tru truVar) {
        this.jw = zbVar;
        this.jc = truVar;
    }
}
