package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class f96 extends Drawable.ConstantState {
    public bh9 a;
    public v53 b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2750i;
    public float j;
    public int k;
    public float l;
    public float m;
    public int n;
    public int o;
    public int p;
    public Paint.Style q;

    public f96(f96 f96Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.f2749h = 1.0f;
        this.f2750i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = f96Var.a;
        this.b = f96Var.b;
        this.j = f96Var.j;
        this.c = f96Var.c;
        this.d = f96Var.d;
        this.f = f96Var.f;
        this.e = f96Var.e;
        this.k = f96Var.k;
        this.f2749h = f96Var.f2749h;
        this.p = f96Var.p;
        this.n = f96Var.n;
        this.f2750i = f96Var.f2750i;
        this.l = f96Var.l;
        this.m = f96Var.m;
        this.o = f96Var.o;
        this.q = f96Var.q;
        if (f96Var.g != null) {
            this.g = new Rect(f96Var.g);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g96 g96Var = new g96(this);
        g96Var.e = true;
        return g96Var;
    }

    public f96(bh9 bh9Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.f2749h = 1.0f;
        this.f2750i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = bh9Var;
        this.b = null;
    }
}
