package io.adjoe.sdk.internal;

import android.content.Context;
import android.os.Bundle;
import defpackage.xx4;
import io.adjoe.core.net.df;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.g0;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.r6;
import io.adjoe.core.net.t6;
import io.adjoe.core.net.w6;
import io.adjoe.core.net.z3;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/sdk/internal/StartupInitializer;", "Lxx4;", "", "<init>", "()V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StartupInitializer implements xx4 {
    public static final LogTag a = f7.p;

    @Override // defpackage.xx4
    public final Object create(Context context) {
        context.getClass();
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("StartupInitializer called");
        logDebug.withTag(a);
        logDebug.log();
        z3.a(context);
        AppStateNotifier appStateNotifier = (AppStateNotifier) z3.J.getValue();
        g0 g0Var = appStateNotifier instanceof g0 ? (g0) appStateNotifier : null;
        if (g0Var != null) {
            g0Var.a();
        }
        r6 r6Var = (r6) z3.f.getValue();
        t6 t6Var = r6Var.a;
        t6Var.getClass();
        Bundle bundle = (Bundle) t6Var.b.getValue();
        boolean z = bundle != null ? bundle.getBoolean("io.adjoe.Playtime.AUTO_INIT_ENABLED", true) : true;
        t6 t6Var2 = r6Var.a;
        t6Var2.getClass();
        Bundle bundle2 = (Bundle) t6Var2.b.getValue();
        boolean z2 = bundle2 != null ? bundle2.getBoolean("io.adjoe.Playtime.DISABLE_SDK_WARM_UP", false) : false;
        if (z && !z2) {
            ((JoExecutorScope) g9.a.getValue()).io(new w6(new df(this, context)));
        }
        return Unit.a;
    }

    @Override // defpackage.xx4
    public final List dependencies() {
        return EmptyList.INSTANCE;
    }
}
