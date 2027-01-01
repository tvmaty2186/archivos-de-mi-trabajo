package razerdp.basepopup;

import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import defpackage.ef;
import defpackage.os7;
import defpackage.r38;
import defpackage.rl7;
import defpackage.rtb;
import defpackage.stb;
import defpackage.ttb;
import defpackage.u38;
import defpackage.utb;
import defpackage.w38;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c implements WindowManager {
    public static final utb e;
    public WindowManager a;
    public r38 b;
    public a c;
    public boolean d;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            e = new ttb();
        } else {
            e = new os7();
        }
    }

    public static boolean b(View view) {
        HashMap map = w38.a;
        return TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupDecorView") || TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupViewContainer");
    }

    public final void a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            a aVar = this.c;
            if (aVar != null) {
                layoutParams2.type = aVar.f.type + 1000;
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            e.b(layoutParams2, aVar);
            this.c.getClass();
        }
    }

    @Override // android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        StringBuilder sb = new StringBuilder("WindowManager.addView  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        razerdp.util.log.b.e("WindowManagerProxy", sb.toString());
        if (this.a == null || view == null) {
            return;
        }
        if (b(view)) {
            e.b(layoutParams, this.c);
            r38 r38Var = new r38(view.getContext(), this.c);
            this.b = r38Var;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            if (view.getParent() == null) {
                int childCount = r38Var.getChildCount();
                if (childCount >= 2) {
                    r38Var.removeViewsInLayout(1, childCount - 1);
                }
                r38Var.d = view;
                r38Var.addView(view, r38Var.e(view, layoutParams2));
            }
            WindowManager windowManager = this.a;
            r38 r38Var2 = this.b;
            a(layoutParams);
            windowManager.addView(r38Var2, layoutParams);
        } else {
            this.a.addView(view, layoutParams);
        }
        HashMap map = stb.a;
        rtb.a.getClass();
        if (this.d) {
            return;
        }
        String strA = stb.a(this);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        HashMap map2 = stb.a;
        LinkedList linkedList = (LinkedList) map2.get(strA);
        if (linkedList == null) {
            linkedList = new LinkedList();
            map2.put(strA, linkedList);
        }
        linkedList.addLast(this);
        this.d = true;
        razerdp.util.log.b.a("WindowManagerProxy", linkedList);
    }

    public final void c() {
        r38 r38Var;
        rl7 rl7Var;
        ef efVar;
        a aVar;
        if (this.a == null || (r38Var = this.b) == null) {
            return;
        }
        u38 u38Var = r38Var.a;
        if (u38Var != null && (rl7Var = u38Var.a) != null && (efVar = (ef) rl7Var.b) != null && (aVar = (a) efVar.b) != null) {
            efVar.setBackground(aVar.z);
        }
        View view = r38Var.d;
        if (view != null) {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
            if (layoutParams.width != r38Var.c.c().width || layoutParams.height != r38Var.c.c().height) {
                View view2 = r38Var.d;
                r38Var.e(view2, (WindowManager.LayoutParams) view2.getLayoutParams());
            }
            r38Var.requestLayout();
        }
    }

    @Override // android.view.WindowManager
    public final Display getDefaultDisplay() {
        WindowManager windowManager = this.a;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    @Override // android.view.ViewManager
    public final void removeView(View view) {
        r38 r38Var;
        StringBuilder sb = new StringBuilder("WindowManager.removeView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        razerdp.util.log.b.e("WindowManagerProxy", sb.toString());
        HashMap map = stb.a;
        rtb.a.getClass();
        stb.b(this);
        if (this.a == null || view == null) {
            return;
        }
        if (!b(view) || (r38Var = this.b) == null) {
            this.a.removeView(view);
            return;
        }
        this.a.removeView(r38Var);
        this.b.d();
        this.b = null;
    }

    @Override // android.view.WindowManager
    public final void removeViewImmediate(View view) {
        r38 r38Var;
        StringBuilder sb = new StringBuilder("WindowManager.removeViewImmediate  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        razerdp.util.log.b.e("WindowManagerProxy", sb.toString());
        HashMap map = stb.a;
        rtb.a.getClass();
        stb.b(this);
        if (this.a == null || view == null) {
            return;
        }
        if (!b(view) || (r38Var = this.b) == null) {
            this.a.removeViewImmediate(view);
        } else if (r38Var.isAttachedToWindow()) {
            this.a.removeViewImmediate(r38Var);
            this.b.d();
            this.b = null;
        }
    }

    @Override // android.view.ViewManager
    public final void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        StringBuilder sb = new StringBuilder("WindowManager.updateViewLayout  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        razerdp.util.log.b.e("WindowManagerProxy", sb.toString());
        if (this.a == null || view == null) {
            return;
        }
        if ((!b(view) || this.b == null) && view != this.b) {
            this.a.updateViewLayout(view, layoutParams);
            return;
        }
        WindowManager windowManager = this.a;
        r38 r38Var = this.b;
        a(layoutParams);
        windowManager.updateViewLayout(r38Var, layoutParams);
    }
}
