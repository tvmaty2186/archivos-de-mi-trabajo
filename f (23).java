package io.bidmachine.ads.networks.gam;

import android.content.Context;
import defpackage.a64;
import defpackage.az5;
import defpackage.b7a;
import defpackage.d64;
import defpackage.dv9;
import defpackage.lw3;
import defpackage.o45;
import defpackage.q54;
import defpackage.rya;
import defpackage.ve;
import defpackage.x54;
import defpackage.z54;
import io.bidmachine.AdsFormat;
import io.bidmachine.ExpirationHandler;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f implements ExpirationHandler.Listener {
    public final b7a a;
    public final a64 b;
    public final AdsFormat c;
    public final d64 d;
    public final ExpirationHandler e;
    public volatile InternalGAMAd$Status f = InternalGAMAd$Status.Idle;
    public WeakReference g;

    public f(a64 a64Var, AdsFormat adsFormat, d64 d64Var) {
        this.a = new b7a(dv9.l(new StringBuilder(), a64Var.d, "Ad"));
        this.b = a64Var;
        this.c = adsFormat;
        this.d = d64Var;
        this.e = new ExpirationHandler(a64Var.g, this);
    }

    public final void a(boolean z) {
        az5.b(this.a, new x54(this, 3));
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            weakReference.clear();
            this.g = null;
        }
        this.e.stop();
        a64 a64Var = this.b;
        if (!z) {
            a64Var.f(this);
            return;
        }
        a64Var.getClass();
        rya.l(new lw3(this, 13));
        a64Var.d(this);
    }

    public abstract void b();

    public final o45 c() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            return (o45) weakReference.get();
        }
        return null;
    }

    public abstract void d(Context context, z54 z54Var);

    public final void e() {
        az5.b(this.a, new x54(this, 5));
        this.f = InternalGAMAd$Status.Loaded;
        this.e.start();
    }

    public final void f() {
        az5.b(this.a, new x54(this, 1));
        this.b.d(this);
        this.f = InternalGAMAd$Status.Shown;
        this.e.stop();
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public final void onExpired() {
        InternalGAMAd$Status internalGAMAd$Status = this.f;
        if (internalGAMAd$Status == null || internalGAMAd$Status.ordinal() < InternalGAMAd$Status.Shown.ordinal()) {
            az5.b(this.a, new x54(this, 2));
            this.f = InternalGAMAd$Status.Expired;
            o45 o45VarC = c();
            if (o45VarC != null) {
                ((ve) ((q54) o45VarC).a).y();
            }
            a(true);
            this.b.c(this.c);
        }
    }

    public final String toString() {
        return this.a + ", " + this.d;
    }
}
