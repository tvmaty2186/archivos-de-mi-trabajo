package com.newleaf.app.android.victor.manager;

import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1", f = "ComebackTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 comebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 = new ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1(continuation);
        comebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return comebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c.c--;
        Iterator it = c.b.entrySet().iterator();
        if (it.hasNext()) {
            ((Map.Entry) it.next()).getValue().getClass();
            j2b.c();
            return null;
        }
        if (c.c <= 0) {
            rv.S("ComebackTimeDiscountManager", "--timerTask run  mCountDownValue <= 0 --");
            c cVar = c.a;
            ComebackTimeDiscountManager$showComebackFloatView$1$1$1 comebackTimeDiscountManager$showComebackFloatView$1$1$1 = c.f;
            ViewParent parent = comebackTimeDiscountManager$showComebackFloatView$1$1$1 != null ? comebackTimeDiscountManager$showComebackFloatView$1$1$1.getParent() : null;
            parent.getClass();
            ((ViewGroup) parent).removeView(c.f);
            c.f = null;
            cVar.f();
        }
        return Unit.a;
    }
}
