package io.ktor.utils.io.jvm.nio;

import defpackage.aa9;
import defpackage.at0;
import defpackage.d12;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.zg0;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", i = {0, 0, 0}, l = {59}, m = "writeWhile", n = {"$this$writeWhile", "block", "done"}, s = {"L$0", "L$1", "L$2"})
final class WriteSuspendSessionKt$writeWhile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public WriteSuspendSessionKt$writeWhile$1(Continuation<? super WriteSuspendSessionKt$writeWhile$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref$BooleanRef ref$BooleanRef;
        Function1 function1;
        ByteWriteChannel byteWriteChannel;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            ref$BooleanRef = new Ref$BooleanRef();
            function1 = null;
            byteWriteChannel = null;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$BooleanRef = (Ref$BooleanRef) this.L$2;
            function1 = (Function1) this.L$1;
            byteWriteChannel = (ByteWriteChannel) this.L$0;
            b.b(obj);
        }
        while (!ref$BooleanRef.element) {
            at0 at0VarF = byteWriteChannel.f();
            at0VarF.getClass();
            aa9 aa9VarN = at0VarF.n(1);
            byte[] bArr = aa9VarN.a;
            int i3 = aa9VarN.c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i3, bArr.length - i3);
            byteBufferWrap.getClass();
            ref$BooleanRef.element = !((Boolean) function1.invoke(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i3;
            if (iPosition == 1) {
                aa9VarN.c += iPosition;
                at0VarF.c += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > aa9VarN.a()) {
                    zg0.l(aa9VarN.a(), js1.m(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    aa9VarN.c += iPosition;
                    at0VarF.c += (long) iPosition;
                } else if (d12.H(aa9VarN)) {
                    at0VarF.h();
                }
            }
            this.L$0 = byteWriteChannel;
            this.L$1 = function1;
            this.L$2 = ref$BooleanRef;
            this.label = 1;
            if (byteWriteChannel.c(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
