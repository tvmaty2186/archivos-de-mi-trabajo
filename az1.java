package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import androidx.browser.customtabs.CustomTabsService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class az1 extends ICustomTabsService.Stub {
    public final /* synthetic */ CustomTabsService a;

    public az1(CustomTabsService customTabsService) {
        this.a = customTabsService;
    }

    public static PendingIntent F(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
        bundle.remove("android.support.customtabs.extra.SESSION_ID");
        return pendingIntent;
    }

    public final boolean G(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        try {
            zy1 zy1Var = new zy1(this, new ez1(iCustomTabsCallback, pendingIntent), 0);
            synchronized (this.a.a) {
                iCustomTabsCallback.asBinder().linkToDeath(zy1Var, 0);
                this.a.a.put(iCustomTabsCallback.asBinder(), zy1Var);
            }
            return this.a.c();
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final Bundle extraCommand(String str, Bundle bundle) {
        return this.a.a();
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean isEngagementSignalsApiAvailable(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return false;
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean mayLaunchUrl(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return this.a.b();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean newAuthTabSession(IAuthTabCallback iAuthTabCallback, Bundle bundle) {
        try {
            zy1 zy1Var = new zy1(this, new x30(iAuthTabCallback, F(bundle)), 1);
            synchronized (this.a.a) {
                iAuthTabCallback.asBinder().linkToDeath(zy1Var, 0);
                this.a.a.put(iAuthTabCallback.asBinder(), zy1Var);
            }
            return false;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean newSession(ICustomTabsCallback iCustomTabsCallback) {
        return G(iCustomTabsCallback, null);
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean newSessionWithExtras(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        return G(iCustomTabsCallback, F(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final int postMessage(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return this.a.d();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return 0;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final void prefetch(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback == null && pendingIntentF == null) {
            j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{uri}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        Collections.unmodifiableList(arrayList);
        ofa.m(bundle);
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final void prefetchWithMultipleUrls(ICustomTabsCallback iCustomTabsCallback, List list, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback == null && pendingIntentF == null) {
            j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        } else {
            ofa.m(bundle);
        }
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean receiveFile(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i2, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return this.a.e();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean requestPostMessageChannel(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
        if (iCustomTabsCallback != null) {
            new Bundle();
            return this.a.f();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean requestPostMessageChannelWithExtras(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback == null && pendingIntentF == null) {
            j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
            return false;
        }
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
            }
        }
        return this.a.f();
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean setEngagementSignalsCallback(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
        IEngagementSignalsCallback.Stub.asInterface(iBinder);
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return false;
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean updateVisuals(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return this.a.g();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean validateRelationship(ICustomTabsCallback iCustomTabsCallback, int i2, Uri uri, Bundle bundle) {
        PendingIntent pendingIntentF = F(bundle);
        if (iCustomTabsCallback != null || pendingIntentF != null) {
            return this.a.h();
        }
        j2b.h("CustomTabsSessionToken must have either a session id or a callback (or both).");
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public final boolean warmup(long j) {
        return this.a.i();
    }
}
