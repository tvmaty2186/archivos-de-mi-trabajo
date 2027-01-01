package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DecodeFormat;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicInteger;
import jp.wasabeef.glide.transformations.CropTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bx3 {
    public Context a;
    public final cx3 b;
    public final y87 c;
    public float d;

    public bx3(Context context, cx3 cx3Var) {
        context.getClass();
        this.a = context;
        this.b = cx3Var;
        this.c = new y87(context);
        this.d = this.a.getResources().getDisplayMetrics().density;
    }

    public static Bitmap b(Bitmap bitmap, rv8 rv8Var) {
        try {
            Object obj = rv8Var.m.get(Bitmap.class);
            obj.getClass();
            AppConfig appConfig = AppConfig.INSTANCE;
            Object obj2 = ((via) obj).transform(appConfig.getApplication(), new nn0(a.b(appConfig.getApplication()).a, bitmap), Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            obj2.getClass();
            return (Bitmap) obj2;
        } catch (Exception unused) {
            return bitmap;
        }
    }

    public static int d() {
        if (gx.j("samsung") && Build.VERSION.SDK_INT >= 31) {
            return R.layout.remote_views_notification_live_small_v2;
        }
        if ((!gx.j("samsung") || Build.VERSION.SDK_INT > 29) && !gx.j(AppConstants.BRAND_NAME_MOTOROLA, "huawei", "honor", AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)) {
            return gx.j("itel", "tecno", "infinix") ? R.layout.remote_views_notification_live_small_v2 : R.layout.remote_views_notification_live_small;
        }
        return R.layout.remote_views_notification_live_small_supper;
    }

    public static void g(RemoteViews remoteViews, Bitmap bitmap, float f) {
        if (bitmap == null) {
            remoteViews.setViewVisibility(R.id.iv_big_image, 8);
            return;
        }
        remoteViews.setViewVisibility(R.id.iv_big_image, 0);
        remoteViews.setImageViewBitmap(R.id.iv_big_image, bitmap);
        if (Build.VERSION.SDK_INT >= 31) {
            remoteViews.setViewOutlinePreferredRadius(R.id.iv_big_image, f, 1);
        }
    }

    public final void a(final wd0 wd0Var) {
        Integer numValueOf;
        rv8 rv8Var;
        try {
            Context context = this.a;
            context.getClass();
            this.a = r32.I(context, r32.s());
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
        AtomicInteger atomicInteger = p87.a;
        Context context2 = this.a;
        cx3 cx3Var = this.b;
        PushChannel pushChannel = cx3Var.b;
        String strA = p87.a(context2, pushChannel, this.c);
        final r77 r77Var = (strA == null || strA.length() == 0) ? new r77(this.a, new Notification()) : new r77(this.a, strA);
        final int i2 = 0;
        int i3 = e().getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i3 == 0) {
            try {
                i3 = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 0).icon;
            } catch (Exception e2) {
                yz0.p("Couldn't get own application info: ", e2);
            }
        }
        if (i3 == 0) {
            i3 = android.R.drawable.sym_def_app_icon;
        }
        Notification notification = r77Var.P;
        notification.icon = i3;
        int i4 = e().getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i4 != 0) {
            try {
                numValueOf = Integer.valueOf(pq1.getColor(this.a, i4));
            } catch (Resources.NotFoundException e3) {
                rv.B("Cannot find the color resource referenced in AndroidManifest. " + e3);
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            r77Var.C = numValueOf.intValue();
        }
        r77Var.h(cx3Var.c);
        r77Var.g(cx3Var.d);
        notification.when = System.currentTimeMillis();
        final int i5 = 1;
        r77Var.D = 1;
        r77Var.d(true);
        int i6 = -1;
        r77Var.i(-1);
        if (pushChannel == PushChannel.REELSHORT_PUSH) {
            r77Var.Q = true;
        }
        int importance = pushChannel.getImportance();
        if (importance == 1) {
            i6 = -2;
        } else if (importance != 2) {
            i6 = importance != 3 ? 2 : 0;
        }
        r77Var.l = i6;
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
        Bundle bundle = cx3Var.j;
        Intent intent = new Intent(AppConfig.ACTION_SPLASH);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        r77Var.g = PendingIntent.getActivity(this.a, p87.a.incrementAndGet(), intent, 67108864);
        if (cx3Var.g != 2) {
            rv8 rv8Var2 = new rv8();
            f(rv8Var2, rv8Var2, 0, new Function2(this) { // from class: ax3
                public final /* synthetic */ bx3 b;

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
                    int i7 = i5;
                    wd0 wd0Var2 = wd0Var;
                    r77 r77Var2 = r77Var;
                    bx3 bx3Var = this.b;
                    Bitmap bitmap = (Bitmap) obj;
                    Bitmap bitmap2 = (Bitmap) obj2;
                    switch (i7) {
                        case 0:
                            RemoteViews remoteViews = new RemoteViews(bx3Var.a.getPackageName(), bx3.d());
                            RemoteViews remoteViews2 = new RemoteViews(bx3Var.a.getPackageName(), R.layout.remote_views_notification_live_unfold);
                            bx3.g(remoteViews, bitmap, 2.0f);
                            cx3 cx3Var2 = bx3Var.b;
                            String str = cx3Var2.c;
                            Lazy lazy = qy9.a;
                            remoteViews.setTextViewText(R.id.tv_title, str == null ? "" : str);
                            String str2 = cx3Var2.d;
                            remoteViews.setTextViewText(R.id.tv_content, str2 == null ? "" : str2);
                            if (str == null) {
                                str = "";
                            }
                            remoteViews2.setTextViewText(R.id.tv_title, str);
                            remoteViews2.setTextViewText(R.id.tv_content, str2 != null ? str2 : "");
                            String string = cx3Var2.k;
                            if (string == null || string.length() == 0) {
                                string = pq1.getString(bx3Var.a, R.string.continue_watch);
                            }
                            string.getClass();
                            remoteViews2.setTextViewText(R.id.tv_btn1, string);
                            bx3.g(remoteViews2, bitmap2, 4.0f);
                            Pair pair = new Pair(remoteViews, remoteViews2);
                            RemoteViews remoteViews3 = (RemoteViews) pair.getFirst();
                            RemoteViews remoteViews4 = (RemoteViews) pair.getSecond();
                            r77Var2.q(new y77());
                            if (Build.VERSION.SDK_INT < 26) {
                                r77Var2.P.contentView = remoteViews3;
                            } else {
                                r77Var2.F = remoteViews3;
                                r77Var2.G = remoteViews4;
                            }
                            wd0Var2.invoke(r77Var2);
                            break;
                        default:
                            cx3 cx3Var3 = bx3Var.b;
                            r77Var2.h(cx3Var3.c);
                            String str3 = cx3Var3.d;
                            r77Var2.g(str3);
                            l77 l77Var = new l77(false);
                            l77Var.f = r77.c(str3);
                            r77Var2.q(l77Var);
                            if (bitmap != null) {
                                r77Var2.k(bitmap);
                                k77 k77Var = new k77();
                                IconCompat iconCompat = new IconCompat(1);
                                iconCompat.b = bitmap;
                                k77Var.e = iconCompat;
                                k77Var.m();
                                r77Var2.q(k77Var);
                            }
                            wd0Var2.invoke(r77Var2);
                            break;
                    }
                    return Unit.a;
                }
            });
            return;
        }
        if (d() == R.layout.remote_views_notification_live_small_supper) {
            wg0 wg0VarE = new rv8().E(new CropTransformation(c(40), c(40), CropTransformation.CropType.TOP), new RoundedCornersTransformation(c(2), 0));
            wg0VarE.getClass();
            rv8Var = (rv8) wg0VarE;
        } else {
            wg0 wg0VarE2 = new rv8().E(new CropTransformation(c(40), c(54), CropTransformation.CropType.TOP), new RoundedCornersTransformation(c(2), 0));
            wg0VarE2.getClass();
            rv8Var = (rv8) wg0VarE2;
        }
        wg0 wg0VarE3 = new rv8().E(new CropTransformation(c(88), c(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), CropTransformation.CropType.TOP), new RoundedCornersTransformation(c(4), 0));
        wg0VarE3.getClass();
        f(rv8Var, (rv8) wg0VarE3, R.drawable.image_notification_live_default, new Function2(this) { // from class: ax3
            public final /* synthetic */ bx3 b;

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
                int i7 = i2;
                wd0 wd0Var2 = wd0Var;
                r77 r77Var2 = r77Var;
                bx3 bx3Var = this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                switch (i7) {
                    case 0:
                        RemoteViews remoteViews = new RemoteViews(bx3Var.a.getPackageName(), bx3.d());
                        RemoteViews remoteViews2 = new RemoteViews(bx3Var.a.getPackageName(), R.layout.remote_views_notification_live_unfold);
                        bx3.g(remoteViews, bitmap, 2.0f);
                        cx3 cx3Var2 = bx3Var.b;
                        String str = cx3Var2.c;
                        Lazy lazy = qy9.a;
                        remoteViews.setTextViewText(R.id.tv_title, str == null ? "" : str);
                        String str2 = cx3Var2.d;
                        remoteViews.setTextViewText(R.id.tv_content, str2 == null ? "" : str2);
                        if (str == null) {
                            str = "";
                        }
                        remoteViews2.setTextViewText(R.id.tv_title, str);
                        remoteViews2.setTextViewText(R.id.tv_content, str2 != null ? str2 : "");
                        String string = cx3Var2.k;
                        if (string == null || string.length() == 0) {
                            string = pq1.getString(bx3Var.a, R.string.continue_watch);
                        }
                        string.getClass();
                        remoteViews2.setTextViewText(R.id.tv_btn1, string);
                        bx3.g(remoteViews2, bitmap2, 4.0f);
                        Pair pair = new Pair(remoteViews, remoteViews2);
                        RemoteViews remoteViews3 = (RemoteViews) pair.getFirst();
                        RemoteViews remoteViews4 = (RemoteViews) pair.getSecond();
                        r77Var2.q(new y77());
                        if (Build.VERSION.SDK_INT < 26) {
                            r77Var2.P.contentView = remoteViews3;
                        } else {
                            r77Var2.F = remoteViews3;
                            r77Var2.G = remoteViews4;
                        }
                        wd0Var2.invoke(r77Var2);
                        break;
                    default:
                        cx3 cx3Var3 = bx3Var.b;
                        r77Var2.h(cx3Var3.c);
                        String str3 = cx3Var3.d;
                        r77Var2.g(str3);
                        l77 l77Var = new l77(false);
                        l77Var.f = r77.c(str3);
                        r77Var2.q(l77Var);
                        if (bitmap != null) {
                            r77Var2.k(bitmap);
                            k77 k77Var = new k77();
                            IconCompat iconCompat = new IconCompat(1);
                            iconCompat.b = bitmap;
                            k77Var.e = iconCompat;
                            k77Var.m();
                            r77Var2.q(k77Var);
                        }
                        wd0Var2.invoke(r77Var2);
                        break;
                }
                return Unit.a;
            }
        });
    }

    public final int c(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return (int) ((this.d * i2) + 0.5f);
    }

    public final Bundle e() {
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

    public final void f(rv8 rv8Var, rv8 rv8Var2, int i2, Function2 function2) {
        Bitmap bitmap;
        Object objB;
        pv2 pv2Var = pv2.d;
        Object objB2 = null;
        boolean z = false;
        try {
            try {
                bitmap = (Bitmap) ((wu8) ((wu8) ((wu8) a.d(AppConfig.INSTANCE.getApplication()).h().S(this.b.e).h(pv2Var)).m(DecodeFormat.PREFER_RGB_565)).v(Priority.HIGH)).U().get();
            } catch (Exception e) {
                e = e;
                objB = null;
            }
        } catch (Exception unused) {
            if (i2 == 0) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) ((wu8) ((wu8) ((wu8) a.d(AppConfig.INSTANCE.getApplication()).h().Q(Integer.valueOf(i2)).h(pv2Var)).m(DecodeFormat.PREFER_RGB_565)).v(Priority.HIGH)).U().get();
                z = true;
            }
        }
        objB = bitmap != null ? b(bitmap, rv8Var) : null;
        try {
            if (!rv8Var.equals(rv8Var2)) {
                if (bitmap != null) {
                    objB2 = z ? bitmap : b(bitmap, rv8Var2);
                }
                function2.invoke(objB, objB2);
            } else {
                try {
                    function2.invoke(objB, objB);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    objB2 = objB;
                }
            }
        } catch (Exception e3) {
            e = e3;
            objB2 = objB;
            objB = null;
        }
        e.printStackTrace();
        Object obj = objB2;
        objB2 = objB;
        objB = obj;
        function2.invoke(objB, objB2);
    }
}
