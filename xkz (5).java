package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz {
    private volatile long fby;
    private String jw;
    private volatile long lt;
    private com.bytedance.adsdk.ugeno.zb.sya ry;
    private FrameLayout sya;
    private volatile long ul;
    private boolean wie;
    private com.bytedance.adsdk.ugeno.zb.sya xkz;
    final tn ycx;
    private final zb zb;
    private final AtomicBoolean dj = new AtomicBoolean(false);
    private final AtomicBoolean lud = new AtomicBoolean(false);
    private final AtomicBoolean jc = new AtomicBoolean(false);
    private long ea = 0;
    private long ok = 0;
    private String syc = null;
    private boolean dy = false;

    public xkz(zb zbVar) {
        this.zb = zbVar;
        this.ycx = zbVar.zb;
        this.jw = zbVar.lud;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xkz() {
        com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVarDwi;
        tn tnVar = this.ycx;
        if (tnVar == null || (ycxVarDwi = tnVar.dwi()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ry.dj.zb zbVar = new com.bytedance.sdk.openadsdk.core.ry.dj.zb(this.zb.yzp, this.ycx, ycxVarDwi, this.jw, new com.bytedance.sdk.openadsdk.core.ry.ul.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.xkz.3
            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void ycx(int i2, String str, String str2) {
                xkz.this.lud.set(false);
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, true, xkzVar.jw, "fail", SystemClock.elapsedRealtime() - xkz.this.ok, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void zb(String str) {
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, true, xkzVar.jw, "success", SystemClock.elapsedRealtime() - xkz.this.ok, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void ycx(String str) {
                xkz.this.ok = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx(int i2, String str) {
                xkz.this.lud.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx(com.bytedance.adsdk.ugeno.zb.sya<View> syaVar) {
                xkz.this.xkz = syaVar;
                xkz.this.lud.set(true);
            }
        });
        zbVar.ycx(new com.bytedance.sdk.openadsdk.core.ry.ul.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.xkz.4
            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.ycx
            public String ycx() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.ycx
            public void zb() {
                xkz.this.dy = true;
                xkz.this.zb.kgy.jc().performClick();
            }
        });
        zbVar.ycx();
        zbVar.ycx(this.zb.kgy.jc());
    }

    public void ea() {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(SystemClock.elapsedRealtime() - this.fby, this.ycx, this.jw);
    }

    public void fby() {
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.xkz;
        if (syaVar != null) {
            this.sya.addView(syaVar.ea(), new FrameLayout.LayoutParams(this.xkz.ifb(), this.xkz.yzp()));
        }
    }

    public void jc() {
        com.bytedance.sdk.openadsdk.dj.sya.sya(this.ycx, this.jw);
    }

    public void jw() {
        if (this.fby <= 0 || this.ul <= 0 || this.jc.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.ul - this.fby, this.ycx, this.jw, this.syc);
    }

    public void lt() {
        this.fby = SystemClock.elapsedRealtime();
    }

    public void lud() {
        this.lt = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.ycx, this.jw);
    }

    public boolean ok() {
        return this.dj.get();
    }

    public boolean ry() {
        return this.lud.get();
    }

    public void sya() {
        com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVarYzp;
        tn tnVar = this.ycx;
        if (tnVar == null || (ycxVarYzp = tnVar.yzp()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ry.dj.zb zbVar = new com.bytedance.sdk.openadsdk.core.ry.dj.zb(this.zb.yzp, this.ycx, ycxVarYzp, this.jw, new com.bytedance.sdk.openadsdk.core.ry.ul.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.xkz.1
            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx(com.bytedance.adsdk.ugeno.zb.sya<View> syaVar) {
                xkz.this.ry = syaVar;
                xkz.this.dj.set(true);
                xkz.this.ul = SystemClock.elapsedRealtime();
                if (xkz.this.zb.rmf.htf()) {
                    View viewJc = xkz.this.zb.kgy.jc();
                    if (viewJc instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
                        ((com.bytedance.sdk.openadsdk.core.lt.dj) viewJc).setImageResource(wwx.dj(xkz.this.zb.oby, "tt_skip_btn"));
                    }
                }
                xkz.this.xkz();
                xkz.this.jw();
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, xkzVar.jw, xkz.this.ul - xkz.this.lt);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void zb(String str) {
                xkz.this.syc = str;
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, false, xkzVar.jw, "success", SystemClock.elapsedRealtime() - xkz.this.ea, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void ycx(int i2, String str, String str2) {
                xkz.this.syc = str2;
                xkz.this.dj.set(false);
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, false, xkzVar.jw, "fail", SystemClock.elapsedRealtime() - xkz.this.ea, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx() {
                xkz.this.lud();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.zb
            public void ycx(int i2, String str) {
                xkz.this.dj.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                xkz xkzVar = xkz.this;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(xkzVar.ycx, xkzVar.jw, jElapsedRealtime - xkz.this.lt, i2, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.sya
            public void ycx(String str) {
                xkz.this.ea = SystemClock.elapsedRealtime();
            }
        });
        if (this.ycx.dwi() != null) {
            zbVar.ycx(new com.bytedance.sdk.openadsdk.core.ry.ul.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.xkz.2
                @Override // com.bytedance.sdk.openadsdk.core.ry.ul.ycx
                public String ycx() {
                    return "normal";
                }

                @Override // com.bytedance.sdk.openadsdk.core.ry.ul.ycx
                public void zb() {
                }
            });
        }
        zbVar.ycx();
        zbVar.ycx(this.zb.kgy.jc());
    }

    public void ul() {
        jc();
        jw();
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.ry;
        if (syaVar != null) {
            this.sya.addView(syaVar.ea(), new FrameLayout.LayoutParams(this.ry.ifb(), this.ry.yzp()));
        }
    }

    public void ycx() {
        if (this.wie) {
            return;
        }
        this.wie = true;
        zb();
    }

    public void zb() {
        this.sya = (FrameLayout) this.zb.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.wie);
    }

    public boolean dj() {
        return this.dy;
    }

    public void ycx(int i2) {
        dc.ycx((View) this.sya, i2);
    }
}
