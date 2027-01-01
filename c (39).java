package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import defpackage.b64;
import defpackage.b7a;
import defpackage.eb0;
import defpackage.f8a;
import defpackage.m54;
import defpackage.p54;
import defpackage.q80;
import defpackage.r1b;
import defpackage.s54;
import defpackage.ve;
import defpackage.wlb;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsFormat;
import io.bidmachine.protobuf.Waterfall;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements b64 {
    public static final HashMap f = new HashMap();
    public static final Object g = new Object();
    public final b7a a;
    public final AtomicBoolean b;
    public final r1b c;
    public final m54 d;
    public final EnumMap e;

    public c(Context context, q80 q80Var, Waterfall.Context context2, r1b r1bVar) {
        m54 m54Var;
        m54 m54Var2;
        String str = q80Var.a;
        HashMap map = f;
        m54 m54Var3 = (m54) map.get(str);
        if (m54Var3 != null) {
            m54Var2 = m54Var3;
        } else {
            synchronized (g) {
                try {
                    m54Var = (m54) map.get(str);
                    if (m54Var == null) {
                        m54Var = new m54(str);
                        map.put(str, m54Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m54Var2 = m54Var;
        }
        this.a = new b7a("GAMDynamicNetwork");
        this.b = new AtomicBoolean(false);
        r1b r1bVar2 = r1bVar;
        this.c = r1bVar2;
        this.d = m54Var2;
        this.e = new EnumMap(AdsFormat.class);
        s54 s54Var = new s54(context2.getEventConfig());
        f8a f8aVar = new f8a();
        for (Waterfall.Configuration configuration : context2.getConfigurationsList()) {
            AdsFormat adsFormatByRemoteName = AdsFormat.byRemoteName(configuration.getFormat());
            if (adsFormatByRemoteName != null) {
                this.e.put(adsFormatByRemoteName, new wlb(context, q80Var, adsFormatByRemoteName, configuration, r1bVar2, this, m54Var2, s54Var, f8aVar));
                r1bVar2 = r1bVar;
            }
        }
    }

    public static void b(p54 p54Var, e eVar, eb0 eb0Var) {
        if (eVar != null) {
            InternalAd$Status internalAd$Status = eVar.f3115h;
            eVar.a(internalAd$Status != null && internalAd$Status.ordinal() >= InternalAd$Status.Shown.ordinal());
        }
        ve veVar = (ve) p54Var.a;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0Var);
    }

    public final boolean a(AdsFormat adsFormat, boolean z) {
        wlb wlbVar = (wlb) this.e.get(adsFormat);
        if (wlbVar == null) {
            return false;
        }
        AtomicBoolean atomicBoolean = wlbVar.l;
        if (wlbVar.k.compareAndSet(false, true)) {
            atomicBoolean.set(true);
            wlbVar.n.set(0);
            wlbVar.a();
            return true;
        }
        if (z && !atomicBoolean.get()) {
            wlbVar.m.set(true);
        }
        return true;
    }
}
