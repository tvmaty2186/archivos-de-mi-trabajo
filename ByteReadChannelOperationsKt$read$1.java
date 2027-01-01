package io.ktor.utils.io;

import defpackage.aa9;
import defpackage.at0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.w44;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 1, 1, 1}, l = {499, 504}, m = "read", n = {"$this$read", "block", "result", "buffer$iv", "head$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
final class ByteReadChannelOperationsKt$read$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelOperationsKt$read$1(Continuation<? super ByteReadChannelOperationsKt$read$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref$IntRef ref$IntRef;
        at0 at0Var;
        aa9 aa9Var;
        Ref$IntRef ref$IntRef2;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            throw null;
        }
        if (i2 == 1) {
            w44 w44Var = (w44) this.L$1;
            ByteReadChannel byteReadChannel = (ByteReadChannel) this.L$0;
            b.b(obj);
            if (byteReadChannel.i()) {
                return Boxing.boxInt(-1);
            }
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            at0 e = byteReadChannel.getE();
            e.getClass();
            if (e.exhausted()) {
                zg0.p("Buffer is empty");
                return null;
            }
            aa9 aa9Var2 = e.a;
            aa9Var2.getClass();
            byte[] bArr = aa9Var2.a;
            int i3 = aa9Var2.b;
            int i4 = aa9Var2.c;
            Integer numBoxInt = Boxing.boxInt(i3);
            Integer numBoxInt2 = Boxing.boxInt(i4);
            this.L$0 = ref$IntRef3;
            this.L$1 = e;
            this.L$2 = aa9Var2;
            this.L$3 = ref$IntRef3;
            this.label = 2;
            Object objInvoke = w44Var.invoke(bArr, numBoxInt, numBoxInt2, this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$IntRef = ref$IntRef3;
            at0Var = e;
            aa9Var = aa9Var2;
            obj = objInvoke;
            ref$IntRef2 = ref$IntRef;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$IntRef = (Ref$IntRef) this.L$3;
            aa9Var = (aa9) this.L$2;
            at0Var = (at0) this.L$1;
            ref$IntRef2 = (Ref$IntRef) this.L$0;
            b.b(obj);
        }
        ref$IntRef.element = ((Number) obj).intValue();
        int i5 = ref$IntRef2.element;
        if (i5 != 0) {
            if (i5 < 0) {
                j2b.h("Returned negative read bytes count");
                return null;
            }
            if (i5 > aa9Var.b()) {
                j2b.h("Returned too many bytes");
                return null;
            }
            at0Var.skip(i5);
        }
        return Boxing.boxInt(ref$IntRef2.element);
    }
}
