package defpackage;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q77 {
    public static Icon a(Notification notification) {
        return notification.getLargeIcon();
    }

    public static Icon b(Notification notification) {
        return notification.getSmallIcon();
    }
}
