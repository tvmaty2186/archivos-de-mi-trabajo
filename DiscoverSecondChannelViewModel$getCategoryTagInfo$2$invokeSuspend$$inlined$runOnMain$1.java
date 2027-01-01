package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverSecondChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function1 $successCallback$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, f fVar, BaseResp baseResp, Function1 function1) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$resp$inlined = baseResp;
        this.$successCallback$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1 discoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$successCallback$inlined);
        discoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSecondChannelViewModel$getCategoryTagInfo$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.m.clear();
        ArrayList arrayList = this.this$0.m;
        DiscoverCategoryResponse discoverCategoryResponse = (DiscoverCategoryResponse) this.$resp$inlined.data;
        List<DiscoverCategoryInfo> list = discoverCategoryResponse != null ? discoverCategoryResponse.getList() : null;
        list.getClass();
        arrayList.addAll(list);
        Function1 function1 = this.$successCallback$inlined;
        if (function1 != null) {
            function1.invoke(this.this$0.m);
        }
        this.this$0.b.setValue(Boxing.boxInt(2));
        return Unit.a;
    }
}
