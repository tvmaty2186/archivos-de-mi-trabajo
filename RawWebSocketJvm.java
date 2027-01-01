package io.ktor.websocket;

import defpackage.et0;
import defpackage.fb9;
import defpackage.j2b;
import defpackage.m41;
import defpackage.m55;
import defpackage.wq8;
import defpackage.ws1;
import defpackage.xq8;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/RawWebSocketJvm;", "Lio/ktor/websocket/WebSocketSession;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RawWebSocketJvm implements WebSocketSession {
    public static final /* synthetic */ KProperty[] a;

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketJvm$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "io.ktor.websocket.RawWebSocketJvm$1", f = "RawWebSocketJvm.kt", i = {}, l = {70, 71}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RawWebSocketJvm.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            et0 et0Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                b.b(obj);
                                RawWebSocketJvm.this.getClass();
                                throw null;
                            }
                            if (i2 == 1) {
                                et0Var = (et0) this.L$0;
                                b.b(obj);
                            } else {
                                if (i2 != 2) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                et0Var = (et0) this.L$0;
                                b.b(obj);
                                this.L$0 = et0Var;
                                this.label = 1;
                                obj = et0Var.b(this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (!((Boolean) obj).booleanValue()) {
                                RawWebSocketJvm rawWebSocketJvm = RawWebSocketJvm.this;
                                KProperty[] kPropertyArr = RawWebSocketJvm.a;
                                rawWebSocketJvm.getClass();
                                throw null;
                            }
                            RawWebSocketJvm rawWebSocketJvm2 = RawWebSocketJvm.this;
                            KProperty[] kPropertyArr2 = RawWebSocketJvm.a;
                            rawWebSocketJvm2.getClass();
                            this.L$0 = et0Var;
                            this.label = 2;
                            throw null;
                        } catch (Throwable unused) {
                            RawWebSocketJvm rawWebSocketJvm3 = RawWebSocketJvm.this;
                            KProperty[] kPropertyArr3 = RawWebSocketJvm.a;
                            rawWebSocketJvm3.getClass();
                            throw null;
                        }
                    } catch (ProtocolViolationException unused2) {
                        RawWebSocketJvm.this.getClass();
                        throw null;
                    }
                } catch (FrameTooBigException unused3) {
                    RawWebSocketJvm.this.getClass();
                    throw null;
                } catch (CancellationException unused4) {
                    RawWebSocketJvm.this.getClass();
                    throw null;
                }
            } catch (Throwable unused5) {
                RawWebSocketJvm rawWebSocketJvm4 = RawWebSocketJvm.this;
                KProperty[] kPropertyArr4 = RawWebSocketJvm.a;
                rawWebSocketJvm4.getClass();
                throw null;
            }
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RawWebSocketJvm.class, "maxFrameSize", "getMaxFrameSize()J", 0);
        xq8 xq8Var = wq8.a;
        xq8Var.getClass();
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(RawWebSocketJvm.class, "masking", "getMasking()Z", 0);
        xq8Var.getClass();
        a = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object c(Continuation continuation) {
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final m41 d() {
        return null;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getF3283h() {
        return null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void h0(long j) {
        KProperty kProperty = a[0];
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final fb9 n() {
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object n0(Frame.Close close, Continuation continuation) {
        n();
        throw null;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: s */
    public final long getA() {
        KProperty kProperty = a[0];
        throw null;
    }
}
