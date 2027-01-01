package io.bidmachine.rendering.internal;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import defpackage.a69;
import defpackage.cb0;
import defpackage.cb4;
import defpackage.ds4;
import defpackage.ef7;
import defpackage.eg0;
import defpackage.fb4;
import defpackage.gb6;
import defpackage.h8a;
import defpackage.hu8;
import defpackage.i5c;
import defpackage.ib0;
import defpackage.j72;
import defpackage.jg8;
import defpackage.jq0;
import defpackage.l13;
import defpackage.l2c;
import defpackage.lg;
import defpackage.md1;
import defpackage.nt4;
import defpackage.qu6;
import defpackage.si5;
import defpackage.ub0;
import defpackage.uc0;
import defpackage.vd1;
import defpackage.vw8;
import defpackage.wd1;
import defpackage.wwa;
import defpackage.x20;
import defpackage.xc4;
import defpackage.xl0;
import defpackage.xq7;
import defpackage.xwa;
import defpackage.y5c;
import defpackage.ya4;
import io.bidmachine.rendering.internal.meanbackground.f;
import io.bidmachine.rendering.internal.meanbackground.g;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.GradientType;
import io.bidmachine.rendering.model.ScaleType;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final Context a;
    public final hu8 b;
    public final ib0 c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final io.bidmachine.rendering.internal.meanbackground.b f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f3232h;

    public a(Context context, hu8 hu8Var, ib0 ib0Var) {
        context.getClass();
        hu8Var.getClass();
        ib0Var.getClass();
        this.a = context;
        this.b = hu8Var;
        this.c = ib0Var;
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new io.bidmachine.rendering.internal.meanbackground.b();
        this.g = new AtomicBoolean(false);
    }

    public static void f(a aVar, Object obj, View view, si5 si5Var, Integer num, jq0 jq0Var) {
        aVar.getClass();
        obj.getClass();
        view.getClass();
        si5Var.getClass();
        xq7 xq7Var = (xq7) si5Var.b;
        if (xq7Var instanceof qu6) {
            CacheType cacheType = i5c.a;
            String str = ((qu6) xq7Var).a;
            aVar.d(view, false, i5c.a((str == null || str.length() <= 0) ? null : (String) i5c.d.get(str)), null, num, jq0Var);
        } else if (xq7Var instanceof vd1) {
            aVar.b(view, false, ((vd1) xq7Var).a, num, jq0Var, null);
        } else if (xq7Var instanceof nt4) {
            aVar.h(obj, view, false, ((nt4) xq7Var).a, num, jq0Var);
        }
    }

    public static void g(a aVar, Object obj, View view, Integer num, jq0 jq0Var, xc4 xc4Var, int i2) {
        jq0 jq0Var2;
        Integer num2;
        ub0 ub0Var;
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            jq0Var = null;
        }
        boolean z = (i2 & 16) != 0;
        xc4 xc4Var2 = (i2 & 32) != 0 ? null : xc4Var;
        ib0 ib0Var = aVar.c;
        obj.getClass();
        view.getClass();
        if (aVar.e.compareAndSet(false, true)) {
            Integer num3 = num;
            si5 si5Var = ib0Var.c;
            if (si5Var != null) {
                jq0Var2 = jq0Var;
                num2 = num3;
                try {
                    f(aVar, obj, view, si5Var, num2, jq0Var2);
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                }
            } else {
                jq0Var2 = jq0Var;
                num2 = num3;
            }
        } else {
            jq0Var2 = jq0Var;
            num2 = num;
        }
        boolean z2 = ib0Var.d;
        if (((!z || z2) && (z || !z2)) || (ub0Var = ib0Var.b) == null) {
            return;
        }
        try {
            if (ub0Var instanceof md1) {
                aVar.b(view, true, ((md1) ub0Var).a, num2, jq0Var2, xc4Var2);
            } else if (ub0Var instanceof ds4) {
                aVar.h(obj, view, true, ((ds4) ub0Var).a, num2, jq0Var2);
            }
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
        }
    }

    public final void a(View view, boolean z, int i2, Integer num, jq0 jq0Var, xc4 xc4Var) {
        view.getClass();
        io.bidmachine.util.gradient.a aVar = new io.bidmachine.util.gradient.a();
        fb4 fb4Var = aVar.a;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        fb4Var.f = null;
        fb4Var.d = colorStateListValueOf;
        fb4Var.a();
        aVar.d.setColor(i2);
        aVar.invalidateSelf();
        if (num != null) {
            aVar.c(num.intValue());
        }
        if (jq0Var != null) {
            int i3 = jq0Var.a;
            io.bidmachine.util.gradient.a.d(aVar, i3, jq0Var.b);
            Context context = this.a;
            view.setPadding(i3, i3 - x20.j(context, 2.0f), i3, x20.j(context, 2.0f) + i3);
        }
        e(view, z, aVar, xc4Var);
    }

    public final void b(final View view, final boolean z, eg0 eg0Var, final Integer num, final jq0 jq0Var, final xc4 xc4Var) {
        view.getClass();
        boolean z2 = eg0Var.a;
        wd1 wd1Var = (wd1) eg0Var.b;
        boolean z3 = wd1Var instanceof ef7;
        io.bidmachine.rendering.internal.meanbackground.b bVar = this.f;
        if (z3) {
            final int i2 = ((ef7) wd1Var).a;
            Function0 function0 = new Function0() { // from class: io.bidmachine.rendering.internal.H$e
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final void a() {
                    this.a.a(view, z, i2, num, jq0Var, xc4Var);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return Unit.a;
                }
            };
            if (!z2) {
                function0.invoke();
                return;
            }
            Integer numValueOf = Integer.valueOf(i2);
            Function1 function1 = new Function1() { // from class: io.bidmachine.rendering.internal.H$c
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(int i3) {
                    this.a.a(view, z, i3, num, jq0Var, xc4Var);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a(((Number) obj).intValue());
                    return Unit.a;
                }
            };
            bVar.getClass();
            Lazy lazy = bVar.f;
            ((h8a) bVar.c.getValue()).b(new io.bidmachine.rendering.internal.meanbackground.c(view, new io.bidmachine.rendering.internal.meanbackground.d((y5c) bVar.g.getValue(), (g) bVar.f3260h.getValue(), bVar.a(numValueOf), bVar.b(numValueOf), (f) lazy.getValue()), (f) lazy.getValue(), function0, function1));
            return;
        }
        if (wd1Var instanceof cb4) {
            final ya4 ya4Var = ((cb4) wd1Var).a;
            Function0 function2 = new Function0() { // from class: io.bidmachine.rendering.internal.H$f
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final void a() {
                    this.a.c(view, z, ya4Var, num, jq0Var, xc4Var);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return Unit.a;
                }
            };
            if (!z2) {
                function2.invoke();
                return;
            }
            Function1 function3 = new Function1() { // from class: io.bidmachine.rendering.internal.H$d
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(List list) {
                    list.getClass();
                    a aVar = this.a;
                    View view2 = view;
                    boolean z4 = z;
                    ya4 ya4Var2 = ya4Var;
                    aVar.c(view2, z4, new ya4(ya4Var2.a, ya4Var2.b, list), num, jq0Var, xc4Var);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((List) obj);
                    return Unit.a;
                }
            };
            bVar.getClass();
            Lazy lazy2 = bVar.f;
            ((h8a) bVar.c.getValue()).b(new io.bidmachine.rendering.internal.meanbackground.c(view, new io.bidmachine.rendering.internal.meanbackground.e((y5c) bVar.g.getValue(), (g) bVar.f3260h.getValue(), bVar.a(-16777216), bVar.j, bVar.b(-16777216), (f) lazy2.getValue()), (f) lazy2.getValue(), function2, function3));
        }
    }

    public final void c(View view, boolean z, ya4 ya4Var, Integer num, jq0 jq0Var, xc4 xc4Var) {
        view.getClass();
        ya4Var.getClass();
        GradientType gradientType = ya4Var.a;
        int drawableGradientType = gradientType.toDrawableGradientType();
        io.bidmachine.util.gradient.a aVar = new io.bidmachine.util.gradient.a(ya4Var.b.toDrawableGradientOrientation(), CollectionsKt.p0(ya4Var.c));
        aVar.a.b = drawableGradientType;
        aVar.k = true;
        aVar.invalidateSelf();
        if (gradientType == GradientType.Radial) {
            fb4 fb4Var = aVar.a;
            fb4Var.u = 0.5f;
            fb4Var.v = 2;
            aVar.k = true;
            aVar.invalidateSelf();
        }
        if (num != null) {
            aVar.c(num.intValue());
        }
        if (jq0Var != null) {
            int i2 = jq0Var.a;
            io.bidmachine.util.gradient.a.d(aVar, i2, jq0Var.b);
            Context context = this.a;
            view.setPadding(i2, i2 - x20.j(context, 2.0f), i2, x20.j(context, 2.0f) + i2);
        }
        e(view, z, aVar, xc4Var);
    }

    public final void d(View view, boolean z, Bitmap bitmap, ScaleType scaleType, Integer num, jq0 jq0Var) {
        ImageView.ScaleType scaleType2;
        view.getClass();
        if (bitmap == null) {
            return;
        }
        int i2 = scaleType == null ? -1 : a69.$EnumSwitchMapping$0[scaleType.ordinal()];
        if (i2 == -1 || i2 == 1) {
            scaleType2 = null;
        } else if (i2 == 2) {
            scaleType2 = ImageView.ScaleType.FIT_XY;
        } else if (i2 == 3) {
            scaleType2 = ImageView.ScaleType.CENTER_CROP;
        } else {
            if (i2 != 4) {
                l2c.g();
                return;
            }
            scaleType2 = ImageView.ScaleType.CENTER_INSIDE;
        }
        cb0 cb0Var = new cb0(bitmap);
        if (scaleType2 == null) {
            scaleType2 = cb0.t;
        }
        if (cb0Var.s != scaleType2) {
            cb0Var.s = scaleType2;
            cb0Var.a();
        }
        if (num != null && num.intValue() > 0) {
            float fIntValue = num.intValue();
            HashSet hashSet = new HashSet(4);
            hashSet.add(Float.valueOf(fIntValue));
            hashSet.add(Float.valueOf(fIntValue));
            hashSet.add(Float.valueOf(fIntValue));
            hashSet.add(Float.valueOf(fIntValue));
            hashSet.remove(Float.valueOf(0.0f));
            if (hashSet.size() <= 1) {
                if (hashSet.isEmpty()) {
                    cb0Var.o = 0.0f;
                } else {
                    float fFloatValue = ((Number) hashSet.iterator().next()).floatValue();
                    if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                        cb0Var.o = fFloatValue;
                    }
                }
                boolean z2 = fIntValue > 0.0f;
                boolean[] zArr = cb0Var.p;
                zArr[0] = z2;
                zArr[1] = fIntValue > 0.0f;
                zArr[2] = fIntValue > 0.0f;
                zArr[3] = fIntValue > 0.0f;
            }
        }
        if (jq0Var != null) {
            int i3 = jq0Var.a;
            float f = i3;
            cb0Var.q = f;
            Paint paint = cb0Var.f421i;
            paint.setStrokeWidth(f);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(jq0Var.b);
            if (colorStateListValueOf == null) {
                colorStateListValueOf = ColorStateList.valueOf(0);
                colorStateListValueOf.getClass();
            }
            cb0Var.r = colorStateListValueOf;
            paint.setColor(colorStateListValueOf.getColorForState(cb0Var.getState(), 0));
            Context context = this.a;
            view.setPadding(i3, i3 - x20.j(context, 2.0f), i3, x20.j(context, 2.0f) + i3);
        }
        e(view, z, cb0Var, null);
    }

    public final void e(View view, boolean z, Drawable drawable, xc4 xc4Var) {
        view.getClass();
        if (this.d.compareAndSet(false, z)) {
            drawable.setAlpha((int) jg8.c((this.c.a * 255.0f) / 1.0f, 0.0f, 255.0f));
            drawable.setBounds(0, 0, view.getWidth(), view.getHeight());
            if (xc4Var != null) {
                long j = xc4Var.a;
                if (j > 0 && view.isLaidOut()) {
                    i();
                    if (!this.g.compareAndSet(false, true)) {
                        view.setBackground(drawable);
                        return;
                    }
                    WeakReference weakReference = new WeakReference(view);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(j);
                    valueAnimatorOfFloat.setInterpolator(xc4Var.b);
                    valueAnimatorOfFloat.addUpdateListener(new lg(drawable, 9));
                    valueAnimatorOfFloat.addListener(new l13(2, weakReference, drawable));
                    this.f3232h = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                    return;
                }
            }
            view.setBackground(drawable);
        }
    }

    public final void h(Object obj, View view, boolean z, j72 j72Var, Integer num, jq0 jq0Var) {
        wwa wwaVarA;
        obj.getClass();
        view.getClass();
        vw8 vw8Var = (vw8) ((gb6) j72Var.c).a;
        if (vw8Var instanceof uc0) {
            d(view, z, i5c.a(((uc0) vw8Var).a), (ScaleType) j72Var.b, num, jq0Var);
        } else {
            if (!(vw8Var instanceof xwa) || (wwaVarA = io.bidmachine.rendering.model.b.a(((xwa) vw8Var).a)) == null) {
                return;
            }
            ((io.bidmachine.rendering.internal.repository.b) this.b).i(wwaVarA, obj, new xl0(this, view, z, (ScaleType) j72Var.b, num, jq0Var));
        }
    }

    public final void i() {
        ValueAnimator valueAnimator = this.f3232h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.removeAllListeners();
        }
        this.f3232h = null;
    }
}
