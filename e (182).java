package com.crazymaple.im.tracking;

import android.content.Context;
import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.eventtracking.EventTrackingConfig;
import com.crazymaple.eventtracking.TrackingEvent;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.config.CmImConfig;
import defpackage.hb1;
import defpackage.ib1;
import defpackage.im0;
import defpackage.iy;
import defpackage.js1;
import defpackage.kb1;
import defpackage.oc;
import defpackage.px8;
import defpackage.st0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static volatile boolean b;
    public static EventTrackingClient c;
    public static boolean d;
    public static boolean e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final iy f791i;
    public static final Lazy j;
    public static final Lazy k;
    public static final e a = new e();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final AtomicReference g = new AtomicReference(kotlin.collections.b.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f790h = new ArrayList();

    static {
        new ArrayList();
        f791i = new iy();
        j = kotlin.a.b(CmImEventTracking$callbackExecutor$2.INSTANCE);
        k = kotlin.a.b(CmImEventTracking$lifecycleExecutor$2.INSTANCE);
    }

    public static final void a(final Throwable th) {
        synchronized (a) {
            if (d) {
                d = false;
                b = false;
                e = false;
                f791i.clear();
                ArrayList arrayList = f790h;
                List<CompletionCallback> listQ0 = CollectionsKt.q0(arrayList);
                arrayList.clear();
                for (final CompletionCallback completionCallback : listQ0) {
                    if (completionCallback != null) {
                        e(new Function0<Unit>() { // from class: com.crazymaple.im.tracking.CmImEventTracking$dispatchFailure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m376invoke() {
                                completionCallback.onFail(th);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m376invoke();
                                return Unit.a;
                            }
                        });
                    }
                }
            }
        }
    }

    public static void b(EventTrackingClient eventTrackingClient, CmImEventTrackingDatabase cmImEventTrackingDatabase, Function0 function0) {
        if (eventTrackingClient == null) {
            c(cmImEventTrackingDatabase, function0);
            return;
        }
        try {
            eventTrackingClient.closeAsync(new hb1(cmImEventTrackingDatabase, function0));
        } catch (Throwable unused) {
            c(cmImEventTrackingDatabase, function0);
        }
    }

    public static void c(CmImEventTrackingDatabase cmImEventTrackingDatabase, Function0 function0) {
        Object value = k.getValue();
        value.getClass();
        ((Executor) value).execute(new im0(10, function0, cmImEventTrackingDatabase));
    }

    public static EventTrackingConfig d(Context context, CmImEventTrackingDatabase cmImEventTrackingDatabase, boolean z) {
        EventTrackingConfig.Builder normalTableName = new EventTrackingConfig.Builder().setRoomDatabase(cmImEventTrackingDatabase).setNormalTableName(DynamicRoomEventStore.PAYLOAD_COLUMN);
        String environment = CmImConfig.getEnvironment();
        environment.getClass();
        String str = "https://rs-im-dta.epubgame.com";
        if (!environment.equals(CmImConfig.ENV_GRAY) && !environment.equals("release")) {
            str = "https://test-rs-im-dta.stardustworld.cn";
        }
        return normalTableName.setEndpoint(str).setV2ApiKey("rs-android-xzQJ6OF6AN3kZUfp").setCommonPropertiesProvider(new st0(context)).setLogger(new zg0(23)).setLoggingEnabled(z).setCallbackExecutor((Executor) j.getValue()).setAutoFlushInitiallyEnabled(false).setBatchSize(30).setMaxBatchRounds(4).setMaxImmediateConcurrency(2).setFlushIntervalMillis(15000L).setRetryCount(1).setRetryIntervalMillis(1000L).setCallTimeoutMillis(15000L).build();
    }

    public static void e(Function0 function0) {
        try {
            px8 px8Var = Result.Companion;
            ((Executor) j.getValue()).execute(new oc(8, function0));
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public static final void g() {
        EventTrackingClient eventTrackingClient;
        Unit unit;
        f.set(false);
        synchronized (a) {
            eventTrackingClient = c;
            unit = null;
            if (eventTrackingClient == null) {
                eventTrackingClient = null;
            }
        }
        try {
            px8 px8Var = Result.Companion;
            if (eventTrackingClient != null) {
                eventTrackingClient.pauseAutoFlush();
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void f(kb1 kb1Var) {
        boolean z;
        g.set(kotlin.collections.b.d());
        synchronized (this) {
            try {
                iy iyVar = f791i;
                if ((iyVar.isEmpty() ? null : iyVar.b[iyVar.a]) == kb1Var) {
                    iyVar.removeFirst();
                }
                z = (c == null || iyVar.isEmpty()) ? false : true;
                e = z;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            h();
        }
    }

    public final void h() {
        Pair pair;
        synchronized (this) {
            EventTrackingClient eventTrackingClient = c;
            iy iyVar = f791i;
            kb1 kb1Var = (kb1) (iyVar.isEmpty() ? null : iyVar.b[iyVar.a]);
            if (!e || eventTrackingClient == null || kb1Var == null) {
                e = false;
                pair = null;
            } else {
                pair = new Pair(eventTrackingClient, kb1Var);
            }
        }
        if (pair == null) {
            return;
        }
        EventTrackingClient eventTrackingClient2 = (EventTrackingClient) pair.component1();
        kb1 kb1Var2 = (kb1) pair.component2();
        AtomicReference atomicReference = g;
        MapBuilder mapBuilder = new MapBuilder();
        String str = kb1Var2.e;
        if (str != null) {
            mapBuilder.put(TrackingParamKeys.UNIQUE_EVENT_ID, str);
        }
        String str2 = kb1Var2.d;
        if (str2 != null) {
            String str3 = StringsKt.V(str2) ? null : str2;
            if (str3 != null) {
                mapBuilder.put("_trace_id", str3);
            }
        }
        atomicReference.set(mapBuilder.build());
        try {
            TrackingEvent.Builder priority = new TrackingEvent.Builder(kb1Var2.a).setSubEventName(kb1Var2.c).setProperties(kb1Var2.b).setPriority(0);
            priority.setEventTimeMillis(kb1Var2.f.longValue());
            eventTrackingClient2.track(priority.build(), new ib1(kb1Var2));
        } catch (Throwable unused) {
            f(kb1Var2);
        }
    }
}
