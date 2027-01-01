package io.ktor.network.sockets;

import defpackage.m55;
import java.nio.channels.SocketChannel;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.network.sockets.SocketImpl", f = "SocketImpl.kt", i = {}, l = {47, 65}, m = "connect$ktor_network", n = {}, s = {})
final class SocketImpl$connect$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SocketImpl<SocketChannel> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketImpl$connect$1(SocketImpl<SocketChannel> socketImpl, Continuation<? super SocketImpl$connect$1> continuation) {
        super(continuation);
        this.this$0 = socketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        SocketImpl<SocketChannel> socketImpl = this.this$0;
        socketImpl.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new SocketImpl$connect$1(socketImpl, this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            throw null;
        }
        if (i3 != 1 && i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj2);
        throw null;
    }
}
