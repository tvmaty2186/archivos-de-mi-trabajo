package com.newleaf.app.android.victor.ad;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.db;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc;
import defpackage.rv;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$observeShowResult$1", f = "AdJoeOfferWallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AdJoeOfferWallManager$observeShowResult$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ qc $task;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdJoeOfferWallManager$observeShowResult$1(qc qcVar, Continuation<? super AdJoeOfferWallManager$observeShowResult$1> continuation) {
        super(2, continuation);
        this.$task = qcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdJoeOfferWallManager$observeShowResult$1 adJoeOfferWallManager$observeShowResult$1 = new AdJoeOfferWallManager$observeShowResult$1(this.$task, continuation);
        adJoeOfferWallManager$observeShowResult$1.L$0 = obj;
        return adJoeOfferWallManager$observeShowResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((AdJoeOfferWallManager$observeShowResult$1) create(errException, continuation)).invokeSuspend(Unit.a);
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
        rv.C("AdJoeOfferWallManager", "observeShowResult fail, requestId=" + this.$task.a + ", code=" + errException.getCode() + ", msg=" + errException.getMessage());
        LinkedHashSet linkedHashSet = f.a;
        f.k(new db(this.$task, 3));
        return Unit.a;
    }
}
