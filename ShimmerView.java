package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.google.android.flexbox.FlexItem;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.lg;
import defpackage.r32;
import defpackage.ra8;
import defpackage.re8;
import defpackage.rz7;
import defpackage.u58;
import defpackage.z69;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/view/ShimmerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "mSlope", "", "setSlope", "(F)V", "mWidth", "setShimmerWidth", "(I)V", "Ljava/lang/Runnable;", "n", "Lkotlin/Lazy;", "getMAnimRunnable", "()Ljava/lang/Runnable;", "mAnimRunnable", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ShimmerView extends View {
    public static final /* synthetic */ int q = 0;
    public int a;
    public float b;
    public int c;
    public final long d;
    public final int e;
    public final int[] f;
    public final float[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f2393i;
    public Path j;
    public Path k;
    public ValueAnimator l;
    public final Handler m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy mAnimRunnable;
    public final Matrix o;
    public LinearGradient p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        Collection collectionL0;
        Collection collectionL1;
        super(context, attributeSet, i2);
        context.getClass();
        this.a = -1;
        this.b = -1.0f;
        this.d = 1600L;
        this.f = new int[]{FlexItem.MAX_SIZE, 1526726655, 1526726655, FlexItem.MAX_SIZE};
        this.g = new float[]{0.0f, 0.5f, 0.51f, 1.0f};
        this.f2393i = new Paint();
        this.m = new Handler(Looper.getMainLooper());
        this.mAnimRunnable = kotlin.a.b(new u58(this, 28));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.t);
            try {
                this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, this.a);
                this.b = typedArrayObtainStyledAttributes.getFloat(7, this.b);
                this.f2392h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.f2392h);
                this.c = typedArrayObtainStyledAttributes.getInt(0, 0);
                this.d = typedArrayObtainStyledAttributes.getInt(2, 1600);
                this.e = typedArrayObtainStyledAttributes.getInt(3, 0);
                String string = typedArrayObtainStyledAttributes.getString(1);
                String string2 = typedArrayObtainStyledAttributes.getString(4);
                if (string != null && !StringsKt.V(string) && string2 != null && !StringsKt.V(string2)) {
                    List<String> listSplit = new Regex(",").split(string, 0);
                    if (listSplit.isEmpty()) {
                        collectionL0 = EmptyList.INSTANCE;
                        break;
                    }
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        } else {
                            collectionL0 = EmptyList.INSTANCE;
                            break;
                        }
                    }
                    String[] strArr = (String[]) collectionL0.toArray(new String[0]);
                    List<String> listSplit2 = new Regex(",").split(string2, 0);
                    if (listSplit2.isEmpty()) {
                        collectionL1 = EmptyList.INSTANCE;
                        break;
                    }
                    ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            if (listIterator2.previous().length() != 0) {
                                collectionL1 = CollectionsKt.l0(listSplit2, listIterator2.nextIndex() + 1);
                                break;
                            }
                        } else {
                            collectionL1 = EmptyList.INSTANCE;
                            break;
                        }
                    }
                    String[] strArr2 = (String[]) collectionL1.toArray(new String[0]);
                    int length = strArr.length;
                    if (length == strArr2.length) {
                        this.f = new int[length];
                        this.g = new float[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            this.f[i3] = Color.parseColor(strArr[i3]);
                            this.g[i3] = Float.parseFloat(strArr2[i3]);
                        }
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.o = new Matrix();
    }

    public static Unit a(ShimmerView shimmerView) {
        int i2 = shimmerView.e;
        if (i2 > 0 && shimmerView.isShown()) {
            shimmerView.m.postDelayed(shimmerView.getMAnimRunnable(), i2);
        }
        return Unit.a;
    }

    private final Runnable getMAnimRunnable() {
        return (Runnable) this.mAnimRunnable.getValue();
    }

    public final void b(int i2, int i3) {
        if (this.a < 0) {
            this.a = i2 / 3;
        }
        if (this.b < 0.0f) {
            this.b = i3 / i2;
        }
        Point point = new Point(0, 0);
        Point point2 = new Point(i2, 0);
        Point point3 = new Point(i2, i3);
        Point point4 = new Point(0, i3);
        Path path = new Path();
        this.j = path;
        path.moveTo(point.x, point.y);
        Path path2 = this.j;
        if (path2 != null) {
            path2.lineTo(point2.x, point2.y);
        }
        Path path3 = this.j;
        if (path3 != null) {
            path3.lineTo(point3.x, point3.y);
        }
        Path path4 = this.j;
        if (path4 != null) {
            path4.lineTo(point4.x, point4.y);
        }
        Path path5 = this.j;
        if (path5 != null) {
            path5.close();
        }
        this.k = new Path();
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, i2, i3);
        Path path6 = this.k;
        if (path6 != null) {
            int i4 = this.f2392h;
            path6.addRoundRect(rectF, i4, i4, Path.Direction.CW);
        }
    }

    public final void c() {
        try {
            if (!r32.z().booleanValue() && isShown()) {
                if (this.l == null) {
                    float f = this.a;
                    int i2 = getWidth() <= 0 ? z69.i() - z69.a(32.0f) : getWidth();
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f, this.b * f, this.f, this.g, Shader.TileMode.CLAMP);
                    this.p = linearGradient;
                    this.f2393i.setShader(linearGradient);
                    float f2 = f * 2.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f - f2, i2 + f2);
                    valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat.setDuration(this.d);
                    valueAnimatorOfFloat.addUpdateListener(new lg(this, 21));
                    valueAnimatorOfFloat.addListener(new ra8(1, new rz7(this, 26)));
                    this.l = valueAnimatorOfFloat;
                }
                this.m.removeCallbacksAndMessages(null);
                ValueAnimator valueAnimator = this.l;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.l;
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void d() {
        try {
            this.c = 0;
            ValueAnimator valueAnimator = this.l;
            Handler handler = this.m;
            if (valueAnimator == null) {
                handler.removeCallbacksAndMessages(null);
                return;
            }
            if (getVisibility() == 0) {
                setVisibility(8);
            }
            ValueAnimator valueAnimator2 = this.l;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator3 = this.l;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
            }
            ValueAnimator valueAnimator4 = this.l;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
            }
            this.l = null;
            handler.removeCallbacksAndMessages(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (getVisibility() == 0 && this.c == 1) {
                c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ValueAnimator valueAnimator = this.l;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.l;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator valueAnimator3 = this.l;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            this.l = null;
            this.m.removeCallbacksAndMessages(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Path path;
        canvas.getClass();
        super.onDraw(canvas);
        Path path2 = this.k;
        if (path2 != null) {
            canvas.clipPath(path2);
        }
        if (r32.z().booleanValue() || (path = this.j) == null) {
            return;
        }
        canvas.drawPath(path, this.f2393i);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.c == 1) {
            c();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        b(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b(i2, i3);
    }

    public final void setShimmerWidth(int mWidth) {
        if (this.a != mWidth) {
            this.a = mWidth;
            this.l = null;
        }
    }

    public final void setSlope(float mSlope) {
        if (this.b == mSlope) {
            return;
        }
        this.b = mSlope;
        this.l = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
