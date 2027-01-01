package com.newleaf.app.android.victor.task.main;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class LifecycleInitializer$create$1$onStateChanged$2 extends FunctionReferenceImpl implements Function2<Activity, String, Unit> {
    public LifecycleInitializer$create$1$onStateChanged$2(Object obj) {
        super(2, obj, com.newleaf.app.android.victor.ad.splash.a.class, "onAppForeground", "onAppForeground$app(Landroid/app/Activity;Ljava/lang/String;)V", 0);
    }

    public final void invoke(Activity activity, String str) {
        activity.getClass();
        str.getClass();
        ((com.newleaf.app.android.victor.ad.splash.a) this.receiver).getClass();
        com.newleaf.app.android.victor.ad.splash.a.c(activity, str);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Activity) obj, (String) obj2);
        return Unit.a;
    }
}
