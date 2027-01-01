package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import com.newleaf.app.android.victor.notification.PushChannel;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class p87 {
    public static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public static String a(Context context, PushChannel pushChannel, y87 y87Var) {
        int i2;
        context.getClass();
        pushChannel.getClass();
        y87Var.getClass();
        NotificationManager notificationManager = y87Var.b;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26 && context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 26) {
                String str = pushChannel.getChannelName() + "_channel_id";
                if ((i3 >= 26 ? s87.i(notificationManager, str) : null) == null) {
                    int importance = pushChannel.getImportance();
                    if (importance != 1) {
                        i2 = 2;
                        if (importance != 2) {
                            i2 = 3;
                            if (importance != 3) {
                                i2 = 5;
                            }
                        }
                    } else {
                        i2 = 1;
                    }
                    NotificationChannel notificationChannel = new NotificationChannel(str, pushChannel.getChannelName(), i2);
                    notificationChannel.setLockscreenVisibility(1);
                    notificationChannel.enableLights(true);
                    notificationChannel.enableVibration(pushChannel.getVibrate());
                    notificationChannel.setShowBadge(pushChannel.getShowBadge());
                    String soundName = pushChannel.getSoundName();
                    if (soundName == null) {
                        notificationChannel.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    } else if (soundName.length() > 0) {
                        notificationChannel.setSound(Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + soundName), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    } else {
                        notificationChannel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    }
                    String groupName = pushChannel.getGroupName();
                    if (groupName != null && groupName.length() != 0) {
                        String str2 = pushChannel.getGroupName() + "_channel_group_id";
                        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(str2, pushChannel.getGroupName());
                        if (i3 >= 26) {
                            s87.b(notificationManager, notificationChannelGroup);
                        }
                        notificationChannel.setGroup(str2);
                    }
                    if (i3 >= 26) {
                        s87.a(notificationManager, notificationChannel);
                    }
                }
                return str;
            }
            return null;
        } catch (Exception e) {
            yz0.p("FCMDisplayNotification-->createChannel() exception-->", e);
            return null;
        }
    }
}
