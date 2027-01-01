package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xt {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, du duVar) {
        Objects.requireNonNull(duVar);
        yb ybVar = new yb(duVar, 1);
        cp.e(obj).registerOnBackInvokedCallback(1000000, ybVar);
        return ybVar;
    }

    public static void c(Object obj, Object obj2) {
        cp.e(obj).unregisterOnBackInvokedCallback(cp.d(obj2));
    }
}
