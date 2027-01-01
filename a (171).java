package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import defpackage.evb;
import defpackage.j2b;
import defpackage.oo1;
import defpackage.wn1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements wn1 {
    public final ConnectivityManager a;
    public final long b;

    public a(ConnectivityManager connectivityManager) {
        long j = c.a;
        this.a = connectivityManager;
        this.b = j;
    }

    @Override // defpackage.wn1
    public final boolean a(evb evbVar) {
        if (!b(evbVar)) {
            return false;
        }
        j2b.h("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        return false;
    }

    @Override // defpackage.wn1
    public final boolean b(evb evbVar) {
        evbVar.getClass();
        return evbVar.j.d() != null;
    }

    @Override // defpackage.wn1
    public final kotlinx.coroutines.flow.b c(oo1 oo1Var) {
        oo1Var.getClass();
        return new kotlinx.coroutines.flow.b(new NetworkRequestConstraintController$track$1(oo1Var, this, null));
    }
}
