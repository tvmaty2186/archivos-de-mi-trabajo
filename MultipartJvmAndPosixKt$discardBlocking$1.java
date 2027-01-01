package io.ktor.http.cio;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)J"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.http.cio.MultipartJvmAndPosixKt$discardBlocking$1", f = "MultipartJvmAndPosix.kt", i = {}, l = {12}, m = "invokeSuspend", n = {}, s = {})
final class MultipartJvmAndPosixKt$discardBlocking$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Long>, Object> {
    final /* synthetic */ ByteReadChannel $this_discardBlocking;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartJvmAndPosixKt$discardBlocking$1(ByteReadChannel byteReadChannel, Continuation<? super MultipartJvmAndPosixKt$discardBlocking$1> continuation) {
        super(2, continuation);
        this.$this_discardBlocking = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultipartJvmAndPosixKt$discardBlocking$1(this.$this_discardBlocking, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Long> continuation) {
        return ((MultipartJvmAndPosixKt$discardBlocking$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ByteReadChannel byteReadChannel = this.$this_discardBlocking;
        this.label = 1;
        Object objD = ByteReadChannelOperationsKt.d(byteReadChannel, Long.MAX_VALUE, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }
}
