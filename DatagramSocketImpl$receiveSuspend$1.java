package io.ktor.network.sockets;

import defpackage.m55;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.util.PoolsKt;
import java.nio.ByteBuffer;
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
@DebugMetadata(c = "io.ktor.network.sockets.DatagramSocketImpl", f = "DatagramSocketImpl.kt", i = {0}, l = {90}, m = "receiveSuspend", n = {"buffer"}, s = {"L$0"})
final class DatagramSocketImpl$receiveSuspend$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DatagramSocketImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl$receiveSuspend$1(DatagramSocketImpl datagramSocketImpl, Continuation<? super DatagramSocketImpl$receiveSuspend$1> continuation) {
        super(continuation);
        this.this$0 = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        DatagramSocketImpl datagramSocketImpl = this.this$0;
        int i2 = DatagramSocketImpl.f;
        datagramSocketImpl.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
        } else {
            this = new DatagramSocketImpl$receiveSuspend$1(datagramSocketImpl, this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            b.b(obj2);
            datagramSocketImpl.o(SelectInterest.READ, true);
            this.L$0 = null;
            this.L$1 = datagramSocketImpl;
            this.label = 1;
            throw null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DatagramSocketImpl datagramSocketImpl2 = (DatagramSocketImpl) this.L$1;
        ByteBuffer byteBuffer = (ByteBuffer) this.L$0;
        b.b(obj2);
        try {
            datagramSocketImpl2.getClass();
            throw null;
        } catch (Throwable th) {
            PoolsKt.a.L(byteBuffer);
            throw th;
        }
    }
}
