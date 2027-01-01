package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ds5;
import defpackage.hw6;
import defpackage.jc7;
import defpackage.n9a;
import defpackage.nk0;
import defpackage.qr5;
import defpackage.re8;
import defpackage.tka;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R#\u0010'\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010&R!\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/view/VerticalRollingView;", "Landroid/view/View;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getTextHeight", "()I", "", TJAdUnitConstants.String.SIZE, "", "setTextSize", "(F)V", TtmlNode.ATTR_TTS_COLOR, "setTextColor", "(I)V", "duration", "setAnimDuration", "interval", "setAnimInterval", "", "getCurrentText", "()Ljava/lang/String;", "Landroid/text/TextPaint;", "m", "Lkotlin/Lazy;", "getMPaint", "()Landroid/text/TextPaint;", "mPaint", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "n", "getAnimator", "()Landroid/animation/ValueAnimator;", "animator", "Ljc7;", "o", "getCountDownObserver", "()Ljc7;", "countDownObserver", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VerticalRollingView extends View implements LifecycleEventObserver {
    public static final /* synthetic */ int p = 0;
    public ds5 a;
    public int b;
    public float c;
    public int d;
    public int e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2403i;
    public int j;
    public int k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy mPaint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy animator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy countDownObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalRollingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = -16777216;
        this.c = 10.0f;
        this.d = 1000;
        this.e = 1000;
        this.g = 1.0f;
        this.f2402h = new ArrayList();
        this.f2403i = new HashMap();
        this.mPaint = kotlin.a.b(new tka(9));
        final int i3 = 0;
        this.animator = kotlin.a.b(new Function0(this) { // from class: g2b
            public final /* synthetic */ VerticalRollingView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                VerticalRollingView verticalRollingView = this.b;
                switch (i4) {
                    case 0:
                        int i5 = VerticalRollingView.p;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new lg(verticalRollingView, 25));
                        return valueAnimatorOfFloat;
                    default:
                        int i6 = VerticalRollingView.p;
                        return new k17(verticalRollingView, 14);
                }
            }
        });
        final int i4 = 1;
        this.countDownObserver = kotlin.a.b(new Function0(this) { // from class: g2b
            public final /* synthetic */ VerticalRollingView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                VerticalRollingView verticalRollingView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = VerticalRollingView.p;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new lg(verticalRollingView, 25));
                        return valueAnimatorOfFloat;
                    default:
                        int i7 = VerticalRollingView.p;
                        return new k17(verticalRollingView, 14);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.z);
                this.c = typedArrayObtainStyledAttributes.getDimension(3, 10.0f);
                this.b = typedArrayObtainStyledAttributes.getColor(2, -16777216);
                this.d = typedArrayObtainStyledAttributes.getInteger(0, 1000);
                this.e = typedArrayObtainStyledAttributes.getInteger(1, 20000);
            } catch (Exception e) {
                e.printStackTrace();
                if (typedArrayObtainStyledAttributes != null) {
                }
                TextPaint mPaint = getMPaint();
                mPaint.setTextSize(this.c);
                mPaint.setColor(this.b);
                getAnimator().setDuration(this.d);
            }
            typedArrayObtainStyledAttributes.recycle();
            TextPaint mPaint2 = getMPaint();
            mPaint2.setTextSize(this.c);
            mPaint2.setColor(this.b);
            getAnimator().setDuration(this.d);
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    public static void a(VerticalRollingView verticalRollingView) {
        if (verticalRollingView.l) {
            int i2 = verticalRollingView.k;
            verticalRollingView.j = i2;
            int i3 = i2 + 1;
            verticalRollingView.k = i3;
            if (i3 >= verticalRollingView.f2402h.size()) {
                verticalRollingView.k = 0;
            }
            ValueAnimator animator = verticalRollingView.getAnimator();
            if (animator != null) {
                animator.start();
            }
        }
    }

    private final ValueAnimator getAnimator() {
        return (ValueAnimator) this.animator.getValue();
    }

    private final jc7 getCountDownObserver() {
        return (jc7) this.countDownObserver.getValue();
    }

    private final TextPaint getMPaint() {
        return (TextPaint) this.mPaint.getValue();
    }

    private final int getTextHeight() {
        TextPaint mPaint = getMPaint();
        return (int) (mPaint.getFontMetrics().bottom - mPaint.getFontMetrics().top);
    }

    public final float b(String str) {
        try {
            float fMeasureText = getMPaint().measureText(str);
            nk0.c().getClass();
            return n9a.c.m(str, str.length()) ? (getWidth() - getPaddingStart()) - fMeasureText : getPaddingStart();
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public final String c(String str) {
        HashMap map = this.f2403i;
        try {
            if (map.containsKey(str)) {
                return String.valueOf(map.get(str));
            }
            String string = TextUtils.ellipsize(str, getMPaint(), getMeasuredWidth(), TextUtils.TruncateAt.END).toString();
            if (string.length() <= 0) {
                return str;
            }
            map.put(str, string);
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public final void d(List list, ds5 ds5Var) {
        ValueAnimator animator;
        if (getAnimator().isRunning() && (animator = getAnimator()) != null) {
            animator.cancel();
        }
        hw6.d0(this.e).d(getCountDownObserver());
        this.l = false;
        ArrayList arrayList = this.f2402h;
        arrayList.clear();
        this.f2403i.clear();
        this.j = 0;
        this.k = 0;
        this.g = 1.0f;
        if (list != null) {
            List list2 = list;
            if (!list2.isEmpty()) {
                arrayList.addAll(list2);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams == null || layoutParams.width != -1) {
                    requestLayout();
                } else {
                    invalidate();
                }
            }
        }
        this.a = ds5Var;
        ds5Var.getLifecycle().a(this);
        if (arrayList.size() > 1) {
            this.l = true;
            hw6.d0(this.e).b(ds5Var, this.e, getCountDownObserver());
        }
    }

    @Nullable
    public final String getCurrentText() {
        ArrayList arrayList = this.f2402h;
        try {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = this.k;
                if (i2 >= 0 && i2 < size) {
                    return (String) arrayList.get(i2);
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        qr5 lifecycle;
        super.onDetachedFromWindow();
        ValueAnimator animator = getAnimator();
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        ds5 ds5Var = this.a;
        if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f2402h.clear();
        this.f2403i.clear();
        this.a = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.f2402h;
        canvas.getClass();
        try {
            Drawable background = getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (this.k < 0) {
                this.k = 0;
            }
            if (this.k >= arrayList.size()) {
                this.k = arrayList.size() - 1;
            }
            Object obj = arrayList.get(this.j);
            obj.getClass();
            String strC = c((String) obj);
            Object obj2 = arrayList.get(this.k);
            obj2.getClass();
            String strC2 = c((String) obj2);
            float fB = b(strC);
            float fB2 = b(strC2);
            canvas.drawText(strC, fB, this.f - ((1.0f - this.g) * getMeasuredHeight()), getMPaint());
            canvas.drawText(strC2, fB2, (getMeasuredHeight() * this.g) + this.f, getMPaint());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int paddingBottom;
        int minimumWidth;
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            ArrayList arrayList = this.f2402h;
            try {
                if (arrayList.isEmpty()) {
                    minimumWidth = getMinimumWidth();
                } else {
                    Iterator it = arrayList.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object next = it.next();
                    if (it.hasNext()) {
                        int length = ((String) next).length();
                        do {
                            Object next2 = it.next();
                            int length2 = ((String) next2).length();
                            if (length < length2) {
                                next = next2;
                                length = length2;
                            }
                        } while (it.hasNext());
                    }
                    String str = (String) next;
                    minimumWidth = Math.min(size, (str == null || str.length() <= 0) ? getMinimumWidth() : ((int) getMPaint().measureText(str)) + getPaddingTop() + getPaddingBottom());
                }
            } catch (Exception e) {
                e.printStackTrace();
                minimumWidth = getMinimumWidth();
            }
            size = minimumWidth;
        }
        if (View.MeasureSpec.getMode(i3) == 1073741824) {
            paddingBottom = View.MeasureSpec.getSize(i3);
        } else {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getTextHeight();
        }
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        TextPaint mPaint = getMPaint();
        this.f = (getMeasuredHeight() / 2) - ((mPaint.getFontMetrics().descent + mPaint.getFontMetrics().ascent) / 2.0f);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        qr5 lifecycle;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event != Lifecycle$Event.ON_DESTROY) {
            if (lifecycle$Event == Lifecycle$Event.ON_RESUME) {
                this.l = true;
                return;
            } else {
                if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    this.l = false;
                    return;
                }
                return;
            }
        }
        ValueAnimator animator = getAnimator();
        if (animator != null) {
            animator.cancel();
        }
        ds5 ds5Var2 = this.a;
        if (ds5Var2 != null && (lifecycle = ds5Var2.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.a = null;
    }

    public final void setAnimDuration(int duration) {
        this.d = duration;
        getAnimator().setDuration(duration);
        invalidate();
    }

    public final void setAnimInterval(int interval) {
        this.e = interval;
    }

    public final void setTextColor(int color) {
        this.b = color;
        getMPaint().setColor(color);
        invalidate();
    }

    public final void setTextSize(float size) {
        this.c = size;
        getMPaint().setTextSize(TypedValue.applyDimension(2, size, getContext().getResources().getDisplayMetrics()));
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalRollingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalRollingView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VerticalRollingView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
