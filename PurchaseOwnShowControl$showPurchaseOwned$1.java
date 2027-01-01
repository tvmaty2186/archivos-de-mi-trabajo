package com.newleaf.app.android.victor.dialog.control;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.nr;
import defpackage.qr5;
import defpackage.sc8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$1", f = "PurchaseOwnShowControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PurchaseOwnShowControl$showPurchaseOwned$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Integer $chapterOrderId;
    final /* synthetic */ ComponentActivity $context;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ Function0<Unit> $transferFailAction;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseOwnShowControl$showPurchaseOwned$1(ComponentActivity componentActivity, String str, String str2, String str3, String str4, Integer num, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super PurchaseOwnShowControl$showPurchaseOwned$1> continuation) {
        super(2, continuation);
        this.$context = componentActivity;
        this.$sceneName = str;
        this.$pageName = str2;
        this.$bookId = str3;
        this.$chapterId = str4;
        this.$chapterOrderId = num;
        this.$callback = function0;
        this.$transferFailAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PurchaseOwnShowControl$showPurchaseOwned$1(this.$context, this.$sceneName, this.$pageName, this.$bookId, this.$chapterId, this.$chapterOrderId, this.$callback, this.$transferFailAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((PurchaseOwnShowControl$showPurchaseOwned$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        qr5 lifecycle = this.$context.getLifecycle();
        if ((lifecycle != null ? lifecycle.b() : null) == Lifecycle$State.RESUMED) {
            sc8 sc8Var = new sc8(this.$context, this.$sceneName, this.$pageName, this.$bookId, this.$chapterId, this.$chapterOrderId, 6, this.$callback);
            Function0<Unit> function0 = this.$callback;
            Function0<Unit> function1 = this.$transferFailAction;
            sc8Var.q = ji1.o(R.string.pay_owned_state_visitors);
            sc8Var.n = function0;
            sc8Var.p = new nr(6, function1);
            sc8Var.show();
        } else {
            Function0<Unit> function2 = this.$transferFailAction;
            if (function2 != null) {
                function2.invoke();
            }
        }
        return Unit.a;
    }
}
