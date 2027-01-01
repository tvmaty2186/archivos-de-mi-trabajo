package com.newleaf.app.android.victor.task.main;

import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.jp;
import defpackage.ou9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/main/WorkManagerCleanupInitializer;", "Lou9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkManagerCleanupInitializer implements ou9 {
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
        try {
            context.getClass();
            androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
            aVarB.getClass();
            androidx.work.impl.utils.a.c(aVarB, AppConfig.TAG_BACK_TO_PUSH_WORKER);
            androidx.work.impl.a aVarB2 = androidx.work.impl.a.b(context);
            aVarB2.getClass();
            androidx.work.impl.utils.a.c(aVarB2, "ForegroundService");
            androidx.work.impl.a aVarB3 = androidx.work.impl.a.b(context);
            aVarB3.getClass();
            androidx.work.impl.utils.a.c(aVarB3, AppConfig.TAG_BACK_TO_REPORT_WORKER);
        } catch (Exception unused) {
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
