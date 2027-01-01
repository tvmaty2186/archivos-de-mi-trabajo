package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class u86 {
    public final MaterialButton a;
    public bh9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4265i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public g96 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public u86(MaterialButton materialButton, bh9 bh9Var) {
        this.a = materialButton;
        this.b = bh9Var;
    }

    public final zh9 a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.s.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.s;
        return numberOfLayers > 2 ? (zh9) rippleDrawable2.getDrawable(2) : (zh9) rippleDrawable2.getDrawable(1);
    }

    public final g96 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g96) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(bh9 bh9Var) {
        this.b = bh9Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(bh9Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(bh9Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(bh9Var);
        }
    }

    public final void d(int i2, int i3) {
        WeakHashMap weakHashMap = d7b.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i4 = this.e;
        int i5 = this.f;
        this.f = i3;
        this.e = i2;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i2) - i4, paddingEnd, (paddingBottom + i3) - i5);
    }

    public final void e() {
        g96 g96Var = new g96(this.b);
        MaterialButton materialButton = this.a;
        g96Var.k(materialButton.getContext());
        n03.h(g96Var, this.j);
        PorterDuff.Mode mode = this.f4265i;
        if (mode != null) {
            n03.i(g96Var, mode);
        }
        float f = this.f4264h;
        ColorStateList colorStateList = this.k;
        g96Var.t(f);
        g96Var.s(colorStateList);
        g96 g96Var2 = new g96(this.b);
        g96Var2.setTint(0);
        float f2 = this.f4264h;
        int iY = this.n ? lb0.y(R.attr.colorSurface, materialButton) : 0;
        g96Var2.t(f2);
        g96Var2.s(ColorStateList.valueOf(iY));
        g96 g96Var3 = new g96(this.b);
        this.m = g96Var3;
        n03.g(g96Var3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(w34.I(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{g96Var2, g96Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g96 g96VarB = b(false);
        if (g96VarB != null) {
            g96VarB.m(this.t);
            g96VarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g96 g96VarB = b(false);
        g96 g96VarB2 = b(true);
        if (g96VarB != null) {
            float f = this.f4264h;
            ColorStateList colorStateList = this.k;
            g96VarB.t(f);
            g96VarB.s(colorStateList);
            if (g96VarB2 != null) {
                float f2 = this.f4264h;
                int iY = this.n ? lb0.y(R.attr.colorSurface, this.a) : 0;
                g96VarB2.t(f2);
                g96VarB2.s(ColorStateList.valueOf(iY));
            }
        }
    }
}
