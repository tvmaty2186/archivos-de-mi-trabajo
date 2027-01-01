package androidx.window.layout;

import android.app.Activity;
import defpackage.b46;
import defpackage.dsb;
import defpackage.gr3;
import defpackage.nsb;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.wtb;
import kotlinx.coroutines.flow.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements nsb {
    public final dsb b;

    public c(dsb dsbVar) {
        int i2 = wtb.a;
        this.b = dsbVar;
    }

    public final gr3 a(Activity activity) {
        activity.getClass();
        kotlinx.coroutines.flow.b bVar = new kotlinx.coroutines.flow.b(new WindowInfoTrackerImpl$windowLayoutInfo$2(this, activity, null));
        pa2 pa2Var = ow2.a;
        return e.n(bVar, b46.a);
    }
}
