package com.newleaf.app.android.victor.task.main;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.common.c;
import defpackage.al4;
import defpackage.g8;
import defpackage.jp;
import defpackage.os6;
import defpackage.ps6;
import defpackage.uu9;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/main/LifecycleInitializer;", "Luu9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LifecycleInitializer implements uu9 {
    @Override // defpackage.uu9
    public final Unit create(Context context) {
        context.getClass();
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (Intrinsics.b(str, victorApplication.getPackageName())) {
            ps6 ps6Var = os6.a;
            ps6Var.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = g8.b;
            copyOnWriteArrayList.add(ps6Var);
            copyOnWriteArrayList.add(c.a);
            copyOnWriteArrayList.add(al4.a);
            ProcessLifecycleOwner.Companion.getClass();
            ProcessLifecycleOwner.newInstance.getLifecycle().a(new a(this, context));
        }
        return Unit.a;
    }

    @Override // defpackage.uu9
    public final List dependencies() {
        return kotlin.collections.a.b(AppConfigInitializer.class);
    }
}
