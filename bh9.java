package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bh9 {
    public static final or8 m = new or8(0.5f);
    public f94 a = new x09();
    public f94 b = new x09();
    public f94 c = new x09();
    public f94 d = new x09();
    public hs1 e = new h0(0.0f);
    public hs1 f = new h0(0.0f);
    public hs1 g = new h0(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public hs1 f353h = new h0(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k53 f354i;
    public k53 j;
    public k53 k;
    public k53 l;

    public bh9() {
        int i2 = 0;
        this.f354i = new k53(i2);
        this.j = new k53(i2);
        this.k = new k53(i2);
        this.l = new k53(i2);
    }

    public static s60 a(Context context, int i2, int i3) {
        return b(context, i2, i3, new h0(0.0f));
    }

    public static s60 b(Context context, int i2, int i3, hs1 hs1Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        if (i3 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i3);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(pe8.X);
        try {
            int i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i5 = typedArrayObtainStyledAttributes.getInt(3, i4);
            int i6 = typedArrayObtainStyledAttributes.getInt(4, i4);
            int i7 = typedArrayObtainStyledAttributes.getInt(2, i4);
            int i8 = typedArrayObtainStyledAttributes.getInt(1, i4);
            hs1 hs1VarE = e(typedArrayObtainStyledAttributes, 5, hs1Var);
            hs1 hs1VarE2 = e(typedArrayObtainStyledAttributes, 8, hs1VarE);
            hs1 hs1VarE3 = e(typedArrayObtainStyledAttributes, 9, hs1VarE);
            hs1 hs1VarE4 = e(typedArrayObtainStyledAttributes, 7, hs1VarE);
            hs1 hs1VarE5 = e(typedArrayObtainStyledAttributes, 6, hs1VarE);
            s60 s60Var = new s60();
            s60Var.a = lu0.q(i5);
            s60Var.e = hs1VarE2;
            s60Var.b = lu0.q(i6);
            s60Var.f = hs1VarE3;
            s60Var.c = lu0.q(i7);
            s60Var.g = hs1VarE4;
            s60Var.d = lu0.q(i8);
            s60Var.f4094h = hs1VarE5;
            return s60Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static s60 c(Context context, AttributeSet attributeSet, int i2, int i3, hs1 hs1Var) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.H, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, hs1Var);
    }

    public static s60 d(Context context, AttributeSet attributeSet, int i2, int i3) {
        return c(context, attributeSet, i2, i3, new h0(0.0f));
    }

    public static hs1 e(TypedArray typedArray, int i2, hs1 hs1Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        if (typedValuePeekValue != null) {
            int i3 = typedValuePeekValue.type;
            if (i3 == 5) {
                return new h0(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i3 == 6) {
                return new or8(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return hs1Var;
    }

    public final boolean f(RectF rectF) {
        boolean z = this.l.getClass().equals(k53.class) && this.j.getClass().equals(k53.class) && this.f354i.getClass().equals(k53.class) && this.k.getClass().equals(k53.class);
        float fB = this.e.b(rectF);
        return z && ((this.f.b(rectF) > fB ? 1 : (this.f.b(rectF) == fB ? 0 : -1)) == 0 && (this.f353h.b(rectF) > fB ? 1 : (this.f353h.b(rectF) == fB ? 0 : -1)) == 0 && (this.g.b(rectF) > fB ? 1 : (this.g.b(rectF) == fB ? 0 : -1)) == 0) && ((this.b instanceof x09) && (this.a instanceof x09) && (this.c instanceof x09) && (this.d instanceof x09));
    }

    public final s60 g() {
        s60 s60Var = new s60();
        s60Var.a = this.a;
        s60Var.b = this.b;
        s60Var.c = this.c;
        s60Var.d = this.d;
        s60Var.e = this.e;
        s60Var.f = this.f;
        s60Var.g = this.g;
        s60Var.f4094h = this.f353h;
        s60Var.f4095i = this.f354i;
        s60Var.j = this.j;
        s60Var.k = this.k;
        s60Var.l = this.l;
        return s60Var;
    }

    public final bh9 h(ah9 ah9Var) {
        s60 s60VarG = g();
        s60VarG.e = ah9Var.c(this.e);
        s60VarG.f = ah9Var.c(this.f);
        s60VarG.f4094h = ah9Var.c(this.f353h);
        s60VarG.g = ah9Var.c(this.g);
        return s60VarG.b();
    }
}
