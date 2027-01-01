package io.bidmachine.nativead.tasks;

import defpackage.m55;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class DownloadVideoTask$a extends ContinuationImpl {
    /* synthetic */ Object a;
    final /* synthetic */ c b;
    int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadVideoTask$a(c cVar, Continuation continuation) {
        super(continuation);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object objA = this.b.a(this);
        return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
    }
}
