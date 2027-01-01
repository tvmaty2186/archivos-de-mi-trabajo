package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.R;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.wie;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private String fby;
    private tn lt;
    private Activity lud;
    private com.bytedance.sdk.openadsdk.component.reward.sya.zb ul;
    private wie ycx;
    private TTAdDislikeToast zb;
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private final ConcurrentHashMap<String, Boolean> dj = new ConcurrentHashMap<>();

    public lud(com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar, Activity activity, tn tnVar) {
        this.ul = zbVar;
        this.lud = activity;
        this.lt = tnVar;
    }

    private void dj() {
        if (this.ycx == null) {
            wie wieVar = new wie(this.lud, this.lt);
            this.ycx = wieVar;
            wieVar.setCallback(new wie.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.lud.1
                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void ycx(View view) {
                    lud.this.sya.set(true);
                    if (lud.this.ul != null && lud.this.ul.ul != null && lud.this.ul.ul.zb() != null) {
                        lud.this.ul.ul.zb().ycx(8, false, true);
                        lud.this.ul.ul.zb().setShouldNotifyAdVisibility(false);
                        lud.this.ul.ul.zb().ycx("feedback");
                    }
                    lud.this.ycx.setDislikeSource(lud.this.fby);
                }

                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void zb(View view) {
                    lud.this.sya.set(false);
                    if (lud.this.ul == null || lud.this.ul.ul == null || lud.this.ul.ul.zb() == null) {
                        return;
                    }
                    lud.this.ul.ul.zb().ycx(0, true, false);
                    lud.this.ul.ul.zb().setShouldNotifyAdVisibility(true);
                    lud.this.ul.ul.zb().zb("feedback");
                }

                @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                public void ycx(FilterWord filterWord) {
                    if (lud.this.lud() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    lud.this.dj.put(lud.this.fby, Boolean.TRUE);
                    lud.this.ul();
                }
            });
            ((FrameLayout) this.lud.findViewById(R.id.content)).addView(this.ycx);
        }
    }

    private void lt() {
        if (this.zb == null) {
            this.zb = new TTAdDislikeToast(this.lud);
            ((FrameLayout) this.lud.findViewById(R.id.content)).addView(this.zb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lud() {
        if (this.dj.containsKey(this.fby)) {
            return Boolean.TRUE.equals(this.dj.get(this.fby));
        }
        return false;
    }

    private void sya() {
        if (this.ycx == null) {
            try {
                dj();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmAKyaMCFWA==", "buAkkxqObNCBWNN7mR2sDFL9IZwIuUTGjkvQWJ4=", "SOYigie1esuJQdJ5hRCsJ1w=", 58);
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        wie wieVar = this.ycx;
        if (wieVar != null) {
            wieVar.ycx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ul() {
        TTAdDislikeToast tTAdDislikeToast = this.zb;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void zb() {
        this.zb.show(TTAdDislikeToast.getDislikeTip());
        this.dj.put(this.fby, Boolean.TRUE);
    }

    public void ycx(String str) {
        this.fby = str;
        if (this.lud.isFinishing()) {
            return;
        }
        lt();
        if (lud()) {
            zb();
        } else {
            sya();
        }
    }

    public void ycx() {
        TTAdDislikeToast tTAdDislikeToast = this.zb;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }
}
