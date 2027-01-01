package com.bytedance.sdk.component.adexpress.lt;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class thx extends RelativeLayout {
    private TextView dj;
    private int ea;
    private AnimatorSet fby;
    private String jc;
    private AnimatorSet jw;
    private AnimatorSet lt;
    private TextView lud;
    private ImageView sya;
    private AnimatorSet ul;
    private ImageView ycx;
    private ImageView zb;

    public thx(Context context, String str) {
        super(context);
        this.lt = new AnimatorSet();
        this.ul = new AnimatorSet();
        this.fby = new AnimatorSet();
        this.jw = new AnimatorSet();
        this.ea = 100;
        setClipChildren(false);
        this.jc = str;
        ycx(context);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.lt;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zb();
    }

    public void setGuideText(String str) {
        TextView textView = this.dj;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.lud != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            TextView textView = this.lud;
            if (zIsEmpty) {
                textView.setText("");
            } else {
                textView.setText(str);
            }
        }
    }

    public void sya() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ycx, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ycx, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.ycx, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), -this.ea));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), this.ea));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.lt.thx.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (thx.this.sya != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) thx.this.sya.getLayoutParams();
                    layoutParams.height = num.intValue();
                    thx.this.sya.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.sya, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.sya, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.zb, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.zb, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.zb, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.zb, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.zb, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), -this.ea));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.ul.setDuration(50L);
        this.jw.setDuration(1500L);
        this.fby.setDuration(50L);
        this.ul.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.fby.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.jw.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.lt.playSequentially(this.fby, this.jw, this.ul);
    }

    public void ycx(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.dj.ycx();
        }
        if ("5".equals(this.jc)) {
            addView(com.bytedance.sdk.component.adexpress.sya.ycx.lt(context));
            this.ea = (int) (((double) this.ea) * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.sya.ycx.lud(context));
        }
        this.ycx = (ImageView) findViewById(2097610734);
        this.zb = (ImageView) findViewById(2097610735);
        this.dj = (TextView) findViewById(2097610730);
        this.sya = (ImageView) findViewById(2097610733);
        this.lud = (TextView) findViewById(2097610731);
    }

    public void zb() {
        try {
            AnimatorSet animatorSet = this.lt;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.fby;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.ul;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.jw;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "aOIkkQaJefGJT8A=", "WO8jlgawWsuJTtJonDCuIVbvOZoR", 178);
            e.getMessage();
        }
    }

    public thx(Context context) {
        super(context);
        this.lt = new AnimatorSet();
        this.ul = new AnimatorSet();
        this.fby = new AnimatorSet();
        this.jw = new AnimatorSet();
        this.ea = 100;
        ycx(context);
    }

    public void ycx() {
        sya();
        this.lt.start();
        this.lt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.lt.thx.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                thx.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.lt.thx.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        thx.this.lt.start();
                    }
                }, 200L);
            }
        });
    }
}
