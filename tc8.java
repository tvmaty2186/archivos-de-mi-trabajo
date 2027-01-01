package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.services.PushService;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class tc8 {
    public static tn4 a;
    public static boolean c;
    public static final ArrayList b = new ArrayList();
    public static final yv4 d = new yv4(1);

    public static void a(Context context, PushChannel pushChannel) {
        context.getClass();
        pushChannel.getClass();
        new li3(context, new z87(pushChannel)).a();
    }

    public static void b(Context context, z87 z87Var) {
        boolean zEquals;
        Object objH;
        context.getClass();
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
        if (zEquals) {
            new li3(context, z87Var).j();
            return;
        }
        tn4 tn4Var = a;
        if (tn4Var == null) {
            new li3(context, z87Var).j();
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            tn4Var.j(z87Var.b());
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            rv.C("PushApplicationUtils", "displayNotification remote error :" + thM809exceptionOrNullimpl);
            new li3(context, z87Var).j();
        }
    }

    public static void c(Context context, Function1 function1) {
        Object objH;
        tn4 tn4Var = a;
        if (tn4Var == null) {
            ArrayList arrayList = b;
            synchronized (arrayList) {
                arrayList.add(function1);
            }
            d(context);
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            function1.invoke(tn4Var);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            rv.C("PushApplicationUtils", "executeRemote error :" + thM809exceptionOrNullimpl);
        }
    }

    public static void d(Context context) {
        Object objH;
        Object objH2;
        context.getClass();
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (Intrinsics.b(str, victorApplication.getPackageName()) && a == null && !c) {
            Context applicationContext = context.getApplicationContext();
            Intent intent = new Intent(applicationContext, (Class<?>) PushService.class);
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Boolean.valueOf(applicationContext.bindService(intent, d, 1)));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                rv.C("PushApplicationUtils", "bind PushService error :" + thM809exceptionOrNullimpl);
                objH = Boolean.FALSE;
            }
            c = ((Boolean) objH).booleanValue();
            try {
                objH2 = Result.m806constructorimpl(applicationContext.startService(intent));
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH2 = y02.h(th2);
            }
            Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
            if (thM809exceptionOrNullimpl2 != null) {
                rv.C("PushApplicationUtils", "startForegroundServices error :" + thM809exceptionOrNullimpl2);
            }
        }
    }

    public static void e(Application application) {
        application.getClass();
        c(application, new gd7(21));
    }
}
