package com.bytedance.sdk.component.adexpress.lt;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi extends LinearLayout {
    private com.bytedance.sdk.component.utils.dv dj;
    private int ea;
    private LinearLayout fby;
    private int jc;
    private int jw;
    private TextView lt;
    private TextView lud;
    private JSONObject ok;
    private ImageView sya;
    private ycx ul;
    private TextView ycx;
    private TextView zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.lt.pmi$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pmi.this.sya != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new zb(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.lt.pmi.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        pmi.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.lt.pmi.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                pmi.this.sya.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                pmi.this.sya.startAnimation(rotateAnimation);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
    }

    public pmi(@NonNull Context context, View view, int i2, int i3, int i4, JSONObject jSONObject) {
        super(context);
        this.jw = i2;
        this.jc = i3;
        this.ea = i4;
        this.ok = jSONObject;
        ycx(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.fby;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.dj == null) {
                this.dj = new com.bytedance.sdk.component.utils.dv(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.lt.pmi.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setOnShakeViewListener(ycx ycxVar) {
        this.ul = ycxVar;
    }

    public void setShakeText(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.lud;
        if (!zIsEmpty) {
            textView.setText(str);
        } else {
            textView.setVisibility(8);
            this.lt.setVisibility(8);
        }
    }

    public void ycx(Context context, View view) {
        addView(view);
        this.fby = (LinearLayout) findViewById(2097610727);
        this.sya = (ImageView) findViewById(2097610725);
        this.ycx = (TextView) findViewById(2097610724);
        this.zb = (TextView) findViewById(2097610726);
        this.lud = (TextView) findViewById(2097610723);
        this.lt = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.fby.setBackground(gradientDrawable);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements Interpolator {
        private zb() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            if (f <= 0.25f) {
                return (f * (-2.0f)) + 0.5f;
            }
            if (f <= 0.5f) {
                return (f * 4.0f) - 1.0f;
            }
            return f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        public /* synthetic */ zb(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void ycx() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }
}
