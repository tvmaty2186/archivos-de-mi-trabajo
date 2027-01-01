package io.bidmachine;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class AdResponseCacheParamsCollector$a$a extends ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    /* synthetic */ Object f;
    final /* synthetic */ c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f3113h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector$a$a(c cVar, Continuation continuation) {
        super(continuation);
        this.g = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.f3113h |= Integer.MIN_VALUE;
        return this.g.c(null, this);
    }
}
