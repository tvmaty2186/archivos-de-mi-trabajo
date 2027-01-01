package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/PremiumDialogView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "radiusDp", "", "setCornerRadius", "(F)V", "getCornerRadius", "()F", "widthDp", "setBorderWidth", "getBorderWidth", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PremiumDialogView extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public final int[] d;
    public final float[] e;
    public final int[] f;
    public final float[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumDialogView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = 10.0f * getResources().getDisplayMetrics().density;
        float f = 0.5f * getResources().getDisplayMetrics().density;
        this.d = new int[]{Color.parseColor("#AE5C18"), Color.parseColor("#69351C"), Color.argb(204, 51, 31, 24), 0};
        this.e = new float[]{0.0f, 0.1222f, 0.3238f, 0.502f};
        this.f = new int[]{Color.parseColor("#FFF7EE"), Color.parseColor("#C79D6B"), 0};
        this.g = new float[]{0.0f, 0.05f, 1.15f};
        setLayerType(1, null);
        setBackgroundColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        int i3 = (int) (f * 2.0f);
        setPadding(i3, i3, i3, i3);
        a();
    }

    public final void a() {
        float width = getWidth() > 0 ? getWidth() : 500.0f;
        float height = getHeight() > 0 ? getHeight() : 300.0f;
        int[] iArr = {Color.parseColor("#1B100D"), Color.parseColor("#1B100D")};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.a.setShader(new ComposeShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, iArr, (float[]) null, tileMode), new RadialGradient(width * 0.4984f, 0.0f, Math.min(width * 1.2978f, height * 2.0f), this.d, this.e, tileMode), PorterDuff.Mode.SRC_OVER));
        this.b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight() > 0 ? getHeight() : 300.0f, this.f, this.g, tileMode));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.a);
        Paint paint = this.b;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        RectF rectF2 = new RectF(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
        float f2 = this.c;
        canvas.drawRoundRect(rectF2, f2, f2, paint);
        super.dispatchDraw(canvas);
    }

    public final float getBorderWidth() {
        return this.b.getStrokeWidth() / getResources().getDisplayMetrics().density;
    }

    public final float getCornerRadius() {
        return this.c / getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        a();
    }

    public final void setBorderWidth(float widthDp) {
        float f = widthDp * getResources().getDisplayMetrics().density;
        Paint paint = this.b;
        paint.setStrokeWidth(f);
        int strokeWidth = (int) (paint.getStrokeWidth() * 2.0f);
        setPadding(strokeWidth, strokeWidth, strokeWidth, strokeWidth);
        a();
        invalidate();
    }

    public final void setCornerRadius(float radiusDp) {
        this.c = radiusDp * getResources().getDisplayMetrics().density;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumDialogView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumDialogView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PremiumDialogView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
