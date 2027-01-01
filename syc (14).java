package com.bytedance.sdk.component.adexpress.lt;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class syc extends FrameLayout {
    private AnimatorSet dj;
    private TextView lt;
    private boolean lud;
    private wwx sya;
    private Context ycx;
    private ImageView zb;

    public syc(@NonNull Context context) {
        super(context);
        this.lud = true;
        this.ycx = context;
        this.dj = new AnimatorSet();
        sya();
        dj();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.lt.syc.1
            @Override // java.lang.Runnable
            public void run() {
                int iYcx = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.ycx, 50.0f);
                int iYcx2 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.ycx, 50.0f);
                if (syc.this.sya.getMeasuredHeight() > 0) {
                    iYcx = syc.this.sya.getMeasuredHeight();
                }
                if (syc.this.sya.getMeasuredWidth() > 0) {
                    iYcx2 = syc.this.sya.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) syc.this.zb.getLayoutParams();
                layoutParams.topMargin = ((int) ((iYcx / 2.0f) - com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.ycx, 40.0f));
                layoutParams.leftMargin = ((int) ((iYcx2 / 2.0f) - com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.ycx, 20.0f));
                layoutParams.bottomMargin = (int) (com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.getContext(), 5.0f) + ((-iYcx) / 2.0f));
                layoutParams.rightMargin = (int) (com.bytedance.sdk.component.adexpress.dj.ul.ycx(syc.this.getContext(), 5.0f) + ((-iYcx2) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                syc.this.zb.setLayoutParams(layoutParams);
            }
        });
    }

    private void dj() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.zb, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.lt.syc.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (syc.this.lud) {
                    syc.this.sya.ycx();
                }
                syc sycVar = syc.this;
                sycVar.lud = !sycVar.lud;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(syc.this.zb, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                syc.this.zb.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.zb, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.dj.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void sya() {
        this.sya = new wwx(this.ycx);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 50.0f), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 40.0f);
        int iYcx = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 20.0f);
        layoutParams.leftMargin = iYcx;
        layoutParams.setMarginStart(iYcx);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.sya, layoutParams);
        this.zb = new ImageView(this.ycx);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 78.0f), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 78.0f));
        this.zb.setImageResource(com.bytedance.sdk.component.utils.wwx.dj(this.ycx, "tt_splash_hand"));
        addView(this.zb, layoutParams2);
        TextView textView = new TextView(this.ycx);
        this.lt = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ycx, 10.0f);
        addView(this.lt, layoutParams3);
        this.lt.setVisibility(8);
    }

    public void setGuideText(String str) {
        this.lt.setVisibility(0);
        this.lt.setText(str);
    }

    public void setGuideTextColor(int i2) {
        this.lt.setTextColor(i2);
    }

    public void ycx() {
        this.dj.start();
    }

    public void zb() {
        AnimatorSet animatorSet = this.dj;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        wwx wwxVar = this.sya;
        if (wwxVar != null) {
            wwxVar.zb();
        }
        ImageView imageView = this.zb;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
