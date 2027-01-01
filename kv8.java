package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bumptech.glide.request.a;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kv8 implements q7a {
    public final jz1 a;
    public final View b;

    public kv8(View view) {
        in7.q(view, "Argument must not be null");
        this.b = view;
        this.a = new jz1(view);
    }

    @Override // defpackage.q7a
    public final void a(a aVar) {
        this.a.b.remove(aVar);
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        jz1 jz1Var = this.a;
        ViewTreeObserver viewTreeObserver = jz1Var.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(jz1Var.c);
        }
        jz1Var.c = null;
        jz1Var.b.clear();
    }

    @Override // defpackage.q7a
    public final void d(nu8 nu8Var) {
        this.b.setTag(R.id.glide_custom_view_target_tag, nu8Var);
    }

    @Override // defpackage.q7a
    public final void f(a aVar) throws Throwable {
        jz1 jz1Var = this.a;
        ArrayList arrayList = jz1Var.b;
        View view = jz1Var.a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = jz1Var.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = jz1Var.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            aVar.l(iA, iA2);
            return;
        }
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
        if (jz1Var.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            iz1 iz1Var = new iz1(jz1Var);
            jz1Var.c = iz1Var;
            viewTreeObserver.addOnPreDrawListener(iz1Var);
        }
    }

    @Override // defpackage.q7a
    public final nu8 getRequest() {
        Object tag = this.b.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof nu8) {
                return (nu8) tag;
            }
            zg0.p("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    public final String toString() {
        return "Target for: " + this.b;
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
    }

    @Override // defpackage.yr5
    public final void onStart() {
    }

    @Override // defpackage.yr5
    public final void onStop() {
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
    }

    @Override // defpackage.q7a
    public final void g(Drawable drawable) {
    }

    @Override // defpackage.q7a
    public final void i(Drawable drawable) {
    }
}
