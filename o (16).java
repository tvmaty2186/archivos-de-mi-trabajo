package io.bidmachine;

import com.explorestack.protobuf.openrtb.Response;
import defpackage.db0;
import defpackage.eb0;
import defpackage.j8c;
import defpackage.m0c;
import defpackage.yz6;
import defpackage.zz6;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o implements yz6, zz6 {
    public final String a;
    public final String b;
    public final AdRequestParameters c;
    public final NetworkAdUnitManager d;
    public final WeakReference e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final AtomicBoolean g = new AtomicBoolean(false);

    public o(String str, String str2, AdRequestParameters adRequestParameters, NetworkAdUnitManager networkAdUnitManager, b bVar) {
        this.a = str;
        this.b = str2;
        this.c = adRequestParameters;
        this.d = networkAdUnitManager;
        this.e = new WeakReference(bVar);
    }

    public final void a() {
        this.g.set(true);
        this.e.clear();
    }

    public final m0c b() {
        if (this.g.get()) {
            return null;
        }
        AtomicBoolean atomicBoolean = this.f;
        if (atomicBoolean.get()) {
            return null;
        }
        WeakReference weakReference = this.e;
        if (weakReference.get() == null) {
            return null;
        }
        atomicBoolean.set(true);
        return (m0c) weakReference.get();
    }

    @Override // defpackage.yz6
    public final void o(Object obj) {
        eb0 eb0Var = (eb0) obj;
        j8c.h().i(this.a);
        NetworkAdUnitManager networkAdUnitManager = this.d;
        networkAdUnitManager.notifyNetworkAuctionResult(null);
        networkAdUnitManager.notifyNetworkClearAuction();
        AdResponse adResponseE = q.a().e(this.c);
        if (adResponseE == null) {
            m0c m0cVarB = b();
            if (m0cVarB != null) {
                b bVar = (b) m0cVarB;
                bVar.c.processApiRequestLoadedFail(bVar.b, eb0Var);
            }
            a();
            return;
        }
        m0c m0cVarB2 = b();
        if (m0cVarB2 != null) {
            b bVar2 = (b) m0cVarB2;
            AdRequest adRequest = bVar2.c;
            adRequest.setAuctionUrl(bVar2.a);
            adRequest.processApiRequestSuccess(adResponseE);
        } else {
            adResponseE.setStatus(d.a);
        }
        a();
    }

    @Override // defpackage.zz6
    public final void onCanceled() {
        j8c.h().i(this.a);
        this.d.notifyNetworkClearAuction();
        m0c m0cVarB = b();
        if (m0cVarB != null) {
            ((b) m0cVarB).c.processApiRequestCancel();
        }
        a();
    }

    @Override // defpackage.yz6
    public final void onSuccess(Object obj) {
        j8c.h().i(this.a);
        UrlProvider.setAuctionUrlFromSuccessRequest(this.b);
        n nVar = new n(this);
        db0.a(this.c, this.d, (Response) obj, nVar);
    }
}
