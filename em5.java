package defpackage;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import java.util.HashMap;
import razerdp.basepopup.a;
import razerdp.util.log.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class em5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public boolean d;
    public int e;
    public final /* synthetic */ View f;
    public final /* synthetic */ cf g;

    public em5(View view, cf cfVar) {
        this.f = view;
        this.g = cfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zIsActive;
        View viewFindViewById = this.f.findViewById(R.id.content);
        if (viewFindViewById == null) {
            return;
        }
        if (this.c.isEmpty()) {
            ViewParent parent = viewFindViewById.getParent();
            while (parent.getParent() != this.f && (parent.getParent() instanceof View)) {
                parent = parent.getParent();
            }
            View view = (View) parent;
            this.c.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        this.f.getWindowVisibleDisplayFrame(this.a);
        Rect rect = this.b;
        Rect rect2 = this.a;
        rect.set(rect2.left, rect2.bottom, rect2.right, this.c.bottom);
        boolean z = false;
        if (this.b.height() > (this.c.height() >> 2)) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) py5.e.getSystemService("input_method");
                zIsActive = inputMethodManager != null ? inputMethodManager.isActive() : false;
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (zIsActive) {
                z = true;
            }
        }
        if (z == this.d && this.b.height() == this.e) {
            return;
        }
        this.d = z;
        this.e = this.b.height();
        cf cfVar = this.g;
        Rect rect3 = this.b;
        a aVar = (a) cfVar.b;
        r38 r38Var = aVar.B;
        if (r38Var != null) {
            r38Var.f(rect3, z);
        }
        if (aVar.a.d()) {
            return;
        }
        View decorView = aVar.a.d.getWindow().getDecorView();
        em5 em5Var = aVar.F;
        HashMap map = w38.a;
        try {
            decorView.getViewTreeObserver().removeOnGlobalLayoutListener(em5Var);
        } catch (Exception e2) {
            b.b("BasePopup", e2);
        }
    }
}
