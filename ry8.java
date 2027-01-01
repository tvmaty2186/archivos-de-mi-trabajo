package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.DecelerateInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.dialog.RewardGuideView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ry8 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RewardGuideDialog b;

    public /* synthetic */ ry8(RewardGuideDialog rewardGuideDialog, int i2) {
        this.a = i2;
        this.b = rewardGuideDialog;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        animator.getClass();
        switch (i2) {
            case 0:
                return;
            default:
                RewardGuideDialog rewardGuideDialog = this.b;
                if (!rewardGuideDialog.isAdded() || rewardGuideDialog.isDetached()) {
                    return;
                }
                Rect rect = new Rect();
                ((im2) rewardGuideDialog.o()).t.getGlobalVisibleRect(rect);
                float measuredWidth = (((im2) rewardGuideDialog.o()).t.getMeasuredWidth() * 160.0f) / 563.0f;
                float measuredHeight = (((im2) rewardGuideDialog.o()).t.getMeasuredHeight() * 250.0f) / 1000.0f;
                int measuredWidth2 = (int) ((((im2) rewardGuideDialog.o()).t.getMeasuredWidth() * 248.0f) / 563.0f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth2, measuredWidth2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                int iSave = canvas.save();
                try {
                    canvas.translate(-measuredWidth, -measuredHeight);
                    ((im2) rewardGuideDialog.o()).t.draw(canvas);
                    canvas.restoreToCount(iSave);
                    ((im2) rewardGuideDialog.o()).s.setIconBitmap(bitmapCreateBitmap);
                    Rect rectK = rewardGuideDialog.K(rect);
                    final RewardGuideView rewardGuideView = ((im2) rewardGuideDialog.o()).s;
                    float f = measuredWidth + rectK.left;
                    float f2 = measuredHeight + rectK.top;
                    int i3 = 2;
                    oy8 oy8Var = new oy8(rewardGuideDialog, i3);
                    DecelerateInterpolator decelerateInterpolator = rewardGuideView.n;
                    RectF rectF = rewardGuideView.j;
                    RectF rectF2 = rewardGuideView.k;
                    Bitmap bitmap = rewardGuideView.iconBitmap;
                    if (bitmap != null) {
                        rewardGuideView.l.setEmpty();
                        rectF2.setEmpty();
                        rectF.setEmpty();
                        rectF.set(f, f2, bitmap.getWidth() + f, bitmap.getWidth() + f2);
                        rectF2.set(f, f2, bitmap.getWidth() + f, bitmap.getWidth() + f2);
                        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef.element = 1.0f;
                        Rect rect2 = rewardGuideView.rewardTableLocation;
                        float f3 = ji1.x() ? rectF2.left : rectF2.right;
                        float f4 = rectF2.bottom;
                        float fWidth = (rectF2.width() / 2.0f) + rectF2.left;
                        float fHeight = (rectF2.height() / 2.0f) + rectF2.top;
                        zm7 zm7Var = new zm7();
                        zm7Var.a = fWidth;
                        zm7Var.b = fHeight;
                        final int i4 = 0;
                        zm7Var.e = 0;
                        float fWidth2 = (rect2.width() / 2.0f) + rect2.left;
                        float fHeight2 = (rect2.height() / 2.0f) + rect2.top;
                        zm7 zm7Var2 = new zm7();
                        zm7Var2.a = fWidth2;
                        zm7Var2.b = fHeight2;
                        zm7Var2.c = f3;
                        zm7Var2.d = f4;
                        zm7Var2.e = 2;
                        ValueAnimator valueAnimator = rewardGuideView.g;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ux(3), zm7Var, zm7Var2);
                        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ty8
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                int i5 = i4;
                                Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                                RewardGuideView rewardGuideView2 = rewardGuideView;
                                switch (i5) {
                                    case 0:
                                        int i6 = RewardGuideView.s;
                                        valueAnimator2.getClass();
                                        Object animatedValue = valueAnimator2.getAnimatedValue();
                                        zm7 zm7Var3 = animatedValue instanceof zm7 ? (zm7) animatedValue : null;
                                        if (zm7Var3 != null) {
                                            RectF rectF3 = rewardGuideView2.j;
                                            Matrix matrix = rewardGuideView2.m;
                                            RectF rectF4 = rewardGuideView2.k;
                                            int iWidth = (int) (rectF3.width() / 2.0f);
                                            int iHeight = (int) (rectF3.height() / 2.0f);
                                            float f5 = zm7Var3.a - iWidth;
                                            float f6 = zm7Var3.b - iHeight;
                                            rectF4.set(f5, f6, rectF3.width() + f5, rectF3.height() + f6);
                                            float fCenterX = rectF4.centerX();
                                            float fCenterY = rectF4.centerY();
                                            matrix.reset();
                                            float f7 = ref$FloatRef2.element;
                                            matrix.setScale(f7, f7, fCenterX, fCenterY);
                                            matrix.mapRect(rewardGuideView2.l, rectF4);
                                        }
                                        rewardGuideView2.postInvalidateOnAnimation();
                                        break;
                                    default:
                                        int i7 = RewardGuideView.s;
                                        valueAnimator2.getClass();
                                        Object animatedValue2 = valueAnimator2.getAnimatedValue();
                                        Float f8 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                                        if (f8 != null) {
                                            ref$FloatRef2.element = f8.floatValue();
                                            RectF rectF5 = rewardGuideView2.k;
                                            Matrix matrix2 = rewardGuideView2.m;
                                            float fCenterX2 = rectF5.centerX();
                                            float fCenterY2 = rectF5.centerY();
                                            matrix2.reset();
                                            float f9 = ref$FloatRef2.element;
                                            matrix2.setScale(f9, f9, fCenterX2, fCenterY2);
                                            matrix2.mapRect(rewardGuideView2.l, rectF5);
                                        }
                                        rewardGuideView2.postInvalidateOnAnimation();
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfObject.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfObject.addListener(new i71(i3, rewardGuideView, oy8Var));
                        valueAnimatorOfObject.setDuration(150L);
                        valueAnimatorOfObject.start();
                        rewardGuideView.g = valueAnimatorOfObject;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        final int i5 = 1;
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ty8
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                int i6 = i5;
                                Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                                RewardGuideView rewardGuideView2 = rewardGuideView;
                                switch (i6) {
                                    case 0:
                                        int i7 = RewardGuideView.s;
                                        valueAnimator2.getClass();
                                        Object animatedValue = valueAnimator2.getAnimatedValue();
                                        zm7 zm7Var3 = animatedValue instanceof zm7 ? (zm7) animatedValue : null;
                                        if (zm7Var3 != null) {
                                            RectF rectF3 = rewardGuideView2.j;
                                            Matrix matrix = rewardGuideView2.m;
                                            RectF rectF4 = rewardGuideView2.k;
                                            int iWidth = (int) (rectF3.width() / 2.0f);
                                            int iHeight = (int) (rectF3.height() / 2.0f);
                                            float f5 = zm7Var3.a - iWidth;
                                            float f6 = zm7Var3.b - iHeight;
                                            rectF4.set(f5, f6, rectF3.width() + f5, rectF3.height() + f6);
                                            float fCenterX = rectF4.centerX();
                                            float fCenterY = rectF4.centerY();
                                            matrix.reset();
                                            float f7 = ref$FloatRef2.element;
                                            matrix.setScale(f7, f7, fCenterX, fCenterY);
                                            matrix.mapRect(rewardGuideView2.l, rectF4);
                                        }
                                        rewardGuideView2.postInvalidateOnAnimation();
                                        break;
                                    default:
                                        int i8 = RewardGuideView.s;
                                        valueAnimator2.getClass();
                                        Object animatedValue2 = valueAnimator2.getAnimatedValue();
                                        Float f8 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                                        if (f8 != null) {
                                            ref$FloatRef2.element = f8.floatValue();
                                            RectF rectF5 = rewardGuideView2.k;
                                            Matrix matrix2 = rewardGuideView2.m;
                                            float fCenterX2 = rectF5.centerX();
                                            float fCenterY2 = rectF5.centerY();
                                            matrix2.reset();
                                            float f9 = ref$FloatRef2.element;
                                            matrix2.setScale(f9, f9, fCenterX2, fCenterY2);
                                            matrix2.mapRect(rewardGuideView2.l, rectF5);
                                        }
                                        rewardGuideView2.postInvalidateOnAnimation();
                                        break;
                                }
                            }
                        });
                        valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.addListener(new qf1(rewardGuideView, 7));
                        valueAnimatorOfFloat.start();
                        rewardGuideView.f1954h = valueAnimatorOfFloat;
                        rewardGuideView.postInvalidateOnAnimation();
                    }
                    LottieAnimationView lottieAnimationView = ((im2) rewardGuideDialog.o()).t;
                    lottieAnimationView.getClass();
                    lottieAnimationView.setVisibility(8);
                    return;
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        animator.getClass();
        switch (i2) {
            case 0:
                RewardGuideDialog rewardGuideDialog = this.b;
                RewardGuideDialog.I(rewardGuideDialog);
                RewardGuideView rewardGuideView = ((im2) rewardGuideDialog.o()).s;
                Function1 function1 = rewardGuideView.getRedPointAction;
                if (function1 != null) {
                    function1.invoke(rewardGuideView.rewardTablePointLocation);
                }
                rewardGuideView.r = true;
                rewardGuideView.postInvalidate();
                RewardGuideDialog.F(rewardGuideDialog);
                Function0 function0 = rewardGuideDialog.p;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
