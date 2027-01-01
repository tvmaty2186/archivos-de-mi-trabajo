package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ez1 {
    public final ICustomTabsCallback a;
    public final PendingIntent b;

    public ez1(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        if (iCustomTabsCallback == null && pendingIntent == null) {
            j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.a = iCustomTabsCallback;
        this.b = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ez1) {
            ez1 ez1Var = (ez1) obj;
            PendingIntent pendingIntent = ez1Var.b;
            PendingIntent pendingIntent2 = this.b;
            if ((pendingIntent2 == null) == (pendingIntent == null)) {
                if (pendingIntent2 != null) {
                    return pendingIntent2.equals(pendingIntent);
                }
                ICustomTabsCallback iCustomTabsCallback = this.a;
                if (iCustomTabsCallback == null) {
                    j2b.h("CustomTabSessionToken must have valid binder or pending session");
                    return false;
                }
                IBinder iBinderAsBinder = iCustomTabsCallback.asBinder();
                ICustomTabsCallback iCustomTabsCallback2 = ez1Var.a;
                if (iCustomTabsCallback2 != null) {
                    return iBinderAsBinder.equals(iCustomTabsCallback2.asBinder());
                }
                j2b.h("CustomTabSessionToken must have valid binder or pending session");
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.b;
        if (pendingIntent != null) {
            return pendingIntent.hashCode();
        }
        ICustomTabsCallback iCustomTabsCallback = this.a;
        if (iCustomTabsCallback != null) {
            return iCustomTabsCallback.asBinder().hashCode();
        }
        j2b.h("CustomTabSessionToken must have valid binder or pending session");
        return 0;
    }
}
