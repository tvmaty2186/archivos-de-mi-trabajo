package com.newleaf.app.android.victor.hall.discover.newhall;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.appsflyer.AppsFlyerProperties;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import defpackage.a04;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r32;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1", f = "DiscoverSeriesCombineFragment.kt", i = {0}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_REWIND_VALUE}, m = "invokeSuspend", n = {AppsFlyerProperties.CHANNEL}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_EXPAND_VALUE}, s = {"L$0"}, v = 2)
final class DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ LinearLayoutManager $manager;
    Object L$0;
    int label;
    final /* synthetic */ DiscoverSeriesCombineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1(DiscoverSeriesCombineFragment discoverSeriesCombineFragment, LinearLayoutManager linearLayoutManager, Continuation<? super DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1> continuation) {
        super(1, continuation);
        this.this$0 = discoverSeriesCombineFragment;
        this.$manager = linearLayoutManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1(this.this$0, this.$manager, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ((a04) this.this$0.k()).s.stopScroll();
            if (this.$manager.findFirstVisibleItemPosition() == 0) {
                this.this$0.F();
                Unit unit = Unit.a;
            } else {
                kotlinx.coroutines.channels.a aVarA = r32.a(0, 7, null);
                RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((a04) this.this$0.k()).s;
                recyclerViewAtViewPager2.getClass();
                recyclerViewAtViewPager2.addOnChildAttachStateChangeListener(new c(recyclerViewAtViewPager2, this.this$0, aVarA, 3));
                this.this$0.F();
                this.L$0 = SpillingKt.nullOutSpilledVariable(aVarA);
                this.label = 1;
                if (kotlinx.coroutines.channels.a.H(aVarA, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
