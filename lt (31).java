package com.bytedance.sdk.openadsdk.core.lt;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends FrameLayout {
    private Drawable dj;
    private ValueAnimator fby;
    private long jw;
    private boolean lt;
    private Drawable lud;
    private Drawable sya;
    private boolean ul;
    private int ycx;
    private int zb;

    public lt(Context context) {
        super(context);
        this.ycx = 100;
    }

    private boolean sya() {
        return com.bytedance.sdk.openadsdk.utils.zb.lt();
    }

    private void ycx() {
        if (this.fby != null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.fby = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.fby.setRepeatCount(-1);
        this.fby.setInterpolator(new LinearInterpolator());
        this.fby.setRepeatMode(1);
        this.fby.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.lt.lt.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                lt.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.fby.start();
        setMax(10000);
    }

    private void zb() {
        ValueAnimator valueAnimator = this.fby;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.fby.removeAllUpdateListeners();
            this.fby = null;
        }
        this.jw = 0L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lt = true;
        if (this.lud != null) {
            ycx();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lt = false;
        this.ul = false;
        zb();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            ValueAnimator valueAnimator = this.fby;
            if (valueAnimator == null || this.ul) {
                return;
            }
            this.ul = true;
            valueAnimator.pause();
            return;
        }
        if (this.ul) {
            this.ul = false;
            ValueAnimator valueAnimator2 = this.fby;
            if (valueAnimator2 != null) {
                valueAnimator2.resume();
            } else {
                ycx();
            }
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.lud = drawable;
        setProgressDrawable(drawable);
        if (this.lt && this.fby == null) {
            ycx();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(jw.ycx(this, layoutParams));
    }

    public void setMax(int i2) {
        this.ycx = i2;
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
    }

    public void setProgress(int i2) {
        if (ycx(i2) && this.zb != i2) {
            this.zb = i2;
            Drawable drawable = this.sya;
            if (drawable != null) {
                drawable.setLevel((int) ((i2 * 10000.0f) / this.ycx));
            }
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.dj = drawable;
        setBackground(drawable);
        this.sya = null;
        this.jw = 0L;
        this.zb = -1;
        Drawable drawable2 = this.dj;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                Drawable drawable3 = ((LayerDrawable) this.dj).getDrawable(i2);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.sya = drawable3;
                }
            }
        }
        Drawable drawable4 = this.dj;
        if (drawable4 instanceof RotateDrawable) {
            this.sya = drawable4;
        }
    }

    public lt(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.ycx = 100;
    }

    private boolean ycx(int i2) {
        if (sya() && (this.sya instanceof RotateDrawable) && i2 != 0 && i2 < this.ycx) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.jw < 48) {
                return false;
            }
            this.jw = jUptimeMillis;
        }
        return true;
    }
}
