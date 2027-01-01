package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.lg;
import defpackage.qf1;
import defpackage.re8;
import defpackage.ue9;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/view/ShimmerOverlayTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/PorterDuffXfermode;", "h", "Lkotlin/Lazy;", "getXfermode", "()Landroid/graphics/PorterDuffXfermode;", "xfermode", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShimmerOverlayTextView extends AppCompatTextView {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy xfermode;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f2391i;
    public LinearGradient j;
    public final Matrix k;
    public float l;
    public ValueAnimator m;
    public final int n;
    public final float o;
    public final int p;
    public final long q;
    public final int r;
    public final int[] s;
    public final float[] t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerOverlayTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        Collection collectionL0;
        Collection collectionL1;
        super(context, attributeSet, i2);
        context.getClass();
        this.xfermode = kotlin.a.b(new ue9(8));
        Paint paint = new Paint();
        this.f2391i = paint;
        this.k = new Matrix();
        this.o = 45.0f;
        this.p = 1;
        this.q = 2000L;
        this.s = new int[]{0, -1, 0};
        this.t = new float[]{0.0f, 0.5f, 1.0f};
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.s);
            try {
                this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, this.n);
                this.o = typedArrayObtainStyledAttributes.getFloat(5, this.o);
                this.p = typedArrayObtainStyledAttributes.getInt(0, 1);
                this.q = typedArrayObtainStyledAttributes.getInt(2, (int) this.q);
                this.r = typedArrayObtainStyledAttributes.getInt(3, 0);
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
                        this.s = new int[length];
                        this.t = new float[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            this.s[i3] = Color.parseColor(strArr[i3]);
                            this.t[i3] = Float.parseFloat(strArr2[i3]);
                        }
                    }
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private final PorterDuffXfermode getXfermode() {
        return (PorterDuffXfermode) this.xfermode.getValue();
    }

    public final void h() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-getWidth(), getWidth() * 2.0f);
        valueAnimatorOfFloat.setDuration(this.q);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new lg(this, 20));
        valueAnimatorOfFloat.addListener(new qf1(this, 9));
        valueAnimatorOfFloat.start();
        this.m = valueAnimatorOfFloat;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (getText() == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        PorterDuffXfermode xfermode = getXfermode();
        Paint paint = this.f2391i;
        paint.setXfermode(xfermode);
        LinearGradient linearGradient = this.j;
        if (linearGradient != null) {
            float f = this.l;
            Matrix matrix = this.k;
            matrix.setTranslate(f, 0.0f);
            linearGradient.setLocalMatrix(matrix);
        }
        paint.setShader(this.j);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        paint.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        RectF rectF;
        float fTan;
        float fTan2;
        float f;
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = this.o;
        float f3 = 0.0f;
        if (f2 < 0.0f || f2 > 180.0f) {
            rectF = new RectF(0.0f, 0.0f, i2, i3);
        } else {
            if (f2 < 0.0f || f2 > 90.0f) {
                float f4 = this.n;
                fTan = ((float) Math.tan((((double) f2) * 3.141592653589793d) / 180.0d)) * f4;
                fTan2 = 0.0f;
                f3 = f4;
                f = 0.0f;
            } else {
                f = this.n;
                fTan2 = ((float) Math.tan((((double) f2) * 3.141592653589793d) / 180.0d)) * f;
                fTan = 0.0f;
            }
            rectF = new RectF(f3, fTan, f, fTan2);
        }
        LinearGradient linearGradient = new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, this.s, this.t, Shader.TileMode.CLAMP);
        this.j = linearGradient;
        this.f2391i.setShader(linearGradient);
        if (this.p == 1) {
            h();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerOverlayTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
