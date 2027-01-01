package io.adjoe.core.net;

import android.app.Application;
import android.content.Context;
import io.adjoe.utils.ActivityTracker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g2 extends Lambda implements Function0 {
    public static final g2 a = new g2();

    public g2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context applicationContext = z3.a().getApplicationContext();
        applicationContext.getClass();
        return new ActivityTracker((Application) applicationContext);
    }
}
