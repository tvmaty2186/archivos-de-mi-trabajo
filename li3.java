package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AtomicFile;
import android.util.DisplayMetrics;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DecodeFormat;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.notification.PushChannel;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import jp.wasabeef.glide.transformations.CropTransformation;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class li3 {
    public Context a;
    public final z87 b;
    public final y87 c;
    public float d;

    public li3(Context context, z87 z87Var) {
        context.getClass();
        this.a = context;
        this.b = z87Var;
        this.c = new y87(context);
        this.d = this.a.getResources().getDisplayMetrics().density;
    }

    public static Bitmap e(Bitmap bitmap, wg0 wg0Var) {
        try {
            Object obj = wg0Var.m.get(Bitmap.class);
            obj.getClass();
            AppConfig appConfig = AppConfig.INSTANCE;
            Object obj2 = ((via) obj).transform(appConfig.getApplication(), new nn0(a.b(appConfig.getApplication()).a, bitmap), Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            obj2.getClass();
            return (Bitmap) obj2;
        } catch (Exception unused) {
            return bitmap;
        }
    }

    public static int f() {
        int i2;
        if (gx.j("samsung") && ((i2 = Build.VERSION.SDK_INT) == 31 || i2 == 30)) {
            return R.layout.remote_views_notification_simple_image_small_s_12;
        }
        return (!gx.j("samsung") || Build.VERSION.SDK_INT > 29) ? R.layout.remote_views_notification_simple_image_small : R.layout.remote_views_notification_default_small_supper;
    }

    public static int g() {
        int i2;
        if (gx.j("samsung") && ((i2 = Build.VERSION.SDK_INT) == 31 || i2 == 30)) {
            return R.layout.remote_views_notification_default_small_s_12;
        }
        return (!gx.j("samsung") || Build.VERSION.SDK_INT > 29) ? R.layout.remote_views_notification_default_small : R.layout.remote_views_notification_default_small_supper;
    }

    public static void q(RemoteViews remoteViews, String str) {
        Lazy lazy = qy9.a;
        if (str == null) {
            str = "";
        }
        remoteViews.setTextViewText(R.id.tv_content, str);
    }

    public static void r(RemoteViews remoteViews, Bitmap bitmap) {
        if (bitmap == null) {
            remoteViews.setViewVisibility(R.id.iv_big_image, 8);
            return;
        }
        remoteViews.setViewVisibility(R.id.iv_big_image, 0);
        remoteViews.setImageViewBitmap(R.id.iv_big_image, bitmap);
        if (Build.VERSION.SDK_INT >= 31) {
            remoteViews.setViewOutlinePreferredRadius(R.id.iv_big_image, 6.0f, 1);
        }
    }

    public static void s(r77 r77Var, RemoteViews remoteViews, RemoteViews remoteViews2) {
        r77Var.q(new y77());
        if (Build.VERSION.SDK_INT < 26) {
            r77Var.P.contentView = remoteViews;
        } else {
            r77Var.F = remoteViews;
            r77Var.G = remoteViews2;
        }
    }

    public static void u(RemoteViews remoteViews, String str) {
        Lazy lazy = qy9.a;
        if (str == null) {
            str = "";
        }
        remoteViews.setTextViewText(R.id.tv_title, str);
    }

    public final void a() {
        NotificationChannel notificationChannelI;
        int i2;
        PushChannel pushChannel = this.b.g;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26 && this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 0).targetSdkVersion >= 26) {
                String str = pushChannel.getChannelName() + "_channel_id";
                y87 y87Var = this.c;
                if (i3 >= 26) {
                    notificationChannelI = s87.i(y87Var.b, str);
                } else {
                    y87Var.getClass();
                    notificationChannelI = null;
                }
                NotificationManager notificationManager = y87Var.b;
                if (notificationChannelI != null) {
                    return;
                }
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
                    notificationChannel.setSound(Uri.parse("android.resource://" + this.a.getPackageName() + "/raw/" + soundName), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                } else {
                    notificationChannel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
                String.valueOf(R.raw.reelshort_sound);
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
        } catch (Exception e) {
            yz0.p("FCMDisplayNotification-->createChannel() exception-->", e);
        }
    }

    public final PendingIntent b(Bundle bundle) {
        Intent launchIntentForPackage = this.a.getPackageManager().getLaunchIntentForPackage(this.a.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.addFlags(67108864);
        if (bundle != null) {
            launchIntentForPackage.putExtras(bundle);
        }
        Context context = this.a;
        AtomicInteger atomicInteger = p87.a;
        return PendingIntent.getActivity(context, p87.a.incrementAndGet(), launchIntentForPackage, 67108864);
    }

    public final r77 c() {
        Integer numValueOf;
        AtomicInteger atomicInteger = p87.a;
        Context context = this.a;
        z87 z87Var = this.b;
        PushChannel pushChannel = z87Var.g;
        String strA = p87.a(context, pushChannel, this.c);
        r77 r77Var = (strA == null || strA.length() == 0) ? new r77(this.a, new Notification()) : new r77(this.a, strA);
        boolean z = false;
        int i2 = i().getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i2 == 0) {
            try {
                i2 = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 0).icon;
            } catch (Exception e) {
                yz0.p("Couldn't get own application info: ", e);
            }
        }
        if (i2 == 0) {
            i2 = android.R.drawable.sym_def_app_icon;
        }
        Notification notification = r77Var.P;
        notification.icon = i2;
        int i3 = i().getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i3 != 0) {
            try {
                numValueOf = Integer.valueOf(pq1.getColor(this.a, i3));
            } catch (Resources.NotFoundException e2) {
                rv.B("Cannot find the color resource referenced in AndroidManifest. " + e2);
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            r77Var.C = numValueOf.intValue();
        }
        r77Var.h(z87Var.b);
        r77Var.g(z87Var.c);
        notification.when = System.currentTimeMillis();
        r77Var.D = 1;
        r77Var.d(true);
        int i4 = -1;
        r77Var.i(-1);
        int importance = pushChannel.getImportance();
        if (importance == 1) {
            i4 = -2;
        } else if (importance != 2) {
            i4 = importance != 3 ? 2 : 0;
        }
        r77Var.l = i4;
        if (z87Var.j) {
            r77Var.A = NotificationCompat.CATEGORY_CALL;
        }
        if (z87Var.f4708h) {
            r77Var.j(2, true);
        }
        r77Var.u = y02.i(System.currentTimeMillis(), "FCM:");
        r77Var.k = 1;
        if (Build.VERSION.SDK_INT < 26) {
            String soundName = pushChannel.getSoundName();
            if (soundName == null) {
                r77Var.p(null);
            } else if (soundName.length() > 0) {
                r77Var.p(Uri.parse("android.resource://" + this.a.getPackageName() + "/raw/" + soundName));
            } else {
                r77Var.p(Settings.System.DEFAULT_NOTIFICATION_URI);
            }
        }
        if (z87Var.q) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            calendar.set(11, 24);
            calendar.set(12, 30);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(new Date());
            calendar2.set(11, 6);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(new Date());
            if (!calendar3.before(calendar) || !calendar3.after(calendar2)) {
                z = true;
            }
        }
        r77Var.Q = z;
        r77Var.g = b(z87Var.f4709i);
        return r77Var;
    }

    public final Pair d(Bitmap bitmap) {
        z87 z87Var = this.b;
        String str = z87Var.c;
        String str2 = z87Var.b;
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), (!gx.j("samsung") || Build.VERSION.SDK_INT > 29) ? R.layout.remote_views_notification_sign_in_small : R.layout.remote_views_notification_sign_in_small_supper);
        RemoteViews remoteViews2 = new RemoteViews(this.a.getPackageName(), R.layout.remote_views_notification_sign_in_unfold);
        u(remoteViews, str2);
        q(remoteViews, str);
        u(remoteViews2, str2);
        q(remoteViews2, str);
        n(remoteViews2, z87Var.l);
        o(remoteViews2, z87Var.e);
        p(remoteViews2, z87Var.m);
        if (bitmap != null) {
            r(remoteViews, bitmap);
            r(remoteViews2, bitmap);
        }
        return new Pair(remoteViews, remoteViews2);
    }

    public final int h(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return (int) ((this.d * i2) + 0.5f);
    }

    public final Bundle i() {
        try {
            Bundle bundle = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128).metaData;
            bundle.getClass();
            return bundle;
        } catch (Exception e) {
            yz0.p("Couldn't get own application info: ", e);
            Bundle bundle2 = Bundle.EMPTY;
            bundle2.getClass();
            return bundle2;
        }
    }

    public final void j() {
        boolean zEquals;
        Context contextI;
        String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
        Bundle bundle = this.b.f4709i;
        if (bundle != null) {
            bundle.putString("cms.v.local.fcm_local_push_notification_id", strValueOf);
        }
        final int i2 = 4;
        final h63 h63Var = new h63(i2, this, strValueOf);
        final int i3 = 0;
        try {
            String str = jp.b;
            if (str == null) {
                zEquals = false;
            } else {
                VictorApplication victorApplication = jp.a;
                if (victorApplication == null) {
                    Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
                    throw null;
                }
                zEquals = str.equals(victorApplication.getPackageName() + ":push_worker_remote");
            }
        } catch (Exception unused) {
        }
        Context context = this.a;
        try {
            if (zEquals) {
                Lazy lazy = gd8.a;
                AtomicFile atomicFile = gd8.b;
                String strOptString = (atomicFile == null ? new JSONObject() : gd8.c(atomicFile)).optString("app_current_language", "");
                strOptString.getClass();
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                contextI = r32.I(context, r32.D(strOptString));
            } else {
                context.getClass();
                contextI = r32.I(context, r32.s());
            }
            this.a = contextI;
        } catch (Exception e) {
            e.printStackTrace();
        }
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.heightPixels;
        if (f > f2) {
            f = f2;
        }
        this.d = f / 375.0f;
        final int i4 = 3;
        if (this.b.o == 3) {
            final r77 r77VarC = c();
            if (this.b.d.length() != 0) {
                rv8 rv8Var = new rv8();
                m(rv8Var, rv8Var, R.drawable.icon_notification_sign_in_coins, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i3;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i5) {
                            case 0:
                                Pair pairD = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD.getFirst(), (RemoteViews) pairD.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i6 = z87Var.k;
                                li3Var.t(remoteViews, i6);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i6);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i7 = z87Var2.k;
                                li3Var.t(remoteViews3, i7);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i7);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i8 = z87Var3.k;
                                li3Var.t(remoteViews5, i8);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i8);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i9 = z87Var4.k;
                                li3Var.t(remoteViews7, i9);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i9);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i10 = z87Var5.k;
                                li3Var.t(remoteViews9, i10);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i10);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i11 = z87Var6.k;
                                li3Var.t(remoteViews11, i11);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i11);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            } else {
                Pair pairD = d(null);
                s(r77VarC, (RemoteViews) pairD.getFirst(), (RemoteViews) pairD.getSecond());
                h63Var.invoke(r77VarC);
                return;
            }
        }
        final r77 r77VarC2 = c();
        final int i5 = 1;
        switch (this.b.f) {
            case 2:
                final int i6 = 2;
                m(w(), v(), 0, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i6;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i7) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i8 = z87Var.k;
                                li3Var.t(remoteViews, i8);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i8);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i9 = z87Var2.k;
                                li3Var.t(remoteViews3, i9);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i9);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i10 = z87Var3.k;
                                li3Var.t(remoteViews5, i10);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i10);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i11 = z87Var4.k;
                                li3Var.t(remoteViews7, i11);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i11);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i12 = z87Var5.k;
                                li3Var.t(remoteViews9, i12);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i12);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i13 = z87Var6.k;
                                li3Var.t(remoteViews11, i13);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i13);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            case 3:
                m(l(), k(false), R.drawable.image_notification_h_default, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i4;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i7) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i8 = z87Var.k;
                                li3Var.t(remoteViews, i8);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i8);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i9 = z87Var2.k;
                                li3Var.t(remoteViews3, i9);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i9);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i10 = z87Var3.k;
                                li3Var.t(remoteViews5, i10);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i10);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i11 = z87Var4.k;
                                li3Var.t(remoteViews7, i11);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i11);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i12 = z87Var5.k;
                                li3Var.t(remoteViews9, i12);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i12);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i13 = z87Var6.k;
                                li3Var.t(remoteViews11, i13);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i13);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            case 4:
                final int i7 = 6;
                m(l(), k(true), R.drawable.image_notification_h_default, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i8 = i7;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i8) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i9 = z87Var.k;
                                li3Var.t(remoteViews, i9);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i9);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i10 = z87Var2.k;
                                li3Var.t(remoteViews3, i10);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i10);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i11 = z87Var3.k;
                                li3Var.t(remoteViews5, i11);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i11);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i12 = z87Var4.k;
                                li3Var.t(remoteViews7, i12);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i12);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i13 = z87Var5.k;
                                li3Var.t(remoteViews9, i13);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i13);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i14 = z87Var6.k;
                                li3Var.t(remoteViews11, i14);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i14);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            case 5:
                final int i8 = 5;
                m(l(), k(true), R.drawable.image_notification_h_default, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i9 = i8;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i9) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i10 = z87Var.k;
                                li3Var.t(remoteViews, i10);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i10);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i11 = z87Var2.k;
                                li3Var.t(remoteViews3, i11);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i11);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i12 = z87Var3.k;
                                li3Var.t(remoteViews5, i12);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i12);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i13 = z87Var4.k;
                                li3Var.t(remoteViews7, i13);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i13);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i14 = z87Var5.k;
                                li3Var.t(remoteViews9, i14);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i14);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i15 = z87Var6.k;
                                li3Var.t(remoteViews11, i15);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i15);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            case 6:
                m(w(), v(), 0, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i9 = i2;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i9) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i10 = z87Var.k;
                                li3Var.t(remoteViews, i10);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i10);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i11 = z87Var2.k;
                                li3Var.t(remoteViews3, i11);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i11);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i12 = z87Var3.k;
                                li3Var.t(remoteViews5, i12);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i12);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i13 = z87Var4.k;
                                li3Var.t(remoteViews7, i13);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i13);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i14 = z87Var5.k;
                                li3Var.t(remoteViews9, i14);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i14);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i15 = z87Var6.k;
                                li3Var.t(remoteViews11, i15);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i15);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            case 7:
                m(l(), k(false), R.drawable.image_notification_h_default, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i9 = i5;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i9) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i10 = z87Var.k;
                                li3Var.t(remoteViews, i10);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i10);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i11 = z87Var2.k;
                                li3Var.t(remoteViews3, i11);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i11);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i12 = z87Var3.k;
                                li3Var.t(remoteViews5, i12);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i12);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i13 = z87Var4.k;
                                li3Var.t(remoteViews7, i13);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i13);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i14 = z87Var5.k;
                                li3Var.t(remoteViews9, i14);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i14);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i15 = z87Var6.k;
                                li3Var.t(remoteViews11, i15);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i15);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
            default:
                rv8 rv8Var2 = new rv8();
                final int i9 = 7;
                m(rv8Var2, rv8Var2, 0, new Function2(this) { // from class: ki3
                    public final /* synthetic */ li3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i10 = i9;
                        h63 h63Var2 = h63Var;
                        r77 r77Var = r77VarC2;
                        li3 li3Var = this.b;
                        Bitmap bitmap = (Bitmap) obj;
                        Bitmap bitmap2 = (Bitmap) obj2;
                        switch (i10) {
                            case 0:
                                Pair pairD2 = li3Var.d(bitmap);
                                li3.s(r77Var, (RemoteViews) pairD2.getFirst(), (RemoteViews) pairD2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 1:
                                RemoteViews remoteViews = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews2 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_image_progress_bar_unfold);
                                z87 z87Var = li3Var.b;
                                li3.u(remoteViews, z87Var.b);
                                li3.r(remoteViews, bitmap);
                                li3.q(remoteViews, z87Var.c);
                                int i11 = z87Var.k;
                                li3Var.t(remoteViews, i11);
                                li3Var.n(remoteViews2, z87Var.l);
                                li3Var.o(remoteViews2, z87Var.e);
                                li3Var.p(remoteViews2, z87Var.m);
                                li3.r(remoteViews2, bitmap2);
                                remoteViews2.setProgressBar(R.id.progress_bar, 100, z87Var.p, false);
                                li3Var.t(remoteViews2, i11);
                                Pair pair = new Pair(remoteViews, remoteViews2);
                                li3.s(r77Var, (RemoteViews) pair.getFirst(), (RemoteViews) pair.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 2:
                                RemoteViews remoteViews3 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews4 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_left_string_right_image_unfold);
                                li3.r(remoteViews3, bitmap);
                                z87 z87Var2 = li3Var.b;
                                String str2 = z87Var2.b;
                                li3.u(remoteViews3, str2);
                                String str3 = z87Var2.c;
                                li3.q(remoteViews3, str3);
                                int i12 = z87Var2.k;
                                li3Var.t(remoteViews3, i12);
                                li3.u(remoteViews4, str2);
                                li3.q(remoteViews4, str3);
                                li3Var.n(remoteViews4, z87Var2.l);
                                li3Var.o(remoteViews4, z87Var2.e);
                                li3Var.p(remoteViews4, z87Var2.m);
                                li3.r(remoteViews4, bitmap2);
                                li3Var.t(remoteViews4, i12);
                                Pair pair2 = new Pair(remoteViews3, remoteViews4);
                                li3.s(r77Var, (RemoteViews) pair2.getFirst(), (RemoteViews) pair2.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 3:
                                RemoteViews remoteViews5 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews6 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_simple_image_unfold);
                                z87 z87Var3 = li3Var.b;
                                li3.u(remoteViews5, z87Var3.b);
                                li3.r(remoteViews5, bitmap);
                                li3.q(remoteViews5, z87Var3.c);
                                int i13 = z87Var3.k;
                                li3Var.t(remoteViews5, i13);
                                li3Var.n(remoteViews6, z87Var3.l);
                                li3Var.o(remoteViews6, z87Var3.e);
                                li3Var.p(remoteViews6, z87Var3.m);
                                li3.r(remoteViews6, bitmap2);
                                li3Var.t(remoteViews6, i13);
                                Pair pair3 = new Pair(remoteViews5, remoteViews6);
                                li3.s(r77Var, (RemoteViews) pair3.getFirst(), (RemoteViews) pair3.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 4:
                                RemoteViews remoteViews7 = new RemoteViews(li3Var.a.getPackageName(), li3.g());
                                RemoteViews remoteViews8 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_string_progress_bar_unfold);
                                li3.r(remoteViews7, bitmap);
                                z87 z87Var4 = li3Var.b;
                                String str4 = z87Var4.b;
                                li3.u(remoteViews7, str4);
                                String str5 = z87Var4.c;
                                li3.q(remoteViews7, str5);
                                int i14 = z87Var4.k;
                                li3Var.t(remoteViews7, i14);
                                li3.u(remoteViews8, str4);
                                li3.q(remoteViews8, str5);
                                li3.r(remoteViews8, bitmap2);
                                li3Var.t(remoteViews8, i14);
                                remoteViews8.setProgressBar(R.id.progress_bar, 100, z87Var4.p, false);
                                Pair pair4 = new Pair(remoteViews7, remoteViews8);
                                li3.s(r77Var, (RemoteViews) pair4.getFirst(), (RemoteViews) pair4.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 5:
                                RemoteViews remoteViews9 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews10 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_image_bottm_string_unfold);
                                z87 z87Var5 = li3Var.b;
                                String str6 = z87Var5.b;
                                li3.u(remoteViews9, str6);
                                li3.r(remoteViews9, bitmap);
                                String str7 = z87Var5.c;
                                li3.q(remoteViews9, str7);
                                int i15 = z87Var5.k;
                                li3Var.t(remoteViews9, i15);
                                li3.u(remoteViews10, str6);
                                li3.q(remoteViews10, str7);
                                li3Var.t(remoteViews10, i15);
                                li3Var.n(remoteViews10, z87Var5.l);
                                li3Var.o(remoteViews10, z87Var5.e);
                                li3Var.p(remoteViews10, z87Var5.m);
                                li3.r(remoteViews10, bitmap2);
                                Pair pair5 = new Pair(remoteViews9, remoteViews10);
                                li3.s(r77Var, (RemoteViews) pair5.getFirst(), (RemoteViews) pair5.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            case 6:
                                RemoteViews remoteViews11 = new RemoteViews(li3Var.a.getPackageName(), li3.f());
                                RemoteViews remoteViews12 = new RemoteViews(li3Var.a.getPackageName(), R.layout.remote_views_notification_top_string_bottm_image_unfold);
                                z87 z87Var6 = li3Var.b;
                                String str8 = z87Var6.b;
                                li3.u(remoteViews11, str8);
                                li3.r(remoteViews11, bitmap);
                                String str9 = z87Var6.c;
                                li3.q(remoteViews11, str9);
                                int i16 = z87Var6.k;
                                li3Var.t(remoteViews11, i16);
                                li3.u(remoteViews12, str8);
                                li3.q(remoteViews12, str9);
                                li3Var.t(remoteViews12, i16);
                                li3Var.n(remoteViews12, z87Var6.l);
                                li3Var.o(remoteViews12, z87Var6.e);
                                li3Var.p(remoteViews12, z87Var6.m);
                                li3.r(remoteViews12, bitmap2);
                                Pair pair6 = new Pair(remoteViews11, remoteViews12);
                                li3.s(r77Var, (RemoteViews) pair6.getFirst(), (RemoteViews) pair6.getSecond());
                                h63Var2.invoke(r77Var);
                                break;
                            default:
                                z87 z87Var7 = li3Var.b;
                                r77Var.h(z87Var7.b);
                                String str10 = z87Var7.c;
                                r77Var.g(str10);
                                l77 l77Var = new l77(false);
                                l77Var.f = r77.c(str10);
                                r77Var.q(l77Var);
                                if (bitmap != null) {
                                    r77Var.k(bitmap);
                                    k77 k77Var = new k77();
                                    IconCompat iconCompat = new IconCompat(1);
                                    iconCompat.b = bitmap;
                                    k77Var.e = iconCompat;
                                    k77Var.m();
                                    r77Var.q(k77Var);
                                }
                                h63Var2.invoke(r77Var);
                                break;
                        }
                        return Unit.a;
                    }
                });
                return;
        }
    }

    public final rv8 k(boolean z) {
        int i2;
        int iH;
        int iH2;
        if (!z || (i2 = Build.VERSION.SDK_INT) > 33) {
            if (gx.j("samsung") && Build.VERSION.SDK_INT == 30) {
                wg0 wg0VarC = new rv8().C(new CropTransformation(h(355), h(190), CropTransformation.CropType.TOP), true);
                wg0VarC.getClass();
                return (rv8) wg0VarC;
            }
            wg0 wg0VarC2 = new rv8().C(new CropTransformation(710, 400, CropTransformation.CropType.TOP), true);
            wg0VarC2.getClass();
            return (rv8) wg0VarC2;
        }
        if (gx.j("samsung")) {
            iH = h(355);
            iH2 = i2 >= 31 ? h(140) : h(100);
        } else if (gx.j("oppo")) {
            iH = h(355);
            iH2 = h(180);
        } else {
            iH = h(355);
            iH2 = h(100);
        }
        wg0 wg0VarC3 = new rv8().C(new CropTransformation(iH, iH2, CropTransformation.CropType.TOP), true);
        wg0VarC3.getClass();
        return (rv8) wg0VarC3;
    }

    public final rv8 l() {
        int iH;
        int iH2;
        if (g() == R.layout.remote_views_notification_default_small_supper && f() == R.layout.remote_views_notification_default_small_supper) {
            wg0 wg0VarE = new rv8().E(new CropTransformation(h(40), h(40), CropTransformation.CropType.TOP), new y09(h(6)));
            wg0VarE.getClass();
            return (rv8) wg0VarE;
        }
        if (gx.j("samsung", AppConstants.BRAND_NAME_MOTOROLA)) {
            iH = h(212);
            iH2 = h(60);
        } else {
            iH = h(256);
            iH2 = h(60);
        }
        wg0 wg0VarC = new rv8().C(new CropTransformation(iH, iH2, CropTransformation.CropType.TOP), true);
        wg0VarC.getClass();
        return (rv8) wg0VarC;
    }

    public final void m(rv8 rv8Var, wg0 wg0Var, int i2, Function2 function2) {
        Bitmap bitmap;
        Object objE;
        pv2 pv2Var = pv2.d;
        Object objE2 = null;
        boolean z = false;
        try {
            try {
                bitmap = (Bitmap) ((wu8) ((wu8) ((wu8) a.d(AppConfig.INSTANCE.getApplication()).h().S(this.b.d).h(pv2Var)).m(DecodeFormat.PREFER_RGB_565)).v(Priority.HIGH)).U().get();
            } catch (Exception e) {
                e = e;
                objE = null;
            }
        } catch (Exception unused) {
            if (i2 == 0) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) ((wu8) ((wu8) ((wu8) a.d(AppConfig.INSTANCE.getApplication()).h().Q(Integer.valueOf(i2)).h(pv2Var)).m(DecodeFormat.PREFER_RGB_565)).v(Priority.HIGH)).U().get();
                z = true;
            }
        }
        objE = bitmap != null ? e(bitmap, rv8Var) : null;
        try {
            if (!rv8Var.equals(wg0Var)) {
                if (bitmap != null) {
                    objE2 = z ? bitmap : e(bitmap, wg0Var);
                }
                function2.invoke(objE, objE2);
            } else {
                try {
                    function2.invoke(objE, objE);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    objE2 = objE;
                }
            }
        } catch (Exception e3) {
            e = e3;
            objE2 = objE;
            objE = null;
        }
        e.printStackTrace();
        Object obj = objE2;
        objE2 = objE;
        objE = obj;
        function2.invoke(objE, objE2);
    }

    public final void n(RemoteViews remoteViews, int i2) {
        Bundle bundle = this.b.f4709i;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putInt("cms.v.local.fcm_local_push_click_button_id", 1);
        remoteViews.setOnClickPendingIntent(R.id.tv_btn1, b(bundle2));
        if (i2 <= 1) {
            remoteViews.setViewVisibility(R.id.tv_btn1, 0);
            remoteViews.setViewVisibility(R.id.tv_btn2, 8);
            return;
        }
        remoteViews.setViewVisibility(R.id.tv_btn1, 0);
        remoteViews.setViewVisibility(R.id.tv_btn2, 0);
        Bundle bundle3 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle3.putInt("cms.v.local.fcm_local_push_click_button_id", 2);
        remoteViews.setOnClickPendingIntent(R.id.tv_btn2, b(bundle3));
    }

    public final void o(RemoteViews remoteViews, String str) {
        if (str == null || str.length() == 0) {
            str = pq1.getString(this.a, R.string.watch_now);
        }
        str.getClass();
        remoteViews.setTextViewText(R.id.tv_btn1, str);
    }

    public final void p(RemoteViews remoteViews, String str) {
        if (str == null || str.length() == 0) {
            str = pq1.getString(this.a, R.string.v_push_btn_open_app);
        }
        str.getClass();
        remoteViews.setTextViewText(R.id.tv_btn2, str);
    }

    public final void t(RemoteViews remoteViews, int i2) {
        remoteViews.setViewVisibility(R.id.tv_tag, 0);
        if (i2 == 1) {
            remoteViews.setTextViewText(R.id.tv_tag, pq1.getString(this.a, R.string.v_push_title_tag_hit));
            return;
        }
        if (i2 == 2) {
            remoteViews.setTextViewText(R.id.tv_tag, pq1.getString(this.a, R.string.v_push_title_tag_new));
        } else if (i2 != 3) {
            remoteViews.setViewVisibility(R.id.tv_tag, 8);
        } else {
            remoteViews.setTextViewText(R.id.tv_tag, pq1.getString(this.a, R.string.v_push_title_tag_free));
        }
    }

    public final rv8 v() {
        wg0 wg0VarE = new rv8().E(new CropTransformation(h(80), h(120), CropTransformation.CropType.TOP), new y09(h(6)));
        wg0VarE.getClass();
        return (rv8) wg0VarE;
    }

    public final rv8 w() {
        if (g() == R.layout.remote_views_notification_default_small_supper && f() == R.layout.remote_views_notification_default_small_supper) {
            wg0 wg0VarE = new rv8().E(new CropTransformation(h(40), h(40), CropTransformation.CropType.TOP), new y09(h(6)));
            wg0VarE.getClass();
            return (rv8) wg0VarE;
        }
        wg0 wg0VarE2 = new rv8().E(new CropTransformation(h(80), h(120), CropTransformation.CropType.TOP), new y09(h(6)));
        wg0VarE2.getClass();
        return (rv8) wg0VarE2;
    }
}
