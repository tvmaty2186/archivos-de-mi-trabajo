package io.ktor.network.sockets;

import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.network.sockets.SocketsKt", f = "Sockets.kt", i = {0}, l = {49}, m = "awaitClosed", n = {"$this$awaitClosed"}, s = {"L$0"})
final class SocketsKt$awaitClosed$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public SocketsKt$awaitClosed$1(Continuation<? super SocketsKt$awaitClosed$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            throw null;
        }
        if (i2 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ASocket aSocket = (ASocket) this.L$0;
        b.b(obj);
        if (((d) aSocket.K()).isCancelled()) {
            throw ((d) aSocket.K()).Z();
        }
        return Unit.a;
    }
}
