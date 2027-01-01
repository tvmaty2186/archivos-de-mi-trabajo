package io.ktor.utils.io;

import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0, 0, 1, 1}, l = {198, 202}, m = "read", n = {"$this$read", "consumer", "min", "$this$read", "consumer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1"})
final class ByteReadChannelOperations_jvmKt$read$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperations_jvmKt$read$1(Continuation<? super ByteReadChannelOperations_jvmKt$read$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws EOFException {
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            throw null;
        }
        if (i2 == 1) {
            int i3 = this.I$0;
            Function1 function1 = (Function1) this.L$1;
            ByteReadChannel byteReadChannel = (ByteReadChannel) this.L$0;
            b.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                StringBuilder sbM = js1.m(i3, "Not enough bytes available: required ", " but ");
                sbM.append(ByteReadChannelOperationsKt.f(byteReadChannel));
                sbM.append(" available");
                throw new EOFException(sbM.toString());
            }
            ByteReadPacketExtensions_jvmKt.a(byteReadChannel.getE(), function1);
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function1 function2 = (Function1) this.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) this.L$0;
            b.b(obj);
            if (((Boolean) obj).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.a(byteReadChannel2.getE(), function2);
            }
        }
        return Unit.a;
    }
}
