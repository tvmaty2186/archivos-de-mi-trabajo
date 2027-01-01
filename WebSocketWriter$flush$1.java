package io.ktor.websocket;

import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", i = {0}, l = {163, 166, 171}, m = "flush", n = {"it"}, s = {"L$1"})
final class WebSocketWriter$flush$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebSocketWriter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketWriter$flush$1(WebSocketWriter webSocketWriter, Continuation<? super WebSocketWriter$flush$1> continuation) {
        super(continuation);
        this.this$0 = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        WebSocketWriter.FlushRequest flushRequest;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        WebSocketWriter webSocketWriter = this.this$0;
        webSocketWriter.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new WebSocketWriter$flush$1(webSocketWriter, this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            throw null;
        }
        if (i3 == 1) {
            WebSocketWriter.FlushRequest flushRequest2 = (WebSocketWriter.FlushRequest) this.L$1;
            WebSocketWriter.FlushRequest flushRequest3 = (WebSocketWriter.FlushRequest) this.L$0;
            try {
                b.b(obj2);
                flushRequest = flushRequest3;
            } catch (ClosedSendChannelException unused) {
                flushRequest2.a();
                this.L$0 = flushRequest3;
                this.L$1 = null;
                this.label = 2;
                throw null;
            } catch (Throwable th) {
                flushRequest2.a();
                throw th;
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    b.b(obj2);
                    return Unit.a;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flushRequest = (WebSocketWriter.FlushRequest) this.L$0;
            b.b(obj2);
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        flushRequest.getClass();
        throw null;
    }
}
