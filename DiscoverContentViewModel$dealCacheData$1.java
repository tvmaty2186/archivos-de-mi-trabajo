package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import defpackage.b46;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$dealCacheData$1", f = "DiscoverContentViewModel.kt", i = {0, 0, 0}, l = {1053}, m = "invokeSuspend", n = {"currentFirstTab", "newList", "$i$f$runOnMain"}, nl = {1056}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class DiscoverContentViewModel$dealCacheData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data;
    final /* synthetic */ long $requestVersion;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$dealCacheData$1(HallResponse hallResponse, c cVar, long j, Continuation<? super DiscoverContentViewModel$dealCacheData$1> continuation) {
        super(2, continuation);
        this.$data = hallResponse;
        this.this$0 = cVar;
        this.$requestVersion = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$dealCacheData$1(this.$data, this.this$0, this.$requestVersion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$dealCacheData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        HallChannelDetail hallChannelDetail = null;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ArrayList<HallChannelDetail> tabList = this.$data.getTabList();
            if (tabList != null) {
                int size = tabList.size();
                int i3 = 0;
                while (i3 < size) {
                    HallChannelDetail hallChannelDetail2 = tabList.get(i3);
                    i3++;
                    if (hallChannelDetail2.is_current() == 1) {
                        hallChannelDetail = hallChannelDetail2;
                        break;
                    }
                }
                hallChannelDetail = hallChannelDetail;
            }
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            ArrayList arrayListE = com.newleaf.app.android.victor.hall.discover.viewmodel.a.e(this.$data.getHall_id(), this.$data.getLists(), this.this$0, 0, this.$data.getShelfPageSize() != null);
            HallResponse hallResponse = this.$data;
            long j = this.$requestVersion;
            c cVar = this.this$0;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(null, hallResponse, j, cVar, arrayListE);
            this.L$0 = SpillingKt.nullOutSpilledVariable(hallChannelDetail);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayListE);
            this.I$0 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, discoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
                return coroutine_suspended;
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
