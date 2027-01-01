package com.newleaf.app.android.victor.manager;

import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.xw5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$1", f = "ComebackTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ComebackTimeDiscountManager$requestComebackPopupData$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<xw5> $loadingDialog;
    final /* synthetic */ Function2<List<? extends SkuDetail>, Boolean, Unit> $nextAction;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComebackTimeDiscountManager$requestComebackPopupData$1(Ref$ObjectRef<xw5> ref$ObjectRef, Function2<? super List<? extends SkuDetail>, ? super Boolean, Unit> function2, Continuation<? super ComebackTimeDiscountManager$requestComebackPopupData$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = ref$ObjectRef;
        this.$nextAction = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComebackTimeDiscountManager$requestComebackPopupData$1 comebackTimeDiscountManager$requestComebackPopupData$1 = new ComebackTimeDiscountManager$requestComebackPopupData$1(this.$loadingDialog, this.$nextAction, continuation);
        comebackTimeDiscountManager$requestComebackPopupData$1.L$0 = obj;
        return comebackTimeDiscountManager$requestComebackPopupData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$requestComebackPopupData$1) create(errException, continuation)).invokeSuspend(Unit.a);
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
            c cVar = c.a;
            c.b(this.$loadingDialog.element);
            Function2<List<? extends SkuDetail>, Boolean, Unit> function2 = this.$nextAction;
            if (function2 != null) {
                function2.invoke(null, Boxing.boxBoolean(false));
            }
            rv.C("ComebackTimeDiscountManager", "--requestComebackPopupData  error=" + errException + " --");
            return Unit.a;
        } catch (Throwable th) {
            Function2<List<? extends SkuDetail>, Boolean, Unit> function3 = this.$nextAction;
            if (function3 != null) {
                function3.invoke(null, Boxing.boxBoolean(false));
            }
            throw th;
        }
    }
}
