package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m77 {
    @Nullable
    public static o77 a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
        int desiredHeightResId;
        if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
            return null;
        }
        PendingIntent intent = bubbleMetadata.getIntent();
        Icon icon = bubbleMetadata.getIcon();
        PorterDuff.Mode mode = IconCompat.k;
        IconCompat iconCompatA = dr4.a(icon);
        if (intent == null) {
            j2b.o("Bubble requires non-null pending intent");
            return null;
        }
        boolean autoExpandBubble = bubbleMetadata.getAutoExpandBubble();
        PendingIntent deleteIntent = bubbleMetadata.getDeleteIntent();
        int i2 = bubbleMetadata.isNotificationSuppressed() ? (autoExpandBubble ? 1 : 0) | 2 : (autoExpandBubble ? 1 : 0) & (-3);
        int i3 = 0;
        int iMax = bubbleMetadata.getDesiredHeight() != 0 ? Math.max(bubbleMetadata.getDesiredHeight(), 0) : 0;
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            desiredHeightResId = bubbleMetadata.getDesiredHeightResId();
        } else {
            desiredHeightResId = 0;
            i3 = iMax;
        }
        o77 o77Var = new o77();
        o77Var.a = intent;
        o77Var.c = iconCompatA;
        o77Var.d = i3;
        o77Var.e = desiredHeightResId;
        o77Var.b = deleteIntent;
        o77Var.g = null;
        o77Var.f = i2;
        return o77Var;
    }

    @Nullable
    public static Notification.BubbleMetadata b(@Nullable o77 o77Var) {
        PendingIntent pendingIntent;
        if (o77Var == null || (pendingIntent = o77Var.a) == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder();
        IconCompat iconCompat = o77Var.c;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder suppressNotification = builder.setIcon(dr4.g(iconCompat, null)).setIntent(pendingIntent).setDeleteIntent(o77Var.b).setAutoExpandBubble((o77Var.f & 1) != 0).setSuppressNotification((o77Var.f & 2) != 0);
        int i2 = o77Var.d;
        if (i2 != 0) {
            suppressNotification.setDesiredHeight(i2);
        }
        int i3 = o77Var.e;
        if (i3 != 0) {
            suppressNotification.setDesiredHeightResId(i3);
        }
        return suppressNotification.build();
    }
}
