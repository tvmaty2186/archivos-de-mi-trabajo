package io.bidmachine.nativead.tasks;

import android.net.Uri;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yza;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class DownloadVastVideoTask$e extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ b b;
    final /* synthetic */ Uri c;
    final /* synthetic */ yza d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadVastVideoTask$e(b bVar, Uri uri, yza yzaVar, Continuation continuation) {
        super(2, continuation);
        this.b = bVar;
        this.c = uri;
        this.d = yzaVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((DownloadVastVideoTask$e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadVastVideoTask$e(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = this.b;
        bVar.c.o(bVar, this.c, this.d);
        return Unit.a;
    }
}
