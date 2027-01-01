package io.ktor.client.plugins;

import androidx.core.app.NotificationCompat;
import defpackage.cz5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nd4;
import defpackage.u44;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/api/Send$Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1", f = "HttpRequestRetry.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {352, 355, 371}, m = "invokeSuspend", n = {"$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", "subRequest", "retryCount", "maxRetries", "$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", NotificationCompat.CATEGORY_CALL, "subRequest", "retryCount", "maxRetries", "$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", "lastRetryData", "retryCount", "maxRetries"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
public final class HttpRequestRetryKt$HttpRequestRetry$2$1 extends SuspendLambda implements u44 {
    final /* synthetic */ Function2<Long, Continuation<? super Unit>, Object> $delay;
    final /* synthetic */ Function2<HttpRetryDelayContext, Integer, Long> $delayMillis;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ Function2<HttpRetryModifyRequestContext, HttpRequestBuilder, Unit> $modifyRequest;
    final /* synthetic */ u44 $shouldRetry;
    final /* synthetic */ u44 $shouldRetryOnException;
    final /* synthetic */ ClientPluginBuilder<HttpRequestRetryConfig> $this_createClientPlugin;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequestRetryKt$HttpRequestRetry$2$1(u44 u44Var, u44 u44Var2, int i2, Function2<? super HttpRetryDelayContext, ? super Integer, Long> function2, Function2<? super HttpRetryModifyRequestContext, ? super HttpRequestBuilder, Unit> function3, ClientPluginBuilder<HttpRequestRetryConfig> clientPluginBuilder, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super HttpRequestRetryKt$HttpRequestRetry$2$1> continuation) {
        super(3, continuation);
        this.$shouldRetry = u44Var;
        this.$shouldRetryOnException = u44Var2;
        this.$maxRetries = i2;
        this.$delayMillis = function2;
        this.$modifyRequest = function3;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$delay = function4;
    }

    @Override // defpackage.u44
    public final Object invoke(Send.Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        HttpRequestRetryKt$HttpRequestRetry$2$1 httpRequestRetryKt$HttpRequestRetry$2$1 = new HttpRequestRetryKt$HttpRequestRetry$2$1(this.$shouldRetry, this.$shouldRetryOnException, this.$maxRetries, this.$delayMillis, this.$modifyRequest, this.$this_createClientPlugin, this.$delay, continuation);
        httpRequestRetryKt$HttpRequestRetry$2$1.L$0 = sender;
        httpRequestRetryKt$HttpRequestRetry$2$1.L$1 = httpRequestBuilder;
        return httpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011c A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #0 {all -> 0x0077, blocks: (B:38:0x011c, B:39:0x0126, B:42:0x0144, B:44:0x014a, B:46:0x0163, B:48:0x0179, B:50:0x01a6, B:51:0x01af, B:12:0x0073, B:17:0x00a3), top: B:66:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0142  */
    /* JADX WARN: Code duplicated, block: B:42:0x0144 A[Catch: all -> 0x0077, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r15 r16
      0x0144: PHI (r0v4 java.lang.Object) = (r0v9 java.lang.Object), (r0v22 java.lang.Object) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r5v4 io.ktor.client.plugins.api.Send$Sender) = (r5v5 io.ktor.client.plugins.api.Send$Sender), (r5v15 io.ktor.client.plugins.api.Send$Sender) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r8v4 int) = (r8v5 int), (r8v13 int) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r9v5 int) = (r9v7 int), (r9v15 int) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r10v2 io.ktor.client.request.HttpRequestBuilder) = (r10v4 io.ktor.client.request.HttpRequestBuilder), (r10v13 io.ktor.client.request.HttpRequestBuilder) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r11v2 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>) = 
      (r11v3 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>)
      (r11v14 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryModifyRequestContext, io.ktor.client.request.HttpRequestBuilder, kotlin.Unit>)
     binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r12v2 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>) = 
      (r12v3 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>)
      (r12v12 kotlin.jvm.functions.Function2<io.ktor.client.plugins.HttpRetryDelayContext, java.lang.Integer, java.lang.Long>)
     binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r13v3 ??) = (r13v16 ??), (r13v17 ??) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r14v2 u44) = (r14v3 u44), (r14v8 u44) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r15v2 io.ktor.client.request.HttpRequestBuilder) = (r15v3 io.ktor.client.request.HttpRequestBuilder), (r15v8 io.ktor.client.request.HttpRequestBuilder) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r16v1 boolean) = (r16v2 boolean), (r16v5 boolean) binds: [B:40:0x0140, B:18:0x00a6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0077, blocks: (B:38:0x011c, B:39:0x0126, B:42:0x0144, B:44:0x014a, B:46:0x0163, B:48:0x0179, B:50:0x01a6, B:51:0x01af, B:12:0x0073, B:17:0x00a3), top: B:66:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x014a A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:38:0x011c, B:39:0x0126, B:42:0x0144, B:44:0x014a, B:46:0x0163, B:48:0x0179, B:50:0x01a6, B:51:0x01af, B:12:0x0073, B:17:0x00a3), top: B:66:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a6 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:38:0x011c, B:39:0x0126, B:42:0x0144, B:44:0x014a, B:46:0x0163, B:48:0x0179, B:50:0x01a6, B:51:0x01af, B:12:0x0073, B:17:0x00a3), top: B:66:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01af A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:38:0x011c, B:39:0x0126, B:42:0x0144, B:44:0x014a, B:46:0x0163, B:48:0x0179, B:50:0x01a6, B:51:0x01af, B:12:0x0073, B:17:0x00a3), top: B:66:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0212  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x01c0: INVOKE (r3 I:java.lang.Object) = (r13v0 ?? I:u44), (r3v2 ?? I:java.lang.Object), (r10 I:java.lang.Object), (r0 I:java.lang.Object) INTERFACE call: u44.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object (m)] (LINE:449), block:B:57:0x01bb */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x01c0: INVOKE (r3 I:java.lang.Object) = (r13 I:u44), (r3 I:java.lang.Object), (r10 I:java.lang.Object), (r0 I:java.lang.Object) INTERFACE call: u44.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object (m)] (LINE:449), block:B:57:0x01bb */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01b9: IF  (r9v0 ?? I:??[int, byte, short, char]) >= (r8 I:??[int, byte, short, char])  -> B:65:0x023c (LINE:442), block:B:56:0x01b9 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01b9: IF  (r9 I:??[int, byte, short, char]) >= (r8 I:??[int, byte, short, char])  -> B:65:0x023c (LINE:442), block:B:56:0x01b9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [io.ktor.client.request.HttpRequestBuilder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v0, types: [u44] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0212 -> B:8:0x003f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        int i3;
        ?? Invoke;
        ?? Invoke2;
        HttpRetryEventData httpRetryEventData;
        int i4;
        ?? r13;
        int i5;
        int i6;
        Function2<HttpRetryModifyRequestContext, HttpRequestBuilder, Unit> function2;
        Function2<HttpRetryDelayContext, Integer, Long> function3;
        ?? r12;
        u44 u44Var;
        HttpRequestBuilder httpRequestBuilder;
        HttpRetryEventData httpRetryEventData2;
        Send.Sender sender;
        Function2<Long, Continuation<? super Unit>, Object> function4;
        Object objInvoke;
        char c;
        HttpRetryEventData httpRetryEventData3;
        int i7;
        boolean z;
        HttpRequestBuilder httpRequestBuilder2;
        u44 u44Var2;
        ?? r14;
        Function2<HttpRetryDelayContext, Integer, Long> function5;
        Function2<HttpRetryModifyRequestContext, HttpRequestBuilder, Unit> function6;
        HttpRequestBuilder httpRequestBuilder3;
        Send.Sender sender2;
        Object objA;
        HttpClientCall httpClientCall;
        HttpResponse httpResponseF;
        Object objBoxBoolean;
        ?? r15;
        ?? r16;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        try {
            if (i8 == 0) {
                z = false;
                b.b(obj);
                Send.Sender sender3 = (Send.Sender) this.L$0;
                HttpRequestBuilder httpRequestBuilder4 = (HttpRequestBuilder) this.L$1;
                Attributes attributes = httpRequestBuilder4.f;
                u44 u44Var3 = (u44) attributes.e(HttpRequestRetryKt.e);
                if (u44Var3 == null) {
                    u44Var3 = this.$shouldRetry;
                }
                u44 u44Var4 = (u44) attributes.e(HttpRequestRetryKt.f);
                if (u44Var4 == null) {
                    u44Var4 = this.$shouldRetryOnException;
                }
                Integer num = (Integer) attributes.e(HttpRequestRetryKt.d);
                int iIntValue = num != null ? num.intValue() : this.$maxRetries;
                function5 = (Function2) attributes.e(HttpRequestRetryKt.f3284h);
                if (function5 == null) {
                    function5 = this.$delayMillis;
                }
                Function2<HttpRetryModifyRequestContext, HttpRequestBuilder, Unit> function7 = (Function2) attributes.e(HttpRequestRetryKt.g);
                if (function7 == null) {
                    function7 = this.$modifyRequest;
                }
                int i9 = iIntValue;
                function6 = function7;
                i3 = i9;
                httpRequestBuilder2 = httpRequestBuilder4;
                u44Var2 = u44Var3;
                r15 = u44Var4;
                i7 = 0;
                sender2 = sender3;
                httpRetryEventData3 = null;
                cz5 cz5Var = HttpRequestRetryKt.a;
                httpRequestBuilder3 = new HttpRequestBuilder();
                httpRequestBuilder3.e(httpRequestBuilder2);
                httpRequestBuilder2.e.r(new nd4(httpRequestBuilder3, 10));
                if (httpRetryEventData3 != null) {
                    function6.invoke(new HttpRetryModifyRequestContext(httpRequestBuilder2, httpRetryEventData3.b), httpRequestBuilder3);
                }
                this.L$0 = sender2;
                this.L$1 = httpRequestBuilder2;
                this.L$2 = u44Var2;
                this.L$3 = r15;
                this.L$4 = function5;
                this.L$5 = function6;
                this.L$6 = httpRequestBuilder3;
                this.I$0 = i7;
                this.I$1 = i3;
                this.label = 1;
                objA = sender2.a.a(httpRequestBuilder3, this);
                r14 = r15;
                if (objA == coroutine_suspended) {
                    httpClientCall = (HttpClientCall) objA;
                    cz5 cz5Var2 = HttpRequestRetryKt.a;
                    if (i7 < i3) {
                    }
                    httpResponseF = httpClientCall.f();
                    this.L$0 = sender2;
                    this.L$1 = httpRequestBuilder2;
                    this.L$2 = u44Var2;
                    this.L$3 = r14;
                    this.L$4 = function5;
                    this.L$5 = function6;
                    this.L$6 = httpClientCall;
                    this.L$7 = httpRequestBuilder3;
                    this.I$0 = i7;
                    this.I$1 = i3;
                    this.label = 2;
                    AttributeKey attributeKey = DoubleReceivePluginKt.a;
                    if (httpResponseF.getA().getAttributes().d(DoubleReceivePluginKt.b)) {
                        objBoxBoolean = httpResponseF.getG().h(1, this);
                    } else {
                        objBoxBoolean = Boxing.boxBoolean(z);
                    }
                    if (objBoxBoolean != coroutine_suspended) {
                        return httpClientCall;
                    }
                }
                return coroutine_suspended;
            }
            if (i8 == 1) {
                z = false;
                i3 = this.I$1;
                i7 = this.I$0;
                httpRequestBuilder3 = (HttpRequestBuilder) this.L$6;
                function6 = (Function2) this.L$5;
                function5 = (Function2) this.L$4;
                u44 u44Var5 = (u44) this.L$3;
                u44Var2 = (u44) this.L$2;
                httpRequestBuilder2 = (HttpRequestBuilder) this.L$1;
                sender2 = (Send.Sender) this.L$0;
                b.b(obj);
                objA = obj;
                r14 = u44Var5;
                httpClientCall = (HttpClientCall) objA;
                cz5 cz5Var3 = HttpRequestRetryKt.a;
                if (i7 < i3 || !((Boolean) u44Var2.invoke(new HttpRetryShouldRetryContext(), httpClientCall.e(), httpClientCall.f())).booleanValue()) {
                    httpResponseF = httpClientCall.f();
                    this.L$0 = sender2;
                    this.L$1 = httpRequestBuilder2;
                    this.L$2 = u44Var2;
                    this.L$3 = r14;
                    this.L$4 = function5;
                    this.L$5 = function6;
                    this.L$6 = httpClientCall;
                    this.L$7 = httpRequestBuilder3;
                    this.I$0 = i7;
                    this.I$1 = i3;
                    this.label = 2;
                    AttributeKey attributeKey2 = DoubleReceivePluginKt.a;
                    if (httpResponseF.getA().getAttributes().d(DoubleReceivePluginKt.b)) {
                        objBoxBoolean = httpResponseF.getG().h(1, this);
                    } else {
                        objBoxBoolean = Boxing.boxBoolean(z);
                    }
                    if (objBoxBoolean != coroutine_suspended) {
                        return httpClientCall;
                    }
                } else {
                    i4 = i7 + 1;
                    httpRetryEventData = new HttpRetryEventData(httpRequestBuilder3, i4, httpClientCall.f(), null);
                    r13 = r14;
                    i5 = i3;
                    i6 = i4;
                    function2 = function6;
                    function3 = function5;
                    r12 = r13;
                    u44Var = u44Var2;
                    httpRequestBuilder = httpRequestBuilder2;
                    httpRetryEventData2 = httpRetryEventData;
                    sender = sender2;
                    this.$this_createClientPlugin.a.j.a(HttpRequestRetryKt.b, httpRetryEventData2);
                    HttpRetryDelayContext httpRetryDelayContext = new HttpRetryDelayContext(httpRetryEventData2.a, httpRetryEventData2.c);
                    function4 = this.$delay;
                    objInvoke = function3.invoke(httpRetryDelayContext, Boxing.boxInt(i6));
                    this.L$0 = sender;
                    this.L$1 = httpRequestBuilder;
                    this.L$2 = u44Var;
                    this.L$3 = r12;
                    this.L$4 = function3;
                    this.L$5 = function2;
                    this.L$6 = httpRetryEventData2;
                    this.L$7 = null;
                    this.I$0 = i6;
                    this.I$1 = i5;
                    c = 3;
                    this.label = 3;
                    if (function4.invoke(objInvoke, this) != coroutine_suspended) {
                        i3 = i5;
                        httpRetryEventData3 = httpRetryEventData2;
                        i7 = i6;
                        r16 = r12;
                    }
                }
                return coroutine_suspended;
            }
            if (i8 == 2) {
                int i10 = this.I$1;
                int i11 = this.I$0;
                HttpClientCall httpClientCall2 = (HttpClientCall) this.L$6;
                b.b(obj);
                return httpClientCall2;
            }
            if (i8 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i12 = this.I$1;
            int i13 = this.I$0;
            HttpRetryEventData httpRetryEventData4 = (HttpRetryEventData) this.L$6;
            function2 = (Function2) this.L$5;
            function3 = (Function2) this.L$4;
            u44 u44Var6 = (u44) this.L$3;
            u44Var = (u44) this.L$2;
            httpRequestBuilder = (HttpRequestBuilder) this.L$1;
            sender = (Send.Sender) this.L$0;
            b.b(obj);
            i3 = i12;
            httpRetryEventData3 = httpRetryEventData4;
            i7 = i13;
            z = false;
            c = 3;
            r16 = u44Var6;
        } catch (Throwable th) {
            cz5 cz5Var4 = HttpRequestRetryKt.a;
            if (i2 >= i3 || !((Boolean) Invoke.invoke(new HttpRetryShouldRetryContext(), Invoke2, th)).booleanValue()) {
                throw th;
            }
            i4 = i2 + 1;
            httpRetryEventData = new HttpRetryEventData(Invoke2, i4, null, th);
            r13 = Invoke;
            i5 = i3;
            i6 = i4;
            function2 = function6;
            function3 = function5;
            r12 = r13;
            u44Var = u44Var2;
            httpRequestBuilder = httpRequestBuilder2;
            httpRetryEventData2 = httpRetryEventData;
            sender = sender2;
            this.$this_createClientPlugin.a.j.a(HttpRequestRetryKt.b, httpRetryEventData2);
            HttpRetryDelayContext httpRetryDelayContext2 = new HttpRetryDelayContext(httpRetryEventData2.a, httpRetryEventData2.c);
            function4 = this.$delay;
            objInvoke = function3.invoke(httpRetryDelayContext2, Boxing.boxInt(i6));
            this.L$0 = sender;
            this.L$1 = httpRequestBuilder;
            this.L$2 = u44Var;
            this.L$3 = r12;
            this.L$4 = function3;
            this.L$5 = function2;
            this.L$6 = httpRetryEventData2;
            this.L$7 = null;
            this.I$0 = i6;
            this.I$1 = i5;
            c = 3;
            this.label = 3;
            if (function4.invoke(objInvoke, this) != coroutine_suspended) {
                i3 = i5;
                httpRetryEventData3 = httpRetryEventData2;
                i7 = i6;
                r16 = r12;
            }
            return coroutine_suspended;
        }
        HttpRequestBuilder httpRequestBuilder5 = httpRequestBuilder;
        u44Var2 = u44Var;
        r15 = r16;
        function5 = function3;
        function6 = function2;
        HttpRequestRetryKt.a.trace("Retrying request " + httpRequestBuilder5.a + " attempt: " + i7);
        sender2 = sender;
        httpRequestBuilder2 = httpRequestBuilder5;
        cz5 cz5Var5 = HttpRequestRetryKt.a;
        httpRequestBuilder3 = new HttpRequestBuilder();
        httpRequestBuilder3.e(httpRequestBuilder2);
        httpRequestBuilder2.e.r(new nd4(httpRequestBuilder3, 10));
        if (httpRetryEventData3 != null) {
            function6.invoke(new HttpRetryModifyRequestContext(httpRequestBuilder2, httpRetryEventData3.b), httpRequestBuilder3);
        }
        this.L$0 = sender2;
        this.L$1 = httpRequestBuilder2;
        this.L$2 = u44Var2;
        this.L$3 = r15;
        this.L$4 = function5;
        this.L$5 = function6;
        this.L$6 = httpRequestBuilder3;
        this.I$0 = i7;
        this.I$1 = i3;
        this.label = 1;
        objA = sender2.a.a(httpRequestBuilder3, this);
        r14 = r15;
        if (objA == coroutine_suspended) {
            httpClientCall = (HttpClientCall) objA;
            cz5 cz5Var6 = HttpRequestRetryKt.a;
            if (i7 < i3) {
            }
            httpResponseF = httpClientCall.f();
            this.L$0 = sender2;
            this.L$1 = httpRequestBuilder2;
            this.L$2 = u44Var2;
            this.L$3 = r14;
            this.L$4 = function5;
            this.L$5 = function6;
            this.L$6 = httpClientCall;
            this.L$7 = httpRequestBuilder3;
            this.I$0 = i7;
            this.I$1 = i3;
            this.label = 2;
            AttributeKey attributeKey3 = DoubleReceivePluginKt.a;
            if (httpResponseF.getA().getAttributes().d(DoubleReceivePluginKt.b)) {
                objBoxBoolean = httpResponseF.getG().h(1, this);
            } else {
                objBoxBoolean = Boxing.boxBoolean(z);
            }
            if (objBoxBoolean != coroutine_suspended) {
                return httpClientCall;
            }
        }
        return coroutine_suspended;
    }
}
