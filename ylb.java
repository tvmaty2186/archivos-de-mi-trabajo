package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.UInt32Value;
import com.explorestack.protobuf.Value;
import io.bidmachine.AdsFormat;
import io.bidmachine.AdsType;
import io.bidmachine.ExtraParamsManager;
import io.bidmachine.TrackEventType;
import io.bidmachine.ads.networks.gam_dynamic.c;
import io.bidmachine.ads.networks.gam_dynamic.e;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.Waterfall;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ylb implements Runnable {
    public final b7a a;
    public final Context b;
    public final q80 c;
    public final AdsFormat d;
    public final r1b e;
    public final m54 f;
    public final r54 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b64 f4644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f8a f4645i;
    public final String j;
    public final ConcurrentLinkedQueue k;
    public final ConcurrentLinkedQueue l;
    public final int m;
    public final vlb n;
    public final AtomicBoolean o;

    public ylb(Context context, q80 q80Var, AdsFormat adsFormat, r1b r1bVar, c cVar, m54 m54Var, s54 s54Var, f8a f8aVar, String str, LinkedList linkedList, int i2, vlb vlbVar) {
        q80Var.getClass();
        this.a = new b7a("GAMDynamicWaterfallLoader");
        this.b = context.getApplicationContext();
        this.c = q80Var;
        this.d = adsFormat;
        this.e = r1bVar;
        this.f4644h = cVar;
        this.f = m54Var;
        this.g = s54Var;
        this.f4645i = f8aVar;
        this.j = str;
        this.k = new ConcurrentLinkedQueue(linkedList);
        this.l = new ConcurrentLinkedQueue();
        this.m = i2;
        this.n = vlbVar;
        this.o = new AtomicBoolean(false);
    }

    public final void a(Waterfall.Configuration.AdUnit adUnit, Waterfall.Result.AdUnit.Status status, j45 j45Var, eb0 eb0Var) {
        Waterfall.Result.AdUnit.Builder price = Waterfall.Result.AdUnit.newBuilder().setStatus(status).setPrice(adUnit.getPrice());
        if (adUnit.getAdUnitId() != null) {
            price.setAdUnitId(adUnit.getAdUnitId());
        }
        StringValue serverParams = adUnit.getServerParams();
        if (serverParams != null) {
            price.setServerParams(serverParams);
        }
        if (j45Var != null) {
            Waterfall.Result.EstimatedPrice estimatedPrice = j45Var.a;
            if (estimatedPrice != null) {
                price.setEstimatedPrice(estimatedPrice);
            }
            String str = j45Var.b;
            if (!TextUtils.isEmpty(str)) {
                price.setAdResponse(StringValue.newBuilder().setValue(str).build());
            }
        }
        if (eb0Var != null) {
            price.setError(Waterfall.Result.AdUnit.Error.newBuilder().setCode(eb0Var.a).setDescription(eb0Var.b));
        }
        this.l.add(price.build());
    }

    public final void c(Long l) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
        if (concurrentLinkedQueue.isEmpty()) {
            d();
            return;
        }
        Waterfall.Configuration.AdUnit adUnit = (Waterfall.Configuration.AdUnit) concurrentLinkedQueue.poll();
        if (adUnit == null) {
            c(l);
            return;
        }
        UInt32Value sleepTimeBefore = adUnit.hasSleepTimeBefore() ? adUnit.getSleepTimeBefore() : null;
        long value = sleepTimeBefore != null ? sleepTimeBefore.getValue() : 0L;
        if (l != null) {
            value += l.longValue();
        }
        az5.b(this.a, new i29(this, value, 2));
        if (this.f4645i.a(new iw9(28, this, adUnit), value)) {
            return;
        }
        d();
    }

    public final void d() {
        az5.b(this.a, new xlb(this, 1));
        ArrayList arrayList = null;
        e(TrackEventType.WaterfallLoadFinish, null, null, null);
        int i2 = 0;
        this.o.set(false);
        vlb vlbVar = this.n;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.l;
        vlbVar.b.l.set(false);
        if (!vlbVar.a.get()) {
            vlbVar.b.n.incrementAndGet();
        }
        wlb wlbVar = vlbVar.b;
        az5.b(wlbVar.a, new tlb(wlbVar, 2));
        if (TextUtils.isEmpty(wlbVar.p) || !rya.i(wlbVar.p)) {
            wlbVar.b("Request next waterfall failed (refreshUrl is null or empty or incorrect)");
            return;
        }
        Waterfall.Result.Builder builderAddAllAdUnitResults = Waterfall.Result.newBuilder().setFormat(StringValue.newBuilder().setValue(wlbVar.d.getRemoteName()).build()).addAllAdUnitResults(concurrentLinkedQueue);
        String str = wlbVar.o;
        if (str != null) {
            builderAddAllAdUnitResults.setWaterfallId(str);
        }
        m54 m54Var = wlbVar.g;
        AdsFormat adsFormat = wlbVar.d;
        synchronized (m54Var.c) {
            try {
                if (!m54Var.b.isEmpty()) {
                    arrayList = new ArrayList();
                    ArrayList arrayList2 = m54Var.b;
                    int size = arrayList2.size();
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        e eVar = (e) obj;
                        if (eVar.c == adsFormat) {
                            Waterfall.Configuration.AdUnit adUnit = eVar.d;
                            Waterfall.Result.CachedAdUnit.Builder frozen = Waterfall.Result.CachedAdUnit.newBuilder().setPrice(adUnit.getPrice()).setFrozen(m54Var.e(eVar));
                            if (adUnit.getAdUnitId() != null) {
                                frozen.setAdUnitId(adUnit.getAdUnitId());
                            }
                            StringValue serverParams = adUnit.getServerParams();
                            if (serverParams != null) {
                                frozen.setServerParams(serverParams);
                            }
                            j45 j45Var = eVar.j;
                            if (j45Var != null) {
                                Waterfall.Result.EstimatedPrice estimatedPrice = j45Var.a;
                                if (estimatedPrice != null) {
                                    frozen.setEstimatedPrice(estimatedPrice);
                                }
                                String str2 = j45Var.b;
                                if (!TextUtils.isEmpty(str2)) {
                                    frozen.setAdResponse(StringValue.newBuilder().setValue(str2).build());
                                }
                            }
                            arrayList.add(frozen.build());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            builderAddAllAdUnitResults.addAllCachedAdUnits(arrayList);
        }
        q80 q80Var = wlbVar.c;
        Context context = wlbVar.b;
        q80Var.getClass();
        Struct privateStruct = ExtraParamsManager.get().getPrivateStruct(context);
        if (privateStruct != null) {
            builderAddAllAdUnitResults.setExt(privateStruct);
        }
        StringValue stringValue = wlbVar.u;
        if (stringValue != null) {
            builderAddAllAdUnitResults.setServerParams(stringValue);
        }
        ulb ulbVar = new ulb(wlbVar);
        amb ambVar = new amb(wlbVar.p, builderAddAllAdUnitResults.build(), (int) wlbVar.t);
        ambVar.setCallback(ulbVar);
        ambVar.setCancelCallback(ulbVar);
        ambVar.request(wlb.w);
    }

    public final void e(TrackEventType trackEventType, Waterfall.Configuration.AdUnit adUnit, e eVar, eb0 eb0Var) {
        String str = this.c.a;
        Double dValueOf = adUnit != null ? Double.valueOf(adUnit.getPrice()) : null;
        Struct.Builder builderA0 = eVar != null ? jr0.a0(eVar.g) : null;
        String str2 = this.j;
        if (!TextUtils.isEmpty(str2)) {
            str2.getClass();
            if (builderA0 == null) {
                builderA0 = Struct.newBuilder();
                builderA0.getClass();
            }
            Value.Builder stringValue = Value.newBuilder().setStringValue(str2);
            stringValue.getClass();
            Value valueBuild = stringValue.build();
            valueBuild.getClass();
            builderA0.putFields("gam_waterfall_id", valueBuild);
            builderA0 = builderA0;
        }
        s54 s54Var = (s54) this.g;
        s54Var.getClass();
        UUID.randomUUID();
        AdsType adsType = this.d.getAdsType();
        trackEventType.getClass();
        if (eb0Var == null || eb0Var.c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            oz6.K((AdExtension.EventConfiguration) s54Var.b, trackEventType.getActionValue(), false, jCurrentTimeMillis, jCurrentTimeMillis, adsType, str, dValueOf, builderA0 != null ? builderA0.build() : null, eb0Var);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.o.compareAndSet(false, true)) {
            az5.b(this.a, new xlb(this, 0));
            e(TrackEventType.WaterfallLoadStart, null, null, null);
            c(null);
        }
    }
}
