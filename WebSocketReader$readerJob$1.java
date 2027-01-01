package io.ktor.websocket;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.websocket.WebSocketReader$readerJob$1", f = "WebSocketReader.kt", i = {0}, l = {43}, m = "invokeSuspend", n = {"buffer"}, s = {"L$0"})
final class WebSocketReader$readerJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ObjectPool<ByteBuffer> $pool;
    Object L$0;
    int label;
    final /* synthetic */ WebSocketReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketReader$readerJob$1(ObjectPool<ByteBuffer> objectPool, WebSocketReader webSocketReader, Continuation<? super WebSocketReader$readerJob$1> continuation) {
        super(2, continuation);
        this.$pool = objectPool;
        this.this$0 = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebSocketReader$readerJob$1(this.$pool, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebSocketReader$readerJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ByteBuffer byteBuffer;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteBuffer = (ByteBuffer) this.L$0;
                try {
                    b.b(obj);
                    this.$pool.L(byteBuffer);
                    this.this$0.getClass();
                    throw null;
                } catch (FrameTooBigException unused) {
                    this.this$0.getClass();
                    throw null;
                } catch (ProtocolViolationException unused2) {
                    this.this$0.getClass();
                    throw null;
                } catch (ClosedChannelException unused3) {
                    this.$pool.L(byteBuffer);
                    this.this$0.getClass();
                    throw null;
                } catch (IOException unused4) {
                    this.this$0.getClass();
                    throw null;
                } catch (CancellationException unused5) {
                    this.$pool.L(byteBuffer);
                    this.this$0.getClass();
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            }
            b.b(obj);
            ByteBuffer byteBuffer2 = (ByteBuffer) this.$pool.l0();
            try {
                WebSocketReader webSocketReader = this.this$0;
                this.L$0 = byteBuffer2;
                this.label = 1;
                if (WebSocketReader.a(webSocketReader, byteBuffer2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteBuffer = byteBuffer2;
                this.$pool.L(byteBuffer);
                this.this$0.getClass();
                throw null;
            } catch (FrameTooBigException unused6) {
                this.this$0.getClass();
                throw null;
            } catch (ProtocolViolationException unused7) {
                this.this$0.getClass();
                throw null;
            } catch (ClosedChannelException unused8) {
                byteBuffer = byteBuffer2;
                this.$pool.L(byteBuffer);
                this.this$0.getClass();
                throw null;
            } catch (IOException unused9) {
                this.this$0.getClass();
                throw null;
            } catch (CancellationException unused10) {
                byteBuffer = byteBuffer2;
                this.$pool.L(byteBuffer);
                this.this$0.getClass();
                throw null;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable unused11) {
            this.$pool.L(coroutine_suspended);
            this.this$0.getClass();
            throw null;
        }
    }
}
