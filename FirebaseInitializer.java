package com.newleaf.app.android.victor.task.main;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.ap3;
import defpackage.go3;
import defpackage.jp;
import defpackage.ou9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qo2;
import defpackage.u82;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/main/FirebaseInitializer;", "Lou9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirebaseInitializer implements ou9 {
    @Override // defpackage.ou9
    public final u82 a() {
        pa2 pa2Var = ow2.a;
        return u82.b;
    }

    @Override // defpackage.ou9
    public final List b() {
        return kotlin.collections.a.b(AppConfigInitializer.class);
    }

    @Override // defpackage.ou9
    public final Object c(Context context, Continuation continuation) {
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (!Intrinsics.b(str, victorApplication.getPackageName())) {
            return Unit.a;
        }
        go3 go3Var = ap3.a;
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        AtomicBoolean atomicBoolean = ap3.d;
        if (!atomicBoolean.get()) {
            ap3.b = application;
            if (!atomicBoolean.get() && ap3.c.compareAndSet(false, true)) {
                Log.i("FirebaseInit", "准备启动 Firebase 后台初始化线程");
                new Thread(new qo2(application, 26), "firebase-init").start();
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ou9
    public final /* bridge */ boolean d() {
        return true;
    }

    @Override // defpackage.ou9
    public final EmptyList dependencies() {
        return EmptyList.INSTANCE;
    }
}
