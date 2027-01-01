package io.bidmachine.ads.networks.gam;

import android.text.TextUtils;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import defpackage.az5;
import defpackage.eb0;
import defpackage.k2c;
import defpackage.ld;
import defpackage.n54;
import defpackage.ora;
import defpackage.pra;
import defpackage.qra;
import defpackage.rra;
import defpackage.u5b;
import defpackage.ve;
import defpackage.w54;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.VisibilitySource;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends qra {
    public final d a;
    public k2c b;

    public a(d dVar) {
        this.a = dVar;
    }

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        AdManagerAdView adManagerAdView;
        ora oraVar2 = (rra) oraVar;
        String strP = ldVar.p("ad_unit_id");
        String strP2 = ldVar.p("score");
        String strP3 = ldVar.p("price");
        if (TextUtils.isEmpty(strP)) {
            eb0 eb0VarD = eb0.d("ad_unit_id");
            ve veVar = (ve) oraVar2;
            veVar.getClass();
            ((AdProcessCallback) veVar.b).processLoadFail(eb0VarD);
            return;
        }
        if (TextUtils.isEmpty(strP2)) {
            eb0 eb0VarD2 = eb0.d("score");
            ve veVar2 = (ve) oraVar2;
            veVar2.getClass();
            ((AdProcessCallback) veVar2.b).processLoadFail(eb0VarD2);
            return;
        }
        if (TextUtils.isEmpty(strP3)) {
            eb0 eb0VarD3 = eb0.d("price");
            ve veVar3 = (ve) oraVar2;
            veVar3.getClass();
            ((AdProcessCallback) veVar3.b).processLoadFail(eb0VarD3);
            return;
        }
        d dVar = this.a;
        if (!dVar.e) {
            VisibilitySource visibilitySource = VisibilitySource.BidMachine;
            ve veVar4 = (ve) oraVar2;
            veVar4.getClass();
            visibilitySource.getClass();
            ((AdProcessCallback) veVar4.b).setVisibilitySource(visibilitySource);
        }
        n54 n54Var = new n54(oraVar2);
        f fVarB = dVar.d.b(networkAdUnit);
        if (fVarB == null) {
            az5.b(dVar.a, new w54(networkAdUnit, 3));
            d.a(n54Var, null, eb0.c("Can't find reserved GAMAd by NetworkAdUnit"));
            return;
        }
        if (!(fVarB instanceof k2c)) {
            d.a(n54Var, fVarB, eb0.c("InternalGAM object has an incompatible ad type"));
            return;
        }
        fVarB.g = new WeakReference(n54Var);
        k2c k2cVar = (k2c) fVarB;
        this.b = k2cVar;
        rra rraVar = (rra) oraVar2;
        switch (k2cVar.f3455h) {
            case 0:
                adManagerAdView = k2cVar.j;
                break;
            case 1:
                adManagerAdView = k2cVar.j;
                break;
            default:
                adManagerAdView = k2cVar.j;
                break;
        }
        ((u5b) rraVar).J(adManagerAdView);
    }

    @Override // defpackage.nra
    public final void c() {
        k2c k2cVar = this.b;
        if (k2cVar != null) {
            InternalGAMAd$Status internalGAMAd$Status = k2cVar.f;
            k2cVar.a(internalGAMAd$Status != null && internalGAMAd$Status.ordinal() >= InternalGAMAd$Status.Shown.ordinal());
            this.b = null;
        }
    }

    @Override // defpackage.nra
    public final void d() {
        k2c k2cVar = this.b;
        if (k2cVar != null) {
            k2cVar.f();
        }
    }
}
