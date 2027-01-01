package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import defpackage.b46;
import defpackage.cd1;
import defpackage.hr7;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$notifyItemCollect$1", f = "DiscoverSeriesCombineViewModel.kt", i = {0, 0, 0}, l = {435}, m = "invokeSuspend", n = {"collectItemMap", "changedPositions", "$i$f$runOnMain"}, nl = {438}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class DiscoverSeriesCombineViewModel$notifyItemCollect$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PlayListCollectItem> $list;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$notifyItemCollect$1(List<PlayListCollectItem> list, g gVar, Continuation<? super DiscoverSeriesCombineViewModel$notifyItemCollect$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverSeriesCombineViewModel$notifyItemCollect$1(this.$list, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$notifyItemCollect$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        String string;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            List<PlayListCollectItem> list = this.$list;
            ArrayList arrayList = new ArrayList();
            for (PlayListCollectItem playListCollectItem : list) {
                String playListId = playListCollectItem.getPlayListId();
                if (playListId == null || (string = StringsKt.x0(playListId).toString()) == null) {
                    pair = null;
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        pair = new Pair(string, playListCollectItem);
                    } else {
                        pair = null;
                    }
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map mapO = kotlin.collections.b.o(arrayList);
            if (mapO.isEmpty()) {
                return Unit.a;
            }
            ArrayList arrayList2 = new ArrayList();
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            int size = observableArrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                T t = observableArrayList.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
                if (hr7Var != null) {
                    SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
                    String id = seriesCombineInfo.getId();
                    PlayListCollectItem playListCollectItem2 = (PlayListCollectItem) mapO.get(id != null ? StringsKt.x0(id).toString() : null);
                    if (playListCollectItem2 != null) {
                        int i6 = playListCollectItem2.isCollect() == 1 ? 1 : 0;
                        long collectCount = playListCollectItem2.getCollectCount();
                        long j = collectCount < 0 ? 0L : collectCount;
                        boolean z = seriesCombineInfo.isCollect() != i6;
                        boolean z2 = seriesCombineInfo.getCollectCount() != j;
                        if (z || z2) {
                            seriesCombineInfo.setCollect(i6);
                            seriesCombineInfo.setCollectCount(j);
                            arrayList2.add(Boxing.boxInt(i3));
                        }
                    }
                }
                i3 = i5;
            }
            if (!arrayList2.isEmpty()) {
                g gVar = this.this$0;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 discoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1(null, arrayList2, gVar);
                this.L$0 = SpillingKt.nullOutSpilledVariable(mapO);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
                this.I$0 = 0;
                this.label = 1;
                if (ki1.S(yg4Var, discoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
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
