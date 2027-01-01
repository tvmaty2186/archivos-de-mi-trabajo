package io.ktor.websocket;

import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ws1;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/WebSocketReader;", "Lws1;", "State", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketReader implements ws1 {
    public State a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/websocket/WebSocketReader$State;", "", "HEADER", "BODY", "CLOSED", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class State {
        public static final State BODY;
        public static final State CLOSED;
        public static final State HEADER;
        public static final /* synthetic */ State[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            State state = new State("HEADER", 0);
            HEADER = state;
            State state2 = new State("BODY", 1);
            BODY = state2;
            State state3 = new State("CLOSED", 2);
            CLOSED = state3;
            State[] stateArr = {state, state2, state3};
            a = stateArr;
            b = a.a(stateArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) a.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[PHI: r7 r8
      0x0059: PHI (r7v1 java.nio.ByteBuffer) = (r7v3 java.nio.ByteBuffer), (r7v6 java.nio.ByteBuffer) binds: [B:20:0x0056, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r8v2 java.lang.Object) = (r8v7 java.lang.Object), (r8v1 java.lang.Object) binds: [B:20:0x0056, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r6.b(r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:28:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(io.ktor.websocket.WebSocketReader r6, java.nio.ByteBuffer r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof io.ktor.websocket.WebSocketReader$readLoop$1
            if (r0 == 0) goto L16
            r0 = r8
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = (io.ktor.websocket.WebSocketReader$readLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = new io.ktor.websocket.WebSocketReader$readLoop$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r7 = r0.L$0
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            kotlin.b.b(r8)
            goto L75
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L3a:
            java.lang.Object r7 = r0.L$0
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            kotlin.b.b(r8)
            goto L59
        L42:
            kotlin.b.b(r8)
            r7.clear()
        L48:
            io.ktor.websocket.WebSocketReader$State r8 = r6.a
            io.ktor.websocket.WebSocketReader$State r2 = io.ktor.websocket.WebSocketReader.State.CLOSED
            if (r8 == r2) goto L79
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelOperations_jvmKt.b(r3, r7, r0)
            if (r8 != r1) goto L59
            goto L74
        L59:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r2 = -1
            if (r8 != r2) goto L67
            io.ktor.websocket.WebSocketReader$State r7 = io.ktor.websocket.WebSocketReader.State.CLOSED
            r6.a = r7
            goto L79
        L67:
            r7.flip()
            r0.L$0 = r7
            r0.label = r4
            kotlin.Unit r8 = r6.b(r7, r0)
            if (r8 != r1) goto L75
        L74:
            return r1
        L75:
            r7.compact()
            goto L48
        L79:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.a(io.ktor.websocket.WebSocketReader, java.nio.ByteBuffer, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Unit b(ByteBuffer byteBuffer, ContinuationImpl continuationImpl) {
        WebSocketReader$parseLoop$1 webSocketReader$parseLoop$1;
        if (continuationImpl instanceof WebSocketReader$parseLoop$1) {
            webSocketReader$parseLoop$1 = (WebSocketReader$parseLoop$1) continuationImpl;
            int i2 = webSocketReader$parseLoop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                webSocketReader$parseLoop$1.label = i2 - Integer.MIN_VALUE;
            } else {
                webSocketReader$parseLoop$1 = new WebSocketReader$parseLoop$1(this, continuationImpl);
            }
        } else {
            webSocketReader$parseLoop$1 = new WebSocketReader$parseLoop$1(this, continuationImpl);
        }
        Object obj = webSocketReader$parseLoop$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = webSocketReader$parseLoop$1.label;
        if (i3 != 0) {
            if (i3 != 1 && i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = (ByteBuffer) webSocketReader$parseLoop$1.L$0;
        }
        b.b(obj);
        if (!byteBuffer.hasRemaining()) {
            return Unit.a;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[this.a.ordinal()];
        if (i4 == 1 || i4 == 2) {
            throw null;
        }
        if (i4 == 3) {
            return Unit.a;
        }
        l2c.g();
        return null;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return null;
    }
}
