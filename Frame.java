package io.ktor.websocket;

import defpackage.at0;
import defpackage.dx2;
import defpackage.l2c;
import defpackage.r34;
import defpackage.v10;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lio/ktor/websocket/Frame;", "", "Binary", "Text", "Close", "Ping", "Pong", "Companion", "Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame$Pong;", "Lio/ktor/websocket/Frame$Text;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Frame {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f3314h = new Companion(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f3315i = new byte[0];
    public final boolean a;
    public final FrameType b;
    public final byte[] c;
    public final dx2 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Binary extends Frame {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ping extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ping(byte[] bArr) {
            super(true, FrameType.PING, bArr, NonDisposableHandle.a, false, false, false);
            bArr.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Pong;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Pong extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pong(byte[] bArr, dx2 dx2Var) {
            super(true, FrameType.PONG, bArr, dx2Var, false, false, false);
            bArr.getClass();
            dx2Var.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Text;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Text extends Frame {
    }

    public Frame(boolean z, FrameType frameType, byte[] bArr, dx2 dx2Var, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = frameType;
        this.c = bArr;
        this.d = dx2Var;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        ByteBuffer.wrap(bArr).getClass();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame ");
        sb.append(this.b);
        sb.append(" (fin=");
        sb.append(this.a);
        sb.append(", buffer len = ");
        return v10.g(sb, this.c.length, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/websocket/Frame$Companion;", "", "<init>", "()V", "", "Empty", "[B", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FrameType.values().length];
                try {
                    iArr[FrameType.BINARY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FrameType.TEXT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FrameType.CLOSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FrameType.PING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FrameType.PONG.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static Frame a(boolean z, FrameType frameType, byte[] bArr, boolean z2, boolean z3, boolean z4) {
            frameType.getClass();
            int i2 = WhenMappings.$EnumSwitchMapping$0[frameType.ordinal()];
            if (i2 == 1) {
                return new Binary(z, FrameType.BINARY, bArr, NonDisposableHandle.a, z2, z3, z4);
            }
            if (i2 == 2) {
                return new Text(z, FrameType.TEXT, bArr, NonDisposableHandle.a, z2, z3, z4);
            }
            if (i2 == 3) {
                return new Close(bArr);
            }
            if (i2 == 4) {
                return new Ping(bArr);
            }
            if (i2 == 5) {
                return new Pong(bArr, NonDisposableHandle.a);
            }
            l2c.g();
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame;", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Close extends Frame {
        public Close(CloseReason closeReason) {
            closeReason.getClass();
            at0 at0Var = new at0();
            at0Var.r(closeReason.a);
            StringsKt.c(at0Var, closeReason.b);
            this(r34.C(at0Var, -1));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Close(byte[] bArr) {
            super(true, FrameType.CLOSE, bArr, NonDisposableHandle.a, false, false, false);
            bArr.getClass();
        }

        public Close() {
            this(Frame.f3315i);
        }
    }
}
