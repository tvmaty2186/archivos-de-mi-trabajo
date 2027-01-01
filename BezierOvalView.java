package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ux7;
import defpackage.xc0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/view/BezierOvalView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lux7;", "a", "Lkotlin/Lazy;", "getOvalDrawable", "()Lux7;", "ovalDrawable", "Landroid/graphics/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBounds", "()Landroid/graphics/Rect;", "bounds", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BezierOvalView extends View {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy ovalDrawable;
    public float b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy bounds;
    public final DecelerateInterpolator e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BezierOvalView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.ovalDrawable = kotlin.a.b(new xc0(5));
        this.c = 160.0f * getResources().getDisplayMetrics().density;
        this.bounds = kotlin.a.b(new xc0(6));
        this.e = new DecelerateInterpolator();
    }

    private final Rect getBounds() {
        return (Rect) this.bounds.getValue();
    }

    private final ux7 getOvalDrawable() {
        return (ux7) this.ovalDrawable.getValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        ux7 ovalDrawable = getOvalDrawable();
        Rect bounds = getBounds();
        float f2 = this.b;
        bounds.set((int) f2, 0, ((int) f2) + ((int) this.c), getMeasuredHeight());
        ovalDrawable.setBounds(bounds);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        int iSave = canvas.save();
        canvas.scale(-1.0f, 1.0f, measuredWidth, measuredHeight);
        try {
            getOvalDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                getOvalDrawable().draw(canvas);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BezierOvalView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BezierOvalView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
