package io.bidmachine.ads.networks.gam_dynamic;

import android.app.Activity;
import android.content.Context;
import defpackage.az5;
import defpackage.eb0;
import defpackage.n45;
import defpackage.u54;
import defpackage.ve;
import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(e eVar, Context context, Object obj, int i2) {
        this.a = i2;
        this.b = eVar;
        this.c = context;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e eVar = this.b;
                Context context = this.c;
                f fVar = (f) this.d;
                try {
                    eVar.f3115h = InternalAd$Status.Loading;
                    eVar.d(context, fVar);
                } catch (Throwable th) {
                    az5.i(th);
                    fVar.a(eVar, eb0.e("Exception loading InternalAd object", th));
                    return;
                }
                break;
            default:
                n45 n45Var = (n45) this.b;
                Activity activity = (Activity) this.c;
                u54 u54Var = (u54) this.d;
                n45Var.getClass();
                try {
                    n45Var.f3115h = InternalAd$Status.Showing;
                    n45Var.i(activity, u54Var);
                } catch (Throwable th2) {
                    az5.i(th2);
                    ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(eb0.e("Exception showing InternalAd object", th2));
                }
                break;
        }
    }
}
