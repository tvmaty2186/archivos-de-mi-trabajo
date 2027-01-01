package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.d;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eu9 extends wh6 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context b;
    public final hh6 c;
    public final eh6 d;
    public final boolean e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f2718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z6 f2719i;
    public final zk j;
    public PopupWindow.OnDismissListener k;
    public View l;
    public View m;
    public bi6 n;
    public ViewTreeObserver o;
    public boolean p;
    public boolean q;
    public int r;
    public int s = 0;
    public boolean t;

    public eu9(Context context, hh6 hh6Var, View view, int i2, boolean z) {
        int i3 = 9;
        this.f2719i = new z6(this, i3);
        this.j = new zk(this, i3);
        this.b = context;
        this.c = hh6Var;
        this.e = z;
        this.d = new eh6(hh6Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.g = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.l = view;
        this.f2718h = new d(context, null, i2, 0);
        hh6Var.c(this, context);
    }

    @Override // defpackage.nk9
    public final boolean a() {
        return !this.p && this.f2718h.z.isShowing();
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
        if (hh6Var != this.c) {
            return;
        }
        dismiss();
        bi6 bi6Var = this.n;
        if (bi6Var != null) {
            bi6Var.b(hh6Var, z);
        }
    }

    @Override // defpackage.ci6
    public final void c(bi6 bi6Var) {
        this.n = bi6Var;
    }

    @Override // defpackage.ci6
    public final Parcelable d() {
        return null;
    }

    @Override // defpackage.nk9
    public final void dismiss() {
        if (a()) {
            this.f2718h.dismiss();
        }
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        this.q = false;
        eh6 eh6Var = this.d;
        if (eh6Var != null) {
            eh6Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ci6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.nk9
    public final i23 h() {
        return this.f2718h.c;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        boolean z;
        if (k0aVar.hasVisibleItems()) {
            yh6 yh6Var = new yh6(this.b, k0aVar, this.m, this.e, this.g, 0);
            bi6 bi6Var = this.n;
            yh6Var.f4632h = bi6Var;
            wh6 wh6Var = yh6Var.f4633i;
            if (wh6Var != null) {
                wh6Var.c(bi6Var);
            }
            int size = k0aVar.f.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = k0aVar.getItem(i2);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i2++;
            }
            yh6Var.g = z;
            wh6 wh6Var2 = yh6Var.f4633i;
            if (wh6Var2 != null) {
                wh6Var2.p(z);
            }
            yh6Var.j = this.k;
            this.k = null;
            this.c.d(false);
            d dVar = this.f2718h;
            int width = dVar.f;
            int iF = dVar.f();
            if ((Gravity.getAbsoluteGravity(this.s, this.l.getLayoutDirection()) & 7) == 5) {
                width += this.l.getWidth();
            }
            if (!yh6Var.b()) {
                if (yh6Var.e != null) {
                    yh6Var.d(width, iF, true, true);
                }
            }
            bi6 bi6Var2 = this.n;
            if (bi6Var2 != null) {
                bi6Var2.I(k0aVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.wh6
    public final void o(View view) {
        this.l = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p = true;
        this.c.d(true);
        ViewTreeObserver viewTreeObserver = this.o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.o = this.m.getViewTreeObserver();
            }
            this.o.removeGlobalOnLayoutListener(this.f2719i);
            this.o = null;
        }
        this.m.removeOnAttachStateChangeListener(this.j);
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.wh6
    public final void p(boolean z) {
        this.d.c = z;
    }

    @Override // defpackage.wh6
    public final void q(int i2) {
        this.s = i2;
    }

    @Override // defpackage.wh6
    public final void r(int i2) {
        this.f2718h.f = i2;
    }

    @Override // defpackage.wh6
    public final void s(PopupWindow.OnDismissListener onDismissListener) {
        this.k = onDismissListener;
    }

    @Override // defpackage.nk9
    public final void show() {
        View view;
        if (a()) {
            return;
        }
        if (this.p || (view = this.l) == null) {
            j2b.h("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.m = view;
        d dVar = this.f2718h;
        PopupWindow popupWindow = dVar.z;
        PopupWindow popupWindow2 = dVar.z;
        popupWindow.setOnDismissListener(this);
        dVar.p = this;
        dVar.y = true;
        popupWindow2.setFocusable(true);
        View view2 = this.m;
        boolean z = this.o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.o = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2719i);
        }
        view2.addOnAttachStateChangeListener(this.j);
        dVar.o = view2;
        dVar.l = this.s;
        boolean z2 = this.q;
        Context context = this.b;
        eh6 eh6Var = this.d;
        if (!z2) {
            this.r = wh6.n(eh6Var, context, this.f);
            this.q = true;
        }
        dVar.o(this.r);
        popupWindow2.setInputMethodMode(2);
        Rect rect = this.a;
        dVar.x = rect != null ? new Rect(rect) : null;
        dVar.show();
        i23 i23Var = dVar.c;
        i23Var.setOnKeyListener(this);
        if (this.t) {
            hh6 hh6Var = this.c;
            if (hh6Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) i23Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(hh6Var.m);
                }
                frameLayout.setEnabled(false);
                i23Var.addHeaderView(frameLayout, null, false);
            }
        }
        dVar.l(eh6Var);
        dVar.show();
    }

    @Override // defpackage.wh6
    public final void t(boolean z) {
        this.t = z;
    }

    @Override // defpackage.wh6
    public final void u(int i2) {
        this.f2718h.b(i2);
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
    }

    @Override // defpackage.wh6
    public final void m(hh6 hh6Var) {
    }
}
