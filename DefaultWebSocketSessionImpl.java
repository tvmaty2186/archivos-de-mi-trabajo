package io.ktor.websocket;

import defpackage.aj1;
import defpackage.at0;
import defpackage.cz5;
import defpackage.fb9;
import defpackage.j2b;
import defpackage.jra;
import defpackage.js1;
import defpackage.ki1;
import defpackage.m41;
import defpackage.m55;
import defpackage.o52;
import defpackage.ow2;
import defpackage.r32;
import defpackage.ss1;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.util.logging.LoggerJvmKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "Companion", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3313i;
    public static final /* synthetic */ AtomicIntegerFieldUpdater j;
    public final WebSocketSession a;
    public final aj1 b;
    public final a c;

    @NotNull
    private volatile /* synthetic */ int closed;
    public final a d;
    public final yh5 e;
    public final ArrayList f;
    public final CoroutineContext g;

    @NotNull
    volatile /* synthetic */ Object pinger;

    @NotNull
    private volatile /* synthetic */ int started;

    static {
        new Companion(0);
        new Frame.Pong(new byte[0], NonDisposableHandle.a);
        f3312h = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
        f3313i = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
        j = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j2) {
        webSocketSession.getClass();
        this.a = webSocketSession;
        this.pinger = null;
        this.b = new aj1();
        this.c = r32.a(8, 6, null);
        String property = System.getProperty("io.ktor.websocket.outgoingChannelCapacity");
        this.d = r32.a(property != null ? Integer.parseInt(property) : 8, 6, null);
        this.closed = 0;
        yh5 yh5Var = new yh5((xh5) webSocketSession.getG().get(xj6.f4567h));
        this.e = yh5Var;
        this.f = new ArrayList();
        this.started = 0;
        this.g = webSocketSession.getG().plus(yh5Var).plus(new ss1("ws-default"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, at0 at0Var, Frame frame, ContinuationImpl continuationImpl) throws FrameTooBigException {
        DefaultWebSocketSessionImpl$checkMaxFrameSize$1 defaultWebSocketSessionImpl$checkMaxFrameSize$1;
        int i2;
        WebSocketSession webSocketSession = defaultWebSocketSessionImpl.a;
        if (continuationImpl instanceof DefaultWebSocketSessionImpl$checkMaxFrameSize$1) {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = (DefaultWebSocketSessionImpl$checkMaxFrameSize$1) continuationImpl;
            int i3 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(defaultWebSocketSessionImpl, continuationImpl);
            }
        } else {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(defaultWebSocketSessionImpl, continuationImpl);
        }
        Object obj = defaultWebSocketSessionImpl$checkMaxFrameSize$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.label;
        if (i4 == 0) {
            b.b(obj);
            int length = (at0Var != null ? (int) at0Var.c : 0) + frame.c.length;
            if (length <= webSocketSession.getA()) {
                return Unit.a;
            }
            CloseReason.Codes codes = CloseReason.Codes.TOO_BIG;
            StringBuilder sbM = js1.m(length, "Frame is too big: ", ". Max size is ");
            sbM.append(webSocketSession.getA());
            CloseReason closeReason = new CloseReason(codes, sbM.toString());
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.I$0 = length;
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.label = 1;
            if (WebSocketSessionKt.a(defaultWebSocketSessionImpl, closeReason, defaultWebSocketSessionImpl$checkMaxFrameSize$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = length;
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.I$0;
            b.b(obj);
        }
        throw new FrameTooBigException(i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[PHI: r2
      0x0057: PHI (r2v3 et0) = (r2v1 et0), (r2v2 et0), (r2v7 et0) binds: [B:18:0x004a, B:40:0x00d3, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[PHI: r2 r12
      0x0063: PHI (r2v2 et0) = (r2v3 et0), (r2v5 et0) binds: [B:20:0x005f, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r12v3 java.lang.Object) = (r12v14 java.lang.Object), (r12v1 java.lang.Object) binds: [B:20:0x005f, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[LOOP:0: B:37:0x00b6->B:38:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d3 -> B:19:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(io.ktor.websocket.DefaultWebSocketSessionImpl r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.b(io.ktor.websocket.DefaultWebSocketSessionImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object c(Continuation continuation) {
        Object objC = this.a.c(continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final m41 d() {
        return this.c;
    }

    public final void e() {
        fb9 fb9Var = (fb9) f3312h.getAndSet(this, null);
        if (fb9Var != null) {
            fb9Var.v(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.io.IOException, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlinx.coroutines.channels.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.coroutines.channels.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object f(CloseReason closeReason, IOException iOException, ContinuationImpl continuationImpl) throws Throwable {
        DefaultWebSocketSessionImpl$sendCloseSequence$1 defaultWebSocketSessionImpl$sendCloseSequence$1;
        Throwable th;
        CloseReason closeReason2;
        ?? r12;
        ?? r13;
        if (continuationImpl instanceof DefaultWebSocketSessionImpl$sendCloseSequence$1) {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = (DefaultWebSocketSessionImpl$sendCloseSequence$1) continuationImpl;
            int i2 = defaultWebSocketSessionImpl$sendCloseSequence$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$sendCloseSequence$1.label = i2 - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuationImpl);
            }
        } else {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuationImpl);
        }
        Object obj = defaultWebSocketSessionImpl$sendCloseSequence$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = defaultWebSocketSessionImpl$sendCloseSequence$1.label;
        ?? r3 = this.c;
        ?? r4 = this.d;
        aj1 aj1Var = this.b;
        if (i3 == 0) {
            b.b(obj);
            if (!f3313i.compareAndSet(this, 0, 1)) {
                return Unit.a;
            }
            cz5 cz5Var = DefaultWebSocketSessionKt.a;
            if (LoggerJvmKt.a(cz5Var)) {
                cz5Var.trace("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + ((Object) iOException));
            }
            this.e.x0();
            if (closeReason == null) {
                closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
            }
            try {
                e();
                r12 = iOException;
                if (closeReason.a != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                    fb9 fb9VarN = this.a.n();
                    Frame.Close close = new Frame.Close(closeReason);
                    defaultWebSocketSessionImpl$sendCloseSequence$1.L$0 = iOException;
                    defaultWebSocketSessionImpl$sendCloseSequence$1.L$1 = closeReason;
                    defaultWebSocketSessionImpl$sendCloseSequence$1.label = 1;
                    if (fb9VarN.x(close, defaultWebSocketSessionImpl$sendCloseSequence$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeReason2 = closeReason;
                    r13 = iOException;
                    closeReason = closeReason2;
                    r12 = r13;
                }
            } catch (Throwable th2) {
                CloseReason closeReason3 = closeReason;
                th = th2;
                closeReason2 = closeReason3;
                aj1Var.e0(closeReason2);
                if (iOException != 0) {
                    r4.i(false, iOException);
                    r3.i(false, iOException);
                }
                throw th;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeReason2 = (CloseReason) defaultWebSocketSessionImpl$sendCloseSequence$1.L$1;
            iOException = (Throwable) defaultWebSocketSessionImpl$sendCloseSequence$1.L$0;
            try {
                b.b(obj);
                r13 = iOException;
                closeReason = closeReason2;
                r12 = r13;
            } catch (Throwable th3) {
                th = th3;
                aj1Var.e0(closeReason2);
                if (iOException != 0) {
                    r4.i(false, iOException);
                    r3.i(false, iOException);
                }
                throw th;
            }
        }
        aj1Var.e0(closeReason);
        if (r12 != 0) {
            r4.i(false, r12);
            r3.i(false, r12);
        }
        return Unit.a;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.g;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void h0(long j2) {
        this.a.h0(j2);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final fb9 n() {
        return this.d;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object n0(Frame.Close close, Continuation continuation) {
        Object objX = n().x(close, continuation);
        if (objX != m55.getCOROUTINE_SUSPENDED()) {
            objX = Unit.a;
        }
        return objX == m55.getCOROUTINE_SUSPENDED() ? objX : Unit.a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: s */
    public final long getA() {
        return this.a.getA();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public final void v0(List list) {
        list.getClass();
        if (!j.compareAndSet(this, 0, 1)) {
            o52.h("WebSocket session ", this, " is already started.");
            return;
        }
        cz5 cz5Var = DefaultWebSocketSessionKt.a;
        if (LoggerJvmKt.a(cz5Var)) {
            cz5Var.trace("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + CollectionsKt.U(list, null, null, null, null, 63));
        }
        this.f.addAll(list);
        e();
        ss1 ss1Var = PingPongKt.a;
        a aVar = this.d;
        aVar.getClass();
        a aVarA = r32.a(5, 6, null);
        ki1.C(this, PingPongKt.a, null, new PingPongKt$ponger$1(aVarA, aVar, null), 2);
        ss1 ss1Var2 = DefaultWebSocketSessionKt.b;
        jra jraVar = ow2.b;
        ki1.C(this, null, null, new DefaultWebSocketSessionImpl$start$2(ki1.C(this, ss1Var2.plus(jraVar), null, new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this, aVarA, null), 2), ki1.B(this, DefaultWebSocketSessionKt.c.plus(jraVar), CoroutineStart.UNDISPATCHED, new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this, null)), this, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl$Companion;", "", "<init>", "()V", "Lio/ktor/websocket/Frame$Pong;", "EmptyPong", "Lio/ktor/websocket/Frame$Pong;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
