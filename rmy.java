package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class rmy implements Handler.Callback, com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx {
    private final com.bytedance.sdk.openadsdk.core.model.tn dj;
    private boolean fby;
    private int jc;
    private boolean jw;
    private boolean lt;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb lud;
    private int ok;
    private boolean ul;
    private float ycx = 1.0f;
    private int zb = 1000;
    private final Handler sya = new Handler(Looper.getMainLooper(), this);
    private int ea = 0;

    public rmy(@NonNull com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, @NonNull com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.jc = 0;
        this.ok = 0;
        this.lud = zbVar;
        this.dj = tnVar;
        if (tnVar.um()) {
            if (tnVar.jxj() >= 0) {
                this.ok = tnVar.jxj();
            } else {
                this.ok = com.bytedance.sdk.openadsdk.core.pmi.dj().ea(String.valueOf(tnVar.ksy()));
            }
        } else if (tnVar.cfr()) {
            if (tnVar.jvd() >= 0) {
                this.ok = tnVar.jvd();
            } else {
                this.ok = com.bytedance.sdk.openadsdk.core.pmi.dj().htf(String.valueOf(tnVar.ksy()));
            }
        }
        this.jc = (int) zbVar.thx.dwi();
        com.bytedance.sdk.component.utils.htf.ycx("TTAD.TopLayoutHelper", "totalTime: " + this.jc + ", skipTime=" + this.ok);
    }

    public void dj() {
        if (!this.lt || this.ul) {
            return;
        }
        this.sya.removeMessages(1024);
        this.ul = true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1024) {
            int i2 = this.jc;
            int i3 = this.ea;
            int i4 = i2 - i3;
            this.lud.thx.ycx(((long) i3) * 1000);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.ea + ", mRemainTimeInSeconds=" + i4);
            if (i4 > 0) {
                Activity activity = this.lud.yzp;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).sya(((long) this.ea) * 1000, this.jc);
                }
                com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.lud.dv;
                boolean z = false;
                if (jwVar != null && jwVar.ycx() != null) {
                    this.lud.dv.ycx().setTime(String.valueOf(i4), this.ea, 0, false);
                }
                if (this.dj.um()) {
                    com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar2 = this.lud.dv;
                    if (jwVar2 != null) {
                        if (jwVar2.jw() && this.ok > 0) {
                            z = true;
                        }
                        this.jw = z;
                    }
                    if (!this.jw || this.ea < this.ok || this.lud.zb.iq() == 5 || this.lud.zb.iq() == 33) {
                        this.lud.xz.ycx(String.valueOf(i4), null);
                    } else {
                        this.lud.ycx(true);
                        this.lud.xz.ycx(String.valueOf(i4), TTAdDislikeToast.getSkipText());
                        this.lud.xz.lud(true);
                    }
                } else if (this.dj.cfr() && (this.lud.dv.jw() || this.lud.zb.uhs())) {
                    Activity activity2 = this.lud.yzp;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).ycx(this.ea);
                    }
                    this.lud.xz.dj(true);
                    this.lud.xz.ycx(String.valueOf(i4), null);
                }
                this.ea++;
                if (this.lud.thx.sya()) {
                    com.bytedance.sdk.openadsdk.core.model.rmf rmfVarZg = this.lud.zb.zg();
                    if (rmfVarZg != null) {
                        float fYcx = rmfVarZg.ycx();
                        this.ycx = fYcx;
                        if (fYcx <= 0.0f) {
                            this.ycx = 1.0f;
                        }
                    }
                } else {
                    this.ycx = 1.0f;
                }
                int i5 = (int) (1000.0f / this.ycx);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i5)));
                this.sya.sendEmptyMessageDelayed(message.what, i5);
            }
        }
        return true;
    }

    public void lud() {
        this.sya.removeMessages(1024);
        this.lt = false;
        this.fby = true;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.lud;
        if (zbVar != null) {
            zbVar.thx.xz();
        }
    }

    public void sya() {
        if (this.lt) {
            this.sya.removeMessages(1024);
            this.sya.sendEmptyMessage(1024);
            this.ul = false;
        }
    }

    public void ycx(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.ul && !this.fby) {
            this.ea = iCeil;
            sya();
        } else {
            if (this.lt || this.fby) {
                return;
            }
            this.ea = iCeil;
            this.lt = true;
            zb();
        }
    }

    public void zb() {
        this.sya.sendEmptyMessage(1024);
        this.ul = false;
    }

    public boolean ycx() {
        return this.lt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx
    public void ycx(int i2) {
        com.bytedance.sdk.component.utils.htf.ycx("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i2)));
        if (i2 == 1) {
            sya();
            return;
        }
        if (i2 == 2) {
            dj();
        } else if (i2 == 3 || i2 == 4) {
            lud();
        }
    }
}
