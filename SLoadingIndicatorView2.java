package com.newleaf.app.android.victor.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.aq2;
import defpackage.gf8;
import defpackage.re8;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/view/SLoadingIndicatorView2;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "visibility", "", "setVisibility", "(I)V", "", NotificationCompat.CATEGORY_STATUS, "setPlayStatus", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SLoadingIndicatorView2 extends View {
    public static final float[] f = {0.25f, 0.5f, 0.75f};
    public final float[] a;
    public Paint b;
    public ArrayList c;
    public AttributeSet d;
    public boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SLoadingIndicatorView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new float[]{0.75f, 0.25f, 1.0f};
        this.d = attributeSet;
    }

    public final void a() {
        if (this.c != null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = {100, 350, 200};
        for (int i2 = 0; i2 < 3; i2++) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            valueAnimatorOfFloat.setDuration(900L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setStartDelay(jArr[i2]);
            valueAnimatorOfFloat.addUpdateListener(new aq2(i2, this));
            arrayList.add(valueAnimatorOfFloat);
        }
        this.c = arrayList;
    }

    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(-1);
        this.b = paint;
        AttributeSet attributeSet = this.d;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.o);
            typedArrayObtainStyledAttributes.getClass();
            try {
                int color = typedArrayObtainStyledAttributes.getColor(2, -1);
                typedArrayObtainStyledAttributes.getInteger(0, 0);
                paint.setColor(color);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.d = null;
    }

    public final void c() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Animator animator = (Animator) obj;
                animator.removeAllListeners();
                if (animator instanceof ValueAnimator) {
                    ((ValueAnimator) animator).removeAllUpdateListeners();
                }
                if (animator.isRunning() || animator.isPaused()) {
                    animator.cancel();
                }
            }
            arrayList.clear();
        }
        this.c = null;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            b();
            a();
            setPlayStatus(true);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        b();
        Paint paint = this.b;
        if (paint != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            float measuredWidth = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            float fB = z69.b(12.0f);
            float fMin = Math.min(measuredWidth, measuredHeight);
            if (fMin > fB) {
                fMin *= 0.8333333f;
            }
            float f2 = fMin;
            float f3 = (measuredWidth - f2) / 2.0f;
            float f4 = 0.125f * f2;
            float f5 = (0.8333333f * f2) + ((measuredHeight - f2) / 2.0f);
            float f6 = f2 * 0.6666667f;
            if (f4 <= 0.0f || f6 <= 0.0f) {
                return;
            }
            paint.setStrokeWidth(f4);
            for (int i2 = 0; i2 < 3; i2++) {
                float f7 = (f[i2] * f2) + f3;
                canvas.drawLine(f7, f5 - (this.a[i2] * f6), f7, f5, paint);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int iA = z69.a(12.0f);
        setMeasuredDimension(View.resolveSize(iA, i2), View.resolveSize(iA, i3));
    }

    public final void setPlayStatus(boolean status) {
        if (this.c == null) {
            a();
        }
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Animator animator = (Animator) obj;
                if (status) {
                    if (animator.isPaused()) {
                        animator.resume();
                    } else if (!animator.isRunning()) {
                        gf8.f(animator, null, 3);
                    }
                } else if (animator.isRunning()) {
                    animator.pause();
                }
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility != 0 || !isAttachedToWindow()) {
            c();
            return;
        }
        b();
        a();
        setPlayStatus(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SLoadingIndicatorView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SLoadingIndicatorView2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SLoadingIndicatorView2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
