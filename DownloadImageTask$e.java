package io.bidmachine.nativead.tasks;

import android.net.Uri;
import defpackage.j2b;
import defpackage.m55;
import defpackage.pz;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class DownloadImageTask$e extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ a b;
    final /* synthetic */ Uri c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageTask$e(a aVar, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = uri;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((DownloadImageTask$e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadImageTask$e(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = this.b;
        pz pzVar = aVar.c;
        Uri uri = this.c;
        pzVar.getClass();
        uri.getClass();
        ((Function1) pzVar.a).invoke(uri);
        io.bidmachine.nativead.a aVar2 = (io.bidmachine.nativead.a) pzVar.b;
        aVar2.g.remove(aVar);
        aVar2.b();
        return Unit.a;
    }
}
