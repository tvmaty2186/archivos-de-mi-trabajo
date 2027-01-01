package io.bidmachine.ads.networks.gam;

import android.app.Activity;
import android.text.TextUtils;
import defpackage.az5;
import defpackage.d44;
import defpackage.eb0;
import defpackage.f3c;
import defpackage.ld;
import defpackage.ora;
import defpackage.p45;
import defpackage.pra;
import defpackage.rya;
import defpackage.sra;
import defpackage.t54;
import defpackage.tra;
import defpackage.ve;
import defpackage.w2c;
import defpackage.w54;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends sra {
    public final /* synthetic */ int a;
    public final d b;
    public t54 c;
    public p45 d;

    public /* synthetic */ b(d dVar, int i2) {
        this.a = i2;
        this.b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        int i2 = this.a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                tra traVar = (tra) oraVar;
                String strP = ldVar.p("ad_unit_id");
                String strP2 = ldVar.p("score");
                String strP3 = ldVar.p("price");
                if (TextUtils.isEmpty(strP)) {
                    eb0 eb0VarD = eb0.d("ad_unit_id");
                    ve veVar = (ve) traVar;
                    veVar.getClass();
                    ((AdProcessCallback) veVar.b).processLoadFail(eb0VarD);
                } else if (TextUtils.isEmpty(strP2)) {
                    eb0 eb0VarD2 = eb0.d("score");
                    ve veVar2 = (ve) traVar;
                    veVar2.getClass();
                    ((AdProcessCallback) veVar2.b).processLoadFail(eb0VarD2);
                } else if (!TextUtils.isEmpty(strP3)) {
                    t54 t54Var = new t54(traVar, this);
                    this.c = t54Var;
                    f fVarB = dVar.d.b(networkAdUnit);
                    if (fVarB == null) {
                        az5.b(dVar.a, new w54(networkAdUnit, 2));
                        d.a(t54Var, null, eb0.c("Can't find reserved GAMAd by NetworkAdUnit"));
                    } else if (!(fVarB instanceof w2c)) {
                        d.a(t54Var, fVarB, eb0.c("InternalGAM object has an incompatible ad type"));
                    } else {
                        fVarB.g = new WeakReference(t54Var);
                        this.d = (w2c) fVarB;
                        ((AdProcessCallback) ((d44) traVar).b).processLoadSuccess();
                    }
                } else {
                    eb0 eb0VarD3 = eb0.d("price");
                    ve veVar3 = (ve) traVar;
                    veVar3.getClass();
                    ((AdProcessCallback) veVar3.b).processLoadFail(eb0VarD3);
                }
                break;
            default:
                tra traVar2 = (tra) oraVar;
                String strP4 = ldVar.p("ad_unit_id");
                String strP5 = ldVar.p("score");
                String strP6 = ldVar.p("price");
                if (TextUtils.isEmpty(strP4)) {
                    eb0 eb0VarD4 = eb0.d("ad_unit_id");
                    ve veVar4 = (ve) traVar2;
                    veVar4.getClass();
                    ((AdProcessCallback) veVar4.b).processLoadFail(eb0VarD4);
                } else if (TextUtils.isEmpty(strP5)) {
                    eb0 eb0VarD5 = eb0.d("score");
                    ve veVar5 = (ve) traVar2;
                    veVar5.getClass();
                    ((AdProcessCallback) veVar5.b).processLoadFail(eb0VarD5);
                } else if (!TextUtils.isEmpty(strP6)) {
                    t54 t54Var2 = new t54(traVar2, this);
                    this.c = t54Var2;
                    f fVarB2 = dVar.d.b(networkAdUnit);
                    if (fVarB2 == null) {
                        az5.b(dVar.a, new w54(networkAdUnit, 1));
                        d.a(t54Var2, null, eb0.c("Can't find reserved GAMAd by NetworkAdUnit"));
                    } else if (!(fVarB2 instanceof f3c)) {
                        d.a(t54Var2, fVarB2, eb0.c("InternalGAM object has an incompatible ad type"));
                    } else {
                        fVarB2.g = new WeakReference(t54Var2);
                        this.d = (f3c) fVarB2;
                        ((AdProcessCallback) ((d44) traVar2).b).processLoadSuccess();
                    }
                } else {
                    eb0 eb0VarD6 = eb0.d("price");
                    ve veVar6 = (ve) traVar2;
                    veVar6.getClass();
                    ((AdProcessCallback) veVar6.b).processLoadFail(eb0VarD6);
                }
                break;
        }
    }

    @Override // defpackage.nra
    public final void c() {
        boolean z = false;
        switch (this.a) {
            case 0:
                this.c = null;
                w2c w2cVar = (w2c) this.d;
                if (w2cVar != null) {
                    InternalGAMAd$Status internalGAMAd$Status = w2cVar.f;
                    if (internalGAMAd$Status != null && internalGAMAd$Status.ordinal() >= InternalGAMAd$Status.Shown.ordinal()) {
                        z = true;
                    }
                    w2cVar.a(z);
                    this.d = null;
                }
                break;
            default:
                this.c = null;
                f3c f3cVar = (f3c) this.d;
                if (f3cVar != null) {
                    InternalGAMAd$Status internalGAMAd$Status2 = f3cVar.f;
                    if (internalGAMAd$Status2 != null && internalGAMAd$Status2.ordinal() >= InternalGAMAd$Status.Shown.ordinal()) {
                        z = true;
                    }
                    f3cVar.a(z);
                    this.d = null;
                }
                break;
        }
    }

    @Override // defpackage.nra
    public final void d() {
        switch (this.a) {
            case 0:
                w2c w2cVar = (w2c) this.d;
                if (w2cVar != null) {
                    w2cVar.f();
                }
                break;
            default:
                f3c f3cVar = (f3c) this.d;
                if (f3cVar != null) {
                    f3cVar.f();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sra
    public final void f(ContextProvider contextProvider, tra traVar, RendererConfiguration rendererConfiguration) {
        int i2 = 1;
        switch (this.a) {
            case 0:
                Activity activity = contextProvider.getActivity();
                if (activity != null) {
                    w2c w2cVar = (w2c) this.d;
                    if (w2cVar == null) {
                        eb0 eb0VarC = eb0.c("InternalGAM interstitial object is null");
                        ve veVar = (ve) traVar;
                        veVar.getClass();
                        ((AdProcessCallback) veVar.b).processShowFail(eb0VarC);
                    } else if (w2cVar.f == InternalGAMAd$Status.Expired) {
                        eb0 eb0VarC2 = eb0.c("InternalGAM interstitial object is expired");
                        ve veVar2 = (ve) traVar;
                        veVar2.getClass();
                        ((AdProcessCallback) veVar2.b).processShowFail(eb0VarC2);
                    } else if (((w2c) this.d).f != InternalGAMAd$Status.Loaded) {
                        eb0 eb0VarC3 = eb0.c("InternalGAM interstitial object not loaded");
                        ve veVar3 = (ve) traVar;
                        veVar3.getClass();
                        ((AdProcessCallback) veVar3.b).processShowFail(eb0VarC3);
                    } else {
                        t54 t54Var = this.c;
                        if (t54Var != null) {
                            w2c w2cVar2 = (w2c) this.d;
                            w2cVar2.getClass();
                            rya.l(new e(w2cVar2, activity, t54Var, i2));
                        } else {
                            eb0 eb0VarC4 = eb0.c("InternalGAM interstitial listener is null");
                            ve veVar4 = (ve) traVar;
                            veVar4.getClass();
                            ((AdProcessCallback) veVar4.b).processShowFail(eb0VarC4);
                        }
                    }
                } else {
                    eb0 eb0VarC5 = eb0.c("Activity is null");
                    ve veVar5 = (ve) traVar;
                    veVar5.getClass();
                    ((AdProcessCallback) veVar5.b).processShowFail(eb0VarC5);
                }
                break;
            default:
                Activity activity2 = contextProvider.getActivity();
                if (activity2 != null) {
                    f3c f3cVar = (f3c) this.d;
                    if (f3cVar == null) {
                        eb0 eb0VarC6 = eb0.c("InternalGAM rewarded object is null");
                        ve veVar6 = (ve) traVar;
                        veVar6.getClass();
                        ((AdProcessCallback) veVar6.b).processShowFail(eb0VarC6);
                    } else if (f3cVar.f == InternalGAMAd$Status.Expired) {
                        eb0 eb0VarC7 = eb0.c("InternalGAM rewarded object is expired");
                        ve veVar7 = (ve) traVar;
                        veVar7.getClass();
                        ((AdProcessCallback) veVar7.b).processShowFail(eb0VarC7);
                    } else if (((f3c) this.d).f != InternalGAMAd$Status.Loaded) {
                        eb0 eb0VarC8 = eb0.c("InternalGAM rewarded object not loaded");
                        ve veVar8 = (ve) traVar;
                        veVar8.getClass();
                        ((AdProcessCallback) veVar8.b).processShowFail(eb0VarC8);
                    } else {
                        t54 t54Var2 = this.c;
                        if (t54Var2 != null) {
                            f3c f3cVar2 = (f3c) this.d;
                            f3cVar2.getClass();
                            rya.l(new e(f3cVar2, activity2, t54Var2, i2));
                        } else {
                            eb0 eb0VarC9 = eb0.c("InternalGAM rewarded listener is null");
                            ve veVar9 = (ve) traVar;
                            veVar9.getClass();
                            ((AdProcessCallback) veVar9.b).processShowFail(eb0VarC9);
                        }
                    }
                } else {
                    eb0 eb0VarC10 = eb0.c("Activity is null");
                    ve veVar10 = (ve) traVar;
                    veVar10.getClass();
                    ((AdProcessCallback) veVar10.b).processShowFail(eb0VarC10);
                }
                break;
        }
    }
}
