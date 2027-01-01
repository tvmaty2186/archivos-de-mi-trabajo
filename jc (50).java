package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc {
    private View dj;
    private int lt;
    private int lud;
    private AnimatorSet sya = new AnimatorSet();
    private String ul;
    Paint ycx;
    private ycx zb;

    public jc(View view, ycx ycxVar) {
        this.dj = view;
        this.zb = ycxVar;
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setAntiAlias(true);
    }

    public void ycx() {
        ArrayList arrayList = new ArrayList();
        List<ycx.C0046ycx> listSya = this.zb.sya();
        if (listSya == null || listSya.size() <= 0) {
            return;
        }
        for (ycx.C0046ycx c0046ycx : listSya) {
            if (c0046ycx != null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0046ycx.ycx());
                if (TextUtils.equals(c0046ycx.lud(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0046ycx.lud(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0046ycx.lud());
                }
                objectAnimator.setStartDelay(c0046ycx.dj());
                objectAnimator.setTarget(this.dj);
                if (TextUtils.equals(c0046ycx.lud(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) c0046ycx.lt(), (int) c0046ycx.ul());
                    c0046ycx.lt();
                    c0046ycx.ul();
                } else {
                    objectAnimator.setFloatValues(c0046ycx.lt(), c0046ycx.ul());
                }
                int iZb = (int) this.zb.zb();
                if (iZb != 0) {
                    objectAnimator.setRepeatCount(iZb);
                } else {
                    objectAnimator.setRepeatCount((int) c0046ycx.zb());
                }
                if (TextUtils.equals(c0046ycx.lud(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strLt = this.zb.lt();
                if (TextUtils.isEmpty(strLt)) {
                    strLt = c0046ycx.sya();
                }
                if (TextUtils.equals(strLt, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0046ycx.fby() != null && c0046ycx.fby().length > 0) {
                    objectAnimator.setFloatValues(c0046ycx.fby());
                }
                if (TextUtils.equals(c0046ycx.lud(), "rotationX")) {
                    this.dj.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.jc.1
                        @Override // java.lang.Runnable
                        public void run() {
                            jc.this.dj.setPivotX(jc.this.dj.getWidth() / 2.0f);
                            jc.this.dj.setPivotY(jc.this.dj.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0046ycx.lud(), "ripple")) {
                    this.ul = c0046ycx.jc();
                }
                String strJw = c0046ycx.jw();
                strJw.getClass();
                switch (strJw) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.zb.dj() != 0) {
            this.sya.setDuration(this.zb.dj());
        }
        this.sya.setStartDelay(this.zb.lud());
        boolean zEquals = TextUtils.equals(this.zb.ycx(), "sequentially");
        AnimatorSet animatorSet = this.sya;
        if (zEquals) {
            animatorSet.playSequentially(arrayList);
        } else {
            animatorSet.playTogether(arrayList);
        }
        this.sya.start();
    }

    public void zb() {
        AnimatorSet animatorSet = this.sya;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void ycx(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.ul)) {
                return;
            }
            this.ycx.setColor(com.bytedance.adsdk.ugeno.fby.ycx.ycx(this.ul));
            this.ycx.setAlpha(90);
            ((ViewGroup) this.dj.getParent()).setClipChildren(true);
            int i2 = this.lud;
            int i3 = this.lt;
            canvas.drawCircle(i2, i3, Math.min(i2, i3) * 2 * iAnimation.getRipple(), this.ycx);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void ycx(int i2, int i3) {
        this.lud = i2 / 2;
        this.lt = i3 / 2;
    }
}
