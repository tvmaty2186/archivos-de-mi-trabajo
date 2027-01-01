package io.ktor.utils.io;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.at0;
import defpackage.j2b;
import defpackage.m55;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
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
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE}, m = "readBuffer", n = {"$this$readBuffer", "result", "remaining"}, s = {"L$0", "L$1", "I$0"})
final class ByteReadChannelOperationsKt$readBuffer$3 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperationsKt$readBuffer$3(Continuation<? super ByteReadChannelOperationsKt$readBuffer$3> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0043 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0054 -> B:18:0x0056). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws EOFException {
        at0 at0Var;
        int i2;
        ByteReadChannel byteReadChannel;
        at0 at0Var2;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        ByteReadChannel byteReadChannel2 = null;
        if (i3 == 0) {
            b.b(obj);
            at0Var = new at0();
            i2 = 0;
            if (i2 > 0 || byteReadChannel2.i()) {
                return at0Var;
            }
            if (byteReadChannel2.getE().exhausted()) {
                this.L$0 = byteReadChannel2;
                this.L$1 = at0Var;
                this.I$0 = i2;
                this.label = 1;
                if (byteReadChannel2.h(1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteReadChannel = byteReadChannel2;
                at0Var2 = at0Var;
            }
            long jMin = Math.min(i2, ByteReadPacketKt.b(byteReadChannel2.getE()));
            byteReadChannel2.getE().a(at0Var, jMin);
            i2 -= (int) jMin;
            if (i2 > 0) {
            }
            return at0Var;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = this.I$0;
        at0Var2 = (at0) this.L$1;
        byteReadChannel = (ByteReadChannel) this.L$0;
        b.b(obj);
        at0Var = at0Var2;
        byteReadChannel2 = byteReadChannel;
        long jMin2 = Math.min(i2, ByteReadPacketKt.b(byteReadChannel2.getE()));
        byteReadChannel2.getE().a(at0Var, jMin2);
        i2 -= (int) jMin2;
        if (i2 > 0) {
        }
        return at0Var;
    }
}
