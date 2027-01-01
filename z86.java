package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class z86 {
    public static final double y = Math.cos(Math.toRadians(45.0d));
    public static final ColorDrawable z;
    public final MaterialCardView a;
    public final g96 c;
    public final g96 d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f4707i;
    public Drawable j;
    public ColorStateList k;
    public ColorStateList l;
    public bh9 m;
    public ColorStateList n;
    public RippleDrawable o;
    public LayerDrawable p;
    public g96 q;
    public boolean s;
    public ValueAnimator t;
    public final TimeInterpolator u;
    public final int v;
    public final int w;
    public final Rect b = new Rect();
    public boolean r = false;
    public float x = 0.0f;

    static {
        z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public z86(MaterialCardView materialCardView, AttributeSet attributeSet, int i2) {
        this.a = materialCardView;
        g96 g96Var = new g96(materialCardView.getContext(), attributeSet, i2, R.style.Widget_MaterialComponents_CardView);
        this.c = g96Var;
        g96Var.k(materialCardView.getContext());
        g96Var.q();
        s60 s60VarG = g96Var.a.a.g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, pe8.f3878h, i2, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            s60VarG.c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.d = new g96();
        h(s60VarG.b());
        this.u = lb0.U(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, ho.a);
        this.v = lb0.T(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.w = lb0.T(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(f94 f94Var, float f) {
        if (f94Var instanceof x09) {
            return (float) ((1.0d - y) * ((double) f));
        }
        if (f94Var instanceof mz1) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        f94 f94Var = this.m.a;
        g96 g96Var = this.c;
        return Math.max(Math.max(b(f94Var, g96Var.i()), b(this.m.b, g96Var.a.a.f.b(g96Var.g()))), Math.max(b(this.m.c, g96Var.a.a.g.b(g96Var.g())), b(this.m.d, g96Var.a.a.f353h.b(g96Var.g()))));
    }

    public final LayerDrawable c() {
        if (this.o == null) {
            this.q = new g96(this.m);
            this.o = new RippleDrawable(this.k, null, this.q);
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    public final y86 d(Drawable drawable) {
        int iCeil;
        int i2;
        MaterialCardView materialCardView = this.a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f));
            i2 = iCeil2;
        } else {
            iCeil = 0;
            i2 = 0;
        }
        return new y86(drawable, iCeil, i2, iCeil, i2);
    }

    public final void e(int i2, int i3) {
        int iCeil;
        int iCeil2;
        int i4;
        int i5;
        if (this.p != null) {
            MaterialCardView materialCardView = this.a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i6 = this.g;
            boolean z2 = (i6 & 8388613) == 8388613;
            int i7 = this.e;
            int i8 = z2 ? ((i2 - i7) - this.f) - iCeil2 : i7;
            int i9 = (i6 & 80) == 80 ? i7 : ((i3 - i7) - this.f) - iCeil;
            int i10 = (i6 & 8388613) == 8388613 ? i7 : ((i2 - i7) - this.f) - iCeil2;
            if ((i6 & 80) == 80) {
                i7 = ((i3 - i7) - this.f) - iCeil;
            }
            int i11 = i7;
            WeakHashMap weakHashMap = d7b.a;
            if (materialCardView.getLayoutDirection() == 1) {
                i5 = i10;
                i4 = i8;
            } else {
                i4 = i10;
                i5 = i8;
            }
            this.p.setLayerInset(2, i5, i11, i4, i9);
        }
    }

    public final void f(boolean z2, boolean z3) {
        Drawable drawable = this.j;
        if (drawable != null) {
            if (!z3) {
                drawable.setAlpha(z2 ? 255 : 0);
                this.x = z2 ? 1.0f : 0.0f;
                return;
            }
            float f = z2 ? 1.0f : 0.0f;
            float f2 = this.x;
            if (z2) {
                f2 = 1.0f - f2;
            }
            ValueAnimator valueAnimator = this.t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.x, f);
            this.t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new lg(this, 11));
            this.t.setInterpolator(this.u);
            this.t.setDuration((long) ((z2 ? this.v : this.w) * f2));
            this.t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.j = drawableMutate;
            n03.h(drawableMutate, this.l);
            f(this.a.f1016i, false);
        } else {
            this.j = z;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.j);
        }
    }

    public final void h(bh9 bh9Var) {
        this.m = bh9Var;
        g96 g96Var = this.c;
        g96Var.setShapeAppearanceModel(bh9Var);
        g96Var.w = !g96Var.l();
        g96 g96Var2 = this.d;
        if (g96Var2 != null) {
            g96Var2.setShapeAppearanceModel(bh9Var);
        }
        g96 g96Var3 = this.q;
        if (g96Var3 != null) {
            g96Var3.setShapeAppearanceModel(bh9Var);
        }
    }

    public final boolean i() {
        MaterialCardView materialCardView = this.a;
        return materialCardView.getPreventCornerOverlap() && this.c.l() && materialCardView.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.f4707i;
        Drawable drawableC = j() ? c() : this.d;
        this.f4707i = drawableC;
        if (drawable != drawableC) {
            MaterialCardView materialCardView = this.a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
            } else {
                materialCardView.setForeground(d(drawableC));
            }
        }
    }

    public final void l() {
        MaterialCardView materialCardView = this.a;
        float cardViewRadius = 0.0f;
        float fA = ((!materialCardView.getPreventCornerOverlap() || this.c.l()) && !i()) ? 0.0f : a();
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - y) * ((double) materialCardView.getCardViewRadius()));
        }
        int i2 = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        materialCardView.c.set(rect.left + i2, rect.top + i2, rect.right + i2, rect.bottom + i2);
        j8c j8cVar = materialCardView.e;
        CardView cardView = (CardView) j8cVar.b;
        if (!cardView.getUseCompatPadding()) {
            j8cVar.I(0, 0, 0, 0);
            return;
        }
        p09 p09Var = (p09) j8cVar.a;
        float f = p09Var.e;
        float f2 = p09Var.a;
        int iCeil = (int) Math.ceil(q09.a(f, f2, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(q09.b(f, f2, cardView.getPreventCornerOverlap()));
        j8cVar.I(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void m() {
        boolean z2 = this.r;
        MaterialCardView materialCardView = this.a;
        if (!z2) {
            materialCardView.setBackgroundInternal(d(this.c));
        }
        materialCardView.setForeground(d(this.f4707i));
    }
}
