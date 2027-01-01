package io.bidmachine.ads.networks.gam_dynamic;

import android.app.Activity;
import defpackage.az5;
import defpackage.b64;
import defpackage.d44;
import defpackage.eb0;
import defpackage.ld;
import defpackage.n45;
import defpackage.ora;
import defpackage.pra;
import defpackage.q45;
import defpackage.rya;
import defpackage.sra;
import defpackage.tra;
import defpackage.u54;
import defpackage.v45;
import defpackage.ve;
import defpackage.w54;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends sra {
    public final b64 a;
    public n45 b;
    public final /* synthetic */ int c;
    public u54 d;

    public b(c cVar, int i2) {
        this.c = i2;
        this.a = cVar;
    }

    @Override // defpackage.nra
    public final Map a() {
        n45 n45Var = this.b;
        if (n45Var != null) {
            return n45Var.g;
        }
        return null;
    }

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        int i2 = this.c;
        b64 b64Var = this.a;
        switch (i2) {
            case 0:
                tra traVar = (tra) oraVar;
                u54 u54Var = new u54(traVar, this);
                this.d = u54Var;
                c cVar = (c) b64Var;
                e eVarC = cVar.d.c(networkAdUnit);
                if (eVarC == null) {
                    az5.b(cVar.a, new w54(networkAdUnit, 4));
                    c.b(u54Var, null, eb0.c("Can't find reserved InternalAd by NetworkAdUnit"));
                } else if (!(eVarC instanceof q45)) {
                    c.b(u54Var, eVarC, eb0.c("InternalAd object has an incompatible ad type"));
                } else {
                    eVarC.f3116i = new WeakReference(u54Var);
                    this.b = (q45) eVarC;
                    ((AdProcessCallback) ((d44) traVar).b).processLoadSuccess();
                }
                break;
            default:
                tra traVar2 = (tra) oraVar;
                u54 u54Var2 = new u54(traVar2, this);
                this.d = u54Var2;
                c cVar2 = (c) b64Var;
                e eVarC2 = cVar2.d.c(networkAdUnit);
                if (eVarC2 == null) {
                    az5.b(cVar2.a, new w54(networkAdUnit, 6));
                    c.b(u54Var2, null, eb0.c("Can't find reserved InternalAd by NetworkAdUnit"));
                } else if (!(eVarC2 instanceof v45)) {
                    c.b(u54Var2, eVarC2, eb0.c("InternalAd object has an incompatible ad type"));
                } else {
                    eVarC2.f3116i = new WeakReference(u54Var2);
                    this.b = (v45) eVarC2;
                    ((AdProcessCallback) ((d44) traVar2).b).processLoadSuccess();
                }
                break;
        }
    }

    @Override // defpackage.nra
    public final void c() {
        boolean z = false;
        switch (this.c) {
            case 0:
                this.d = null;
                n45 n45Var = this.b;
                if (n45Var != null) {
                    InternalAd$Status internalAd$Status = n45Var.f3115h;
                    if (internalAd$Status != null && internalAd$Status.ordinal() >= InternalAd$Status.Shown.ordinal()) {
                        z = true;
                    }
                    n45Var.a(z);
                    this.b = null;
                }
                break;
            default:
                this.d = null;
                n45 n45Var2 = this.b;
                if (n45Var2 != null) {
                    InternalAd$Status internalAd$Status2 = n45Var2.f3115h;
                    if (internalAd$Status2 != null && internalAd$Status2.ordinal() >= InternalAd$Status.Shown.ordinal()) {
                        z = true;
                    }
                    n45Var2.a(z);
                    this.b = null;
                }
                break;
        }
    }

    @Override // defpackage.nra
    public final void d() {
        n45 n45Var = this.b;
        if (n45Var != null) {
            n45Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sra
    public final void f(ContextProvider contextProvider, tra traVar, RendererConfiguration rendererConfiguration) {
        u54 u54Var;
        Activity activity = contextProvider.getActivity();
        if (activity == null) {
            eb0 eb0VarC = eb0.c("Activity is null");
            ve veVar = (ve) traVar;
            veVar.getClass();
            ((AdProcessCallback) veVar.b).processShowFail(eb0VarC);
            return;
        }
        n45 n45Var = this.b;
        if (n45Var == null) {
            eb0 eb0VarC2 = eb0.c("Fullscreen object is null");
            ve veVar2 = (ve) traVar;
            veVar2.getClass();
            ((AdProcessCallback) veVar2.b).processShowFail(eb0VarC2);
            return;
        }
        if (n45Var.f3115h == InternalAd$Status.Expired) {
            eb0 eb0VarC3 = eb0.c("Fullscreen object is expired");
            ve veVar3 = (ve) traVar;
            veVar3.getClass();
            ((AdProcessCallback) veVar3.b).processShowFail(eb0VarC3);
            return;
        }
        if (this.b.f3115h != InternalAd$Status.Loaded) {
            eb0 eb0VarC4 = eb0.c("Fullscreen object not loaded");
            ve veVar4 = (ve) traVar;
            veVar4.getClass();
            ((AdProcessCallback) veVar4.b).processShowFail(eb0VarC4);
            return;
        }
        switch (this.c) {
            case 0:
                u54Var = this.d;
                break;
            default:
                u54Var = this.d;
                break;
        }
        if (u54Var != null) {
            n45 n45Var2 = this.b;
            n45Var2.getClass();
            rya.l(new d(n45Var2, activity, u54Var, 1));
        } else {
            eb0 eb0VarC5 = eb0.c("Fullscreen listener is null");
            ve veVar5 = (ve) traVar;
            veVar5.getClass();
            ((AdProcessCallback) veVar5.b).processShowFail(eb0VarC5);
        }
    }
}
