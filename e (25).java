package io.bidmachine.ads.networks.gam;

import android.app.Activity;
import android.content.Context;
import defpackage.az5;
import defpackage.eb0;
import defpackage.p45;
import defpackage.t54;
import defpackage.ve;
import defpackage.z54;
import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(f fVar, Context context, Object obj, int i2) {
        this.a = i2;
        this.b = fVar;
        this.c = context;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f fVar = this.b;
                Context context = this.c;
                z54 z54Var = (z54) this.d;
                try {
                    fVar.f = InternalGAMAd$Status.Loading;
                    fVar.d(context, z54Var);
                } catch (Throwable th) {
                    az5.i(th);
                    eb0.e("Exception loading InternalGAM object", th);
                    z54Var.a();
                    return;
                }
                break;
            default:
                p45 p45Var = (p45) this.b;
                Activity activity = (Activity) this.c;
                t54 t54Var = (t54) this.d;
                try {
                    p45Var.f = InternalGAMAd$Status.Showing;
                    p45Var.g(activity, t54Var);
                } catch (Throwable th2) {
                    az5.i(th2);
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.e("Exception showing InternalGAM object", th2));
                }
                break;
        }
    }
}
