package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nt {
    public final View a;
    public zda d;
    public zda e;
    public zda f;
    public int c = -1;
    public final gu b = gu.a();

    public nt(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                if (this.f == null) {
                    this.f = new zda();
                }
                zda zdaVar = this.f;
                zdaVar.b();
                WeakHashMap weakHashMap = d7b.a;
                ColorStateList colorStateListG = r6b.g(view);
                if (colorStateListG != null) {
                    zdaVar.b = true;
                    zdaVar.c = colorStateListG;
                }
                PorterDuff.Mode modeH = r6b.h(view);
                if (modeH != null) {
                    zdaVar.a = true;
                    zdaVar.d = modeH;
                }
                if (zdaVar.b || zdaVar.a) {
                    gu.e(background, zdaVar, view.getDrawableState());
                    return;
                }
            }
            zda zdaVar2 = this.e;
            if (zdaVar2 != null) {
                gu.e(background, zdaVar2, view.getDrawableState());
                return;
            }
            zda zdaVar3 = this.d;
            if (zdaVar3 != null) {
                gu.e(background, zdaVar3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        zda zdaVar = this.e;
        if (zdaVar != null) {
            return (ColorStateList) zdaVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        zda zdaVar = this.e;
        if (zdaVar != null) {
            return (PorterDuff.Mode) zdaVar.d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListF;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = ef8.C;
        jw jwVarQ = jw.q(context, attributeSet, iArr, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        View view2 = this.a;
        d7b.n(view2, view2.getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                gu guVar = this.b;
                Context context2 = view.getContext();
                int i3 = this.c;
                synchronized (guVar) {
                    colorStateListF = guVar.a.f(i3, context2);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                r6b.q(view, jwVarQ.g(1));
            }
            if (typedArray.hasValue(2)) {
                r6b.r(view, a13.c(typedArray.getInt(2, -1), null));
            }
            jwVarQ.r();
        } catch (Throwable th) {
            jwVarQ.r();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i2) {
        ColorStateList colorStateListF;
        this.c = i2;
        gu guVar = this.b;
        if (guVar != null) {
            Context context = this.a.getContext();
            synchronized (guVar) {
                colorStateListF = guVar.a.f(i2, context);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new zda();
            }
            zda zdaVar = this.d;
            zdaVar.c = colorStateList;
            zdaVar.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new zda();
        }
        zda zdaVar = this.e;
        zdaVar.c = colorStateList;
        zdaVar.b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new zda();
        }
        zda zdaVar = this.e;
        zdaVar.d = mode;
        zdaVar.a = true;
        a();
    }
}
