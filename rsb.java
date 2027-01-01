package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.newleaf.app.android.victor.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rsb implements View.OnApplyWindowInsetsListener {
    public final z41 a;
    public ktb b;

    public rsb(View view, z41 z41Var) {
        ktb ktbVarB;
        this.a = z41Var;
        WeakHashMap weakHashMap = d7b.a;
        ktb ktbVarA = s6b.a(view);
        if (ktbVarA != null) {
            int i2 = Build.VERSION.SDK_INT;
            ktbVarB = (i2 >= 30 ? new btb(ktbVarA) : i2 >= 29 ? new atb(ktbVarA) : new zsb(ktbVarA)).b();
        } else {
            ktbVarB = null;
        }
        this.b = ktbVarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.b = ktb.h(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        ktb ktbVarH = ktb.h(windowInsets, view);
        itb itbVar = ktbVarH.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = d7b.a;
            this.b = s6b.a(view);
        }
        if (this.b == null) {
            this.b = ktbVarH;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            z41 z41VarI = ssb.i(view);
            if (z41VarI == null || !Objects.equals((WindowInsets) z41VarI.b, windowInsets)) {
                ktb ktbVar = this.b;
                int i2 = 0;
                for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                    if (!itbVar.f(i3).equals(ktbVar.a.f(i3))) {
                        i2 |= i3;
                    }
                }
                if (i2 != 0) {
                    ktb ktbVar2 = this.b;
                    xsb xsbVar = new xsb(i2, (i2 & 8) != 0 ? itbVar.f(8).d > ktbVar2.a.f(8).d ? ssb.e : ssb.f : ssb.g, 160L);
                    xsbVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(xsbVar.a.a());
                    wy4 wy4VarF = itbVar.f(i2);
                    wy4 wy4VarF2 = ktbVar2.a.f(i2);
                    int iMin = Math.min(wy4VarF.a, wy4VarF2.a);
                    int i4 = wy4VarF.b;
                    int i5 = wy4VarF2.b;
                    int iMin2 = Math.min(i4, i5);
                    int i6 = wy4VarF.c;
                    int i7 = wy4VarF2.c;
                    int iMin3 = Math.min(i6, i7);
                    int i8 = wy4VarF.d;
                    int i9 = i2;
                    int i10 = wy4VarF2.d;
                    ee6 ee6Var = new ee6(29, wy4.b(iMin, iMin2, iMin3, Math.min(i8, i10)), wy4.b(Math.max(wy4VarF.a, wy4VarF2.a), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
                    ssb.f(view, xsbVar, windowInsets, false);
                    duration.addUpdateListener(new qsb(xsbVar, ktbVarH, ktbVar2, i9, view));
                    duration.addListener(new l13(7, xsbVar, view));
                    gf7.a(view, new t01(8, view, xsbVar, ee6Var, duration, false));
                    this.b = ktbVarH;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
