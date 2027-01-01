package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ybb implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final HashMap d = new HashMap();
    public final WeakReference a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final AtomicBoolean c = new AtomicBoolean(false);

    public ybb(Activity activity) {
        this.a = new WeakReference(activity);
    }

    public final void a() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            rz9 rz9Var = new rz9(this, 24);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                rz9Var.run();
            } else {
                this.b.post(rz9Var);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
