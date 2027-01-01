package com.google.android.material.slider;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.slider.BaseSlider;
import com.newleaf.app.android.victor.R;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bh9;
import defpackage.ce1;
import defpackage.d7b;
import defpackage.d9a;
import defpackage.dv9;
import defpackage.f94;
import defpackage.g96;
import defpackage.h0;
import defpackage.hf2;
import defpackage.ho;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.jfa;
import defpackage.jna;
import defpackage.jr0;
import defpackage.k53;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.ph6;
import defpackage.pq1;
import defpackage.q9a;
import defpackage.s60;
import defpackage.tv;
import defpackage.w34;
import defpackage.y02;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.zg0;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {
    public static final /* synthetic */ int u0 = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final int M;
    public float N;
    public MotionEvent O;
    public boolean P;
    public float Q;
    public float R;
    public ArrayList S;
    public int T;
    public int U;
    public float V;
    public float[] W;
    public final Paint a;
    public boolean a0;
    public final Paint b;
    public int b0;
    public final Paint c;
    public int c0;
    public final Paint d;
    public int d0;
    public final Paint e;
    public boolean e0;
    public final Paint f;
    public boolean f0;
    public final Paint g;
    public ColorStateList g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f1060h;
    public ColorStateList h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AccessibilityManager f1061i;
    public ColorStateList i0;
    public e j;
    public ColorStateList j0;
    public final int k;
    public ColorStateList k0;
    public final ArrayList l;
    public final Path l0;
    public final ArrayList m;
    public final RectF m0;
    public final ArrayList n;
    public final RectF n0;
    public boolean o;
    public final g96 o0;
    public ValueAnimator p;
    public Drawable p0;
    public ValueAnimator q;
    public List q0;
    public final int r;
    public float r0;
    public final int s;
    public int s0;
    public final int t;
    public final a t0;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class FullCornerDirection {
        public static final FullCornerDirection BOTH;
        public static final FullCornerDirection LEFT;
        public static final FullCornerDirection NONE;
        public static final FullCornerDirection RIGHT;
        public static final /* synthetic */ FullCornerDirection[] a;

        static {
            FullCornerDirection fullCornerDirection = new FullCornerDirection("BOTH", 0);
            BOTH = fullCornerDirection;
            FullCornerDirection fullCornerDirection2 = new FullCornerDirection("LEFT", 1);
            LEFT = fullCornerDirection2;
            FullCornerDirection fullCornerDirection3 = new FullCornerDirection("RIGHT", 2);
            RIGHT = fullCornerDirection3;
            FullCornerDirection fullCornerDirection4 = new FullCornerDirection("NONE", 3);
            NONE = fullCornerDirection4;
            a = new FullCornerDirection[]{fullCornerDirection, fullCornerDirection2, fullCornerDirection3, fullCornerDirection4};
        }

        public static FullCornerDirection valueOf(String str) {
            return (FullCornerDirection) Enum.valueOf(FullCornerDirection.class, str);
        }

        public static FullCornerDirection[] values() {
            return (FullCornerDirection[]) a.clone();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.material.slider.a] */
    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_MaterialComponents_Slider), attributeSet, i2);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = false;
        this.I = -1;
        this.J = -1;
        this.P = false;
        this.S = new ArrayList();
        this.T = -1;
        this.U = -1;
        this.V = 0.0f;
        this.a0 = true;
        this.e0 = false;
        this.l0 = new Path();
        this.m0 = new RectF();
        this.n0 = new RectF();
        g96 g96Var = new g96();
        this.o0 = g96Var;
        this.q0 = Collections.EMPTY_LIST;
        this.s0 = 0;
        this.t0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.a
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                int i3 = BaseSlider.u0;
                this.a.y();
            }
        };
        Context context2 = getContext();
        this.a = new Paint();
        this.b = new Paint();
        Paint paint = new Paint(1);
        this.c = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.e = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.g = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.z = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.s = dimensionPixelOffset;
        this.D = dimensionPixelOffset;
        this.t = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.u = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.w = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.x = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.M = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        jna.e(context2, attributeSet, i2, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = pe8.a0;
        jna.k(context2, attributeSet, iArr, i2, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, R.style.Widget_MaterialComponents_Slider);
        this.k = typedArrayObtainStyledAttributes.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
        this.Q = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.R = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.Q));
        this.V = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.y = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(9, (float) Math.ceil(f94.p(48, getContext()))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(24);
        int i3 = zHasValue ? 24 : 26;
        int i4 = zHasValue ? 24 : 25;
        ColorStateList colorStateListN = jr0.n(context2, typedArrayObtainStyledAttributes, i3);
        setTrackInactiveTintList(colorStateListN == null ? pq1.getColorStateList(context2, R.color.material_slider_inactive_track_color) : colorStateListN);
        ColorStateList colorStateListN2 = jr0.n(context2, typedArrayObtainStyledAttributes, i4);
        setTrackActiveTintList(colorStateListN2 == null ? pq1.getColorStateList(context2, R.color.material_slider_active_track_color) : colorStateListN2);
        g96Var.n(jr0.n(context2, typedArrayObtainStyledAttributes, 10));
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setThumbStrokeColor(jr0.n(context2, typedArrayObtainStyledAttributes, 14));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(15, 0.0f));
        ColorStateList colorStateListN3 = jr0.n(context2, typedArrayObtainStyledAttributes, 5);
        setHaloTintList(colorStateListN3 == null ? pq1.getColorStateList(context2, R.color.material_slider_halo_color) : colorStateListN3);
        this.a0 = typedArrayObtainStyledAttributes.getBoolean(23, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(18);
        int i5 = zHasValue2 ? 18 : 20;
        int i6 = zHasValue2 ? 18 : 19;
        ColorStateList colorStateListN4 = jr0.n(context2, typedArrayObtainStyledAttributes, i5);
        setTickInactiveTintList(colorStateListN4 == null ? pq1.getColorStateList(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListN4);
        ColorStateList colorStateListN5 = jr0.n(context2, typedArrayObtainStyledAttributes, i6);
        setTickActiveTintList(colorStateListN5 == null ? pq1.getColorStateList(context2, R.color.material_slider_active_tick_marks_color) : colorStateListN5);
        setThumbTrackGapSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0));
        setTrackStopIndicatorSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(29, 0));
        setTrackInsideCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(28, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0) * 2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(11, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(27, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(21, this.K / 2));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.K / 2));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(7, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        g96Var.r(2);
        this.r = ViewConfiguration.get(context2).getScaledTouchSlop();
        f fVar = new f(this);
        this.f1060h = fVar;
        d7b.o(this, fVar);
        this.f1061i = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final void A() {
        boolean z;
        int iMax = Math.max(this.z, Math.max(this.C + getPaddingBottom() + getPaddingTop(), getPaddingBottom() + getPaddingTop() + this.F));
        boolean z2 = true;
        if (iMax == this.A) {
            z = false;
        } else {
            this.A = iMax;
            z = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.E / 2) - this.t, 0), Math.max((this.C - this.u) / 2, 0)), Math.max(Math.max(this.b0 - this.v, 0), Math.max(this.c0 - this.w, 0))) + this.s;
        if (this.D == iMax2) {
            z2 = false;
        } else {
            this.D = iMax2;
            WeakHashMap weakHashMap = d7b.a;
            if (isLaidOut()) {
                this.d0 = Math.max(getWidth() - (this.D * 2), 0);
                m();
            }
        }
        if (z) {
            requestLayout();
        } else if (z2) {
            postInvalidate();
        }
    }

    public final void B() {
        if (this.f0) {
            float f = this.Q;
            float f2 = this.R;
            if (f >= f2) {
                zg0.q("valueFrom(", f, ") must be smaller than valueTo(", f2);
                return;
            }
            if (f2 <= f) {
                zg0.q("valueTo(", f2, ") must be greater than valueFrom(", f);
                return;
            }
            if (this.V > 0.0f && !C(f2)) {
                throw new IllegalStateException("The stepSize(" + this.V + ") must be 0, or a factor of the valueFrom(" + this.Q + ")-valueTo(" + this.R + ") range");
            }
            ArrayList arrayList = this.S;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Float f3 = (Float) obj;
                if (f3.floatValue() < this.Q || f3.floatValue() > this.R) {
                    throw new IllegalStateException("Slider value(" + f3 + ") must be greater or equal to valueFrom(" + this.Q + "), and lower or equal to valueTo(" + this.R + ")");
                }
                if (this.V > 0.0f && !C(f3.floatValue())) {
                    float f4 = this.Q;
                    float f5 = this.V;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f4 + ") plus a multiple of stepSize(" + f5 + ") when using stepSize(" + f5 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f6 = this.V;
            if (f6 > 0.0f && minSeparation > 0.0f) {
                if (this.s0 != 1) {
                    zg0.q("minSeparation(", minSeparation, ") cannot be set as a dimension when using stepSize(", f6);
                    return;
                }
                if (minSeparation < f6 || !j(minSeparation)) {
                    float f7 = this.V;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            if (this.V != 0.0f) {
                float f8 = this.R;
                int i3 = (((int) f8) > f8 ? 1 : (((int) f8) == f8 ? 0 : -1));
            }
            this.f0 = false;
        }
    }

    public final boolean C(float f) {
        return j(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.Q)), MathContext.DECIMAL64).doubleValue());
    }

    public final float D(float f) {
        return (p(f) * this.d0) + this.D;
    }

    public final void a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.E, this.F);
        } else {
            float fMax = Math.max(this.E, this.F) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i2 = this.A / 2;
        int i3 = this.B;
        return i2 + ((i3 == 1 || i3 == 3) ? ((jfa) this.l.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z) {
        int iT;
        TimeInterpolator timeInterpolatorU;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.q : this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iT = lb0.T(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorU = lb0.U(getContext(), R.attr.motionEasingEmphasizedInterpolator, ho.e);
        } else {
            iT = lb0.T(getContext(), R.attr.motionDurationShort3, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
            timeInterpolatorU = lb0.U(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, ho.c);
        }
        valueAnimatorOfFloat.setDuration(iT);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorU);
        valueAnimatorOfFloat.addUpdateListener(new b(this));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i2, int i3, float f, Drawable drawable) {
        canvas.save();
        canvas.translate((this.D + ((int) (p(f) * i2))) - (drawable.getBounds().width() / 2.0f), i3 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f1060h.n(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(i(this.k0));
        this.b.setColor(i(this.j0));
        this.e.setColor(i(this.i0));
        this.f.setColor(i(this.h0));
        this.g.setColor(i(this.j0));
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jfa jfaVar = (jfa) obj;
            if (jfaVar.isStateful()) {
                jfaVar.setState(getDrawableState());
            }
        }
        g96 g96Var = this.o0;
        if (g96Var.isStateful()) {
            g96Var.setState(getDrawableState());
        }
        int i3 = i(this.g0);
        Paint paint = this.d;
        paint.setColor(i3);
        paint.setAlpha(63);
    }

    public final void e() {
        if (!this.o) {
            this.o = true;
            ValueAnimator valueAnimatorC = c(true);
            this.p = valueAnimatorC;
            this.q = null;
            valueAnimatorC.start();
        }
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        for (int i2 = 0; i2 < this.S.size() && it.hasNext(); i2++) {
            if (i2 != this.U) {
                s((jfa) it.next(), ((Float) this.S.get(i2)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.S.size())));
        }
        s((jfa) it.next(), ((Float) this.S.get(this.U)).floatValue());
    }

    public final void f() {
        if (this.o) {
            this.o = false;
            ValueAnimator valueAnimatorC = c(false);
            this.q = valueAnimatorC;
            this.p = null;
            valueAnimatorC.addListener(new c(this));
            this.q.start();
        }
    }

    public final String g(float f) {
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f1060h.k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public int getThumbRadius() {
        return this.E / 2;
    }

    public float getValueFrom() {
        return this.Q;
    }

    public float getValueTo() {
        return this.R;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.S);
    }

    public final float[] h() {
        float fFloatValue = ((Float) this.S.get(0)).floatValue();
        float fFloatValue2 = ((Float) yz0.e(1, this.S)).floatValue();
        if (this.S.size() == 1) {
            fFloatValue = this.Q;
        }
        float fP = p(fFloatValue);
        float fP2 = p(fFloatValue2);
        return l() ? new float[]{fP2, fP} : new float[]{fP, fP2};
    }

    public final int i(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean j(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.V)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean k(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean l() {
        WeakHashMap weakHashMap = d7b.a;
        return getLayoutDirection() == 1;
    }

    public final void m() {
        if (this.V <= 0.0f) {
            return;
        }
        B();
        int iMin = Math.min((int) (((this.R - this.Q) / this.V) + 1.0f), (this.d0 / this.x) + 1);
        float[] fArr = this.W;
        if (fArr == null || fArr.length != iMin * 2) {
            this.W = new float[iMin * 2];
        }
        float f = this.d0 / (iMin - 1);
        for (int i2 = 0; i2 < iMin * 2; i2 += 2) {
            float[] fArr2 = this.W;
            fArr2[i2] = ((i2 / 2.0f) * f) + this.D;
            fArr2[i2 + 1] = b();
        }
    }

    public final boolean n(int i2) {
        int i3 = this.U;
        long j = ((long) i3) + ((long) i2);
        long size = this.S.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i4 = (int) j;
        this.U = i4;
        if (i4 == i3) {
            return false;
        }
        if (this.T != -1) {
            this.T = i4;
        }
        x();
        postInvalidate();
        return true;
    }

    public final void o(int i2) {
        if (l()) {
            i2 = i2 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i2;
        }
        n(i2);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.t0);
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jfa jfaVar = (jfa) obj;
            ViewGroup viewGroupQ = f94.q(this);
            if (viewGroupQ == null) {
                jfaVar.getClass();
            } else {
                jfaVar.getClass();
                int[] iArr = new int[2];
                viewGroupQ.getLocationOnScreen(iArr);
                jfaVar.K = iArr[0];
                viewGroupQ.getWindowVisibleDisplayFrame(jfaVar.D);
                viewGroupQ.addOnLayoutChangeListener(jfaVar.C);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        e eVar = this.j;
        if (eVar != null) {
            removeCallbacks(eVar);
        }
        int i2 = 0;
        this.o = false;
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jfa jfaVar = (jfa) obj;
            ViewGroup viewGroupQ = f94.q(this);
            ph6 ph6Var = viewGroupQ == null ? null : new ph6(viewGroupQ);
            if (ph6Var != null) {
                ((ViewOverlay) ph6Var.b).remove(jfaVar);
                ViewGroup viewGroupQ2 = f94.q(this);
                if (viewGroupQ2 == null) {
                    jfaVar.getClass();
                } else {
                    viewGroupQ2.removeOnLayoutChangeListener(jfaVar.C);
                }
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.t0);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        float f;
        BaseSlider<S, L, T> baseSlider = this;
        Canvas canvas2 = canvas;
        if (baseSlider.f0) {
            baseSlider.B();
            baseSlider.m();
        }
        super.onDraw(canvas);
        int iB = baseSlider.b();
        int i3 = 0;
        float fFloatValue = ((Float) baseSlider.S.get(0)).floatValue();
        float fFloatValue2 = ((Float) yz0.e(1, baseSlider.S)).floatValue();
        float f2 = baseSlider.R;
        RectF rectF = baseSlider.m0;
        float f3 = 2.0f;
        if (fFloatValue2 < f2 || (baseSlider.S.size() > 1 && fFloatValue > baseSlider.Q)) {
            int i4 = baseSlider.d0;
            float[] fArrH = baseSlider.h();
            int i5 = baseSlider.D;
            float f4 = i4;
            float f5 = (fArrH[1] * f4) + i5;
            float f6 = i5 + i4;
            Paint paint = baseSlider.a;
            if (f5 < f6) {
                int i6 = baseSlider.H;
                if (i6 > 0) {
                    float f7 = f5 + i6;
                    float f8 = iB;
                    float f9 = baseSlider.C / 2.0f;
                    rectF.set(f7, f8 - f9, i5 + i4 + f9, f9 + f8);
                    baseSlider.z(canvas2, paint, rectF, FullCornerDirection.RIGHT);
                } else {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    float f10 = iB;
                    canvas2.drawLine(f5, f10, baseSlider.D + i4, f10, paint);
                }
            }
            int i7 = baseSlider.D;
            float f11 = i7;
            float f12 = (fArrH[0] * f4) + f11;
            if (f12 > f11) {
                int i8 = baseSlider.H;
                if (i8 > 0) {
                    float f13 = baseSlider.C / 2.0f;
                    float f14 = iB;
                    rectF.set(i7 - f13, f14 - f13, f12 - i8, f13 + f14);
                    baseSlider.z(canvas2, paint, rectF, FullCornerDirection.LEFT);
                } else {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    float f15 = iB;
                    canvas2.drawLine(baseSlider.D, f15, f12, f15, paint);
                }
            }
        } else {
            f3 = 2.0f;
        }
        if (fFloatValue2 > baseSlider.Q) {
            int i9 = baseSlider.d0;
            float[] fArrH2 = baseSlider.h();
            float f16 = baseSlider.D;
            float f17 = i9;
            float fD = (fArrH2[1] * f17) + f16;
            float fD2 = (fArrH2[0] * f17) + f16;
            int i10 = baseSlider.H;
            Paint paint2 = baseSlider.b;
            if (i10 > 0) {
                FullCornerDirection fullCornerDirection = FullCornerDirection.NONE;
                if (baseSlider.S.size() == 1) {
                    fullCornerDirection = baseSlider.l() ? FullCornerDirection.RIGHT : FullCornerDirection.LEFT;
                }
                for (int i11 = 0; i11 < baseSlider.S.size(); i11++) {
                    if (baseSlider.S.size() > 1) {
                        if (i11 > 0) {
                            fD2 = baseSlider.D(((Float) baseSlider.S.get(i11 - 1)).floatValue());
                        }
                        fD = baseSlider.D(((Float) baseSlider.S.get(i11)).floatValue());
                        if (baseSlider.l()) {
                            fD = fD2;
                            fD2 = fD;
                        }
                    }
                    int i12 = d.a[fullCornerDirection.ordinal()];
                    if (i12 != 1) {
                        if (i12 == 2) {
                            fD2 -= baseSlider.C / f3;
                            f = baseSlider.H;
                        } else if (i12 == 3) {
                            fD2 += baseSlider.H;
                            fD = (baseSlider.C / f3) + fD;
                        }
                        if (fD2 >= fD) {
                            float f18 = iB;
                            float f19 = baseSlider.C / f3;
                            rectF.set(fD2, f18 - f19, fD, f19 + f18);
                            baseSlider.z(canvas2, paint2, rectF, fullCornerDirection);
                        }
                    } else {
                        f = baseSlider.H;
                        fD2 += f;
                    }
                    fD -= f;
                    if (fD2 >= fD) {
                        float f110 = iB;
                        float f111 = baseSlider.C / f3;
                        rectF.set(fD2, f110 - f111, fD, f111 + f110);
                        baseSlider.z(canvas2, paint2, rectF, fullCornerDirection);
                    }
                }
            } else {
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                float f20 = iB;
                canvas2.drawLine(fD2, f20, fD, f20, paint2);
            }
        }
        if (baseSlider.a0 && baseSlider.V > 0.0f) {
            float[] fArrH3 = baseSlider.h();
            int iCeil = (int) Math.ceil(((baseSlider.W.length / f3) - 1.0f) * fArrH3[0]);
            int iFloor = (int) Math.floor(((baseSlider.W.length / f3) - 1.0f) * fArrH3[1]);
            Paint paint3 = baseSlider.e;
            if (iCeil > 0) {
                canvas2.drawPoints(baseSlider.W, 0, iCeil * 2, paint3);
            }
            if (iCeil <= iFloor) {
                canvas2.drawPoints(baseSlider.W, iCeil * 2, ((iFloor - iCeil) + 1) * 2, baseSlider.f);
            }
            int i13 = (iFloor + 1) * 2;
            float[] fArr = baseSlider.W;
            if (i13 < fArr.length) {
                canvas2.drawPoints(fArr, i13, fArr.length - i13, paint3);
            }
        }
        if (baseSlider.K > 0) {
            int size = baseSlider.S.size();
            Paint paint4 = baseSlider.g;
            if (size >= 1) {
                float fFloatValue3 = ((Float) yz0.e(1, baseSlider.S)).floatValue();
                float f21 = baseSlider.R;
                if (fFloatValue3 < f21) {
                    canvas2.drawPoint(baseSlider.D(f21), iB, paint4);
                }
            }
            if (baseSlider.S.size() > 1) {
                float fFloatValue4 = ((Float) baseSlider.S.get(0)).floatValue();
                float f22 = baseSlider.Q;
                if (fFloatValue4 > f22) {
                    canvas2.drawPoint(baseSlider.D(f22), iB, paint4);
                }
            }
        }
        if ((baseSlider.P || baseSlider.isFocused()) && baseSlider.isEnabled()) {
            int i14 = baseSlider.d0;
            if (!(baseSlider.getBackground() instanceof RippleDrawable)) {
                int iP = (int) ((baseSlider.p(((Float) baseSlider.S.get(baseSlider.U)).floatValue()) * i14) + baseSlider.D);
                if (Build.VERSION.SDK_INT < 28) {
                    int i15 = baseSlider.G;
                    canvas2.clipRect(iP - i15, iB - i15, iP + i15, i15 + iB, Region.Op.UNION);
                }
                canvas2.drawCircle(iP, iB, baseSlider.G, baseSlider.d);
            }
        }
        baseSlider.y();
        int i16 = baseSlider.d0;
        while (i3 < baseSlider.S.size()) {
            float fFloatValue5 = ((Float) baseSlider.S.get(i3)).floatValue();
            Drawable drawable = baseSlider.p0;
            if (drawable != null) {
                i2 = iB;
                baseSlider.d(canvas2, i16, i2, fFloatValue5, drawable);
            } else {
                i2 = iB;
                if (i3 < baseSlider.q0.size()) {
                    baseSlider.d(canvas, i16, i2, fFloatValue5, (Drawable) baseSlider.q0.get(i3));
                } else {
                    if (!baseSlider.isEnabled()) {
                        canvas.drawCircle((baseSlider.p(fFloatValue5) * i16) + baseSlider.D, i2, baseSlider.getThumbRadius(), baseSlider.c);
                    }
                    baseSlider.d(canvas, i16, i2, fFloatValue5, baseSlider.o0);
                }
            }
            i3++;
            baseSlider = this;
            canvas2 = canvas;
            iB = i2;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        f fVar = this.f1060h;
        if (!z) {
            this.T = -1;
            fVar.k(this.U);
            return;
        }
        if (i2 == 1) {
            n(Integer.MAX_VALUE);
        } else if (i2 == 2) {
            n(Integer.MIN_VALUE);
        } else if (i2 == 17) {
            o(Integer.MAX_VALUE);
        } else if (i2 == 66) {
            o(Integer.MIN_VALUE);
        }
        fVar.z(this.U);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i2, keyEvent);
        }
        if (this.S.size() == 1) {
            this.T = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.T == -1) {
            if (i2 != 61) {
                if (i2 == 66) {
                    this.T = this.U;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i2 == 81) {
                    n(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i2 == 69) {
                    n(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i2 != 70) {
                    switch (i2) {
                        case 21:
                            o(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            o(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.T = this.U;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    n(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(n(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(n(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i2, keyEvent);
        }
        boolean zIsLongPress = this.e0 | keyEvent.isLongPress();
        this.e0 = zIsLongPress;
        float fRound = this.V;
        if (zIsLongPress) {
            if (fRound == 0.0f) {
                fRound = 1.0f;
            }
            float f = (this.R - this.Q) / fRound;
            if (f > 20.0f) {
                fRound *= Math.round(f / 20.0f);
            }
        } else if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if (i2 == 21) {
            if (!l()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i2 == 22) {
            if (l()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i2 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i2 == 70 || i2 == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (u(fValueOf.floatValue() + ((Float) this.S.get(this.T)).floatValue(), this.T)) {
                x();
                postInvalidate();
            }
            return true;
        }
        if (i2 != 23) {
            if (i2 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return n(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return n(-1);
                }
                return false;
            }
            if (i2 != 66) {
                return super.onKeyDown(i2, keyEvent);
            }
        }
        this.T = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        this.e0 = false;
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4 = this.A;
        int i5 = this.B;
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(i4 + ((i5 == 1 || i5 == 3) ? ((jfa) this.l.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.Q = sliderState.a;
        this.R = sliderState.b;
        t(sliderState.c);
        this.V = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.Q;
        sliderState.b = this.R;
        sliderState.c = new ArrayList(this.S);
        sliderState.d = this.V;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.d0 = Math.max(i2 - (this.D * 2), 0);
        m();
        x();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        Iterator it;
        int i2;
        float f;
        if (isEnabled()) {
            float x = motionEvent.getX();
            float f2 = (x - this.D) / this.d0;
            this.r0 = f2;
            float fMax = Math.max(0.0f, f2);
            this.r0 = fMax;
            this.r0 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i3 = this.r;
                if (actionMasked == 1) {
                    this.P = false;
                    motionEvent2 = this.O;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        f = i3;
                        if (Math.abs(this.O.getX() - motionEvent.getX()) <= f && Math.abs(this.O.getY() - motionEvent.getY()) <= f && r()) {
                            q();
                        }
                    }
                    if (this.T != -1) {
                        v();
                        x();
                        if (this.H > 0 && (i2 = this.I) != -1 && this.J != -1) {
                            setThumbWidth(i2);
                            setThumbTrackGapSize(this.J);
                        }
                        this.T = -1;
                        it = this.n.iterator();
                        if (it.hasNext()) {
                            throw dv9.e(it);
                        }
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.P) {
                        if (!k(motionEvent) || Math.abs(x - this.N) >= i3) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            q();
                        }
                    }
                    if (r()) {
                        this.P = true;
                        v();
                        x();
                        invalidate();
                    }
                } else if (actionMasked == 3) {
                    this.P = false;
                    motionEvent2 = this.O;
                    if (motionEvent2 != null) {
                        f = i3;
                        if (Math.abs(this.O.getX() - motionEvent.getX()) <= f) {
                            q();
                        }
                    }
                    if (this.T != -1) {
                        v();
                        x();
                        if (this.H > 0) {
                            setThumbWidth(i2);
                            setThumbTrackGapSize(this.J);
                        }
                        this.T = -1;
                        it = this.n.iterator();
                        if (it.hasNext()) {
                            throw dv9.e(it);
                        }
                    }
                    invalidate();
                }
            } else {
                this.N = x;
                if (!k(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (r()) {
                        requestFocus();
                        this.P = true;
                        v();
                        x();
                        int i4 = this.H;
                        if (i4 > 0) {
                            int i5 = this.E;
                            this.I = i5;
                            this.J = i4;
                            int iRound = Math.round(i5 * 0.5f);
                            int i6 = this.E - iRound;
                            setThumbWidth(iRound);
                            setThumbTrackGapSize(this.H - (i6 / 2));
                        }
                        invalidate();
                        q();
                    }
                }
            }
            setPressed(this.P);
            this.O = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            ViewGroup viewGroupQ = f94.q(this);
            ph6 ph6Var = viewGroupQ == null ? null : new ph6(viewGroupQ);
            if (ph6Var == null) {
                return;
            }
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((ViewOverlay) ph6Var.b).remove((jfa) obj);
            }
        }
    }

    public final float p(float f) {
        float f2 = this.Q;
        float f3 = (f - f2) / (this.R - f2);
        return l() ? 1.0f - f3 : f3;
    }

    public final void q() {
        Iterator it = this.n.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
    }

    public boolean r() {
        if (this.T != -1) {
            return true;
        }
        float f = this.r0;
        if (l()) {
            f = 1.0f - f;
        }
        float f2 = this.R;
        float f3 = this.Q;
        float fA = y02.a(f2, f3, f, f3);
        float fD = D(fA);
        this.T = 0;
        float fAbs = Math.abs(((Float) this.S.get(0)).floatValue() - fA);
        for (int i2 = 1; i2 < this.S.size(); i2++) {
            float fAbs2 = Math.abs(((Float) this.S.get(i2)).floatValue() - fA);
            float fD2 = D(((Float) this.S.get(i2)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z = !l() ? fD2 - fD >= 0.0f : fD2 - fD <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.T = i2;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fD2 - fD) < this.r) {
                        this.T = -1;
                        return false;
                    }
                    if (z) {
                        this.T = i2;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.T != -1;
    }

    public final void s(jfa jfaVar, float f) {
        String strG = g(f);
        if (!TextUtils.equals(jfaVar.y, strG)) {
            jfaVar.y = strG;
            jfaVar.B.e = true;
            jfaVar.invalidateSelf();
        }
        int iP = (this.D + ((int) (p(f) * this.d0))) - (jfaVar.getIntrinsicWidth() / 2);
        int iB = b() - ((this.F / 2) + this.M);
        jfaVar.setBounds(iP, iB - jfaVar.getIntrinsicHeight(), jfaVar.getIntrinsicWidth() + iP, iB);
        Rect rect = new Rect(jfaVar.getBounds());
        hf2.c(f94.q(this), this, rect);
        jfaVar.setBounds(rect);
        ViewGroup viewGroupQ = f94.q(this);
        ((ViewOverlay) (viewGroupQ == null ? null : new ph6(viewGroupQ)).b).add(jfaVar);
    }

    public void setActiveThumbIndex(int i2) {
        this.T = i2;
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        a(drawableNewDrawable);
        this.p0 = drawableNewDrawable;
        this.q0.clear();
        postInvalidate();
    }

    public void setCustomThumbDrawablesForValues(@NonNull Drawable... drawableArr) {
        this.p0 = null;
        this.q0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.q0;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i2) {
        if (i2 < 0 || i2 >= this.S.size()) {
            zg0.p("index out of range");
            return;
        }
        this.U = i2;
        this.f1060h.z(i2);
        postInvalidate();
    }

    public void setHaloRadius(int i2) {
        if (i2 == this.G) {
            return;
        }
        this.G = i2;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.G);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.g0)) {
            return;
        }
        this.g0 = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int i2 = i(colorStateList);
        Paint paint = this.d;
        paint.setColor(i2);
        paint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i2) {
        if (this.B != i2) {
            this.B = i2;
            requestLayout();
        }
    }

    public void setSeparationUnit(int i2) {
        this.s0 = i2;
        this.f0 = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.V != f) {
                this.V = f;
                this.f0 = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.Q + ")-valueTo(" + this.R + ") range");
    }

    public void setThumbElevation(float f) {
        this.o0.m(f);
    }

    public void setThumbHeight(int i2) {
        if (i2 == this.F) {
            return;
        }
        this.F = i2;
        this.o0.setBounds(0, 0, this.E, i2);
        Drawable drawable = this.p0;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        A();
    }

    public void setThumbRadius(int i2) {
        int i3 = i2 * 2;
        setThumbWidth(i3);
        setThumbHeight(i3);
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.o0.s(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeWidth(float f) {
        this.o0.t(f);
        postInvalidate();
    }

    public void setThumbTrackGapSize(int i2) {
        if (this.H == i2) {
            return;
        }
        this.H = i2;
        invalidate();
    }

    public void setThumbWidth(int i2) {
        if (i2 == this.E) {
            return;
        }
        this.E = i2;
        int i3 = 0;
        k53 k53Var = new k53(i3);
        k53 k53Var2 = new k53(i3);
        k53 k53Var3 = new k53(i3);
        k53 k53Var4 = new k53(i3);
        float f = this.E / 2.0f;
        f94 f94VarQ = lu0.q(0);
        h0 h0Var = new h0(f);
        h0 h0Var2 = new h0(f);
        h0 h0Var3 = new h0(f);
        h0 h0Var4 = new h0(f);
        bh9 bh9Var = new bh9();
        bh9Var.a = f94VarQ;
        bh9Var.b = f94VarQ;
        bh9Var.c = f94VarQ;
        bh9Var.d = f94VarQ;
        bh9Var.e = h0Var;
        bh9Var.f = h0Var2;
        bh9Var.g = h0Var3;
        bh9Var.f353h = h0Var4;
        bh9Var.f354i = k53Var;
        bh9Var.j = k53Var2;
        bh9Var.k = k53Var3;
        bh9Var.l = k53Var4;
        g96 g96Var = this.o0;
        g96Var.setShapeAppearanceModel(bh9Var);
        g96Var.setBounds(0, 0, this.E, this.F);
        Drawable drawable = this.p0;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        A();
    }

    public void setTickActiveRadius(int i2) {
        if (this.b0 != i2) {
            this.b0 = i2;
            this.f.setStrokeWidth(i2 * 2);
            A();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.h0)) {
            return;
        }
        this.h0 = colorStateList;
        this.f.setColor(i(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i2) {
        if (this.c0 != i2) {
            this.c0 = i2;
            this.e.setStrokeWidth(i2 * 2);
            A();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.i0)) {
            return;
        }
        this.i0 = colorStateList;
        this.e.setColor(i(colorStateList));
        invalidate();
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.j0)) {
            return;
        }
        this.j0 = colorStateList;
        this.b.setColor(i(colorStateList));
        this.g.setColor(i(this.j0));
        invalidate();
    }

    public void setTrackHeight(int i2) {
        if (this.C != i2) {
            this.C = i2;
            this.a.setStrokeWidth(i2);
            this.b.setStrokeWidth(this.C);
            A();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.k0)) {
            return;
        }
        this.k0 = colorStateList;
        this.a.setColor(i(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i2) {
        if (this.L == i2) {
            return;
        }
        this.L = i2;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i2) {
        if (this.K == i2) {
            return;
        }
        this.K = i2;
        this.g.setStrokeWidth(i2);
        invalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        t(arrayList);
    }

    public final void t(ArrayList arrayList) {
        ViewGroup viewGroupQ;
        int resourceId;
        if (arrayList.isEmpty()) {
            zg0.p("At least one value must be set");
            return;
        }
        Collections.sort(arrayList);
        if (this.S.size() == arrayList.size() && this.S.equals(arrayList)) {
            return;
        }
        this.S = arrayList;
        this.f0 = true;
        int i2 = 0;
        this.U = 0;
        x();
        ArrayList arrayList2 = this.l;
        if (arrayList2.size() > this.S.size()) {
            List<jfa> listSubList = arrayList2.subList(this.S.size(), arrayList2.size());
            for (jfa jfaVar : listSubList) {
                WeakHashMap weakHashMap = d7b.a;
                if (isAttachedToWindow()) {
                    ViewGroup viewGroupQ2 = f94.q(this);
                    ph6 ph6Var = viewGroupQ2 == null ? null : new ph6(viewGroupQ2);
                    if (ph6Var != null) {
                        ((ViewOverlay) ph6Var.b).remove(jfaVar);
                        ViewGroup viewGroupQ3 = f94.q(this);
                        if (viewGroupQ3 == null) {
                            jfaVar.getClass();
                        } else {
                            viewGroupQ3.removeOnLayoutChangeListener(jfaVar.C);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.S.size()) {
            Context context = getContext();
            int i3 = this.k;
            jfa jfaVar2 = new jfa(context, i3);
            TypedArray typedArrayL = jna.L(jfaVar2.z, null, pe8.j0, 0, i3, new int[0]);
            Context context2 = jfaVar2.z;
            jfaVar2.J = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            boolean z = typedArrayL.getBoolean(8, true);
            jfaVar2.I = z;
            if (z) {
                s60 s60VarG = jfaVar2.a.a.g();
                s60VarG.k = jfaVar2.y();
                jfaVar2.setShapeAppearanceModel(s60VarG.b());
            } else {
                jfaVar2.J = 0;
            }
            CharSequence text = typedArrayL.getText(6);
            boolean zEquals = TextUtils.equals(jfaVar2.y, text);
            q9a q9aVar = jfaVar2.B;
            if (!zEquals) {
                jfaVar2.y = text;
                q9aVar.e = true;
                jfaVar2.invalidateSelf();
            }
            d9a d9aVar = (!typedArrayL.hasValue(0) || (resourceId = typedArrayL.getResourceId(0, 0)) == 0) ? null : new d9a(context2, resourceId);
            if (d9aVar != null && typedArrayL.hasValue(1)) {
                d9aVar.j = jr0.n(context2, typedArrayL, 1);
            }
            q9aVar.c(d9aVar, context2);
            TypedValue typedValueC0 = tv.c0(context2, R.attr.colorOnBackground, jfa.class.getCanonicalName());
            int i4 = typedValueC0.resourceId;
            int color = i4 != 0 ? pq1.getColor(context2, i4) : typedValueC0.data;
            TypedValue typedValueC1 = tv.c0(context2, android.R.attr.colorBackground, jfa.class.getCanonicalName());
            int i5 = typedValueC1.resourceId;
            jfaVar2.n(ColorStateList.valueOf(typedArrayL.getColor(7, ce1.c(ce1.e(color, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA), ce1.e(i5 != 0 ? pq1.getColor(context2, i5) : typedValueC1.data, 229)))));
            TypedValue typedValueC2 = tv.c0(context2, R.attr.colorSurface, jfa.class.getCanonicalName());
            int i6 = typedValueC2.resourceId;
            jfaVar2.s(ColorStateList.valueOf(i6 != 0 ? pq1.getColor(context2, i6) : typedValueC2.data));
            jfaVar2.E = typedArrayL.getDimensionPixelSize(2, 0);
            jfaVar2.F = typedArrayL.getDimensionPixelSize(4, 0);
            jfaVar2.G = typedArrayL.getDimensionPixelSize(5, 0);
            jfaVar2.H = typedArrayL.getDimensionPixelSize(3, 0);
            typedArrayL.recycle();
            arrayList2.add(jfaVar2);
            WeakHashMap weakHashMap2 = d7b.a;
            if (isAttachedToWindow() && (viewGroupQ = f94.q(this)) != null) {
                int[] iArr = new int[2];
                viewGroupQ.getLocationOnScreen(iArr);
                jfaVar2.K = iArr[0];
                viewGroupQ.getWindowVisibleDisplayFrame(jfaVar2.D);
                viewGroupQ.addOnLayoutChangeListener(jfaVar2.C);
            }
        }
        int i7 = arrayList2.size() == 1 ? 0 : 1;
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            ((jfa) obj).t(i7);
        }
        ArrayList arrayList3 = this.m;
        int size2 = arrayList3.size();
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            if (obj2 != null) {
                j2b.c();
                return;
            }
            Iterator it = this.S.iterator();
            if (it.hasNext()) {
                ((Float) it.next()).getClass();
                throw null;
            }
        }
        postInvalidate();
    }

    public final boolean u(float f, int i2) {
        this.U = i2;
        if (Math.abs(f - ((Float) this.S.get(i2)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.s0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f2 = (minSeparation - this.D) / this.d0;
                float f3 = this.Q;
                minSeparation = y02.a(f3, this.R, f2, f3);
            }
        }
        if (l()) {
            minSeparation = -minSeparation;
        }
        int i3 = i2 + 1;
        int i4 = i2 - 1;
        this.S.set(i2, Float.valueOf(w34.n(f, i4 < 0 ? this.Q : minSeparation + ((Float) this.S.get(i4)).floatValue(), i3 >= this.S.size() ? this.R : ((Float) this.S.get(i3)).floatValue() - minSeparation)));
        Iterator it = this.m.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                j2b.c();
                return false;
            }
            ((Float) this.S.get(i2)).getClass();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f1061i;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            e eVar = this.j;
            if (eVar == null) {
                this.j = new e(this);
            } else {
                removeCallbacks(eVar);
            }
            e eVar2 = this.j;
            eVar2.a = i2;
            postDelayed(eVar2, 200L);
        }
        return true;
    }

    public final void v() {
        double dRound;
        float f = this.r0;
        float f2 = this.V;
        if (f2 > 0.0f) {
            int i2 = (int) ((this.R - this.Q) / f2);
            dRound = ((double) Math.round(f * i2)) / ((double) i2);
        } else {
            dRound = f;
        }
        if (l()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.R;
        float f4 = this.Q;
        u((float) ((dRound * ((double) (f3 - f4))) + ((double) f4)), this.T);
    }

    public final void w(int i2, Rect rect) {
        int iP = this.D + ((int) (p(getValues().get(i2).floatValue()) * this.d0));
        int iB = b();
        int iMax = Math.max(this.E / 2, this.y / 2);
        int iMax2 = Math.max(this.F / 2, this.y / 2);
        rect.set(iP - iMax, iB - iMax2, iP + iMax, iB + iMax2);
    }

    public final void x() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iP = (int) ((p(((Float) this.S.get(this.U)).floatValue()) * this.d0) + this.D);
            int iB = b();
            int i2 = this.G;
            n03.f(background, iP - i2, iB - i2, iP + i2, iB + i2);
        }
    }

    public final void y() {
        int i2 = this.B;
        if (i2 == 0 || i2 == 1) {
            if (this.T == -1 || !isEnabled()) {
                f();
                return;
            } else {
                e();
                return;
            }
        }
        if (i2 == 2) {
            f();
            return;
        }
        if (i2 != 3) {
            ho3.f(this.B, "Unexpected labelBehavior: ");
            return;
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            f94.q(this).getHitRect(rect);
            if (getLocalVisibleRect(rect)) {
                e();
                return;
            }
        }
        f();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    public final void z(Canvas canvas, Paint paint, RectF rectF, FullCornerDirection fullCornerDirection) {
        int i2;
        Path path;
        float fMax;
        int i3;
        RectF rectF2;
        int i4 = this.C;
        float f = i4 / 2.0f;
        float f2 = i4 / 2.0f;
        int[] iArr = d.a;
        int i5 = iArr[fullCornerDirection.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
                i2 = this.L;
            } else if (i5 == 3) {
                f = this.L;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            path = this.l0;
            path.reset();
            if (rectF.width() >= f + f2) {
                path.addRoundRect(rectF, new float[]{f, f, f2, f2, f2, f2, f, f}, Path.Direction.CW);
                canvas.drawPath(path, paint);
                return;
            }
            float fMin = Math.min(f, f2);
            fMax = Math.max(f, f2);
            canvas.save();
            path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(path);
            i3 = iArr[fullCornerDirection.ordinal()];
            rectF2 = this.n0;
            if (i3 != 2) {
                float f3 = rectF.left;
                rectF2.set(f3, rectF.top, (2.0f * fMax) + f3, rectF.bottom);
            } else if (i3 != 3) {
                rectF2.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                float f4 = rectF.right;
                rectF2.set(f4 - (2.0f * fMax), rectF.top, f4, rectF.bottom);
            }
            canvas.drawRoundRect(rectF2, fMax, fMax, paint);
            canvas.restore();
        }
        i2 = this.L;
        f = i2;
        f2 = i2;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        path = this.l0;
        path.reset();
        if (rectF.width() >= f + f2) {
            path.addRoundRect(rectF, new float[]{f, f, f2, f2, f2, f2, f, f}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        float fMin2 = Math.min(f, f2);
        fMax = Math.max(f, f2);
        canvas.save();
        path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(path);
        i3 = iArr[fullCornerDirection.ordinal()];
        rectF2 = this.n0;
        if (i3 != 2) {
            float f5 = rectF.left;
            rectF2.set(f5, rectF.top, (2.0f * fMax) + f5, rectF.bottom);
        } else if (i3 != 3) {
            rectF2.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            float f6 = rectF.right;
            rectF2.set(f6 - (2.0f * fMax), rectF.top, f6, rectF.bottom);
        }
        canvas.drawRoundRect(rectF2, fMax, fMax, paint);
        canvas.restore();
    }

    public void setValues(@NonNull List<Float> list) {
        t(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(@NonNull int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            drawableArr[i2] = getResources().getDrawable(iArr[i2]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new g();
        public float a;
        public float b;
        public ArrayList c;
        public float d;
        public boolean e;

        private SliderState(@NonNull Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.e = parcel.createBooleanArray()[0];
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }

        public /* synthetic */ SliderState(int i2, Parcel parcel) {
            this(parcel);
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }
}
