package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    com.bytedance.sdk.openadsdk.core.widget.jw dj;
    private AnimatorSet fby;
    protected final String lt;
    protected com.bytedance.sdk.openadsdk.core.sya.lud lud;
    protected final int sya;
    private com.bytedance.sdk.openadsdk.core.widget.fby ul;
    protected final tn ycx;
    protected final Activity zb;

    public ycx(Activity activity, tn tnVar, int i2, String str) {
        this.zb = activity;
        this.ycx = tnVar;
        this.sya = i2;
        this.lt = str;
    }

    public void dj() {
        AnimatorSet animatorSet = this.fby;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public View lt() {
        return this.ul;
    }

    public void lud() {
        com.bytedance.sdk.openadsdk.core.widget.fby fbyVar = this.ul;
        if (fbyVar != null) {
            fbyVar.setVisibility(8);
        }
    }

    public void sya() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ycx.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.jw jwVar = ycx.this.dj;
                if (jwVar != null) {
                    jwVar.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ycx.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.jw jwVar = ycx.this.dj;
                if (jwVar != null) {
                    jwVar.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.fby = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.fby.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ycx.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        this.fby.start();
    }

    public void ycx() {
        try {
            if (av.sya(this.ycx)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.fby fbyVar = new com.bytedance.sdk.openadsdk.core.widget.fby(this.zb);
            this.ul = fbyVar;
            this.dj = fbyVar.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.lt.fby downloadButton = this.ul.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.lud);
            }
            this.ul.ycx(this.ycx, this.sya);
            this.ul.ycx(this.ycx, this.zb, this.lt);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvVcnxSMJ1rqJJsEkWjJgU3STw==", "UuAkgQ==", 58);
        }
    }

    public void zb() {
        com.bytedance.sdk.openadsdk.core.widget.fby fbyVar = this.ul;
        if (fbyVar != null) {
            fbyVar.bringToFront();
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        this.lud = ludVar;
    }
}
