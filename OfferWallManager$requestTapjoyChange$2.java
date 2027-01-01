package com.newleaf.app.android.victor.ad;

import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rea;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$2", f = "OfferWallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class OfferWallManager$requestTapjoyChange$2 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ i $listenerData;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferWallManager$requestTapjoyChange$2(i iVar, Continuation<? super OfferWallManager$requestTapjoyChange$2> continuation) {
        super(2, continuation);
        this.$listenerData = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OfferWallManager$requestTapjoyChange$2 offerWallManager$requestTapjoyChange$2 = new OfferWallManager$requestTapjoyChange$2(this.$listenerData, continuation);
        offerWallManager$requestTapjoyChange$2.L$0 = obj;
        return offerWallManager$requestTapjoyChange$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((OfferWallManager$requestTapjoyChange$2) create(errException, continuation)).invokeSuspend(Unit.a);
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
        xw5 xw5Var = this.$listenerData.f;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        if (Intrinsics.b(errException.getCode(), "-2")) {
            if (ji1.w(AppConfig.INSTANCE.getApplication())) {
                rea.j(ji1.o(R.string.common_load_fail_data_error));
            } else {
                rea.j(ji1.o(R.string.common_load_fail_network_error));
            }
        }
        return Unit.a;
    }
}
