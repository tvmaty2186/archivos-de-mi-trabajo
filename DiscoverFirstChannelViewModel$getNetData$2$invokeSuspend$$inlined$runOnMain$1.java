package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import java.io.IOException;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverFirstChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, int i2, e eVar, BaseResp baseResp) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = eVar;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 discoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$generation$inlined, this.this$0, this.$resp$inlined);
        discoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFirstChannelViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        int i2 = this.$generation$inlined;
        e eVar = this.this$0;
        if (i2 != eVar.n) {
            eVar.o = false;
        } else {
            BaseResp baseResp = this.$resp$inlined;
            if (baseResp == null || !baseResp.isResponceOk()) {
                throw new IOException();
            }
            HallResponse hallResponse = (HallResponse) this.$resp$inlined.data;
            this.this$0.o = false;
            ArrayList<HallBookShelf> lists = hallResponse.getLists();
            if (lists != null) {
                if (!lists.isEmpty()) {
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(RefreshScene.OTHER.getStr());
                }
                com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar2 = ip2.a;
                com.newleaf.app.android.victor.hall.discover.viewmodel.a.a(lists);
            }
            ArrayList<HallChannelDetail> tabList = hallResponse.getTabList();
            if (tabList == null || !(!tabList.isEmpty())) {
                throw new RuntimeException();
            }
            pa2 pa2Var = ow2.a;
            ki1.C(ws1Var, u82.b, null, new DiscoverFirstChannelViewModel$getNetData$2$1$1(hallResponse, null), 2);
            hallResponse.setNetData(true);
            e.j(this.this$0, hallResponse);
        }
        return Unit.a;
    }
}
