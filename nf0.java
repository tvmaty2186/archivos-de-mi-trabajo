package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.tapjoy.TJAdUnitConstants;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class nf0 {
    public Object a;
    public Object b;
    public Serializable c = new ArrayList();
    public Object d;
    public Object e;
    public Object f;

    public nf0(ExtendedFloatingActionButton extendedFloatingActionButton, h9c h9cVar) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = h9cVar;
    }

    public AnimatorSet a() {
        wn6 wn6Var = (wn6) this.f;
        if (wn6Var == null) {
            if (((wn6) this.e) == null) {
                this.e = wn6.b(c(), (Context) this.a);
            }
            wn6Var = (wn6) this.e;
            wn6Var.getClass();
        }
        return b(wn6Var);
    }

    public AnimatorSet b(wn6 wn6Var) {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.b;
        ArrayList arrayList = new ArrayList();
        if (wn6Var.g("opacity")) {
            arrayList.add(wn6Var.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (wn6Var.g("scale")) {
            arrayList.add(wn6Var.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(wn6Var.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (wn6Var.g(TJAdUnitConstants.String.WIDTH)) {
            arrayList.add(wn6Var.d(TJAdUnitConstants.String.WIDTH, extendedFloatingActionButton, ExtendedFloatingActionButton.I));
        }
        if (wn6Var.g(TJAdUnitConstants.String.HEIGHT)) {
            arrayList.add(wn6Var.d(TJAdUnitConstants.String.HEIGHT, extendedFloatingActionButton, ExtendedFloatingActionButton.J));
        }
        if (wn6Var.g("paddingStart")) {
            arrayList.add(wn6Var.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.K));
        }
        if (wn6Var.g("paddingEnd")) {
            arrayList.add(wn6Var.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.L));
        }
        if (wn6Var.g("labelOpacity")) {
            arrayList.add(wn6Var.d("labelOpacity", extendedFloatingActionButton, new mf0(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        w34.E(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract int c();

    public void d() {
        ((h9c) this.d).b = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
