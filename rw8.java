package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.newleaf.app.android.victor.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rw8 {
    public static rw8 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public tr e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final qw8 f4079h = new qw8(6);

    public static synchronized rw8 b() {
        try {
            if (g == null) {
                g = new rw8();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter e(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        qw8 qw8Var = f4079h;
        qw8Var.getClass();
        int i3 = (31 + i2) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) qw8Var.get(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(int i2, Context context) {
        LayerDrawable layerDrawableK;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i2, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            w06 w06Var = (w06) this.b.get(context);
            layerDrawableK = null;
            if (w06Var != null && (weakReference = (WeakReference) w06Var.b(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    w06Var.f(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e != null) {
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawableK = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131230801)});
            } else if (i2 == R.drawable.abc_ratingbar_material) {
                layerDrawableK = tr.k(this, context, R.dimen.abc_star_big);
            } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableK = tr.k(this, context, R.dimen.abc_star_medium);
            } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableK = tr.k(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableK == null) {
            return layerDrawableK;
        }
        layerDrawableK.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableK.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableK;
                }
                w06 w06Var2 = (w06) this.b.get(context);
                if (w06Var2 == null) {
                    w06Var2 = new w06();
                    this.b.put(context, w06Var2);
                }
                w06Var2.e(j, new WeakReference(constantState2));
                return layerDrawableK;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable c(Context context, int i2) {
        return d(context, i2, false);
    }

    public final synchronized Drawable d(Context context, int i2, boolean z) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof x0b) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(i2, context);
            if (drawableA == null) {
                drawableA = pq1.getDrawable(context, i2);
            }
            if (drawableA != null) {
                drawableA = g(context, i2, z, drawableA);
            }
            if (drawableA != null) {
                a13.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(int i2, Context context) {
        ColorStateList colorStateList;
        gr9 gr9Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListL = null;
        colorStateList = (weakHashMap == null || (gr9Var = (gr9) weakHashMap.get(context)) == null) ? null : (ColorStateList) gr9Var.c(i2);
        if (colorStateList == null) {
            tr trVar = this.e;
            if (trVar != null) {
                colorStateListL = trVar.l(i2, context);
            }
            if (colorStateListL != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                gr9 gr9Var2 = (gr9) this.a.get(context);
                if (gr9Var2 == null) {
                    gr9Var2 = new gr9();
                    this.a.put(context, gr9Var2);
                }
                gr9Var2.a(i2, colorStateListL);
            }
            colorStateList = colorStateListL;
        }
        return colorStateList;
    }

    public final Drawable g(Context context, int i2, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        ColorStateList colorStateListF = f(i2, context);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate = drawable.mutate();
            gf8.S(drawableMutate, colorStateListF);
            if (this.e != null && i2 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                gf8.T(drawableMutate, mode);
            }
            return drawableMutate;
        }
        tr trVar = this.e;
        int i3 = R.attr.colorControlNormal;
        if (trVar != null) {
            if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = pba.c(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode2 = gu.b;
                tr.n(drawableFindDrawableByLayerId, iC, mode2);
                tr.n(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), pba.c(R.attr.colorControlNormal, context), mode2);
                tr.n(layerDrawable.findDrawableByLayerId(android.R.id.progress), pba.c(R.attr.colorControlActivated, context), mode2);
                return drawable;
            }
            if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = pba.b(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode3 = gu.b;
                tr.n(drawableFindDrawableByLayerId2, iB, mode3);
                tr.n(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), pba.c(R.attr.colorControlActivated, context), mode3);
                tr.n(layerDrawable2.findDrawableByLayerId(android.R.id.progress), pba.c(R.attr.colorControlActivated, context), mode3);
                return drawable;
            }
        }
        tr trVar2 = this.e;
        boolean z3 = false;
        if (trVar2 != null) {
            PorterDuff.Mode mode4 = gu.b;
            if (tr.h(i2, (int[]) trVar2.a)) {
                z2 = true;
                iRound = -1;
            } else {
                if (tr.h(i2, (int[]) trVar2.c)) {
                    i3 = R.attr.colorControlActivated;
                } else {
                    boolean zH = tr.h(i2, (int[]) trVar2.d);
                    i3 = android.R.attr.colorBackground;
                    if (zH) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i2 == 2131230821) {
                        iRound = Math.round(40.8f);
                        i3 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i2 != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i3 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                drawableMutate2.setColorFilter(gu.c(pba.c(i3, context), mode4));
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
