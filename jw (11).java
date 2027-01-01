package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardFullExpressAdListenerProxy;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw {
    private boolean ea;
    private final String fby;

    @NonNull
    private com.bytedance.sdk.openadsdk.component.reward.ycx.zb jc;
    private sya jw;
    private final Activity lt;
    private final tn ul;
    com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ycx;
    Handler zb;
    boolean sya = false;
    boolean dj = false;
    boolean lud = false;

    public jw(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.jc = zbVar;
        this.lt = zbVar.yzp;
        this.ul = zbVar.zb;
        this.fby = zbVar.lud;
    }

    public boolean dj() {
        return this.dj;
    }

    public int ea() {
        sya syaVar = this.jw;
        if (syaVar != null) {
            return syaVar.getDynamicShowType();
        }
        return 0;
    }

    public void fby() {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.ok();
        }
    }

    public boolean jc() {
        sya syaVar = this.jw;
        return syaVar != null && syaVar.oty();
    }

    public boolean jw() {
        sya syaVar = this.jw;
        if (syaVar == null) {
            return false;
        }
        return syaVar.tn();
    }

    public void lt() {
        if (this.ea) {
            return;
        }
        this.ea = true;
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.ry();
        }
        Handler handler = this.zb;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public Handler lud() {
        if (this.zb == null) {
            this.zb = new Handler(Looper.getMainLooper());
        }
        return this.zb;
    }

    public boolean ok() {
        sya syaVar = this.jw;
        if (syaVar != null) {
            return syaVar.av instanceof com.bytedance.sdk.component.adexpress.lud.ycx;
        }
        return false;
    }

    public void ry() {
        sya syaVar = this.jw;
        if (syaVar == null) {
            return;
        }
        syaVar.uh();
    }

    public boolean sya() {
        return this.sya;
    }

    public void syc() {
        if (tn.lud(this.ul) && this.ul.wk() == 3 && this.ul.zk() == 0) {
            try {
                if (this.ul.pvm() == 1) {
                    int iZb = dc.zb(pmi.ycx(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.jw.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iZb;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRvJFnAOlO0jYJJEGs0XGmUXCSQ==", "WuongBCoRcaZRcJJ", 244);
            }
        }
    }

    public void ul() {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.ea();
        }
    }

    public void xkz() {
        sya syaVar = this.jw;
        if (syaVar == null) {
            return;
        }
        syaVar.thx();
        this.jw.ea();
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.jc.jc jcVar, com.bytedance.sdk.openadsdk.core.jc.jw jwVar) {
        tn tnVar;
        if (this.jw == null || (tnVar = this.ul) == null) {
            return;
        }
        this.ycx = zb(tnVar);
        jcVar.zb(this.jw);
        jcVar.ycx(this.ycx);
        this.jw.setClickListener(jcVar);
        jwVar.zb(this.jw);
        jwVar.ycx(this.ycx);
        this.jw.setClickCreativeListener(jwVar);
    }

    public FrameLayout zb() {
        sya syaVar = this.jw;
        if (syaVar == null) {
            return null;
        }
        FrameLayout videoFrameLayout = syaVar.getVideoFrameLayout();
        if (this.jw.tn()) {
            syc();
        }
        return videoFrameLayout;
    }

    public void zb(boolean z) {
        this.dj = z;
    }

    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya zb(tn tnVar) {
        if (tnVar.liq() == 4) {
            return com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.lt, this.fby);
        }
        return null;
    }

    public void zb(String str) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.zb(str);
        }
    }

    public sya ycx() {
        return this.jw;
    }

    public void ycx(boolean z) {
        this.sya = z;
    }

    public void ycx(AdSlot adSlot, htf htfVar) {
        if (this.lud) {
            return;
        }
        this.lud = true;
        sya syaVar = new sya(this.jc, adSlot, this.fby);
        this.jw = syaVar;
        if (htfVar != null) {
            htfVar.ycx(syaVar, syaVar.getVideoFrameLayout());
        }
    }

    public void ycx(dy dyVar) {
        sya syaVar = this.jw;
        if (syaVar == null) {
            return;
        }
        syaVar.setExpressVideoListenerProxy(dyVar);
    }

    public void ycx(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        if (this.jw == null) {
            return;
        }
        this.jw.setExpressInteractionListener(new PAGRewardFullExpressAdListenerProxy(pAGExpressAdWrapperListener));
    }

    public JSONObject ycx(JSONObject jSONObject) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            return syaVar.ycx(jSONObject, this.jc.zb);
        }
        return null;
    }

    public void ycx(int i2, boolean z) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.ycx(i2, z, false);
        }
    }

    public void ycx(String str) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.ycx(str);
        }
    }

    public void ycx(int i2, String str) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            syaVar.zb(i2, str);
        }
    }

    public void ycx(tn tnVar) {
        sya syaVar = this.jw;
        if (syaVar != null) {
            AdSlot adSlotQn = tnVar.qn();
            String strLud = tnVar.lud();
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jc;
            syaVar.ycx(tnVar, adSlotQn, strLud, zbVar.yi, !zbVar.sg);
        }
    }

    public void ycx(@NonNull com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.jc = zbVar;
    }
}
