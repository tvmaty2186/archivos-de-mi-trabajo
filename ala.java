package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.service.notification.StatusBarNotification;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.browser.trusted.TrustedWebActivityService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ala extends ITrustedWebActivityService.Stub {
    public final /* synthetic */ TrustedWebActivityService a;

    public ala(TrustedWebActivityService trustedWebActivityService) {
        this.a = trustedWebActivityService;
    }

    public final void F() {
        TrustedWebActivityService trustedWebActivityService = this.a;
        int i2 = trustedWebActivityService.b;
        if (i2 == -1) {
            trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            trustedWebActivityService.b();
            throw null;
        }
        if (i2 == Binder.getCallingUid()) {
            return;
        }
        m53.i("Caller is not verified as Trusted Web Activity provider.");
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final Bundle areNotificationsEnabled(Bundle bundle) {
        boolean zA;
        F();
        n39.j(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
        String string = bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME");
        TrustedWebActivityService trustedWebActivityService = this.a;
        if (trustedWebActivityService.a == null) {
            j2b.h("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
            return null;
        }
        if (r87.a(new y87(trustedWebActivityService).b)) {
            zA = Build.VERSION.SDK_INT < 26 ? true : x20.A(trustedWebActivityService.a, TrustedWebActivityService.a(string));
        } else {
            zA = false;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", zA);
        return bundle2;
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final void cancelNotification(Bundle bundle) {
        F();
        n39.j(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
        n39.j(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
        String string = bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG");
        int i2 = bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID");
        NotificationManager notificationManager = this.a.a;
        if (notificationManager != null) {
            notificationManager.cancel(string, i2);
        } else {
            j2b.h("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final Bundle extraCommand(String str, Bundle bundle, IBinder iBinder) {
        F();
        if (iBinder == null) {
            return null;
        }
        ITrustedWebActivityCallback.Stub.asInterface(iBinder);
        return null;
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final Bundle getActiveNotifications() {
        F();
        NotificationManager notificationManager = this.a.a;
        if (notificationManager == null) {
            j2b.h("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
            return null;
        }
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", activeNotifications);
        return bundle;
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final Bundle getSmallIconBitmap() {
        F();
        TrustedWebActivityService trustedWebActivityService = this.a;
        int iC = trustedWebActivityService.c();
        Bundle bundle = new Bundle();
        if (iC == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(trustedWebActivityService.getResources(), iC));
        return bundle;
    }

    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final int getSmallIconId() {
        F();
        return this.a.c();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0057 A[PHI: r2
      0x0057: PHI (r2v3 android.app.Notification) = (r2v2 android.app.Notification), (r2v4 android.app.Notification) binds: [B:8:0x0042, B:10:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.support.customtabs.trusted.ITrustedWebActivityService
    public final Bundle notifyNotificationWithChannel(Bundle bundle) {
        F();
        n39.j(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
        n39.j(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
        n39.j(bundle, "android.support.customtabs.trusted.NOTIFICATION");
        n39.j(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
        String string = bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG");
        int i2 = bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID");
        Notification notificationF = (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION");
        String string2 = bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME");
        TrustedWebActivityService trustedWebActivityService = this.a;
        if (trustedWebActivityService.a == null) {
            j2b.h("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
            return null;
        }
        boolean z = false;
        if (r87.a(new y87(trustedWebActivityService).b)) {
            if (Build.VERSION.SDK_INT >= 26) {
                String strA = TrustedWebActivityService.a(string2);
                notificationF = x20.f(trustedWebActivityService, trustedWebActivityService.a, notificationF, strA, string2);
                if (x20.A(trustedWebActivityService.a, strA)) {
                    trustedWebActivityService.a.notify(string, i2, notificationF);
                    z = true;
                }
            } else {
                trustedWebActivityService.a.notify(string, i2, notificationF);
                z = true;
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", z);
        return bundle2;
    }
}
