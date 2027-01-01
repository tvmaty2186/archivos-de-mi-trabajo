package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import defpackage.az5;
import defpackage.b7a;
import defpackage.e64;
import defpackage.f8a;
import defpackage.gb6;
import defpackage.i45;
import defpackage.j45;
import defpackage.k45;
import defpackage.l54;
import defpackage.lb0;
import defpackage.lw3;
import defpackage.m54;
import defpackage.p54;
import defpackage.q80;
import defpackage.rya;
import defpackage.ve;
import defpackage.ylb;
import io.bidmachine.AdsFormat;
import io.bidmachine.ExpirationHandler;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.Waterfall;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements ExpirationHandler.Listener {
    public final b7a a;
    public final f8a b;
    public final AdsFormat c;
    public final Waterfall.Configuration.AdUnit d;
    public final gb6 e;
    public final ExpirationHandler f;
    public final ConcurrentHashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile InternalAd$Status f3115h = InternalAd$Status.Idle;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f3116i;
    public j45 j;

    public e(q80 q80Var, f8a f8aVar, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, gb6 gb6Var) {
        q80Var.getClass();
        this.a = new b7a("GAMDynamicAd");
        this.b = f8aVar;
        this.c = adsFormat;
        this.d = adUnit;
        this.e = gb6Var;
        this.f = new ExpirationHandler(adUnit.getExpirationTime(), this);
        this.g = new ConcurrentHashMap();
    }

    public final void a(boolean z) {
        try {
            az5.b(this.a, new l54(this, 3));
            WeakReference weakReference = this.f3116i;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f3116i = null;
            if (z) {
                this.f.stop();
                rya.l(new lw3(this, 12));
            }
            ylb ylbVar = (ylb) this.e.a;
            m54 m54Var = ylbVar.f;
            if (!z) {
                m54Var.j(this);
            } else if (m54Var.f(this)) {
                ((c) ylbVar.f4644h).a(this.c, true);
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    public abstract void b();

    public final k45 c() {
        WeakReference weakReference = this.f3116i;
        if (weakReference != null) {
            return (k45) weakReference.get();
        }
        return null;
    }

    public abstract void d(Context context, f fVar);

    public final void e(j45 j45Var) {
        this.j = j45Var;
        Waterfall.Result.EstimatedPrice estimatedPrice = j45Var != null ? j45Var.a : null;
        az5.b(this.a, new i45(this, estimatedPrice, 1));
        String strT = lb0.t(estimatedPrice);
        if (strT != null) {
            this.g.put("gam_estimated_price", strT);
        }
        this.f3115h = InternalAd$Status.Loaded;
        this.f.start();
    }

    public final void f() {
        az5.b(this.a, new l54(this, 4));
        ylb ylbVar = (ylb) this.e.a;
        if (ylbVar.f.f(this)) {
            ((c) ylbVar.f4644h).a(this.c, true);
        }
        ylbVar.e(TrackEventType.AdUnitShown, this.d, this, null);
        this.f3115h = InternalAd$Status.Shown;
        this.f.stop();
    }

    public final void g(Runnable runnable) {
        this.b.a(runnable, 0L);
    }

    public final void h(Waterfall.Result.EstimatedPrice estimatedPrice) {
        az5.b(this.a, new i45(this, estimatedPrice, 0));
        String strT = lb0.t(estimatedPrice);
        if (strT != null) {
            this.g.put("gam_estimated_price", strT);
        }
        ((ylb) this.e.a).e(TrackEventType.AdUnitPaidEvent, this.d, this, null);
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public final void onExpired() {
        InternalAd$Status internalAd$Status = this.f3115h;
        if (internalAd$Status == null || internalAd$Status.ordinal() < InternalAd$Status.Shown.ordinal()) {
            az5.b(this.a, new l54(this, 2));
            ((ylb) this.e.a).e(TrackEventType.AdUnitExpired, this.d, this, null);
            this.f3115h = InternalAd$Status.Expired;
            k45 k45VarC = c();
            if (k45VarC != null) {
                ((ve) ((p54) k45VarC).a).y();
            }
            a(true);
        }
    }

    public final String toString() {
        return this.a + ", " + e64.a(this.d);
    }
}
