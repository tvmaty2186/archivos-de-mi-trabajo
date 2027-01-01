package com.bytedance.sdk.openadsdk.component.jw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.jc.tru;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends thx {
    private com.bytedance.sdk.openadsdk.component.lt.ycx aeu;
    float dj;
    private com.bytedance.sdk.openadsdk.component.fby.sya fby;
    private final com.bytedance.sdk.openadsdk.component.lt.zb lt;
    private final com.bytedance.sdk.openadsdk.component.ycx lud;
    private com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx rmy;
    int sya;
    private final com.bytedance.sdk.openadsdk.component.fby.ycx ul;
    private FrameLayout xz;
    boolean ycx;
    boolean zb;

    public zb(@NonNull Context context, tn tnVar, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.ycx ycxVar, com.bytedance.sdk.openadsdk.component.lt.zb zbVar, com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar2) {
        super(context, tnVar, adSlot, str, true, true);
        this.ycx = true;
        this.zb = false;
        this.sya = 0;
        this.dj = 1.0f;
        this.lud = ycxVar;
        this.lt = zbVar;
        this.ul = ycxVar2;
        if (tnVar == null || tnVar.zg() == null) {
            return;
        }
        this.sya = tnVar.zg().zb();
        this.dj = tnVar.zg().ycx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(xkz xkzVar) {
        if (xkzVar == null) {
            return;
        }
        if (xkzVar.zb() != null) {
            if (this.ycx) {
                xkzVar.zb().setTag(com.bytedance.sdk.component.adexpress.dynamic.ycx.lt, 1);
                ((FrameLayout) xkzVar.zb()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) xkzVar.zb();
                this.xz = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.ycx = false;
                return;
            }
            return;
        }
        double dLt = xkzVar.lt();
        double dUl = xkzVar.ul();
        double dFby = xkzVar.fby();
        double dJw = xkzVar.jw();
        int iZb = dc.zb(this.jw, (float) dLt);
        int iZb2 = dc.zb(this.jw, (float) dUl);
        int iZb3 = dc.zb(this.jw, (float) dFby);
        int iZb4 = dc.zb(this.jw, (float) dJw);
        if ((dJw != 0.0d && dFby != 0.0d) || this.av.sya() == 7 || this.av.sya() == 10 || (this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj)) {
            if ((this.av.sya() == 7 || this.av.sya() == 10 || (this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj)) && (xkzVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.zb)) {
                FrameLayout frameLayoutWie = ((com.bytedance.sdk.openadsdk.core.ry.lt.zb) xkzVar).wie();
                if (frameLayoutWie != null) {
                    if (this.xz.getParent() != null) {
                        ((ViewGroup) this.xz.getParent()).removeView(this.xz);
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutWie.addView(this.xz, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.xz.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iZb3, iZb4);
            }
            layoutParams2.width = iZb3;
            layoutParams2.height = iZb4;
            layoutParams2.topMargin = iZb2;
            layoutParams2.leftMargin = iZb;
            layoutParams2.setMarginStart(iZb);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.xz.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long dj() {
        return this.ul.sya();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public int getDynamicShowType() {
        if (this.av == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(this.ok, pmi.dj().ul(String.valueOf(this.ok.ksy())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.xz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void lt() {
        com.bytedance.sdk.openadsdk.component.lt.ycx ycxVar = this.aeu;
        if (ycxVar != null) {
            ycxVar.zb(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public int lud() {
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar = this.fby;
        if (syaVar != null && syaVar.ul()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar2 = this.fby;
        if (syaVar2 != null && syaVar2.lt()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar3 = this.fby;
        if (syaVar3 != null && syaVar3.lud()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar4 = this.fby;
        if (syaVar4 == null || !syaVar4.sya()) {
            com.bytedance.sdk.openadsdk.component.fby.sya syaVar5 = this.fby;
            return (syaVar5 == null || !syaVar5.dj()) ? 3 : 5;
        }
        ul(4);
        return 4;
    }

    public void setExpressVideoListenerProxy(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
        this.rmy = ycxVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.lt.ycx ycxVar) {
        this.aeu = ycxVar;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.fby.sya syaVar) {
        this.fby = syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ul() {
        this.syc = true;
        this.xz = new FrameLayout(this.jw);
        if (!com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok) && !com.bytedance.sdk.openadsdk.core.ry.lt.zb(this.ok)) {
            addView(this.xz, new FrameLayout.LayoutParams(-1, -1));
        }
        super.ul();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.ry.fby() { // from class: com.bytedance.sdk.openadsdk.component.jw.zb.1
            @Override // com.bytedance.sdk.openadsdk.ry.fby
            public void ycx(xkz xkzVar) {
                zb.this.ycx(xkzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public boolean ycx(JSONObject jSONObject) {
        tn tnVar;
        if (jSONObject == null) {
            this.zb = false;
            return false;
        }
        int i2 = this.sya;
        if (i2 != 1 && i2 != 2) {
            this.zb = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.dj = fOptDouble;
        if (fOptDouble <= 0.0f && (tnVar = this.ok) != null && tnVar.zg() != null) {
            this.dj = this.ok.zg().ycx();
        }
        boolean z = iOptInt == 1;
        this.zb = z;
        com.bytedance.sdk.openadsdk.component.lt.zb zbVar = this.lt;
        if (zbVar != null) {
            zbVar.ycx(this.sya, this.dj, z);
            com.bytedance.sdk.openadsdk.component.fby.sya syaVar = this.fby;
            if (syaVar != null && syaVar.zb() != null && this.ul != null) {
                this.fby.zb().ycx(this.ul.ycx());
                htf.ycx("PAGAppOpenAdExpressView", "isAccelerate =" + this.zb + ",total duration = " + this.fby.zb().wie());
            }
        }
        if (this.sya == 1) {
            return true;
        }
        if (!this.zb) {
            this.dj = 1.0f;
        }
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar2 = this.fby;
        if (syaVar2 != null) {
            return syaVar2.ycx(this.dj);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb() {
        super.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.syc
    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar, xkz xkzVar) {
        this.av = djVar;
        if (djVar instanceof tru) {
            tru truVar = (tru) djVar;
            if (truVar.oty() != null) {
                truVar.oty().ycx((dy) this);
            }
        }
        if (xkzVar != null && xkzVar.sya()) {
            ycx(xkzVar);
        }
        super.ycx(djVar, xkzVar);
    }

    public void ycx(final xkz xkzVar) {
        if (xkzVar == null) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.jw.zb.2
            @Override // java.lang.Runnable
            public void run() {
                zb.this.sya(xkzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx() {
        com.bytedance.sdk.openadsdk.component.lt.ycx ycxVar = this.aeu;
        if (ycxVar != null) {
            ycxVar.ycx(this);
        }
    }

    public void ycx(long j, long j2) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).ycx(j, j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2) {
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar = this.fby;
        if (syaVar == null) {
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                syaVar.fby();
                this.lt.dj();
                return;
            } else if (i2 == 3) {
                syaVar.jw();
                this.lt.sya();
                return;
            } else if (i2 == 4) {
                syaVar.jc();
                return;
            } else if (i2 != 5) {
                return;
            }
        }
        if (syaVar.lud() || this.fby.lt()) {
            return;
        }
        this.fby.ycx(getVideoFrameLayout(), this.lud, this.ok);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.fby
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        if (i2 != -1 && syaVar != null && i2 == 3) {
            lt();
        } else {
            super.ycx(view, i2, syaVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ycx(ry.ycx ycxVar) {
        ycxVar.lud(com.bytedance.sdk.openadsdk.component.ul.ycx.ycx());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long sya() {
        return this.ul.sya();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void sya(JSONObject jSONObject) {
        tn tnVar = this.ok;
        boolean z = tnVar != null && tnVar.tx() == 0;
        tn tnVar2 = this.ok;
        com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(jSONObject, tnVar2 != null ? tnVar2.ksy() : 0, z);
    }
}
