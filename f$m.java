package io.bidmachine.rendering.internal.controller;

import defpackage.dd1;
import defpackage.e7c;
import defpackage.eb3;
import defpackage.j2b;
import defpackage.kk6;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class f$m extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f$m(d dVar, Continuation continuation) {
        super(2, continuation);
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((f$m) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new f$m(this.b, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        d dVar = this.b;
        CopyOnWriteArrayList copyOnWriteArrayList = dVar.n;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        List list = dVar.v().b.c;
        if (list.isEmpty()) {
            dVar.e(new eb3("AdPhase does not contain any ads part"));
        } else if (aVar.e()) {
            if (aVar.c(true)) {
                dVar.d.d(dVar);
            }
        } else if (aVar.b()) {
            copyOnWriteArrayList.addAll(dVar.d(list, new f$n(dVar)));
            if (copyOnWriteArrayList.isEmpty()) {
                dVar.e(new eb3("No supported ads found for the given parameters"));
            } else {
                d dVar2 = this.b;
                dVar2.o.addAll(dVar2.d(dVar2.v().b.d, new f$o(dVar2)));
                d dVar3 = this.b;
                List<kk6> list2 = dVar3.v().b.e;
                ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
                for (kk6 kk6Var : list2) {
                    arrayList.add(new e7c(kk6Var, dVar3.c(kk6Var.a)));
                }
                dVar3.p.addAll(arrayList);
            }
        }
        return Unit.a;
    }
}
