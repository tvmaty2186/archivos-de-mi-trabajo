package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r77 {
    public String A;
    public Bundle B;
    public int C;
    public int D;
    public final Notification E;
    public RemoteViews F;
    public RemoteViews G;
    public String H;
    public int I;
    public final String J;
    public final hy5 K;
    public long L;
    public int M;
    public final boolean N;
    public final o77 O;
    public final Notification P;
    public boolean Q;
    public final Icon R;
    public final ArrayList S;
    public final Context a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f4019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IconCompat f4020i;
    public CharSequence j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public g87 o;
    public final CharSequence p;
    public final CharSequence q;
    public int r;
    public int s;
    public boolean t;
    public String u;
    public boolean v;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:4:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v70, types: [androidx.core.graphics.drawable.IconCompat] */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.core.graphics.drawable.IconCompat] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public r77(Context context, Notification notification) {
        g87 f87Var;
        Bundle bundle;
        ArrayList parcelableArrayList;
        z67 z67Var;
        Set<String> setB;
        this(context, NotificationCompat.getChannelId(notification));
        Bundle bundle2 = notification.extras;
        Bundle extras = NotificationCompat.getExtras(notification);
        int i2 = 2;
        boolean z = false;
        ?? r8 = 0;
        if (extras != null) {
            String string = extras.getString(NotificationCompat.EXTRA_COMPAT_TEMPLATE);
            if (string != null) {
                switch (string) {
                    case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                        f87Var = new y77();
                        break;
                    case "androidx.core.app.NotificationCompat$BigPictureStyle":
                        f87Var = new k77();
                        break;
                    case "androidx.core.app.NotificationCompat$CallStyle":
                        f87Var = new w77();
                        break;
                    case "androidx.core.app.NotificationCompat$InboxStyle":
                        f87Var = new l77(1);
                        break;
                    case "androidx.core.app.NotificationCompat$BigTextStyle":
                        f87Var = new l77(z);
                        break;
                    case "androidx.core.app.NotificationCompat$MessagingStyle":
                        f87Var = new f87();
                        break;
                    default:
                        f87Var = null;
                        break;
                }
            } else {
                f87Var = null;
            }
            if (f87Var == null) {
                if (extras.containsKey(NotificationCompat.EXTRA_SELF_DISPLAY_NAME) || extras.containsKey(NotificationCompat.EXTRA_MESSAGING_STYLE_USER)) {
                    f87Var = new f87();
                } else if (extras.containsKey(NotificationCompat.EXTRA_PICTURE) || extras.containsKey(NotificationCompat.EXTRA_PICTURE_ICON)) {
                    f87Var = new k77();
                } else if (extras.containsKey(NotificationCompat.EXTRA_BIG_TEXT)) {
                    f87Var = new l77(z);
                } else if (extras.containsKey(NotificationCompat.EXTRA_TEXT_LINES)) {
                    f87Var = new l77(1);
                } else if (extras.containsKey(NotificationCompat.EXTRA_CALL_TYPE)) {
                    f87Var = new w77();
                } else {
                    String string2 = extras.getString(NotificationCompat.EXTRA_TEMPLATE);
                    if (string2 == null) {
                        f87Var = null;
                    } else if (string2.equals(Notification.BigPictureStyle.class.getName())) {
                        f87Var = new k77();
                    } else if (string2.equals(Notification.BigTextStyle.class.getName())) {
                        f87Var = new l77(z);
                    } else if (string2.equals(Notification.InboxStyle.class.getName())) {
                        f87Var = new l77(1);
                    } else if (string2.equals(Notification.MessagingStyle.class.getName())) {
                        f87Var = new f87();
                    } else if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                        f87Var = new y77();
                    } else {
                        f87Var = null;
                    }
                }
            }
            if (f87Var == null) {
                f87Var = null;
            } else {
                try {
                    f87Var.h(extras);
                } catch (ClassCastException unused) {
                    f87Var = null;
                }
            }
        } else {
            f87Var = null;
        }
        this.e = c(NotificationCompat.getContentTitle(notification));
        this.f = c(NotificationCompat.getContentText(notification));
        this.j = c(NotificationCompat.getContentInfo(notification));
        this.p = c(NotificationCompat.getSubText(notification));
        this.q = c(NotificationCompat.getSettingsText(notification));
        q(f87Var);
        this.u = NotificationCompat.getGroup(notification);
        this.v = NotificationCompat.isGroupSummary(notification);
        this.K = NotificationCompat.getLocusId(notification);
        this.P.when = notification.when;
        this.m = NotificationCompat.getShowWhen(notification);
        this.n = NotificationCompat.getUsesChronometer(notification);
        j(16, NotificationCompat.getAutoCancel(notification));
        j(8, NotificationCompat.getOnlyAlertOnce(notification));
        j(2, NotificationCompat.getOngoing(notification));
        this.x = NotificationCompat.getLocalOnly(notification);
        k(notification.largeIcon);
        this.I = NotificationCompat.getBadgeIconType(notification);
        this.A = NotificationCompat.getCategory(notification);
        this.O = NotificationCompat.getBubbleMetadata(notification);
        this.k = notification.number;
        r(notification.tickerText);
        this.g = notification.contentIntent;
        this.P.deleteIntent = notification.deleteIntent;
        PendingIntent pendingIntent = notification.fullScreenIntent;
        boolean highPriority = NotificationCompat.getHighPriority(notification);
        this.f4019h = pendingIntent;
        j(128, highPriority);
        Uri uri = notification.sound;
        int i3 = notification.audioStreamType;
        Notification notification2 = this.P;
        notification2.sound = uri;
        notification2.audioStreamType = i3;
        notification2.audioAttributes = p77.a(p77.d(p77.c(p77.b(), 4), i3));
        this.P.vibrate = notification.vibrate;
        l(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        i(notification.defaults);
        this.l = notification.priority;
        this.C = NotificationCompat.getColor(notification);
        this.D = NotificationCompat.getVisibility(notification);
        this.E = NotificationCompat.getPublicVersion(notification);
        this.w = NotificationCompat.getSortKey(notification);
        this.L = NotificationCompat.getTimeoutAfter(notification);
        this.J = NotificationCompat.getShortcutId(notification);
        int i4 = bundle2.getInt(NotificationCompat.EXTRA_PROGRESS_MAX);
        int i5 = bundle2.getInt(NotificationCompat.EXTRA_PROGRESS);
        boolean z2 = bundle2.getBoolean(NotificationCompat.EXTRA_PROGRESS_INDETERMINATE);
        this.r = i4;
        this.s = i5;
        this.t = z2;
        this.N = NotificationCompat.getAllowSystemGeneratedContextualActions(notification);
        int i6 = notification.icon;
        int i7 = notification.iconLevel;
        Notification notification3 = this.P;
        notification3.icon = i6;
        notification3.iconLevel = i7;
        if (notification.extras == null) {
            bundle = null;
        } else {
            bundle = new Bundle(notification.extras);
            bundle.remove(NotificationCompat.EXTRA_TITLE);
            bundle.remove(NotificationCompat.EXTRA_TEXT);
            bundle.remove(NotificationCompat.EXTRA_INFO_TEXT);
            bundle.remove(NotificationCompat.EXTRA_SUB_TEXT);
            bundle.remove(NotificationCompat.EXTRA_CHANNEL_ID);
            bundle.remove(NotificationCompat.EXTRA_CHANNEL_GROUP_ID);
            bundle.remove(NotificationCompat.EXTRA_SHOW_WHEN);
            bundle.remove(NotificationCompat.EXTRA_PROGRESS);
            bundle.remove(NotificationCompat.EXTRA_PROGRESS_MAX);
            bundle.remove(NotificationCompat.EXTRA_PROGRESS_INDETERMINATE);
            bundle.remove(NotificationCompat.EXTRA_CHRONOMETER_COUNT_DOWN);
            bundle.remove(NotificationCompat.EXTRA_COLORIZED);
            bundle.remove(NotificationCompat.EXTRA_PEOPLE_LIST);
            bundle.remove(NotificationCompat.EXTRA_PEOPLE);
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle3 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle3 != null) {
                Bundle bundle4 = new Bundle(bundle3);
                bundle4.remove("invisible_actions");
                bundle.putBundle("android.car.EXTENSIONS", bundle4);
            }
            if (f87Var != null) {
                f87Var.e(bundle);
            }
        }
        if (bundle != null) {
            Bundle bundle5 = this.B;
            if (bundle5 == null) {
                this.B = new Bundle(bundle);
            } else {
                bundle5.putAll(bundle);
            }
        }
        this.R = q77.b(notification);
        Icon iconA = q77.a(notification);
        if (iconA != null) {
            PorterDuff.Mode mode = IconCompat.k;
            this.f4020i = dr4.a(iconA);
        }
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null && actionArr.length != 0) {
            int length = actionArr.length;
            int i8 = 0;
            while (i8 < length) {
                Notification.Action action = actionArr[i8];
                if (u67.a(action) != null) {
                    Icon iconA2 = u67.a(action);
                    PorterDuff.Mode mode2 = IconCompat.k;
                    z67Var = new z67((dr4.d(iconA2) == i2 && dr4.b(iconA2) == 0) ? r8 : dr4.a(iconA2), action.title, action.actionIntent);
                } else {
                    int i9 = action.icon;
                    z67Var = new z67(i9 == 0 ? r8 : IconCompat.c(r8, "", i9), action.title, action.actionIntent, new Bundle());
                }
                RemoteInput[] remoteInputArrB = t67.b(action);
                if (remoteInputArrB != null && remoteInputArrB.length != 0) {
                    int length2 = remoteInputArrB.length;
                    int i10 = 0;
                    while (i10 < length2) {
                        RemoteInput remoteInput = remoteInputArrB[i10];
                        String resultKey = remoteInput.getResultKey();
                        ?? r28 = r8;
                        HashSet hashSet = new HashSet();
                        Bundle bundle6 = new Bundle();
                        if (resultKey == null) {
                            r8 = r8;
                            zg0.p("Result key can't be null");
                            throw r28;
                        }
                        CharSequence label = remoteInput.getLabel();
                        CharSequence[] choices = remoteInput.getChoices();
                        boolean allowFreeFormInput = remoteInput.getAllowFreeFormInput();
                        RemoteInput[] remoteInputArr = remoteInputArrB;
                        Bundle extras2 = remoteInput.getExtras();
                        if (extras2 != null) {
                            r8 = r8;
                            bundle6.putAll(extras2);
                        }
                        r8 = r8;
                        if (Build.VERSION.SDK_INT >= 26 && (setB = wr8.b(remoteInput)) != null) {
                            Iterator<String> it = setB.iterator();
                            while (it.hasNext()) {
                                hashSet.add(it.next());
                            }
                        }
                        yr8 yr8Var = new yr8(resultKey, label, choices, allowFreeFormInput, Build.VERSION.SDK_INT >= 29 ? xr8.a(remoteInput) : 0, bundle6, hashSet);
                        if (z67Var.f == null) {
                            z67Var.f = new ArrayList();
                        }
                        z67Var.f.add(yr8Var);
                        i10++;
                        r8 = r28;
                        remoteInputArrB = remoteInputArr;
                    }
                    r8 = r8;
                }
                ?? r29 = r8;
                z67Var.d = v67.a(action);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    z67Var.g = w67.a(action);
                }
                if (i11 >= 29) {
                    z67Var.f4702i = x67.a(action);
                }
                if (i11 >= 31) {
                    z67Var.j = y67.a(action);
                }
                Bundle bundleA = t67.a(action);
                if (bundleA != null) {
                    z67Var.e.putAll(bundleA);
                }
                this.b.add(z67Var.a());
                i8++;
                actionArr = actionArr;
                r8 = r29;
                i2 = 2;
            }
        }
        List<a77> invisibleActions = NotificationCompat.getInvisibleActions(notification);
        if (!invisibleActions.isEmpty()) {
            for (a77 a77Var : invisibleActions) {
                if (a77Var != null) {
                    this.d.add(a77Var);
                }
            }
        }
        String[] stringArray = notification.extras.getStringArray(NotificationCompat.EXTRA_PEOPLE);
        if (stringArray != null && stringArray.length != 0) {
            for (String str : stringArray) {
                if (str != null && !str.isEmpty()) {
                    this.S.add(str);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList(NotificationCompat.EXTRA_PEOPLE_LIST)) != null && !parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = parcelableArrayList.get(i12);
                i12++;
                sp7 sp7VarA = rp7.a(l57.e(obj));
                if (sp7VarA != null) {
                    this.c.add(sp7VarA);
                }
            }
        }
        if (bundle2.containsKey(NotificationCompat.EXTRA_CHRONOMETER_COUNT_DOWN)) {
            boolean z3 = bundle2.getBoolean(NotificationCompat.EXTRA_CHRONOMETER_COUNT_DOWN);
            if (this.B == null) {
                this.B = new Bundle();
            }
            this.B.putBoolean(NotificationCompat.EXTRA_CHRONOMETER_COUNT_DOWN, z3);
        }
        if (Build.VERSION.SDK_INT < 26 || !bundle2.containsKey(NotificationCompat.EXTRA_COLORIZED)) {
            return;
        }
        this.y = bundle2.getBoolean(NotificationCompat.EXTRA_COLORIZED);
        this.z = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i2, String str, PendingIntent pendingIntent) {
        this.b.add(new a77(i2 != 0 ? IconCompat.c(null, "", i2) : null, (CharSequence) str, pendingIntent, new Bundle(), (yr8[]) null, true, 0, true, false, false));
    }

    public final Notification b() {
        Notification notificationBuild;
        Bundle extras;
        rha rhaVar = new rha(this);
        r77 r77Var = (r77) rhaVar.f;
        g87 g87Var = r77Var.o;
        if (g87Var != null) {
            g87Var.b(rhaVar);
        }
        int i2 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) rhaVar.e;
        if (i2 >= 26) {
            notificationBuild = builder.build();
        } else {
            Notification notificationBuild2 = builder.build();
            int i3 = rhaVar.b;
            if (i3 != 0) {
                if (h87.f(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && i3 == 2) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
                if (h87.f(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && i3 == 1) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
            }
            notificationBuild = notificationBuild2;
        }
        RemoteViews remoteViews = r77Var.F;
        if (remoteViews != null) {
            notificationBuild.contentView = remoteViews;
        }
        if (g87Var != null) {
            r77Var.o.getClass();
        }
        if (g87Var != null && (extras = NotificationCompat.getExtras(notificationBuild)) != null) {
            g87Var.a(extras);
        }
        return notificationBuild;
    }

    public final void d(boolean z) {
        j(16, z);
    }

    public final void e(String str) {
        this.H = str;
    }

    public final void f(PendingIntent pendingIntent) {
        this.g = pendingIntent;
    }

    public final void g(CharSequence charSequence) {
        this.f = c(charSequence);
    }

    public final void h(CharSequence charSequence) {
        this.e = c(charSequence);
    }

    public final void i(int i2) {
        Notification notification = this.P;
        notification.defaults = i2;
        if ((i2 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void j(int i2, boolean z) {
        Notification notification = this.P;
        if (z) {
            notification.flags = i2 | notification.flags;
        } else {
            notification.flags = (~i2) & notification.flags;
        }
    }

    public final void k(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            Bitmap bitmapReduceLargeIconSize = NotificationCompat.reduceLargeIconSize(this.a, bitmap);
            PorterDuff.Mode mode = IconCompat.k;
            bitmapReduceLargeIconSize.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmapReduceLargeIconSize;
            iconCompat = iconCompat2;
        }
        this.f4020i = iconCompat;
    }

    public final void l(int i2, int i3, int i4) {
        Notification notification = this.P;
        notification.ledARGB = i2;
        notification.ledOnMS = i3;
        notification.ledOffMS = i4;
        notification.flags = ((i3 == 0 || i4 == 0) ? 0 : 1) | (notification.flags & (-2));
    }

    public final void m() {
        this.x = true;
    }

    public final void n() {
        this.l = 2;
    }

    public final void o(int i2) {
        this.P.icon = i2;
    }

    public final void p(Uri uri) {
        Notification notification = this.P;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = p77.a(p77.e(p77.c(p77.b(), 4), 5));
    }

    public final void q(g87 g87Var) {
        if (this.o != g87Var) {
            this.o = g87Var;
            if (g87Var == null || ((r77) g87Var.b) == this) {
                return;
            }
            g87Var.b = this;
            q(g87Var);
        }
    }

    public final void r(CharSequence charSequence) {
        this.P.tickerText = c(charSequence);
    }

    public final void s(long j) {
        this.P.when = j;
    }

    public r77(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.m = true;
        this.x = false;
        this.C = 0;
        this.D = 0;
        this.I = 0;
        this.M = 0;
        Notification notification = new Notification();
        this.P = notification;
        this.a = context;
        this.H = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.l = 0;
        this.S = new ArrayList();
        this.N = true;
    }

    public r77(Context context) {
        this(context, (String) null);
    }
}
