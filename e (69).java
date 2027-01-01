package com.moloco.sdk.acm.http;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.j2b;
import defpackage.m55;
import io.ktor.client.HttpClient;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements d {
    public final HttpClient a;
    public final String b;

    public e(HttpClient httpClient, String str) {
        httpClient.getClass();
        str.getClass();
        this.a = httpClient;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r2 == r8) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r17, com.facebook.d r19, kotlin.jvm.functions.Function1 r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.http.e.a(long, com.facebook.d, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(com.facebook.d dVar, Function1 function1, ContinuationImpl continuationImpl) {
        f$a f_a;
        if (continuationImpl instanceof f$a) {
            f_a = (f$a) continuationImpl;
            int i2 = f_a.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f_a.c = i2 - Integer.MIN_VALUE;
            } else {
                f_a = new f$a(this, continuationImpl);
            }
        } else {
            f_a = new f$a(this, continuationImpl);
        }
        f$a f_a2 = f_a;
        Object obj = f_a2.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = f_a2.c;
        if (i3 == 0) {
            kotlin.b.b(obj);
            f_a2.c = 1;
            Object objA = a(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, dVar, function1, f_a2);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
        if (i3 == 1) {
            kotlin.b.b(obj);
            return ((Result) obj).getValue();
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
