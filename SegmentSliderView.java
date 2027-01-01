package com.crazymaple.reelshort.novel.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.g;
import defpackage.du4;
import defpackage.g58;
import defpackage.goa;
import defpackage.h96;
import defpackage.i2b;
import defpackage.jg8;
import defpackage.la9;
import defpackage.lg;
import defpackage.m96;
import defpackage.nba;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0016R\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0016¨\u0006$"}, d2 = {"Lcom/crazymaple/reelshort/novel/widget/SegmentSliderView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lla9;", "l", "", "setOnSegmentChangeListener", "(Lla9;)V", "getCurrentSegment", "()I", "value", "a", "I", "getSegmentCount", "setSegmentCount", "(I)V", "segmentCount", "b", "getBarColor", "setBarColor", "barColor", "c", "getPointColor", "setPointColor", "pointColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getThumbColor", "setThumbColor", "thumbColor", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SegmentSliderView extends View {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int segmentCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int barColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int pointColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int thumbColor;
    public float e;
    public float f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f831i;
    public float j;
    public float k;
    public boolean l;
    public ValueAnimator m;
    public int n;
    public final Paint o;
    public la9 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentSliderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.segmentCount = 5;
        this.barColor = context.getColor(R.color.tag_quaternary_normal);
        this.pointColor = context.getColor(R.color.white_white_7);
        this.thumbColor = -1;
        this.e = 20.0f;
        this.f = 35.0f;
        this.g = 150L;
        this.o = new Paint(1);
    }

    public final void a(float f, boolean z) {
        if (this.k <= 0.0f) {
            return;
        }
        int iD = jg8.d(m96.c((jg8.c(f, this.f831i, this.j) - this.f831i) / this.k), 0, this.segmentCount - 1);
        if (getLayoutDirection() == 1) {
            iD = (this.segmentCount - 1) - iD;
        }
        c(iD, z, true);
    }

    public final void b(int i2) {
        if (i2 != this.n) {
            this.n = i2;
            la9 la9Var = this.p;
            if (la9Var != null) {
                du4 du4Var = (du4) la9Var;
                i2b.b();
                List list = nba.c;
                int iIntValue = ((Number) ((i2 < 0 || i2 >= list.size()) ? 20 : list.get(i2))).intValue();
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.h(iIntValue, "novel_text_size");
                ((c) ((ReadSettingDialog) du4Var.a).f820h.getValue()).a0.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    public final void c(int i2, boolean z, boolean z2) {
        if (i2 < 0 || i2 >= this.segmentCount || this.k <= 0.0f) {
            return;
        }
        float f = ((getLayoutDirection() == 1 ? (this.segmentCount - 1) - i2 : i2) * this.k) + this.f831i;
        if (!z) {
            this.f830h = f;
            invalidate();
            if (z2) {
                b(i2);
                return;
            } else {
                this.n = i2;
                return;
            }
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f830h, f);
        valueAnimatorOfFloat.setDuration(this.g);
        valueAnimatorOfFloat.addUpdateListener(new lg(this, 19));
        valueAnimatorOfFloat.addListener(new h96(z2, this, i2));
        valueAnimatorOfFloat.start();
        this.m = valueAnimatorOfFloat;
    }

    public final int getBarColor() {
        return this.barColor;
    }

    /* JADX INFO: renamed from: getCurrentSegment, reason: from getter */
    public final int getN() {
        return this.n;
    }

    public final int getPointColor() {
        return this.pointColor;
    }

    public final int getSegmentCount() {
        return this.segmentCount;
    }

    public final int getThumbColor() {
        return this.thumbColor;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float height = getHeight() / 2.0f;
        int i2 = this.barColor;
        Paint paint = this.o;
        paint.setColor(i2);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(this.e);
        canvas.drawLine(this.f831i, height, this.j, height, paint);
        paint.setColor(this.pointColor);
        int i3 = this.segmentCount;
        for (int i4 = 0; i4 < i3; i4++) {
            canvas.drawCircle((i4 * this.k) + this.f831i, height, 6.0f, paint);
        }
        paint.setColor(this.thumbColor);
        canvas.drawCircle(this.f830h, height, this.f, paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f = i3;
        this.f = (f / 2.0f) - goa.e(4.0f);
        this.e = f;
        this.f831i = getPaddingLeft() + this.f + goa.e(4.0f);
        float width = ((getWidth() - getPaddingRight()) - this.f) - goa.e(4.0f);
        this.j = width;
        int i6 = this.segmentCount;
        if (i6 > 1) {
            float f2 = this.f831i;
            if (width > f2) {
                this.k = (width - f2) / (i6 - 1);
                c(this.n, false, false);
                return;
            }
        }
        this.k = 0.0f;
        this.f830h = this.f831i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.l = true;
            ValueAnimator valueAnimator = this.m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            a(motionEvent.getX(), false);
            return true;
        }
        if (action == 1) {
            if (this.l) {
                this.l = false;
                a(motionEvent.getX(), true);
            }
        } else if (action != 2) {
            if (action == 3) {
                if (this.l) {
                    this.l = false;
                    a(motionEvent.getX(), true);
                }
            }
        } else if (this.l) {
            a(motionEvent.getX(), false);
            return true;
        }
        return true;
    }

    public final void setBarColor(int i2) {
        this.barColor = i2;
    }

    public final void setOnSegmentChangeListener(@NotNull la9 l) {
        l.getClass();
        this.p = l;
    }

    public final void setPointColor(int i2) {
        this.pointColor = i2;
    }

    public final void setSegmentCount(int i2) {
        if (i2 < 1) {
            i2 = 1;
        }
        this.segmentCount = i2;
        requestLayout();
    }

    public final void setThumbColor(int i2) {
        this.thumbColor = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentSliderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentSliderView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SegmentSliderView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
