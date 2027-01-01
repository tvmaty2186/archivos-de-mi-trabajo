package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;
import android.support.customtabs.IAuthTabCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x30 {
    public final IAuthTabCallback a;
    public final PendingIntent b;

    public x30(IAuthTabCallback iAuthTabCallback, PendingIntent pendingIntent) {
        if (iAuthTabCallback == null && pendingIntent == null) {
            j2b.h("AuthTabSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.a = iAuthTabCallback;
        this.b = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x30) {
            x30 x30Var = (x30) obj;
            PendingIntent pendingIntent = x30Var.b;
            PendingIntent pendingIntent2 = this.b;
            if ((pendingIntent2 == null) == (pendingIntent == null)) {
                if (pendingIntent2 != null) {
                    return pendingIntent2.equals(pendingIntent);
                }
                IAuthTabCallback iAuthTabCallback = this.a;
                if (iAuthTabCallback == null) {
                    j2b.h("AuthTabSessionToken must have valid binder or pending session");
                    return false;
                }
                IBinder iBinderAsBinder = iAuthTabCallback.asBinder();
                IAuthTabCallback iAuthTabCallback2 = x30Var.a;
                if (iAuthTabCallback2 != null) {
                    return iBinderAsBinder.equals(iAuthTabCallback2.asBinder());
                }
                j2b.h("AuthTabSessionToken must have valid binder or pending session");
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
        IAuthTabCallback iAuthTabCallback = this.a;
        if (iAuthTabCallback != null) {
            return iAuthTabCallback.asBinder().hashCode();
        }
        j2b.h("AuthTabSessionToken must have valid binder or pending session");
        return 0;
    }
}
