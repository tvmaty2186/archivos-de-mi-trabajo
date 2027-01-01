package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverFirstChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ HallChannelDetail $target$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, int i2, e eVar, HallChannelDetail hallChannelDetail, HallResponse hallResponse) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = eVar;
        this.$target$inlined = hallChannelDetail;
        this.$data$inlined = hallResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1 discoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$generation$inlined, this.this$0, this.$target$inlined, this.$data$inlined);
        discoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFirstChannelViewModel$openNovelBenefitChannel$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String secondChannelId;
        ArrayList<HallSecondChannelDetail> sonList;
        HallSecondChannelDetail hallSecondChannelDetail;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$generation$inlined == this.this$0.n) {
            HallChannelDetail hallChannelDetail = this.$target$inlined;
            int i2 = 0;
            int tab_id = hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0;
            HallChannelDetail hallChannelDetail2 = this.$target$inlined;
            if (hallChannelDetail2 == null || (sonList = hallChannelDetail2.getSonList()) == null) {
                secondChannelId = null;
            } else {
                int size = sonList.size();
                do {
                    if (i2 >= size) {
                        hallSecondChannelDetail = null;
                        break;
                    }
                    hallSecondChannelDetail = sonList.get(i2);
                    i2++;
                } while (hallSecondChannelDetail.isCurrent() != 1);
                HallSecondChannelDetail hallSecondChannelDetail2 = hallSecondChannelDetail;
                if (hallSecondChannelDetail2 != null) {
                    secondChannelId = hallSecondChannelDetail2.getSecondChannelId();
                } else {
                    secondChannelId = null;
                }
            }
            if (tab_id != -1) {
                ofa.g = tab_id;
                ofa.f3803h = secondChannelId;
                ofa.f3804i = null;
            }
            this.$data$inlined.setNetData(true);
            e eVar = this.this$0;
            ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
            eVar.getClass();
            if (lists != null) {
                if (!lists.isEmpty()) {
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(RefreshScene.OTHER.getStr());
                }
                com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar2 = ip2.a;
                com.newleaf.app.android.victor.hall.discover.viewmodel.a.a(lists);
            }
            e eVar2 = this.this$0;
            this.$data$inlined.getClass();
            e.j(eVar2, this.$data$inlined);
        }
        return Unit.a;
    }
}
