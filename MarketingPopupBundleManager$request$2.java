package com.newleaf.app.android.victor.marketing;

import android.os.SystemClock;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$request$2", f = "MarketingPopupBundleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MarketingPopupBundleManager$request$2 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    final /* synthetic */ long $requestGeneration;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketingPopupBundleManager$request$2(long j, String str, Continuation<? super MarketingPopupBundleManager$request$2> continuation) {
        super(2, continuation);
        this.$requestGeneration = j;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MarketingPopupBundleManager$request$2 marketingPopupBundleManager$request$2 = new MarketingPopupBundleManager$request$2(this.$requestGeneration, this.$reason, continuation);
        marketingPopupBundleManager$request$2.L$0 = obj;
        return marketingPopupBundleManager$request$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((MarketingPopupBundleManager$request$2) create(errException, continuation)).invokeSuspend(Unit.a);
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
        if (this.$requestGeneration == a.e) {
            a.f = false;
            a.f2151h = SystemClock.elapsedRealtime();
            a aVar = a.a;
            if (a.c()) {
                aVar.g(a.e());
            } else {
                aVar.i();
            }
            a.a();
        }
        yz0.q("request failed reason=", this.$reason, " error=", errException.getMessage(), "MarketingPopupBundle");
        return Unit.a;
    }
}
