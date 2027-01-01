package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.cd1;
import defpackage.cx8;
import defpackage.dd1;
import defpackage.ds5;
import defpackage.e05;
import defpackage.e7a;
import defpackage.f7a;
import defpackage.g7a;
import defpackage.gi5;
import defpackage.goa;
import defpackage.it8;
import defpackage.jg8;
import defpackage.lz;
import defpackage.m96;
import defpackage.nz;
import defpackage.pq1;
import defpackage.px8;
import defpackage.qn3;
import defpackage.qr5;
import defpackage.re8;
import defpackage.ue9;
import defpackage.xz8;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002'(B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0013J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0013J\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020!¢\u0006\u0004\b&\u0010$¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/view/TagMarqueeRowsView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "rows", "", "setRows", "(Ljava/util/List;)V", "", "textSizePx", "setTagTextSizePx", "(F)V", "textColor", "setTagTextColor", "(I)V", "tagBackgroundColor", "setTagBackgroundColorInt", "tagCornerRadius", "setTagCornerRadiusPx", "startGap", "setStartGapPx", "", "duration", "setAnimationDuration", "(J)V", "", "autoPlay", "setAutoPlay", "(Z)V", "disable", "setDisableAnimationForLowDevice", "e7a", "f7a", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TagMarqueeRowsView extends View {
    public static final /* synthetic */ int I = 0;
    public ds5 A;
    public final RectF B;
    public final Paint.FontMetrics C;
    public final Lazy D;
    public final Paint E;
    public final Paint F;
    public final g7a G;
    public final gi5 H;
    public final float[] a;
    public final float[] b;
    public float c;
    public int d;
    public int e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2401i;
    public float j;
    public float k;
    public float l;
    public float m;
    public long n;
    public boolean o;
    public boolean p;
    public int q;
    public Typeface r;
    public List s;
    public float[] t;
    public float[] u;
    public boolean v;
    public float w;
    public float x;
    public long y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagMarqueeRowsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new float[]{0.0f, goa.g(74.0f), goa.g(132.0f)};
        this.b = new float[]{1.0f, 0.64f, 1.0f};
        this.c = goa.g(12.0f);
        this.d = pq1.getColor(context, R.color.texticon_tertiary);
        this.e = pq1.getColor(context, R.color.tag_quaternary_normal);
        this.f = goa.g(4.0f);
        this.g = goa.g(12.0f);
        this.f2400h = goa.g(5.0f);
        this.f2401i = goa.g(12.0f);
        this.j = goa.g(5.0f);
        this.l = goa.g(8.0f);
        this.m = goa.g(8.0f);
        this.n = 6000L;
        this.o = true;
        this.p = true;
        this.s = EmptyList.INSTANCE;
        this.t = new float[0];
        this.u = new float[0];
        this.B = new RectF();
        this.C = new Paint.FontMetrics();
        this.D = kotlin.a.b(new ue9(29));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.E = paint;
        Paint paint2 = new Paint(1);
        paint2.setTextAlign(Paint.Align.CENTER);
        this.F = paint2;
        this.G = new g7a(0, this);
        this.H = new gi5(this, 26);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.w, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(13, 0);
            if (resourceId != 0) {
                b(resourceId);
            }
            this.q = l(typedArrayObtainStyledAttributes.getInt(16, this.q));
            this.c = typedArrayObtainStyledAttributes.getDimension(15, this.c);
            this.d = typedArrayObtainStyledAttributes.getColor(14, this.d);
            this.e = typedArrayObtainStyledAttributes.getColor(4, this.e);
            this.f = typedArrayObtainStyledAttributes.getDimension(5, this.f);
            float dimension = typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
            if (dimension >= 0.0f) {
                this.g = dimension;
                this.f2400h = dimension;
                this.f2401i = dimension;
                this.j = dimension;
            }
            this.g = typedArrayObtainStyledAttributes.getDimension(9, this.g);
            this.f2400h = typedArrayObtainStyledAttributes.getDimension(11, this.f2400h);
            this.f2401i = typedArrayObtainStyledAttributes.getDimension(10, this.f2401i);
            this.j = typedArrayObtainStyledAttributes.getDimension(8, this.j);
            this.k = typedArrayObtainStyledAttributes.getDimension(3, this.k);
            this.l = typedArrayObtainStyledAttributes.getDimension(6, this.l);
            this.m = typedArrayObtainStyledAttributes.getDimension(12, this.m);
            long j = typedArrayObtainStyledAttributes.getInt(0, (int) this.n);
            this.n = j < 1 ? 1L : j;
            this.o = typedArrayObtainStyledAttributes.getBoolean(1, this.o);
            this.p = typedArrayObtainStyledAttributes.getBoolean(2, this.p);
            m();
            typedArrayObtainStyledAttributes.recycle();
            a();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static int h(float f, float f2, e7a e7aVar) {
        float f3 = e7aVar.b;
        if (f3 <= 0.0f || Math.abs(f3) > Float.MAX_VALUE) {
            return 1;
        }
        float f4 = f2 - f;
        float f5 = f4 >= 0.0f ? f4 : 0.0f;
        if (Math.abs(f5) > Float.MAX_VALUE) {
            return 1;
        }
        float fCeil = (float) Math.ceil(f5 / e7aVar.b);
        Float fValueOf = Float.valueOf(fCeil);
        if (Math.abs(fCeil) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return (int) jg8.c(fValueOf.floatValue() + 2.0f, 1.0f, 64.0f);
        }
        return 64;
    }

    public static float k(float f) {
        Float fValueOf = Float.valueOf(f);
        if (Math.abs(f) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            if (fFloatValue >= 0.0f) {
                return fFloatValue;
            }
        }
        return 0.0f;
    }

    public static int l(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0 || i2 >= 4) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void a() {
        Typeface typefaceCreate;
        this.E.setColor(this.e);
        int i2 = this.d;
        Paint paint = this.F;
        paint.setColor(i2);
        paint.setTextSize(this.c);
        Typeface typeface = this.r;
        int iL = l(this.q);
        if (typeface == null) {
            try {
                typeface = Typeface.DEFAULT;
            } catch (Exception unused) {
                typefaceCreate = Typeface.DEFAULT;
                typefaceCreate.getClass();
            }
        }
        typefaceCreate = Typeface.create(typeface, iL);
        typefaceCreate.getClass();
        paint.setTypeface(typefaceCreate);
        Paint.FontMetrics fontMetrics = this.C;
        paint.getFontMetrics(fontMetrics);
        float f = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        Float fValueOf = Float.valueOf(f);
        if (Math.abs(f) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        float f2 = 0.0f;
        this.x = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        float fCeil = (float) Math.ceil((fontMetrics.descent - fontMetrics.ascent) + this.f2400h + this.j);
        Float fValueOf2 = Math.abs(fCeil) <= Float.MAX_VALUE ? Float.valueOf(fCeil) : null;
        if (fValueOf2 != null) {
            float fFloatValue = fValueOf2.floatValue();
            if (fFloatValue >= 0.0f) {
                f2 = fFloatValue;
            }
        }
        this.w = f2;
    }

    public final void b(int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, re8.v);
        typedArrayObtainStyledAttributes.getClass();
        try {
            this.c = typedArrayObtainStyledAttributes.getDimension(0, this.c);
            this.d = typedArrayObtainStyledAttributes.getColor(2, this.d);
            Typeface typefaceJ = j(typedArrayObtainStyledAttributes);
            if (typefaceJ != null) {
                this.r = typefaceJ;
            }
            this.q = l(typedArrayObtainStyledAttributes.getInt(1, this.q));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final e7a c(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            float f = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            float fCeil = (float) Math.ceil(this.F.measureText(str) + this.g + this.f2401i);
            Float fValueOf = Math.abs(fCeil) <= Float.MAX_VALUE ? Float.valueOf(fCeil) : null;
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                if (fFloatValue >= 0.0f) {
                    f = fFloatValue;
                }
            }
            arrayList.add(new f7a(str, f));
        }
        int size = arrayList.size();
        int i2 = 0;
        float f2 = 0.0f;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            f2 += ((f7a) obj).b;
            if (i2 < arrayList.size() - 1) {
                f2 += this.l;
            }
            i2 = i4;
        }
        return new e7a(arrayList, f2 + this.l);
    }

    public final boolean d() {
        return (this.p && ((Boolean) this.D.getValue()).booleanValue()) ? false : true;
    }

    public final boolean e() {
        if (!isAttachedToWindow() || getWindowVisibility() != 0 || !isShown()) {
            return false;
        }
        ds5 ds5Var = this.A;
        return ds5Var == null || ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED);
    }

    public final void f(Canvas canvas, String str, RectF rectF) {
        float fCenterY = rectF.centerY() + this.x;
        if (Math.abs(fCenterY) <= Float.MAX_VALUE) {
            canvas.drawText(str, rectF.centerX(), m96.c(fCenterY), this.F);
        }
    }

    public final void g(Canvas canvas, e7a e7aVar, int i2, float f, float f2, float f3, float f4, boolean z) {
        int iH;
        int i3;
        int i4;
        float f5;
        ArrayList arrayList = e7aVar.a;
        float f6 = e7aVar.b;
        if (arrayList.isEmpty() || f6 <= 0.0f || Math.abs(f6) > Float.MAX_VALUE || f4 <= 0.0f || Math.abs(f4) > Float.MAX_VALUE) {
            return;
        }
        Paint paint = this.E;
        RectF rectF = this.B;
        if (!z) {
            boolean z2 = d() && this.v && e7aVar.a();
            float f7 = this.k + f;
            if (z2) {
                float[] fArr = this.t;
                f7 -= (i2 < 0 || i2 >= fArr.length) ? 0.0f : fArr[i2];
            }
            iH = z2 ? h(f, f2, e7aVar) : 1;
            int i5 = 0;
            while (i5 < iH && f7 < f2) {
                int size = arrayList.size();
                float f8 = f7;
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        i3 = i5;
                        break;
                    }
                    Object obj = arrayList.get(i6);
                    i6++;
                    f7a f7aVar = (f7a) obj;
                    i3 = i5;
                    float f9 = f7aVar.b + f8;
                    if (f9 >= f && f8 <= f2) {
                        rectF.set(f8, f3, f9, f3 + f4);
                        float f10 = this.f;
                        canvas.drawRoundRect(rectF, f10, f10, paint);
                        f(canvas, f7aVar.a, rectF);
                    } else if (f8 > f2) {
                        break;
                    }
                    f8 = f9 + this.l;
                    size = size;
                    i5 = i3;
                }
                if (!z2) {
                    return;
                }
                f7 += f6;
                i5 = i3 + 1;
            }
            return;
        }
        boolean z3 = d() && this.v && e7aVar.a();
        float f11 = f2 - this.k;
        if (z3) {
            float[] fArr2 = this.t;
            f11 += (i2 < 0 || i2 >= fArr2.length) ? 0.0f : fArr2[i2];
        }
        iH = z3 ? h(f, f2, e7aVar) : 1;
        int i7 = 0;
        while (i7 < iH && f11 > f) {
            int size2 = arrayList.size();
            float f12 = f11;
            int i8 = 0;
            while (true) {
                if (i8 >= size2) {
                    i4 = i7;
                    f5 = f6;
                    break;
                }
                Object obj2 = arrayList.get(i8);
                i8++;
                i4 = i7;
                f7a f7aVar2 = (f7a) obj2;
                int i9 = size2;
                float f13 = f7aVar2.b;
                float f14 = f12 - f13;
                float f15 = f13 + f14;
                if (f15 < f || f14 > f2) {
                    f5 = f6;
                    if (f15 < f) {
                        break;
                    }
                } else {
                    f5 = f6;
                    rectF.set(f14, f3, f15, f3 + f4);
                    float f16 = this.f;
                    canvas.drawRoundRect(rectF, f16, f16, paint);
                    f(canvas, f7aVar2.a, rectF);
                }
                f12 = f14 - this.l;
                i7 = i4;
                size2 = i9;
                f6 = f5;
            }
            if (!z3) {
                return;
            }
            f11 -= f5;
            i7 = i4 + 1;
            f6 = f5;
        }
    }

    public final boolean i() {
        List list = this.s;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((e7a) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final Typeface j(TypedArray typedArray) {
        Object objH;
        Object objH2;
        Object objH3;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(typedArray.getResourceId(3, 0)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = 0;
        }
        int iIntValue = ((Number) objH).intValue();
        if (iIntValue != 0) {
            try {
                objH2 = Result.m806constructorimpl(cx8.b(iIntValue, getContext()));
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH2 = y02.h(th2);
            }
            return (Typeface) (Result.m812isFailureimpl(objH2) ? null : objH2);
        }
        try {
            objH3 = Result.m806constructorimpl(typedArray.getString(3));
        } catch (Throwable th3) {
            px8 px8Var4 = Result.Companion;
            objH3 = y02.h(th3);
        }
        if (Result.m812isFailureimpl(objH3)) {
            objH3 = null;
        }
        String str = (String) objH3;
        if (str == null) {
            return null;
        }
        if (str.length() <= 0) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            return Typeface.create(str, l(this.q));
        } catch (Exception unused) {
            return null;
        }
    }

    public final void m() {
        float f = this.c;
        Float fValueOf = Float.valueOf(f);
        if (Math.abs(f) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        float f2 = 1.0f;
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            if (fFloatValue >= 1.0f) {
                f2 = fFloatValue;
            }
        }
        this.c = f2;
        this.f = k(this.f);
        this.g = k(this.g);
        this.f2400h = k(this.f2400h);
        this.f2401i = k(this.f2401i);
        this.j = k(this.j);
        this.k = k(this.k);
        this.l = k(this.l);
        this.m = k(this.m);
        long j = this.n;
        if (j < 1) {
            j = 1;
        }
        this.n = j;
        this.q = l(this.q);
    }

    public final void n() {
        if (this.o && e()) {
            o();
        }
    }

    public final void o() {
        if (this.z || !d() || !i() || !e()) {
            invalidate();
            return;
        }
        if (this.u.length != this.s.size()) {
            this.u = new float[this.s.size()];
        }
        e05 it = cd1.g(this.s).iterator();
        while (it.c) {
            int iNextInt = it.nextInt();
            float[] fArr = this.u;
            float f = 0.0f;
            if (this.v) {
                float[] fArr2 = this.t;
                if (iNextInt >= 0 && iNextInt < fArr2.length) {
                    f = fArr2[iNextInt];
                }
            } else if (iNextInt >= 0) {
                float[] fArr3 = this.a;
                if (iNextInt < fArr3.length) {
                    f = fArr3[iNextInt];
                }
            }
            fArr[iNextInt] = f;
        }
        this.v = true;
        this.y = SystemClock.uptimeMillis();
        this.z = true;
        r();
        gi5 gi5Var = this.H;
        removeCallbacks(gi5Var);
        postOnAnimation(gi5Var);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        qr5 lifecycle;
        qr5 lifecycle2;
        super.onAttachedToWindow();
        ds5 ds5VarD = xz8.D(this);
        ds5 ds5Var = this.A;
        g7a g7aVar = this.G;
        if (ds5VarD == null) {
            if (ds5Var != null && (lifecycle2 = ds5Var.getLifecycle()) != null) {
                lifecycle2.c(g7aVar);
            }
            this.A = null;
        } else if (!Intrinsics.b(ds5Var, ds5VarD)) {
            ds5 ds5Var2 = this.A;
            if (ds5Var2 != null && (lifecycle = ds5Var2.getLifecycle()) != null) {
                lifecycle.c(g7aVar);
            }
            this.A = ds5VarD;
            if (ds5VarD.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                ds5VarD.getLifecycle().a(g7aVar);
            }
        }
        q();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        qr5 lifecycle;
        p();
        ds5 ds5Var = this.A;
        if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
            lifecycle.c(this.G);
        }
        this.A = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Throwable {
        Canvas canvas2;
        canvas.getClass();
        super.onDraw(canvas);
        if (this.s.isEmpty()) {
            return;
        }
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float width = getWidth() - getPaddingRight();
        float height = getHeight() - getPaddingBottom();
        if (width <= paddingLeft || height <= paddingTop) {
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipRect(paddingLeft, paddingTop, width, height);
            boolean z = getLayoutDirection() == 1;
            int i2 = 0;
            for (Object obj : this.s) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    canvas2 = canvas;
                    cd1.n();
                    throw null;
                }
                e7a e7aVar = (e7a) obj;
                float f = i2;
                float f2 = this.w;
                float f3 = ((this.m + f2) * f) + paddingTop;
                TagMarqueeRowsView tagMarqueeRowsView = this;
                canvas2 = canvas;
                try {
                    tagMarqueeRowsView.g(canvas2, e7aVar, i2, paddingLeft, width, f3, f2, z);
                    this = tagMarqueeRowsView;
                    canvas = canvas2;
                    i2 = i3;
                } catch (Throwable th) {
                    th = th;
                }
                th = th;
                Throwable th2 = th;
                canvas2.restoreToCount(iSave);
                throw th2;
            }
            canvas.restoreToCount(iSave);
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        float size;
        Float fValueOf;
        if (this.s.isEmpty()) {
            size = 0.0f;
        } else {
            size = (this.m * (this.s.size() - 1)) + (this.w * this.s.size());
        }
        Float fValueOf2 = Float.valueOf((float) Math.ceil(getPaddingTop() + size + getPaddingBottom()));
        if (Math.abs(fValueOf2.floatValue()) > Float.MAX_VALUE) {
            fValueOf2 = null;
        }
        int iFloatValue = fValueOf2 != null ? (int) fValueOf2.floatValue() : getSuggestedMinimumHeight();
        Iterator it = this.s.iterator();
        if (it.hasNext()) {
            float fMax = ((e7a) it.next()).b - this.l;
            if (fMax < 0.0f) {
                fMax = 0.0f;
            }
            while (it.hasNext()) {
                float f = ((e7a) it.next()).b - this.l;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                fMax = Math.max(fMax, f);
            }
            fValueOf = Float.valueOf(fMax);
        } else {
            fValueOf = null;
        }
        Float fValueOf3 = Float.valueOf((float) Math.ceil(getPaddingLeft() + this.k + (fValueOf != null ? fValueOf.floatValue() : 0.0f) + getPaddingRight()));
        Float f2 = Math.abs(fValueOf3.floatValue()) <= Float.MAX_VALUE ? fValueOf3 : null;
        setMeasuredDimension(View.resolveSize(f2 != null ? (int) f2.floatValue() : getSuggestedMinimumWidth(), i2), View.resolveSize(iFloatValue, i3));
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        invalidate();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (isAttachedToWindow()) {
            q();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (isAttachedToWindow()) {
            q();
        }
    }

    public final void p() {
        if (this.z) {
            r();
        }
        this.z = false;
        removeCallbacks(this.H);
        invalidate();
    }

    public final void q() {
        if (!e()) {
            p();
        } else if (this.o) {
            o();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    public final void r() {
        float f;
        float f2;
        if (this.t.length != this.s.size()) {
            this.t = new float[this.s.size()];
        }
        if (this.z) {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.y) / 1000.0f;
            int i2 = 0;
            for (Object obj : this.s) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                e7a e7aVar = (e7a) obj;
                float[] fArr = this.t;
                float fC = 0.0f;
                if (e7aVar.b > 0.0f) {
                    float fG = (goa.g(150.0f) / this.n) * 1000.0f;
                    float[] fArr2 = this.u;
                    if (i2 >= 0 && i2 < fArr2.length) {
                        f = fArr2[i2];
                    } else if (i2 >= 0) {
                        float[] fArr3 = this.a;
                        if (i2 < fArr3.length) {
                            f = fArr3[i2];
                        } else {
                            f = 0.0f;
                        }
                    } else {
                        f = 0.0f;
                    }
                    float f3 = fG * fUptimeMillis;
                    if (i2 >= 0) {
                        float[] fArr4 = this.b;
                        if (i2 < fArr4.length) {
                            f2 = fArr4[i2];
                        } else {
                            f2 = 1.0f;
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    float f4 = ((f3 * f2) + f) % e7aVar.b;
                    if (Math.abs(f4) <= Float.MAX_VALUE) {
                        fC = m96.c(f4);
                    }
                }
                fArr[i2] = fC;
                i2 = i3;
            }
        }
    }

    public final void setAnimationDuration(long duration) {
        if (duration < 1) {
            duration = 1;
        }
        this.n = duration;
        if (this.z) {
            p();
            o();
        }
    }

    public final void setAutoPlay(boolean autoPlay) {
        this.o = autoPlay;
        if (autoPlay) {
            n();
        } else {
            p();
        }
    }

    public final void setDisableAnimationForLowDevice(boolean disable) {
        this.p = disable;
        if (d()) {
            n();
        } else {
            p();
        }
        invalidate();
    }

    public final void setRows(@NotNull List<? extends List<String>> rows) {
        rows.getClass();
        List listN = kotlin.sequences.a.n(kotlin.sequences.a.m(new qn3(kotlin.sequences.a.j(new nz(rows, 1), new it8(21)), true, new it8(22)), 3));
        if (this.s.size() == listN.size()) {
            Iterable iterableG = cd1.g(listN);
            if ((iterableG instanceof Collection) && ((Collection) iterableG).isEmpty()) {
                return;
            }
            e05 it = iterableG.iterator();
            while (it.c) {
                int iNextInt = it.nextInt();
                ArrayList arrayList = ((e7a) this.s.get(iNextInt)).a;
                List list = (List) listN.get(iNextInt);
                if (arrayList.size() == list.size()) {
                    Iterable iterableG2 = cd1.g(list);
                    if (!(iterableG2 instanceof Collection) || !((Collection) iterableG2).isEmpty()) {
                        e05 it2 = iterableG2.iterator();
                        while (true) {
                            if (it2.c) {
                                int iNextInt2 = it2.nextInt();
                                if (!Intrinsics.b(((f7a) arrayList.get(iNextInt2)).a, list.get(iNextInt2))) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            return;
        }
        if (this.z) {
            p();
        }
        this.y = 0L;
        this.v = false;
        lz.o(this.t);
        lz.o(this.u);
        List list2 = listN;
        ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(c((List) it3.next()));
        }
        this.s = arrayList2;
        r();
        if (d() && i()) {
            n();
        } else {
            p();
        }
        requestLayout();
        invalidate();
    }

    public final void setStartGapPx(float startGap) {
        this.k = k(startGap);
        requestLayout();
        invalidate();
    }

    public final void setTagBackgroundColorInt(int tagBackgroundColor) {
        this.e = tagBackgroundColor;
        a();
        invalidate();
    }

    public final void setTagCornerRadiusPx(float tagCornerRadius) {
        this.f = k(tagCornerRadius);
        invalidate();
    }

    public final void setTagTextColor(int textColor) {
        this.d = textColor;
        a();
        invalidate();
    }

    public final void setTagTextSizePx(float textSizePx) {
        Float fValueOf = Float.valueOf(textSizePx);
        if (Math.abs(textSizePx) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        float f = 1.0f;
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            if (fFloatValue >= 1.0f) {
                f = fFloatValue;
            }
        }
        this.c = f;
        a();
        List list = this.s;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = ((e7a) it.next()).a;
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                arrayList3.add(((f7a) obj).a);
            }
            arrayList.add(c(arrayList3));
        }
        this.s = arrayList;
        r();
        if (d() && i()) {
            n();
        } else {
            p();
        }
        requestLayout();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagMarqueeRowsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagMarqueeRowsView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ TagMarqueeRowsView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
