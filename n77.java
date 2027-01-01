package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n77 {
    @Nullable
    public static o77 a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
        w83 w83Var;
        if (bubbleMetadata == null) {
            return null;
        }
        if (bubbleMetadata.getShortcutId() != null) {
            String shortcutId = bubbleMetadata.getShortcutId();
            w83Var = new w83();
            if (TextUtils.isEmpty(shortcutId)) {
                j2b.o("Bubble requires a non-null shortcut id");
                return null;
            }
            w83Var.d = shortcutId;
        } else {
            PendingIntent intent = bubbleMetadata.getIntent();
            Icon icon = bubbleMetadata.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            IconCompat iconCompatA = dr4.a(icon);
            w83Var = new w83();
            if (intent == null) {
                j2b.o("Bubble requires non-null pending intent");
                return null;
            }
            w83Var.e = intent;
            w83Var.f = iconCompatA;
        }
        w83Var.c(1, bubbleMetadata.getAutoExpandBubble());
        w83Var.g = bubbleMetadata.getDeleteIntent();
        w83Var.c(2, bubbleMetadata.isNotificationSuppressed());
        if (bubbleMetadata.getDesiredHeight() != 0) {
            w83Var.a = Math.max(bubbleMetadata.getDesiredHeight(), 0);
            w83Var.b = 0;
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            w83Var.b = bubbleMetadata.getDesiredHeightResId();
            w83Var.a = 0;
        }
        IconCompat iconCompat = (IconCompat) w83Var.f;
        PendingIntent pendingIntent = (PendingIntent) w83Var.e;
        String str = w83Var.d;
        if (str == null && pendingIntent == null) {
            j2b.o("Must supply pending intent or shortcut to bubble");
            return null;
        }
        if (str == null && iconCompat == null) {
            j2b.o("Must supply an icon or shortcut for the bubble");
            return null;
        }
        PendingIntent pendingIntent2 = (PendingIntent) w83Var.g;
        int i2 = w83Var.a;
        int i3 = w83Var.b;
        int i4 = w83Var.c;
        o77 o77Var = new o77();
        o77Var.a = pendingIntent;
        o77Var.c = iconCompat;
        o77Var.d = i2;
        o77Var.e = i3;
        o77Var.b = pendingIntent2;
        o77Var.g = str;
        o77Var.f = i4;
        return o77Var;
    }

    @Nullable
    public static Notification.BubbleMetadata b(@Nullable o77 o77Var) {
        Notification.BubbleMetadata.Builder builder;
        if (o77Var == null) {
            return null;
        }
        String str = o77Var.g;
        if (str != null) {
            builder = new Notification.BubbleMetadata.Builder(str);
        } else {
            PendingIntent pendingIntent = o77Var.a;
            IconCompat iconCompat = o77Var.c;
            iconCompat.getClass();
            builder = new Notification.BubbleMetadata.Builder(pendingIntent, dr4.g(iconCompat, null));
        }
        builder.setDeleteIntent(o77Var.b).setAutoExpandBubble((o77Var.f & 1) != 0).setSuppressNotification((o77Var.f & 2) != 0);
        int i2 = o77Var.d;
        if (i2 != 0) {
            builder.setDesiredHeight(i2);
        }
        int i3 = o77Var.e;
        if (i3 != 0) {
            builder.setDesiredHeightResId(i3);
        }
        return builder.build();
    }
}
