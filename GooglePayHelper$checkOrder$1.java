package com.newleaf.app.android.victor.paylib.iap;

import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.Purchase;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GooglePayHelper$checkOrder$1", f = "GooglePayHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GooglePayHelper$checkOrder$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Purchase $purchase;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePayHelper$checkOrder$1(b bVar, Purchase purchase, Continuation<? super GooglePayHelper$checkOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$purchase = purchase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GooglePayHelper$checkOrder$1 googlePayHelper$checkOrder$1 = new GooglePayHelper$checkOrder$1(this.this$0, this.$purchase, continuation);
        googlePayHelper$checkOrder$1.L$0 = obj;
        return googlePayHelper$checkOrder$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((GooglePayHelper$checkOrder$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.h(101, ji1.o(R.string.failed_place_the_order), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
        b bVar = this.this$0;
        AccountIdentifiers accountIdentifiers = this.$purchase.getAccountIdentifiers();
        accountIdentifiers.getClass();
        String obfuscatedProfileId = accountIdentifiers.getObfuscatedProfileId();
        String orderId = this.$purchase.getOrderId();
        List<String> products = this.$purchase.getProducts();
        products.getClass();
        b.u(bVar, "pay_failed", obfuscatedProfileId, orderId, null, (String) CollectionsKt.firstOrNull(products), null, null, "3006", String.valueOf(errException.getMessage()), 0, null, null, 7784);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String string = errException.toString();
        if (string == null) {
            string = "";
        }
        String strConcat = "校验订单异常=".concat(string);
        cVar.getClass();
        com.newleaf.app.android.victor.report.kissreport.c.s(cVar, "3006", strConcat, "pay", "", "", 0, 0, "", "", null, 512);
        return Unit.a;
    }
}
