package com.moloco.sdk.acm.eventprocessing;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.facebook.l;
import com.moloco.sdk.acm.db.MetricsDb;
import com.moloco.sdk.acm.db.f;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cv5;
import defpackage.fv5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ur9;
import io.ktor.client.HttpClient;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moloco/sdk/acm/eventprocessing/DBRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", TJAdUnitConstants.String.BEACON_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "moloco-android-client-metrics_release"}, k = 1, mv = {2, 0, 0})
public final class DBRequestWorker extends CoroutineWorker {
    public final String a;
    public final f b;
    public final String c;
    public final ur9 d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.acm.eventprocessing.DBRequestWorker", f = "DBWorkRequest.kt", i = {0}, l = {110}, m = "doWork", n = {"this"}, s = {"L$0"})
    public final class a extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return DBRequestWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.a = "DBRequestWorker";
        this.b = MetricsDb.a.j(context).b();
        this.c = getInputData().b("url");
        Map mapH = kotlin.collections.b.h(new Pair("AppKey", getInputData().b("AppKey")), new Pair("AppBundle", getInputData().b("AppBundle")), new Pair("AppVersion", getInputData().b("AppVersion")), new Pair("OS", getInputData().b("OS")), new Pair("osv", getInputData().b("osv")), new Pair("SdkVersion", getInputData().b("SdkVersion")), new Pair("Mediator", getInputData().b("Mediator")));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapH.entrySet()) {
            if (((String) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str = (String) linkedHashMap.get("SdkVersion");
        String str2 = (String) linkedHashMap.get("osv");
        this.d = new ur9((String) linkedHashMap.get("AppBundle"), (String) linkedHashMap.get("AppVersion"), (String) linkedHashMap.get("AppKey"), str, (String) linkedHashMap.get("Mediator"), str2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.d;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                String str = this.c;
                if (str != null) {
                    HttpClient httpClient = com.moloco.sdk.acm.http.a.a;
                    HttpClient httpClient2 = (HttpClient) com.moloco.sdk.acm.http.c.a.getValue();
                    httpClient2.getClass();
                    if (com.moloco.sdk.acm.http.a.a == null) {
                        com.moloco.sdk.acm.http.a.a = httpClient2;
                        com.moloco.sdk.acm.http.a.b = str;
                    }
                    c cVar = new c((com.moloco.sdk.acm.http.d) com.moloco.sdk.acm.http.a.c.getValue(), this.b, new l(new l(14), 13), this.d);
                    aVar.a = this;
                    aVar.d = 1;
                    if (cVar.a(aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                ((Result) obj).getValue();
            }
            return fv5.a();
        } catch (Exception e) {
            Lazy lazy = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.c(this.a, "Work Manager failure: " + e.getMessage(), null, 12);
            return new cv5();
        }
    }
}
