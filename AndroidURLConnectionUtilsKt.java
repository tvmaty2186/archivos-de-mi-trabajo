package io.ktor.client.engine.android;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r34;
import defpackage.sk;
import defpackage.v10;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-android"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidURLConnectionUtilsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpURLConnection httpURLConnection, HttpRequestData httpRequestData, sk skVar, ContinuationImpl continuationImpl) {
        AndroidURLConnectionUtilsKt$timeoutAwareConnection$1 androidURLConnectionUtilsKt$timeoutAwareConnection$1;
        Object obj;
        if (continuationImpl instanceof AndroidURLConnectionUtilsKt$timeoutAwareConnection$1) {
            androidURLConnectionUtilsKt$timeoutAwareConnection$1 = (AndroidURLConnectionUtilsKt$timeoutAwareConnection$1) continuationImpl;
            int i2 = androidURLConnectionUtilsKt$timeoutAwareConnection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidURLConnectionUtilsKt$timeoutAwareConnection$1.label = i2 - Integer.MIN_VALUE;
            } else {
                androidURLConnectionUtilsKt$timeoutAwareConnection$1 = new AndroidURLConnectionUtilsKt$timeoutAwareConnection$1(continuationImpl);
            }
        } else {
            androidURLConnectionUtilsKt$timeoutAwareConnection$1 = new AndroidURLConnectionUtilsKt$timeoutAwareConnection$1(continuationImpl);
        }
        Object obj2 = androidURLConnectionUtilsKt$timeoutAwareConnection$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = androidURLConnectionUtilsKt$timeoutAwareConnection$1.label;
        if (i3 == 0) {
            b.b(obj2);
            try {
                return skVar.invoke(httpURLConnection);
            } catch (Throwable th) {
                th = th;
                androidURLConnectionUtilsKt$timeoutAwareConnection$1.L$0 = httpRequestData;
                androidURLConnectionUtilsKt$timeoutAwareConnection$1.L$1 = th;
                androidURLConnectionUtilsKt$timeoutAwareConnection$1.label = 1;
                if (r34.T(androidURLConnectionUtilsKt$timeoutAwareConnection$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            th = (Throwable) androidURLConnectionUtilsKt$timeoutAwareConnection$1.L$1;
            httpRequestData = (HttpRequestData) androidURLConnectionUtilsKt$timeoutAwareConnection$1.L$0;
            b.b(obj2);
        }
        if (!(th instanceof SocketTimeoutException)) {
            if (!(th instanceof ConnectException)) {
                throw th;
            }
            String message = th.getMessage();
            if (!(message != null ? StringsKt.M(message, "timed out", false) : false)) {
                throw th;
            }
        }
        cz5 cz5Var = HttpTimeoutKt.a;
        httpRequestData.getClass();
        StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
        sb.append(httpRequestData.a);
        sb.append(", connect_timeout=");
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) httpRequestData.a(HttpTimeoutCapability.a);
        if (httpTimeoutConfig == null || (obj = httpTimeoutConfig.b) == null) {
            obj = "unknown";
        }
        throw new ConnectTimeoutException(v10.f(obj, " ms]", sb), th);
    }
}
