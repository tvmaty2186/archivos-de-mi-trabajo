package defpackage;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.unity3d.ads.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ci1 {
    public static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX WARN: Code duplicated, block: B:124:0x0285  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:188:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    public static pz a(FirebaseMessagingService firebaseMessagingService, iy4 iy4Var) {
        Bundle bundle;
        String string;
        int identifier;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        int i2;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
        }
        String strY = iy4Var.Y("gcm.n.android_channel_id");
        Long lValueOf = null;
        if (Build.VERSION.SDK_INT < 26) {
            strY = null;
        } else {
            try {
                if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion < 26) {
                    strY = null;
                } else {
                    NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                    if (TextUtils.isEmpty(strY) || notificationManager.getNotificationChannel(strY) == null) {
                        strY = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (TextUtils.isEmpty(strY) || notificationManager.getNotificationChannel(strY) == null) {
                            strY = "fcm_fallback_notification_channel";
                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                                int identifier2 = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                                if (identifier2 == 0) {
                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                    string = "Misc";
                                } else {
                                    string = firebaseMessagingService.getString(identifier2);
                                }
                                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                            }
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String packageName = firebaseMessagingService.getPackageName();
        Resources resources = firebaseMessagingService.getResources();
        PackageManager packageManager = firebaseMessagingService.getPackageManager();
        r77 r77Var = new r77(firebaseMessagingService, strY);
        CharSequence charSequenceX = iy4Var.X(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(charSequenceX)) {
            r77Var.h(charSequenceX);
        }
        CharSequence charSequenceX2 = iy4Var.X(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(charSequenceX2)) {
            r77Var.g(charSequenceX2);
            l77 l77Var = new l77(false);
            l77Var.f = r77.c(charSequenceX2);
            r77Var.q(l77Var);
        }
        String strY2 = iy4Var.Y("gcm.n.icon");
        if (TextUtils.isEmpty(strY2) || (((identifier = resources.getIdentifier(strY2, "drawable", packageName)) == 0 || !b(resources, identifier)) && ((identifier = resources.getIdentifier(strY2, "mipmap", packageName)) == 0 || !b(resources, identifier)))) {
            int i3 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i3 == 0 || !b(resources, i3)) {
                try {
                    i3 = packageManager.getApplicationInfo(packageName, 0).icon;
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.toString();
                }
            }
            if (i3 == 0 || !b(resources, i3)) {
                i3 = R.drawable.sym_def_app_icon;
            }
            identifier = i3;
        }
        Notification notification = r77Var.P;
        notification.icon = identifier;
        String strY3 = iy4Var.Y("gcm.n.sound2");
        if (TextUtils.isEmpty(strY3)) {
            strY3 = iy4Var.Y("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strY3)) {
            defaultUri = null;
        } else if (BuildConfig.FLAVOR.equals(strY3) || resources.getIdentifier(strY3, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strY3);
        }
        if (defaultUri != null) {
            r77Var.p(defaultUri);
        }
        String strY4 = iy4Var.Y("gcm.n.click_action");
        if (TextUtils.isEmpty(strY4)) {
            String strY5 = iy4Var.Y("gcm.n.link_android");
            if (TextUtils.isEmpty(strY5)) {
                strY5 = iy4Var.Y("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strY5) ? Uri.parse(strY5) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
            }
        } else {
            launchIntentForPackage = new Intent(strY4);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        AtomicInteger atomicInteger = a;
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle2 = (Bundle) iy4Var.a;
            Bundle bundle3 = new Bundle(bundle2);
            for (String str : bundle2.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle3.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle3);
            if (iy4Var.R("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", iy4Var.c0());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        r77Var.g = activity;
        PendingIntent broadcast = !iy4Var.R("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(iy4Var.c0())), 1140850688);
        if (broadcast != null) {
            notification.deleteIntent = broadcast;
        }
        String strY6 = iy4Var.Y("gcm.n.color");
        if (TextUtils.isEmpty(strY6)) {
            i2 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i2 != 0) {
                numValueOf = Integer.valueOf(pq1.getColor(firebaseMessagingService, i2));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strY6));
            } catch (IllegalArgumentException unused2) {
                i2 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i2 != 0) {
                    try {
                        numValueOf = Integer.valueOf(pq1.getColor(firebaseMessagingService, i2));
                    } catch (Resources.NotFoundException unused3) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            r77Var.C = numValueOf.intValue();
        }
        r77Var.d(!iy4Var.R("gcm.n.sticky"));
        r77Var.x = iy4Var.R("gcm.n.local_only");
        CharSequence charSequenceY = iy4Var.Y("gcm.n.ticker");
        if (charSequenceY != null) {
            r77Var.r(charSequenceY);
        }
        Integer numS = iy4Var.S("gcm.n.notification_priority");
        if (numS == null || numS.intValue() < -2 || numS.intValue() > 2) {
            numS = null;
        }
        if (numS != null) {
            r77Var.l = numS.intValue();
        }
        Integer numS2 = iy4Var.S("gcm.n.visibility");
        if (numS2 == null || numS2.intValue() < -1 || numS2.intValue() > 1) {
            numS2 = null;
        }
        if (numS2 != null) {
            r77Var.D = numS2.intValue();
        }
        Integer numS3 = iy4Var.S("gcm.n.notification_count");
        if (numS3 == null || numS3.intValue() < 0) {
            numS3 = null;
        }
        if (numS3 != null) {
            r77Var.k = numS3.intValue();
        }
        String strY7 = iy4Var.Y("gcm.n.event_time");
        if (!TextUtils.isEmpty(strY7)) {
            try {
                lValueOf = Long.valueOf(Long.parseLong(strY7));
            } catch (NumberFormatException unused4) {
                iy4.j0("gcm.n.event_time");
            }
        }
        if (lValueOf != null) {
            r77Var.m = true;
            notification.when = lValueOf.longValue();
        }
        long[] jArrZ = iy4Var.Z();
        if (jArrZ != null) {
            notification.vibrate = jArrZ;
        }
        int[] iArrU = iy4Var.U();
        if (iArrU != null) {
            r77Var.l(iArrU[0], iArrU[1], iArrU[2]);
        }
        boolean zR = iy4Var.R("gcm.n.default_sound");
        ?? r14 = zR;
        if (iy4Var.R("gcm.n.default_vibrate_timings")) {
            r14 = (zR ? 1 : 0) | 2;
        }
        int i4 = r14;
        if (iy4Var.R("gcm.n.default_light_settings")) {
            i4 = (r14 == true ? 1 : 0) | 4;
        }
        r77Var.i(i4);
        String strY8 = iy4Var.Y("gcm.n.tag");
        if (TextUtils.isEmpty(strY8)) {
            strY8 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        return new pz(r77Var, strY8);
    }

    public static boolean b(Resources resources, int i2) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i2, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i2);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i2 + ", treating it as an invalid icon");
            return false;
        }
    }
}
