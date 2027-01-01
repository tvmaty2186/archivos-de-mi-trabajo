package io.adjoe.foundation;

import android.os.Build;
import defpackage.dd1;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.Call;
import io.adjoe.johttp.EmptyResponse;
import io.adjoe.johttp.JoHttp;
import io.adjoe.johttp.Request;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider;
import io.adjoe.monitoring.dto.BatchSDKMetricRequest;
import io.adjoe.monitoring.dto.Label;
import io.adjoe.monitoring.dto.SDKMetricRequest;
import io.adjoe.monitoring.model.MetricRecord;
import io.adjoe.utils.IdGenerator;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Time f3076h = TimeKt.minutes(5);
    public final L0 a;
    public final M0 b;
    public final S0 c;
    public final AppStateNotifier d;
    public final JoExecutorScope e;
    public final SDKMonitoringRemoteConfigProvider f;
    public Time g;

    public w1(L0 l0, M0 m0, S0 s0, AppStateNotifier appStateNotifier, JoExecutorScope joExecutorScope, SDKMonitoringRemoteConfigProvider sDKMonitoringRemoteConfigProvider) {
        l0.getClass();
        m0.getClass();
        s0.getClass();
        appStateNotifier.getClass();
        joExecutorScope.getClass();
        sDKMonitoringRemoteConfigProvider.getClass();
        this.a = l0;
        this.b = m0;
        this.c = s0;
        this.d = appStateNotifier;
        this.e = joExecutorScope;
        this.f = sDKMonitoringRemoteConfigProvider;
        appStateNotifier.onStateChange(new n1(this));
    }

    public static void a(w1 w1Var, Function0 function0, int i2) {
        if ((i2 & 1) != 0) {
            function0 = s1.a;
        }
        t1 t1Var = t1.a;
        w1Var.getClass();
        function0.getClass();
        t1Var.getClass();
        if (w1Var.f.getEnableSDKMetrics() && !w1Var.b.b.isEmpty()) {
            List<MetricRecord> listQ0 = CollectionsKt.q0(w1Var.b.b);
            S0 s0 = w1Var.c;
            u1 u1Var = new u1(w1Var, function0);
            v1 v1Var = new v1(t1Var);
            listQ0.getClass();
            if (listQ0.isEmpty()) {
                u1Var.invoke();
                return;
            }
            ArrayList arrayList = new ArrayList(dd1.o(listQ0, 10));
            for (MetricRecord metricRecord : listQ0) {
                C3020g0 c3020g0 = s0.b;
                String sDKHash = c3020g0.a.getSDKHash();
                if (sDKHash == null) {
                    sDKHash = "";
                }
                String wrapper = c3020g0.a.getWrapper();
                String sDKVersion = c3020g0.a.getSDKVersion();
                c3020g0.a.getOSVersion();
                String str = Build.VERSION.RELEASE;
                c3020g0.a.getClass();
                arrayList.add(new SDKMetricRequest(new Label(sDKHash, wrapper, sDKVersion, str, "Android"), metricRecord.d, metricRecord.b, metricRecord.c));
            }
            BatchSDKMetricRequest batchSDKMetricRequest = new BatchSDKMetricRequest(arrayList);
            JoHttp joHttp = s0.a;
            Request.Companion companion = Request.INSTANCE;
            Call call = new Call(joHttp, companion.post(companion.stringToUrl("/v1/sdk-monitoring/metric"), new P0(N0.a, batchSDKMetricRequest)), EmptyResponse.class, null, 8, null);
            call.onSuccess(new Q0(u1Var));
            call.onFailure(new R0(v1Var));
            call.enqueue();
        }
    }

    public static void a(w1 w1Var, MetricName metricName, long j, boolean z) {
        p1 p1Var = p1.a;
        w1Var.getClass();
        metricName.getClass();
        p1Var.getClass();
        MetricRecord metricRecord = new MetricRecord(IdGenerator.INSTANCE.generateRandomId(), metricName.getMetric(), j, z, TimeKt.now());
        M0 m0 = w1Var.b;
        ArrayList arrayListR0 = CollectionsKt.r0(m0.b);
        arrayListR0.add(metricRecord);
        m0.a.setObjectList("sdk-metrics-cache", arrayListR0, MetricRecord.class);
        m0.b = arrayListR0;
        if (w1Var.b.b.size() >= 100) {
            a(w1Var, p1Var, 2);
        }
    }
}
