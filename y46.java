package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.views.view.ReactViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y46 implements UIManagerListener {
    public final FrameLayout a;
    public final boolean b;
    public x46 c;
    public WeakReference d;
    public Rect e;
    public boolean f;

    public y46(FrameLayout frameLayout, boolean z) {
        this.a = frameLayout;
        this.b = z;
    }

    public final void a() {
        float y;
        int height;
        x46 x46Var = this.c;
        if (x46Var == null) {
            return;
        }
        FrameLayout frameLayout = this.a;
        ReactViewGroup reactViewGroup = (ReactViewGroup) frameLayout.getChildAt(0);
        if (reactViewGroup == null) {
            return;
        }
        boolean z = this.b;
        int scrollX = z ? frameLayout.getScrollX() : frameLayout.getScrollY();
        int childCount = reactViewGroup.getChildCount();
        for (int i2 = x46Var.a; i2 < childCount; i2++) {
            View childAt = reactViewGroup.getChildAt(i2);
            if (z) {
                y = childAt.getX();
                height = childAt.getWidth();
            } else {
                y = childAt.getY();
                height = childAt.getHeight();
            }
            if (y + height > scrollX || i2 == reactViewGroup.getChildCount() - 1) {
                this.d = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.e = rect;
                return;
            }
        }
    }

    public final UIManager b() {
        FrameLayout frameLayout = this.a;
        ReactContext reactContext = (ReactContext) frameLayout.getContext();
        if (reactContext == null) {
            j2b.h("Required value was null.");
            return null;
        }
        UIManager uIManagerZ = jr0.z(reactContext, e94.x(frameLayout.getId()), true);
        if (uIManagerZ != null) {
            return uIManagerZ;
        }
        j2b.h("Required value was null.");
        return null;
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        b().addUIManagerEventListener(this);
    }

    public final void d() {
        if (this.f) {
            this.f = false;
            b().removeUIManagerEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        e();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        Rect rect;
        View view;
        x46 x46Var = this.c;
        if (x46Var == null) {
            return;
        }
        Integer num = x46Var.b;
        WeakReference weakReference = this.d;
        if (weakReference == null || (rect = this.e) == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        boolean z = this.b;
        FrameLayout frameLayout = this.a;
        if (z) {
            int i2 = rect2.left - rect.left;
            if (i2 != 0) {
                int scrollX = frameLayout.getScrollX();
                qk8 qk8Var = (qk8) frameLayout;
                qk8Var.a(i2 + scrollX, frameLayout.getScrollY());
                this.e = rect2;
                if (num == null || scrollX > num.intValue()) {
                    return;
                }
                qk8Var.b(0, frameLayout.getScrollY());
                return;
            }
            return;
        }
        int i3 = rect2.top - rect.top;
        if (i3 != 0) {
            int scrollY = frameLayout.getScrollY();
            qk8 qk8Var2 = (qk8) frameLayout;
            qk8Var2.a(frameLayout.getScrollX(), i3 + scrollY);
            this.e = rect2;
            if (num == null || scrollY > num.intValue()) {
                return;
            }
            qk8Var2.b(frameLayout.getScrollX(), 0);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
        UiThreadUtil.runOnUiThread(new lw3(this, 21));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        a();
    }
}
