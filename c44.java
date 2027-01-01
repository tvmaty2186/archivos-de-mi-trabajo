package defpackage;

import android.content.Context;
import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c44 {
    public final f2c a;
    public final AdView b;
    public pz c;

    public c44(Context context, nd ndVar) {
        context.getClass();
        ndVar.getClass();
        this.a = new f2c("FullScreenAd");
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = new AdView(applicationContext, ndVar);
    }
}
