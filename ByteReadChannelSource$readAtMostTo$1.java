package io.ktor.utils.io;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelSource$readAtMostTo$1", f = "ByteReadChannelSource.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
final class ByteReadChannelSource$readAtMostTo$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ ByteReadChannelSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteReadChannelSource$readAtMostTo$1(ByteReadChannelSource byteReadChannelSource, Continuation<? super ByteReadChannelSource$readAtMostTo$1> continuation) {
        super(2, continuation);
        this.this$0 = byteReadChannelSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ByteReadChannelSource$readAtMostTo$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((ByteReadChannelSource$readAtMostTo$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            this.this$0.getClass();
            this.label = 1;
            throw null;
        }
        if (i2 == 1) {
            b.b(obj);
            return obj;
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
