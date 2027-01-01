package com.newleaf.app.android.victor.paylib.iap;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GoogleUSPayBilling$createOrder$1", f = "GoogleUSPayBilling.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GoogleUSPayBilling$createOrder$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    int label;

    public GoogleUSPayBilling$createOrder$1(Continuation<? super GoogleUSPayBilling$createOrder$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleUSPayBilling$createOrder$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((GoogleUSPayBilling$createOrder$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        d.a(101, ji1.o(R.string.pre_order_failed), Boxing.boxInt(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
        d.b(3704, "pay_failed", "", null, null);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3007 code=2", "service return null data", "pay", "", "", 0, 0, "", "", null, 512);
        return Unit.a;
    }
}
