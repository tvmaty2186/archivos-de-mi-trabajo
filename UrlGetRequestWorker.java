package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.facebook.appevents.m;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.service_locator.j;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cv5;
import defpackage.dv5;
import defpackage.fv5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.s76;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/persistenttransport/UrlGetRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", TJAdUnitConstants.String.BEACON_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "url", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UrlGetRequestWorker extends CoroutineWorker {
    public static final /* synthetic */ KProperty[] a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker", f = "PersistentHttpRequest.kt", i = {0, 0}, l = {84}, m = "doWork", n = {"this", "url$delegate"}, s = {"L$0", "L$1"})
    public final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return UrlGetRequestWorker.this.doWork(this);
        }
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(UrlGetRequestWorker.class, "url", "<v#0>", 0);
        wq8.a.getClass();
        a = new KProperty[]{propertyReference0Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlGetRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(w.b(context), workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    public static final String a(Map map) {
        map.getClass();
        return (String) s76.a(a[0].getName(), map);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation continuation) throws Throwable {
        a aVar;
        Map mapUnmodifiableMap;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.e = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objC = aVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.e;
        if (i3 == 0) {
            kotlin.b.b(objC);
            HttpClient httpClientA = j.a();
            mapUnmodifiableMap = Collections.unmodifiableMap(getInputData().a);
            mapUnmodifiableMap.getClass();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Sending request to " + a(mapUnmodifiableMap), null, false, 12, null);
            String strA = a(mapUnmodifiableMap);
            aVar.a = this;
            aVar.b = mapUnmodifiableMap;
            aVar.e = 1;
            objC = m.c(httpClientA, strA, aVar);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Map map = (Map) aVar.b;
            UrlGetRequestWorker urlGetRequestWorker = (UrlGetRequestWorker) aVar.a;
            kotlin.b.b(objC);
            mapUnmodifiableMap = map;
            this = urlGetRequestWorker;
        }
        if (((Boolean) objC).booleanValue()) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "[Success] Sent request to " + a(mapUnmodifiableMap), null, false, 12, null);
            return fv5.a();
        }
        if (this.getRunAttemptCount() >= 5) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "[Failure] Request to " + a(mapUnmodifiableMap), null, false, 12, null);
            return new cv5();
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "[Failure][Retrying] Request to " + a(mapUnmodifiableMap), null, false, 12, null);
        return new dv5();
    }
}
