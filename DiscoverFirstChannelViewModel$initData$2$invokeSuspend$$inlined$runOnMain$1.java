package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverFirstChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $discoverData$inlined;
    final /* synthetic */ int $generation$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, int i2, e eVar, HallResponse hallResponse) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = eVar;
        this.$discoverData$inlined = hallResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1 discoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$generation$inlined, this.this$0, this.$discoverData$inlined);
        discoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList<HallChannelDetail> tabList;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$generation$inlined == this.this$0.n) {
            HallResponse hallResponse = this.$discoverData$inlined;
            if (hallResponse == null || (tabList = hallResponse.getTabList()) == null || !(!tabList.isEmpty())) {
                this.this$0.o(RefreshScene.OTHER);
            } else {
                e eVar = this.this$0;
                ArrayList<HallBookShelf> lists = this.$discoverData$inlined.getLists();
                eVar.getClass();
                if (lists != null) {
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a.a(lists);
                }
                e.j(this.this$0, this.$discoverData$inlined);
            }
        }
        return Unit.a;
    }
}
