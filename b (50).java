package io.bidmachine.rendering.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import defpackage.fra;
import defpackage.i5c;
import defpackage.jx;
import defpackage.k4c;
import defpackage.m3c;
import defpackage.o0c;
import defpackage.q0c;
import defpackage.x20;
import defpackage.yna;
import io.bidmachine.rendering.model.FontStyleType;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b extends View implements k4c {
    public static final /* synthetic */ int r = 0;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final long d;
    public final RectF e;
    public final RectF f;
    public final o0c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f3264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3265i;
    public q0c j;
    public m3c k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public final byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setColor(i5c.c);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.a = paint;
        Paint paint2 = new Paint(1);
        int i2 = i5c.b;
        paint2.setColor(i2);
        paint2.setStyle(Paint.Style.STROKE);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(i2);
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        this.c = paint3;
        this.d = 16L;
        this.e = new RectF();
        this.f = new RectF();
        this.g = new o0c();
        this.f3264h = new AtomicBoolean(false);
        this.f3265i = new AtomicBoolean(false);
        this.o = 100.0f;
        this.q = (byte) -1;
        setLayerType(1, null);
        this.l = x20.j(context, 54.0f);
        this.m = x20.j(context, 54.0f);
        float fJ = x20.j(context, 3.0f);
        this.n = fJ;
        paint2.setStrokeWidth(fJ);
        b();
    }

    @Override // defpackage.k4c
    public final void a(jx jxVar) {
        jxVar.getClass();
        FontStyleType fontStyleType = jxVar.f;
        if (fontStyleType != null) {
            this.c.setTypeface(Typeface.create(Typeface.DEFAULT, fontStyleType.getTypeface()));
        }
        Integer num = jxVar.j;
        if (num != null) {
            this.a.setColor(num.intValue());
        }
        Context context = getContext();
        context.getClass();
        Float f = jxVar.f3440h;
        Integer numValueOf = f != null ? Integer.valueOf(x20.j(context, f.floatValue())) : null;
        Paint paint = this.b;
        if (numValueOf != null) {
            float fIntValue = numValueOf.intValue();
            this.n = fIntValue;
            paint.setStrokeWidth(fIntValue);
        }
        Integer num2 = jxVar.f3441i;
        if (num2 != null) {
            paint.setColor(num2.intValue());
        }
        b();
    }

    public final void b() {
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float width = (getWidth() - iMin) / 2.0f;
        float height = (getHeight() - iMin) / 2.0f;
        float f = iMin;
        RectF rectF = this.e;
        rectF.set(width, height, width + f, f + height);
        this.l = rectF.centerX();
        this.m = rectF.centerY();
        float f2 = this.n / 2.0f;
        this.f.set(rectF.left + f2, rectF.top + f2, rectF.right - f2, rectF.bottom - f2);
        rectF.getClass();
        this.c.setTextSize((rectF.width() - (this.n * 2.0f)) * 0.70710677f * 0.9f);
    }

    public final void c() {
        this.g.a = false;
        m3c m3cVar = this.k;
        if (m3cVar != null) {
            yna ynaVar = fra.a;
            ynaVar.getClass();
            ynaVar.c(m3cVar, true);
        }
        this.k = null;
    }

    public final void d() {
        c();
        if (this.f3265i.get() && !this.f3264h.get()) {
            o0c o0cVar = this.g;
            o0cVar.a = true;
            o0cVar.d = SystemClock.elapsedRealtime();
            m3c m3cVar = new m3c(this, 24);
            this.k = m3cVar;
            fra.a.a(m3cVar, this.d);
        }
    }

    @NotNull
    public final Paint getBackgroundArcPaint$bidmachine_android_sdk_bb_3_8_0() {
        return this.a;
    }

    @Nullable
    public final q0c getListener() {
        return this.j;
    }

    @NotNull
    public final Paint getMainArcPaint$bidmachine_android_sdk_bb_3_8_0() {
        return this.b;
    }

    @NotNull
    public final Paint getTextPaint$bidmachine_android_sdk_bb_3_8_0() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0 || this.p == 0) {
            return;
        }
        float f = (360.0f - ((this.o * 360.0f) * 0.01f)) * this.q;
        canvas.drawArc(this.e, 0.0f, 360.0f, false, this.a);
        canvas.drawArc(this.f, 270.0f, f, false, this.b);
        String strValueOf = String.valueOf(this.p);
        float f2 = this.l;
        float f3 = this.m;
        Paint paint = this.c;
        canvas.drawText(strValueOf, f2, f3 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b();
    }

    public final void setDurationMs(long j) {
        o0c o0cVar = this.g;
        o0cVar.b = j;
        o0cVar.c = 0L;
        o0cVar.d = SystemClock.elapsedRealtime();
    }

    public final void setListener(@Nullable q0c q0cVar) {
        this.j = q0cVar;
    }
}
