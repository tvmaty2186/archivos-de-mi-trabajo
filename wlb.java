package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.UInt32Value;
import com.explorestack.protobuf.UInt64Value;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.c;
import io.bidmachine.protobuf.Waterfall;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wlb {
    public static final x07 w = new x07();
    public final Context b;
    public final q80 c;
    public final AdsFormat d;
    public final r1b e;
    public final c f;
    public final m54 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s54 f4503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f8a f4504i;
    public String o;
    public String p;
    public int q;
    public int r;
    public int s;
    public long t;
    public StringValue u;
    public ylb v;
    public final b7a a = new b7a("GAMDynamicWaterfallController");
    public final LinkedList j = new LinkedList();
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final AtomicInteger n = new AtomicInteger(0);

    public wlb(Context context, q80 q80Var, AdsFormat adsFormat, Waterfall.Configuration configuration, r1b r1bVar, c cVar, m54 m54Var, s54 s54Var, f8a f8aVar) {
        this.b = context.getApplicationContext();
        this.c = q80Var;
        this.d = adsFormat;
        this.e = r1bVar;
        this.f = cVar;
        this.g = m54Var;
        this.f4504i = f8aVar;
        this.f4503h = s54Var;
        c(configuration);
    }

    public final void a() {
        this.m.set(false);
        this.v = new ylb(this.b, this.c, this.d, this.e, this.f, this.g, this.f4503h, this.f4504i, this.o, this.j, this.q, new vlb(this));
        long jPow = (long) (Math.pow(this.r, Math.min(this.n.get(), this.s)) * 1000.0d);
        i29 i29Var = new i29(this, jPow, 1);
        b7a b7aVar = this.a;
        az5.b(b7aVar, i29Var);
        if (this.f4504i.a(this.v, jPow)) {
            return;
        }
        az5.b(b7aVar, new tlb(this, 0));
        az5.b(b7aVar, new tlb(this, 1));
        this.v = null;
        this.k.set(false);
    }

    public final void b(String str) {
        az5.b(this.a, new hf6(16, this, str));
        a();
    }

    public final void c(Waterfall.Configuration configuration) {
        this.o = configuration.getId();
        LinkedList linkedList = this.j;
        linkedList.clear();
        List<Waterfall.Configuration.AdUnit> adUnitsList = configuration.getAdUnitsList();
        if (adUnitsList != null && !adUnitsList.isEmpty()) {
            linkedList.addAll(adUnitsList);
            Collections.sort(linkedList, new v54(19));
        }
        StringValue refreshUrl = configuration.hasRefreshUrl() ? configuration.getRefreshUrl() : null;
        if (refreshUrl != null) {
            String value = refreshUrl.getValue();
            if (!TextUtils.isEmpty(value) && rya.i(value)) {
                this.p = refreshUrl.getValue();
            }
        }
        UInt32Value cacheSize = configuration.hasCacheSize() ? configuration.getCacheSize() : null;
        this.q = cacheSize != null ? cacheSize.getValue() : 1;
        UInt32Value retryBase = configuration.hasRetryBase() ? configuration.getRetryBase() : null;
        this.r = retryBase != null ? retryBase.getValue() : 2;
        UInt32Value maxRetryDegree = configuration.hasMaxRetryDegree() ? configuration.getMaxRetryDegree() : null;
        this.s = maxRetryDegree != null ? maxRetryDegree.getValue() : 5;
        UInt64Value refreshTimeout = configuration.hasRefreshTimeout() ? configuration.getRefreshTimeout() : null;
        this.t = refreshTimeout != null ? refreshTimeout.getValue() : 10000L;
        this.u = configuration.hasServerParams() ? configuration.getServerParams() : null;
    }
}
