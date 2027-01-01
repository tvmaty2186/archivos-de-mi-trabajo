package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$1", f = "VipLimitTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VipLimitTimeDiscountManager$requestCancelRetainPopupData$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $context;
    final /* synthetic */ Ref$ObjectRef<xw5> $loadingDialog;
    final /* synthetic */ Function0<Unit> $nextAction;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipLimitTimeDiscountManager$requestCancelRetainPopupData$1(Ref$ObjectRef<xw5> ref$ObjectRef, AppCompatActivity appCompatActivity, Function0<Unit> function0, Continuation<? super VipLimitTimeDiscountManager$requestCancelRetainPopupData$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = ref$ObjectRef;
        this.$context = appCompatActivity;
        this.$nextAction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipLimitTimeDiscountManager$requestCancelRetainPopupData$1 vipLimitTimeDiscountManager$requestCancelRetainPopupData$1 = new VipLimitTimeDiscountManager$requestCancelRetainPopupData$1(this.$loadingDialog, this.$context, this.$nextAction, continuation);
        vipLimitTimeDiscountManager$requestCancelRetainPopupData$1.L$0 = obj;
        return vipLimitTimeDiscountManager$requestCancelRetainPopupData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$requestCancelRetainPopupData$1) create(errException, continuation)).invokeSuspend(Unit.a);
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
        try {
            p pVar = p.a;
            p.a(this.$loadingDialog.element, this.$context);
            Function0<Unit> function0 = this.$nextAction;
            if (function0 != null) {
                function0.invoke();
            }
            rv.C("VipLimitTimeDiscountManager", "--requestCancelRetainPopupData  error=" + errException + " --");
            return Unit.a;
        } catch (Throwable th) {
            Function0<Unit> function1 = this.$nextAction;
            if (function1 != null) {
                function1.invoke();
            }
            throw th;
        }
    }
}
