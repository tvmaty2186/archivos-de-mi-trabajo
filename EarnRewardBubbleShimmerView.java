package com.newleaf.app.android.victor.rewards.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.view.ShimmerView;
import defpackage.goa;
import defpackage.nt2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/widget/EarnRewardBubbleShimmerView;", "Lcom/newleaf/app/android/victor/view/ShimmerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "radius", "", "setBubbleCornerRadius", "(I)V", "", "t", "Lkotlin/Lazy;", "getTriangleWidth", "()F", "triangleWidth", "u", "getTriangleHeight", "triangleHeight", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardBubbleShimmerView extends ShimmerView {
    public static final /* synthetic */ int w = 0;
    public final Path r;
    public final RectF s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy triangleWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy triangleHeight;
    public float v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleShimmerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.r = new Path();
        this.s = new RectF();
        this.triangleWidth = kotlin.a.b(new nt2(12));
        this.triangleHeight = kotlin.a.b(new nt2(13));
        this.v = goa.e(4.0f);
    }

    private final float getTriangleHeight() {
        return ((Number) this.triangleHeight.getValue()).floatValue();
    }

    private final float getTriangleWidth() {
        return ((Number) this.triangleWidth.getValue()).floatValue();
    }

    public final void e(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        Path path = this.r;
        path.reset();
        float triangleHeight = f2 - getTriangleHeight();
        RectF rectF = this.s;
        rectF.set(0.0f, 0.0f, f, triangleHeight);
        float f3 = this.v;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        float f4 = f / 2.0f;
        path.moveTo(f4 - (getTriangleWidth() / 2.0f), f2 - getTriangleHeight());
        path.lineTo(f4, f2);
        path.lineTo((getTriangleWidth() / 2.0f) + f4, f2 - getTriangleHeight());
        path.close();
    }

    @Override // com.newleaf.app.android.victor.view.ShimmerView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        Path path = this.r;
        if (path.isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipPath(path);
            super.onDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // com.newleaf.app.android.victor.view.ShimmerView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        e(i2, i3);
    }

    public final void setBubbleCornerRadius(int radius) {
        float f = radius;
        if (this.v == f) {
            return;
        }
        this.v = f;
        e(getWidth(), getHeight());
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleShimmerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleShimmerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ EarnRewardBubbleShimmerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
