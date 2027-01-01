package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.ib;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u00102\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001d\u00108\u001a\u0004\u0018\u0001038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/newleaf/app/android/victor/dialog/RewardGuideView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Rect;", "a", "Landroid/graphics/Rect;", "getRewardTableLocation", "()Landroid/graphics/Rect;", "setRewardTableLocation", "(Landroid/graphics/Rect;)V", "rewardTableLocation", "b", "getRewardTableIconLocation", "setRewardTableIconLocation", "rewardTableIconLocation", "c", "getRewardTablePointLocation", "setRewardTablePointLocation", "rewardTablePointLocation", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getShouldClearRewardTableArea", "()Z", "setShouldClearRewardTableArea", "(Z)V", "shouldClearRewardTableArea", "Landroid/graphics/Bitmap;", "e", "Landroid/graphics/Bitmap;", "getIconBitmap", "()Landroid/graphics/Bitmap;", "setIconBitmap", "(Landroid/graphics/Bitmap;)V", "iconBitmap", "Lkotlin/Function1;", "", "f", "Lkotlin/jvm/functions/Function1;", "getGetRedPointAction", "()Lkotlin/jvm/functions/Function1;", "setGetRedPointAction", "(Lkotlin/jvm/functions/Function1;)V", "getRedPointAction", "Landroid/graphics/drawable/Drawable;", "i", "Lkotlin/Lazy;", "getRedPointDrawable", "()Landroid/graphics/drawable/Drawable;", "redPointDrawable", CampaignEx.JSON_KEY_AD_Q, "getBgColor", "()I", "bgColor", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardGuideView extends View {
    public static final /* synthetic */ int s = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Rect rewardTableLocation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Rect rewardTableIconLocation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Rect rewardTablePointLocation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean shouldClearRewardTableArea;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Bitmap iconBitmap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1 getRedPointAction;
    public ValueAnimator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f1954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Lazy redPointDrawable;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final Matrix m;
    public final DecelerateInterpolator n;
    public final PorterDuffXfermode o;
    public final Paint p;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy bgColor;
    public boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.rewardTableLocation = new Rect();
        this.rewardTableIconLocation = new Rect();
        this.rewardTablePointLocation = new Rect();
        this.shouldClearRewardTableArea = true;
        this.redPointDrawable = kotlin.a.b(new ib(context, 14));
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Matrix();
        this.n = new DecelerateInterpolator();
        this.o = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.p = paint;
        this.bgColor = kotlin.a.b(new ib(context, 15));
    }

    private final int getBgColor() {
        return ((Number) this.bgColor.getValue()).intValue();
    }

    private final Drawable getRedPointDrawable() {
        return (Drawable) this.redPointDrawable.getValue();
    }

    @Nullable
    public final Function1<Rect, Unit> getGetRedPointAction() {
        return this.getRedPointAction;
    }

    @Nullable
    public final Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    @NotNull
    public final Rect getRewardTableIconLocation() {
        return this.rewardTableIconLocation;
    }

    @NotNull
    public final Rect getRewardTableLocation() {
        return this.rewardTableLocation;
    }

    @NotNull
    public final Rect getRewardTablePointLocation() {
        return this.rewardTablePointLocation;
    }

    public final boolean getShouldClearRewardTableArea() {
        return this.shouldClearRewardTableArea;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
        this.g = null;
        ValueAnimator valueAnimator2 = this.f1954h;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            if (valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
        }
        this.f1954h = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Throwable {
        Canvas canvas2;
        Bitmap bitmap;
        canvas.getClass();
        super.onDraw(canvas);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.p;
        paint.setStyle(style);
        paint.setColor(getBgColor());
        int iSave = canvas.save();
        try {
            canvas2 = canvas;
            try {
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                if (this.shouldClearRewardTableArea) {
                    paint.setXfermode(this.o);
                    canvas2.drawRect(this.rewardTableLocation, paint);
                    paint.setXfermode(null);
                }
                canvas2.restoreToCount(iSave);
                RectF rectF = this.l;
                if (!rectF.isEmpty() && (bitmap = this.iconBitmap) != null) {
                    canvas2.drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
                }
                if (this.r) {
                    paint.setColor(-16777216);
                    canvas2.drawRect(this.rewardTableIconLocation, paint);
                    if (this.rewardTablePointLocation.isEmpty()) {
                        return;
                    }
                    Drawable redPointDrawable = getRedPointDrawable();
                    if (redPointDrawable != null) {
                        redPointDrawable.setBounds(this.rewardTablePointLocation);
                    }
                    Drawable redPointDrawable2 = getRedPointDrawable();
                    if (redPointDrawable2 != null) {
                        redPointDrawable2.draw(canvas2);
                    }
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                canvas2.restoreToCount(iSave);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
    }

    public final void setGetRedPointAction(@Nullable Function1<? super Rect, Unit> function1) {
        this.getRedPointAction = function1;
    }

    public final void setIconBitmap(@Nullable Bitmap bitmap) {
        this.iconBitmap = bitmap;
    }

    public final void setRewardTableIconLocation(@NotNull Rect rect) {
        rect.getClass();
        this.rewardTableIconLocation = rect;
    }

    public final void setRewardTableLocation(@NotNull Rect rect) {
        rect.getClass();
        this.rewardTableLocation = rect;
    }

    public final void setRewardTablePointLocation(@NotNull Rect rect) {
        rect.getClass();
        this.rewardTablePointLocation = rect;
    }

    public final void setShouldClearRewardTableArea(boolean z) {
        this.shouldClearRewardTableArea = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardGuideView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RewardGuideView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
