package com.crazymaple.reelshort.novel.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.applovin.sdk.AppLovinMediationProvider;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import defpackage.goa;
import defpackage.jg8;
import defpackage.nba;
import defpackage.re8;
import defpackage.si5;
import defpackage.x34;
import defpackage.z69;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0011R*\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0011R*\u0010!\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0011R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/crazymaple/reelshort/novel/widget/FullCustomSlider;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lx34;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnProgressChangeListener", "(Lx34;)V", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "setProgressBarColor", "a", "I", "getMin", "()I", "setMin", "min", "value", "b", "getMax", "setMax", AppLovinMediationProvider.MAX, "c", "getProgress", "setProgress", "progress", "Landroid/graphics/Path;", "o", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FullCustomSlider extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int min;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int max;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int progress;
    public x34 d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f829i;
    public final Paint j;
    public final RectF k;
    public final RectF l;
    public final float[] m;
    public final float[] n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Path path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullCustomSlider(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.max = 100;
        this.e = context.getColor(R.color.tag_quaternary_normal);
        this.f = context.getColor(R.color.button_white_fixed_normal);
        int iE = goa.e(32.0f);
        this.g = iE;
        float fE = (iE - goa.e(4.0f)) / 2.0f;
        this.f828h = fE;
        Paint paint = new Paint(1);
        paint.setColor(this.e);
        this.f829i = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(this.f);
        this.j = paint2;
        this.k = new RectF();
        RectF rectF = new RectF();
        this.l = rectF;
        float[] fArr = {fE, fE, 0.0f, 0.0f, 0.0f, 0.0f, fE, fE};
        this.m = fArr;
        this.n = new float[]{0.0f, 0.0f, fE, fE, fE, fE, 0.0f, 0.0f};
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        this.path = path;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.j);
            typedArrayObtainStyledAttributes.getClass();
            this.e = typedArrayObtainStyledAttributes.getColor(3, this.e);
            this.f = typedArrayObtainStyledAttributes.getColor(2, this.f);
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, iE);
            this.g = dimension;
            this.f828h = typedArrayObtainStyledAttributes.getDimension(1, (dimension - goa.e(4.0f)) / 2.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(float f) {
        float paddingLeft = getPaddingLeft();
        float width = getWidth() - getPaddingRight();
        float fC = jg8.c(f, paddingLeft, width);
        float f2 = (getLayoutDirection() == 1 ? width - fC : fC - paddingLeft) / (width - paddingLeft);
        int i2 = this.min;
        int i3 = (int) ((f2 * (this.max - i2)) + i2);
        if (i3 != this.progress) {
            setProgress(i3);
            x34 x34Var = this.d;
            if (x34Var != null) {
                int i4 = this.progress;
                FragmentActivity activity = ((ReadSettingDialog) ((si5) x34Var).b).getActivity();
                if (activity != null) {
                    boolean z = z69.a;
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.screenBrightness = i4 / 100.0f;
                    window.setAttributes(attributes);
                }
            }
        }
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    @NotNull
    public final Path getPath() {
        return this.path;
    }

    public final int getProgress() {
        return this.progress;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069 A[PHI: r4
      0x0069: PHI (r4v17 float) = (r4v12 float), (r4v19 float) binds: [B:18:0x0078, B:12:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        canvas.getClass();
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float paddingLeft = getPaddingLeft();
        float width = getWidth() - getPaddingRight();
        int i2 = this.g;
        float f3 = i2 / 2;
        RectF rectF = this.k;
        rectF.set(paddingLeft, height - f3, width, f3 + height);
        float f4 = i2 / 2.0f;
        canvas.drawRoundRect(rectF, f4, f4, this.f829i);
        float fE = paddingLeft + goa.e(2.0f);
        float fE2 = width - goa.e(2.0f);
        float f5 = fE2 - fE;
        int i3 = this.progress;
        int i4 = this.min;
        float f6 = (i3 - i4) / (this.max - i4);
        boolean z = getLayoutDirection() == 1;
        float f7 = this.f828h;
        if (z) {
            f = fE2 - (f5 * f6);
            float f8 = fE2 - f7;
            if (f > f8) {
                f = f8;
            }
            f2 = fE + f7;
            if (f < f2) {
                f = f2;
            }
        } else {
            f = (f5 * f6) + fE;
            float f9 = fE + f7;
            if (f < f9) {
                f = f9;
            }
            f2 = fE2 - f7;
            if (f > f2) {
                f = f2;
            }
        }
        int i5 = this.progress;
        int i6 = this.min;
        Paint paint = this.j;
        if (i5 > i6) {
            int layoutDirection = getLayoutDirection();
            RectF rectF2 = this.l;
            if (layoutDirection == 1) {
                rectF2.set(f, height - f7, fE2, height + f7);
            } else {
                rectF2.set(fE, height - f7, f, height + f7);
            }
            Path path = this.path;
            path.reset();
            if (getLayoutDirection() == 1) {
                path.addRoundRect(rectF2, this.n, Path.Direction.CW);
            } else {
                path.addRoundRect(rectF2, this.m, Path.Direction.CW);
            }
            canvas.drawPath(path, paint);
        }
        canvas.drawCircle(f, height, f7, paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            a(motionEvent.getX());
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                a(motionEvent.getX());
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        if (this.d != null) {
            List list = nba.a;
            nba.g(getProgress());
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.e = color;
        this.f829i.setColor(color);
        invalidate();
    }

    public final void setMax(int i2) {
        this.max = Math.max(i2, this.min + 1);
    }

    public final void setMin(int i2) {
        this.min = i2;
    }

    public final void setOnProgressChangeListener(@Nullable x34 listener) {
        this.d = listener;
    }

    public final void setProgress(int i2) {
        int iD = jg8.d(i2, this.min, this.max);
        if (this.progress != iD) {
            this.progress = iD;
            invalidate();
            x34 x34Var = this.d;
            if (x34Var != null) {
                int i3 = this.progress;
                FragmentActivity activity = ((ReadSettingDialog) ((si5) x34Var).b).getActivity();
                if (activity != null) {
                    boolean z = z69.a;
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.screenBrightness = i3 / 100.0f;
                    window.setAttributes(attributes);
                }
            }
        }
    }

    public final void setProgressBarColor(int color) {
        this.f = color;
        this.j.setColor(color);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullCustomSlider(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullCustomSlider(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FullCustomSlider(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
