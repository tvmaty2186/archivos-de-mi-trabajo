package defpackage;

import android.os.IBinder;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import androidx.browser.customtabs.CustomTabsService;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zy1 implements IBinder.DeathRecipient {
    public final /* synthetic */ int a;
    public final /* synthetic */ az1 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zy1(az1 az1Var, Object obj, int i2) {
        this.a = i2;
        this.b = az1Var;
        this.c = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        IBinder iBinderAsBinder = null;
        switch (this.a) {
            case 0:
                az1 az1Var = this.b;
                ez1 ez1Var = (ez1) this.c;
                CustomTabsService customTabsService = az1Var.a;
                try {
                    synchronized (customTabsService.a) {
                        try {
                            ICustomTabsCallback iCustomTabsCallback = ez1Var.a;
                            if (iCustomTabsCallback != null) {
                                iBinderAsBinder = iCustomTabsCallback.asBinder();
                            }
                            if (iBinderAsBinder == null) {
                                return;
                            }
                            iBinderAsBinder.unlinkToDeath((IBinder.DeathRecipient) customTabsService.a.get(iBinderAsBinder), 0);
                            customTabsService.a.remove(iBinderAsBinder);
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (NoSuchElementException unused) {
                    return;
                }
            default:
                az1 az1Var2 = this.b;
                x30 x30Var = (x30) this.c;
                CustomTabsService customTabsService2 = az1Var2.a;
                try {
                    synchronized (customTabsService2.a) {
                        try {
                            IAuthTabCallback iAuthTabCallback = x30Var.a;
                            if (iAuthTabCallback != null) {
                                iBinderAsBinder = iAuthTabCallback.asBinder();
                            }
                            if (iBinderAsBinder == null) {
                                return;
                            }
                            iBinderAsBinder.unlinkToDeath((IBinder.DeathRecipient) customTabsService2.a.get(iBinderAsBinder), 0);
                            customTabsService2.a.remove(iBinderAsBinder);
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (NoSuchElementException unused2) {
                    return;
                }
        }
    }
}
