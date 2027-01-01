package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.facebook.appevents.m;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
import io.ktor.http.ContentType;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/persistenttransport/UrlPostRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", TJAdUnitConstants.String.BEACON_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "url", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UrlPostRequestWorker extends CoroutineWorker {
    public static final /* synthetic */ KProperty[] a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker", f = "PersistentHttpRequest.kt", i = {0, 0}, l = {114}, m = "doWork", n = {"this", "url$delegate"}, s = {"L$0", "L$1"})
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
            return UrlPostRequestWorker.this.doWork(this);
        }
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(UrlPostRequestWorker.class, "url", "<v#0>", 0);
        wq8.a.getClass();
        a = new KProperty[]{propertyReference0Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlPostRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(w.b(context), workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    public static final String a(Map map) {
        map.getClass();
        return (String) s76.a(a[0].getName(), map);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation continuation) throws Throwable {
        a aVar;
        UrlPostRequestWorker urlPostRequestWorker;
        Map map;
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
        a aVar2 = aVar;
        Object obj = aVar2.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar2.e;
        byte[] bArr = null;
        if (i3 == 0) {
            kotlin.b.b(obj);
            HttpClient httpClientA = j.a();
            Map mapUnmodifiableMap = Collections.unmodifiableMap(getInputData().a);
            mapUnmodifiableMap.getClass();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Sending request to " + a(mapUnmodifiableMap), null, false, 12, null);
            androidx.work.a inputData = getInputData();
            inputData.getClass();
            final Object obj2 = inputData.a.get(TtmlNode.TAG_BODY);
            if (obj2 instanceof Object[]) {
                int length = ((Object[]) obj2).length;
                Function1<Integer, Byte> function1 = new Function1<Integer, Byte>() { // from class: androidx.work.Data$getByteArray$$inlined$getTypedArray$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Byte invoke(int i4) {
                        Object obj3 = ((Object[]) obj2)[i4];
                        if (obj3 != null) {
                            return (Byte) obj3;
                        }
                        j2b.o("null cannot be cast to non-null type kotlin.Byte");
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        return invoke(((Number) obj3).intValue());
                    }
                };
                byte[] bArr2 = new byte[length];
                for (int i4 = 0; i4 < length; i4++) {
                    bArr2[i4] = ((Number) function1.invoke(Integer.valueOf(i4))).byteValue();
                }
                bArr = bArr2;
            }
            if (bArr == null) {
                return new cv5();
            }
            String strB = getInputData().b("contentType");
            if (strB != null) {
                ContentType.f.getClass();
                ContentType contentTypeA = ContentType.Companion.a(strB);
                if (contentTypeA != null) {
                    String strB2 = getInputData().b("contentEncoding");
                    byte[] bArr3 = bArr;
                    String strA = a(mapUnmodifiableMap);
                    aVar2.a = this;
                    aVar2.b = mapUnmodifiableMap;
                    aVar2.e = 1;
                    Object objD = m.d(httpClientA, strA, bArr3, contentTypeA, strB2, aVar2);
                    if (objD == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    urlPostRequestWorker = this;
                    map = mapUnmodifiableMap;
                    obj = objD;
                }
            }
            return new cv5();
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        map = (Map) aVar2.b;
        urlPostRequestWorker = (UrlPostRequestWorker) aVar2.a;
        kotlin.b.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Request to " + a(map) + " was successful: " + zBooleanValue, null, false, 12, null);
        if (zBooleanValue) {
            return fv5.a();
        }
        return urlPostRequestWorker.getRunAttemptCount() >= 5 ? new cv5() : new dv5();
    }
}
