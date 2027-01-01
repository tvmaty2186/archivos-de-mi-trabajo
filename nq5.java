package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nq5 extends PopupWindow {
    public final FragmentActivity a;
    public final zd2 b;
    public final FrameLayout c;
    public final Rect d;
    public final Point e;
    public int f;
    public final vk g;

    public nq5(FragmentActivity fragmentActivity, zd2 zd2Var) {
        super(fragmentActivity);
        this.a = fragmentActivity;
        this.b = zd2Var;
        FrameLayout frameLayout = new FrameLayout(fragmentActivity);
        this.c = frameLayout;
        this.d = new Rect();
        this.e = new Point();
        this.f = Integer.MIN_VALUE;
        vk vkVar = new vk(this, 4);
        this.g = vkVar;
        setContentView(frameLayout);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setFocusable(false);
        setTouchable(false);
        setOutsideTouchable(false);
        setInputMethodMode(1);
        setSoftInputMode(16);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(vkVar);
    }

    public final void a() {
        ViewTreeObserver viewTreeObserver = this.c.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.g);
        }
        if (isShowing()) {
            dismiss();
        }
    }
}
