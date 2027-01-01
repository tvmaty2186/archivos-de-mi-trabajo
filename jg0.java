package defpackage;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.runtime.l;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import java.lang.ref.WeakReference;
import razerdp.basepopup.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jg0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public jg0(xk9 xk9Var, Activity activity) {
        this.a = 3;
        xk9Var.getClass();
        this.b = xk9Var;
        this.c = new WeakReference(activity);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        int i2 = this.a;
        Object obj = this.b;
        IBinder iBinder = null;
        int i3 = 0;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ((b) obj2).f = false;
                view.removeOnAttachStateChangeListener(this);
                view.post(new c6(this, 6));
                break;
            case 1:
                ((View) obj).removeOnAttachStateChangeListener(this);
                lq7 lq7Var = new lq7(i3, view, (oq7) obj2);
                view.getViewTreeObserver().addOnGlobalLayoutListener(lq7Var);
                view.setTag(R.id.pip_listen_layout_change, lq7Var);
                if (!view.isAttachedToWindow()) {
                    Object tag = view.getTag(R.id.pip_listen_layout_change);
                    if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                        view.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tag);
                        view.setTag(R.id.pip_listen_layout_change, null);
                    }
                } else {
                    view.addOnAttachStateChangeListener(new mq7(i3, view));
                }
                break;
            case 2:
                break;
            case 3:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) obj2).get();
                if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (activity != null && iBinder != null) {
                    ((xk9) obj).c(iBinder, activity);
                }
                break;
            default:
                view.getClass();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ((b) obj2).f = false;
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                break;
            case 2:
                ((PlayerRecommendVideoCardView) obj).removeOnAttachStateChangeListener(this);
                PlayerRecommendVideoCardView.z((PlayerRecommendVideoCardView) obj2);
                break;
            case 3:
                view.getClass();
                break;
            default:
                view.getClass();
                ((View) obj).removeOnAttachStateChangeListener(this);
                ((l) obj2).s();
                break;
        }
    }

    public /* synthetic */ jg0(View view, int i2, Object obj) {
        this.a = i2;
        this.b = view;
        this.c = obj;
    }

    public jg0(b bVar, View view) {
        this.a = 0;
        this.c = bVar;
        this.b = view;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
