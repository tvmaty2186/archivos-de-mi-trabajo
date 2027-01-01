package io.ktor.client.plugins.websocket;

import com.facebook.imageutils.TiffUtil;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.c81;
import defpackage.ema;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wq8;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.WebSocketSessionKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.BuildersKt", f = "builders.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {271, TiffUtil.TIFF_TAG_ORIENTATION, 114, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 286, 286}, m = "webSocket", n = {"block", "this_$iv", "block", "this_$iv", "response$iv", "this_$iv", "response$iv", "it", "this_$iv", "response$iv", "it", "this_$iv", "response$iv", "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
final class BuildersKt$webSocket$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public BuildersKt$webSocket$1(Continuation<? super BuildersKt$webSocket$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003e, B:56:0x010e, B:57:0x0117, B:18:0x0054, B:46:0x00dc, B:43:0x00cc, B:53:0x00fc, B:26:0x0080, B:38:0x00b9, B:58:0x0118, B:59:0x011f, B:30:0x0093, B:34:0x00a1), top: B:72:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003e, B:56:0x010e, B:57:0x0117, B:18:0x0054, B:46:0x00dc, B:43:0x00cc, B:53:0x00fc, B:26:0x0080, B:38:0x00b9, B:58:0x0118, B:59:0x011f, B:30:0x0093, B:34:0x00a1), top: B:72:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x012b: INVOKE (r8 I:java.lang.Object) = 
      (r5v0 ?? I:io.ktor.client.statement.HttpStatement)
      (r4 I:io.ktor.client.statement.HttpResponse)
      (r8 I:kotlin.coroutines.jvm.internal.ContinuationImpl)
     VIRTUAL call: io.ktor.client.statement.HttpStatement.a(io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object A[Catch: CancellationException -> 0x0134, MD:(io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object (m)] (LINE:300), block:B:60:0x0120 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x012b: INVOKE (r8 I:java.lang.Object) = 
      (r5 I:io.ktor.client.statement.HttpStatement)
      (r4 I:io.ktor.client.statement.HttpResponse)
      (r8 I:kotlin.coroutines.jvm.internal.ContinuationImpl)
     VIRTUAL call: io.ktor.client.statement.HttpStatement.a(io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object A[Catch: CancellationException -> 0x0134, MD:(io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object (m)] (LINE:300), block:B:60:0x0120 */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r5v0, types: [io.ktor.client.statement.HttpStatement] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ?? A;
        ?? A2;
        HttpStatement httpStatement;
        Function2 function2;
        HttpResponse httpResponse;
        ema emaVarC;
        DefaultClientWebSocketSession defaultClientWebSocketSession;
        DefaultClientWebSocketSession defaultClientWebSocketSession2;
        DefaultClientWebSocketSession defaultClientWebSocketSession3;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        b.b(obj);
                        HttpClientPluginKt.a(null, WebSockets.c);
                        throw null;
                    case 1:
                        httpStatement = (HttpStatement) this.L$1;
                        function2 = (Function2) this.L$0;
                        b.b(obj);
                        httpResponse = (HttpResponse) obj;
                        HttpClientCall a = httpResponse.getA();
                        c81 c81VarA = wq8.a(DefaultClientWebSocketSession.class);
                        try {
                            emaVarC = wq8.c(DefaultClientWebSocketSession.class);
                        } catch (Throwable unused) {
                            emaVarC = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(c81VarA, emaVarC);
                        this.L$0 = function2;
                        this.L$1 = httpStatement;
                        this.L$2 = httpResponse;
                        this.label = 2;
                        obj = a.a(typeInfo, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (obj != null) {
                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                        }
                        defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj;
                        try {
                            this.L$0 = httpStatement;
                            this.L$1 = httpResponse;
                            this.L$2 = defaultClientWebSocketSession;
                            this.label = 3;
                            if (function2.invoke(defaultClientWebSocketSession, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                            this.L$0 = httpStatement;
                            this.L$1 = httpResponse;
                            this.L$2 = defaultClientWebSocketSession3;
                            this.label = 4;
                            if (WebSocketSessionKt.a(defaultClientWebSocketSession3, new CloseReason(CloseReason.Codes.NORMAL, ""), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultClientWebSocketSession3.a.d().h(null);
                            this.L$0 = Unit.a;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                            if (httpStatement.a(httpResponse, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                            this.L$0 = httpStatement;
                            this.L$1 = httpResponse;
                            this.L$2 = defaultClientWebSocketSession2;
                            this.L$3 = th;
                            this.label = 5;
                            if (WebSocketSessionKt.a(defaultClientWebSocketSession2, new CloseReason(CloseReason.Codes.NORMAL, ""), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultClientWebSocketSession2.a.d().h(null);
                            throw th;
                        }
                        break;
                    case 2:
                        httpResponse = (HttpResponse) this.L$2;
                        httpStatement = (HttpStatement) this.L$1;
                        function2 = (Function2) this.L$0;
                        b.b(obj);
                        if (obj != null) {
                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                        }
                        defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj;
                        this.L$0 = httpStatement;
                        this.L$1 = httpResponse;
                        this.L$2 = defaultClientWebSocketSession;
                        this.label = 3;
                        if (function2.invoke(defaultClientWebSocketSession, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                        this.L$0 = httpStatement;
                        this.L$1 = httpResponse;
                        this.L$2 = defaultClientWebSocketSession3;
                        this.label = 4;
                        if (WebSocketSessionKt.a(defaultClientWebSocketSession3, new CloseReason(CloseReason.Codes.NORMAL, ""), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultClientWebSocketSession3.a.d().h(null);
                        this.L$0 = Unit.a;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                        if (httpStatement.a(httpResponse, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    case 3:
                        defaultClientWebSocketSession3 = (DefaultClientWebSocketSession) this.L$2;
                        HttpResponse httpResponse2 = (HttpResponse) this.L$1;
                        HttpStatement httpStatement2 = (HttpStatement) this.L$0;
                        try {
                            b.b(obj);
                            httpStatement = httpStatement2;
                            httpResponse = httpResponse2;
                            this.L$0 = httpStatement;
                            this.L$1 = httpResponse;
                            this.L$2 = defaultClientWebSocketSession3;
                            this.label = 4;
                            if (WebSocketSessionKt.a(defaultClientWebSocketSession3, new CloseReason(CloseReason.Codes.NORMAL, ""), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultClientWebSocketSession3.a.d().h(null);
                            this.L$0 = Unit.a;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                            if (httpStatement.a(httpResponse, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.a;
                        } catch (Throwable th2) {
                            httpStatement = httpStatement2;
                            httpResponse = httpResponse2;
                            defaultClientWebSocketSession2 = defaultClientWebSocketSession3;
                            th = th2;
                            this.L$0 = httpStatement;
                            this.L$1 = httpResponse;
                            this.L$2 = defaultClientWebSocketSession2;
                            this.L$3 = th;
                            this.label = 5;
                            if (WebSocketSessionKt.a(defaultClientWebSocketSession2, new CloseReason(CloseReason.Codes.NORMAL, ""), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultClientWebSocketSession2.a.d().h(null);
                            throw th;
                        }
                    case 4:
                        defaultClientWebSocketSession3 = (DefaultClientWebSocketSession) this.L$2;
                        httpResponse = (HttpResponse) this.L$1;
                        httpStatement = (HttpStatement) this.L$0;
                        b.b(obj);
                        defaultClientWebSocketSession3.a.d().h(null);
                        this.L$0 = Unit.a;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                        if (httpStatement.a(httpResponse, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    case 5:
                        th = (Throwable) this.L$3;
                        defaultClientWebSocketSession2 = (DefaultClientWebSocketSession) this.L$2;
                        b.b(obj);
                        defaultClientWebSocketSession2.a.d().h(null);
                        throw th;
                    case 6:
                        b.b(obj);
                        return Unit.a;
                    case 7:
                        Throwable th3 = (Throwable) this.L$0;
                        b.b(obj);
                        throw th3;
                    default:
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th4) {
                this.L$0 = th4;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 7;
                if (A.a(A2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th4;
            }
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }
}
