package io.ktor.utils.io;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.bw0;
import defpackage.j2b;
import defpackage.m55;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0, 0}, l = {114}, m = "skipDelimiter", n = {"$this$skipDelimiter", RequestParameters.DELIMITER, "i"}, s = {"L$0", "L$1", "I$0"})
final class ByteReadChannelOperations_jvmKt$skipDelimiter$2 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperations_jvmKt$skipDelimiter$2(Continuation<? super ByteReadChannelOperations_jvmKt$skipDelimiter$2> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws EOFException {
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            throw null;
        }
        if (i2 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i3 = this.I$1;
        int i4 = this.I$0;
        bw0 bw0Var = (bw0) this.L$1;
        ByteReadChannel byteReadChannel = (ByteReadChannel) this.L$0;
        b.b(obj);
        while (((Number) obj).byteValue() == bw0Var.a(i4)) {
            i4++;
            if (i4 >= i3) {
                return Unit.a;
            }
            this.L$0 = byteReadChannel;
            this.L$1 = bw0Var;
            this.I$0 = i4;
            this.I$1 = i3;
            this.label = 1;
            obj = ByteReadChannelOperationsKt.j(byteReadChannel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        j2b.h("Delimiter is not found");
        return null;
    }
}
