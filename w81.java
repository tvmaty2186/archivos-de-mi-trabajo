package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class w81 extends e93 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f4469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f4470i;
    public final kg j;
    public final jm0 k;
    public AnimatorSet l;
    public ValueAnimator m;

    public w81(d93 d93Var) {
        super(d93Var);
        this.j = new kg(this, 5);
        this.k = new jm0(this, 1);
        this.e = lb0.T(d93Var.getContext(), R.attr.motionDurationShort3, 100);
        this.f = lb0.T(d93Var.getContext(), R.attr.motionDurationShort3, 150);
        this.g = lb0.U(d93Var.getContext(), R.attr.motionEasingLinearInterpolator, ho.a);
        this.f4469h = lb0.U(d93Var.getContext(), R.attr.motionEasingEmphasizedInterpolator, ho.d);
    }

    @Override // defpackage.e93
    public final void a() {
        if (this.b.p != null) {
            return;
        }
        s(t());
    }

    @Override // defpackage.e93
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // defpackage.e93
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // defpackage.e93
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // defpackage.e93
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // defpackage.e93
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // defpackage.e93
    public final void l(EditText editText) {
        this.f4470i = editText;
        this.a.setEndIconVisible(t());
    }

    @Override // defpackage.e93
    public final void o(boolean z) {
        if (this.b.p == null) {
            return;
        }
        s(z);
    }

    @Override // defpackage.e93
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f4469h);
        valueAnimatorOfFloat.setDuration(this.f);
        final int i2 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: t81
            public final /* synthetic */ w81 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = i2;
                w81 w81Var = this.b;
                switch (i3) {
                    case 0:
                        w81Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = w81Var.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i3 = this.e;
        valueAnimatorOfFloat2.setDuration(i3);
        final int i4 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: t81
            public final /* synthetic */ w81 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i5 = i4;
                w81 w81Var = this.b;
                switch (i5) {
                    case 0:
                        w81Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = w81Var.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new v81(this, i4));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i3);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: t81
            public final /* synthetic */ w81 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i5 = i4;
                w81 w81Var = this.b;
                switch (i5) {
                    case 0:
                        w81Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = w81Var.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new v81(this, i2));
    }

    @Override // defpackage.e93
    public final void r() {
        EditText editText = this.f4470i;
        if (editText != null) {
            editText.post(new u81(this, 0));
        }
    }

    public final void s(boolean z) {
        boolean z2 = this.b.c() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.f4470i;
        if (editText != null) {
            return (editText.hasFocus() || this.d.hasFocus()) && this.f4470i.getText().length() > 0;
        }
        return false;
    }
}
