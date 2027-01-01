package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class yh6 {
    public final Context a;
    public final hh6 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bi6 f4632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public wh6 f4633i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final xh6 k = new xh6(this);

    public yh6(Context context, hh6 hh6Var, View view, boolean z, int i2, int i3) {
        this.a = context;
        this.b = hh6Var;
        this.e = view;
        this.c = z;
        this.d = i2;
    }

    public final wh6 a() {
        wh6 eu9Var;
        if (this.f4633i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                eu9Var = new v01(context2, this.e, this.d, this.c);
            } else {
                eu9Var = new eu9(context2, this.b, this.e, this.d, this.c);
            }
            eu9Var.m(this.b);
            eu9Var.s(this.k);
            eu9Var.o(this.e);
            eu9Var.c(this.f4632h);
            eu9Var.p(this.g);
            eu9Var.q(this.f);
            this.f4633i = eu9Var;
        }
        return this.f4633i;
    }

    public final boolean b() {
        wh6 wh6Var = this.f4633i;
        return wh6Var != null && wh6Var.a();
    }

    public void c() {
        this.f4633i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i2, int i3, boolean z, boolean z2) {
        wh6 wh6VarA = a();
        wh6VarA.t(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i2 -= this.e.getWidth();
            }
            wh6VarA.r(i2);
            wh6VarA.u(i3);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            wh6VarA.a = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        }
        wh6VarA.show();
    }
}
