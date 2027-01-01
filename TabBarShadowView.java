package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.pq1;
import defpackage.re8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/TabBarShadowView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabBarShadowView extends View {
    public final RectF a;
    public final Paint b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1960h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarShadowView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.b = paint;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.u, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.c = dimension < 0.0f ? 0.0f : dimension;
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.d = dimension2 < 0.0f ? 0.0f : dimension2;
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            this.e = dimension3 < 0.0f ? 0.0f : dimension3;
            float dimension4 = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
            this.f = dimension4 < 0.0f ? 0.0f : dimension4;
            float dimension5 = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.g = dimension5 < 0.0f ? 0.0f : dimension5;
            this.f1960h = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            float dimension6 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            paint.setStrokeWidth(dimension6 < 0.0f ? 0.0f : dimension6);
            paint.setColor(typedArrayObtainStyledAttributes.getColor(4, pq1.getColor(getContext(), R.color.color_white30)));
            float dimension7 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            dimension7 = dimension7 < 0.0f ? 0.0f : dimension7;
            paint.setMaskFilter(dimension7 > 0.0f ? new BlurMaskFilter(dimension7, BlurMaskFilter.Blur.NORMAL) : null);
            typedArrayObtainStyledAttributes.recycle();
            setLayerType(1, null);
            setImportantForAccessibility(2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        RectF rectF = this.a;
        if (rectF.isEmpty()) {
            return;
        }
        Paint paint = this.b;
        if (paint.getStrokeWidth() <= 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, this.f1960h);
        float f = this.g;
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f = i2;
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = f - (this.e * 2.0f);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
        }
        float f3 = (f - f2) / 2.0f;
        float f4 = this.f;
        this.a.set(f3, f4, f2 + f3, this.d + f4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabBarShadowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabBarShadowView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ TabBarShadowView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
