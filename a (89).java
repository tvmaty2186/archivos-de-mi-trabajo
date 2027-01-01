package io.bidmachine.ads.networks.gam_dynamic;

import defpackage.az5;
import defpackage.b64;
import defpackage.eb0;
import defpackage.l45;
import defpackage.ld;
import defpackage.o54;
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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends qra {
    public final b64 a;
    public l45 b;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // defpackage.nra
    public final Map a() {
        l45 l45Var = this.b;
        if (l45Var != null) {
            return l45Var.g;
        }
        return null;
    }

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        rra rraVar = (rra) oraVar;
        o54 o54Var = new o54(rraVar);
        c cVar = (c) this.a;
        e eVarC = cVar.d.c(networkAdUnit);
        if (eVarC == null) {
            az5.b(cVar.a, new w54(networkAdUnit, 5));
            c.b(o54Var, null, eb0.c("Can't find reserved InternalAd by NetworkAdUnit"));
            return;
        }
        if (!(eVarC instanceof l45)) {
            c.b(o54Var, eVarC, eb0.c("InternalAd object has an incompatible ad type"));
            return;
        }
        eVarC.f3116i = new WeakReference(o54Var);
        l45 l45Var = (l45) eVarC;
        this.b = l45Var;
        if (l45Var.d.getOverrideCallbacks()) {
            VisibilitySource visibilitySource = VisibilitySource.BidMachine;
            ve veVar = (ve) rraVar;
            veVar.getClass();
            visibilitySource.getClass();
            ((AdProcessCallback) veVar.b).setVisibilitySource(visibilitySource);
        }
        ((u5b) rraVar).J(l45Var.i());
    }

    @Override // defpackage.nra
    public final void c() {
        l45 l45Var = this.b;
        if (l45Var != null) {
            InternalAd$Status internalAd$Status = l45Var.f3115h;
            l45Var.a(internalAd$Status != null && internalAd$Status.ordinal() >= InternalAd$Status.Shown.ordinal());
            this.b = null;
        }
    }

    @Override // defpackage.nra
    public final void d() {
        l45 l45Var = this.b;
        if (l45Var != null) {
            l45Var.f();
        }
    }
}
