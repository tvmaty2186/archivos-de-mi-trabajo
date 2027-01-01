package com.google.android.material.timepicker;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.d7b;
import defpackage.f94;
import defpackage.ho;
import defpackage.lb0;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.sa2;
import defpackage.ua1;
import defpackage.va1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class ClockHandView extends View {
    public static final /* synthetic */ int v = 0;
    public final int a;
    public final TimeInterpolator b;
    public final ValueAnimator c;
    public boolean d;
    public float e;
    public float f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1076i;
    public final ArrayList j;
    public final int k;
    public final float l;
    public final Paint m;
    public final RectF n;
    public final int o;
    public float p;
    public boolean q;
    public g r;
    public double s;
    public int t;
    public int u;

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = new ValueAnimator();
        this.j = new ArrayList();
        Paint paint = new Paint();
        this.m = paint;
        this.n = new RectF();
        this.u = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.n, i2, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.a = lb0.T(context, R.attr.motionDurationLong2, 200);
        this.b = lb0.U(context, R.attr.motionEasingEmphasizedInterpolator, ho.b);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.o = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.l = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.f1075h = ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = d7b.a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i2 = degrees + 90;
        return i2 < 0 ? degrees + 450 : i2;
    }

    public final void b(float f, boolean z) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            c(f, false);
            return;
        }
        float f2 = this.p;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        valueAnimator.setFloatValues(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        valueAnimator.setDuration(this.a);
        valueAnimator.setInterpolator(this.b);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i2 = ClockHandView.v;
                this.a.c(((Float) valueAnimator2.getAnimatedValue()).floatValue(), true);
            }
        });
        valueAnimator.addListener(new ua1());
        valueAnimator.start();
    }

    public final void c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.p = f2;
        this.s = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i2 = this.u;
        int iRound = this.t;
        if (i2 == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f3 = width;
        float f4 = iRound;
        float fCos = (((float) Math.cos(this.s)) * f4) + f3;
        float fSin = (f4 * ((float) Math.sin(this.s))) + height;
        float f5 = this.k;
        this.n.set(fCos - f5, fSin - f5, fCos + f5, fSin + f5);
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((va1) obj).c(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i2 = this.u;
        int iRound = this.t;
        if (i2 == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f = width;
        float f2 = iRound;
        float fCos = (((float) Math.cos(this.s)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.s))) + f3;
        Paint paint = this.m;
        paint.setStrokeWidth(0.0f);
        int i3 = this.k;
        canvas.drawCircle(fCos, fSin, i3, paint);
        double dSin = Math.sin(this.s);
        double d = iRound - i3;
        paint.setStrokeWidth(this.o);
        canvas.drawLine(f, f3, width + ((int) (Math.cos(this.s) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.l, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.c.isRunning()) {
            return;
        }
        b(this.p, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        g gVar;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i2 = (int) (x - this.e);
                int i3 = (int) (y - this.f);
                this.g = (i3 * i3) + (i2 * i2) > this.f1075h;
                z3 = this.q;
                z2 = actionMasked == 1;
                if (this.f1076i) {
                    this.u = sa2.o((float) (getWidth() / 2), (float) (getHeight() / 2), x, y) > ((float) Math.round(((float) this.t) * 0.66f)) + f94.p(12, getContext()) ? 1 : 2;
                }
                z = false;
            } else {
                z2 = false;
                z = false;
                z3 = false;
            }
        } else {
            this.e = x;
            this.f = y;
            this.g = true;
            this.q = false;
            z = true;
            z2 = false;
            z3 = false;
        }
        boolean z5 = this.q;
        float fA = a(x, y);
        boolean z6 = this.p != fA;
        if (z && z6) {
            z4 = true;
        } else if (z6 || z3) {
            b(fA, z2 && this.d);
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z7 = z4 | z5;
        this.q = z7;
        if (z7 && z2 && (gVar = this.r) != null) {
            TimeModel timeModel = gVar.b;
            TimePickerView timePickerView = gVar.a;
            float fA2 = a(x, y);
            boolean z8 = this.g;
            gVar.e = true;
            int i4 = timeModel.c;
            int i5 = timeModel.b;
            if (timeModel.d == 10) {
                timePickerView.u.b(gVar.d, false);
                AccessibilityManager accessibilityManager = (AccessibilityManager) pq1.getSystemService(timePickerView.getContext(), AccessibilityManager.class);
                if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                    gVar.a(12, true);
                }
            } else {
                int iRound = Math.round(fA2);
                if (!z8) {
                    timeModel.setMinute(((iRound + 15) / 30) * 5);
                    gVar.c = timeModel.c * 6;
                }
                timePickerView.u.b(gVar.c, z8);
            }
            gVar.e = false;
            gVar.b();
            if (timeModel.c != i4 || timeModel.b != i5) {
                timePickerView.performHapticFeedback(4);
            }
        }
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
