package defpackage;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.newleaf.app.android.victor.R;
import java.util.HashMap;
import java.util.LinkedList;
import razerdp.basepopup.a;
import razerdp.basepopup.c;
import razerdp.util.log.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class z38 extends PopupWindow {
    public y38 a;
    public boolean b;
    public boolean c;

    public final void a(boolean z) {
        y38 y38Var = this.a;
        if (y38Var != null) {
            c cVar = y38Var.b;
            if (cVar != null) {
                try {
                    r38 r38Var = cVar.b;
                    if (r38Var != null) {
                        cVar.removeViewImmediate(r38Var);
                    }
                } catch (Exception unused) {
                }
                if (z) {
                    HashMap map = stb.a;
                    rtb.a.getClass();
                    String strA = stb.a(cVar);
                    HashMap map2 = stb.a;
                    LinkedList linkedList = (LinkedList) map2.get(strA);
                    if (linkedList != null) {
                        linkedList.clear();
                    }
                    map2.remove(strA);
                    b.a("WindowManagerProxy", linkedList, map2);
                    cVar.a = null;
                    cVar.b = null;
                    cVar.c = null;
                }
            }
            if (z) {
                y38Var.a = null;
                y38Var.b = null;
            }
        }
        View contentView = getContentView();
        if (contentView != null) {
            ViewParent parent = contentView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(contentView);
            }
        }
        if (z) {
            this.a = null;
        }
    }

    public final void b() {
        try {
            y38 y38Var = this.a;
            if (y38Var != null) {
                HashMap map = stb.a;
                stb stbVar = rtb.a;
                c cVar = y38Var.b;
                stbVar.getClass();
                stb.b(cVar);
            }
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            a(false);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        a aVar;
        y38 y38Var = this.a;
        if (y38Var == null || (aVar = y38Var.a) == null) {
            return;
        }
        aVar.a(true);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i2, int i3, int i4) {
        c cVar;
        r38 r38Var;
        if (isShowing()) {
            return;
        }
        Activity activityS = bh7.s(view.getContext(), false);
        if (activityS == null) {
            Log.e("PopupWindowProxy", bh7.w(R.string.basepopup_error_non_act_context, new Object[0]));
            return;
        }
        try {
            View decorView = activityS.getWindow().getDecorView();
            int i5 = activityS.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            if ((i5 & 1024) != 0 || (windowSystemUiVisibility & 2) != 0 || (windowSystemUiVisibility & 512) != 0) {
                this.b = isFocusable();
                setFocusable(false);
                this.c = true;
            }
        } catch (Exception unused) {
        }
        super.showAtLocation(view, i2, i3, i4);
        if (this.c) {
            getContentView().setSystemUiVisibility(activityS.getWindow().getDecorView().getSystemUiVisibility());
            boolean z = this.b;
            y38 y38Var = this.a;
            if (y38Var != null && (cVar = y38Var.b) != null && cVar.a != null && (r38Var = cVar.b) != null) {
                ViewGroup.LayoutParams layoutParams = r38Var.getLayoutParams();
                if (layoutParams instanceof WindowManager.LayoutParams) {
                    if (z) {
                        ((WindowManager.LayoutParams) layoutParams).flags &= -131081;
                    } else {
                        ((WindowManager.LayoutParams) layoutParams).flags |= 8;
                    }
                }
                cVar.a.updateViewLayout(r38Var, layoutParams);
            }
            setFocusable(this.b);
            this.c = false;
        }
    }

    @Override // android.widget.PopupWindow
    public final void update() {
        try {
            this.a.b.c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
