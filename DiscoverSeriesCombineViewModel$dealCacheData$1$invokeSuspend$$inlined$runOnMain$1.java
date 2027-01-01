package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.j2b;
import defpackage.m55;
import defpackage.tr7;
import defpackage.ws1;
import defpackage.xxa;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverSeriesCombineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ HallBookShelf $lastShelfItem$inlined;
    final /* synthetic */ List $newList$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, List list, g gVar, HallResponse hallResponse, HallBookShelf hallBookShelf) {
        super(2, continuation);
        this.$newList$inlined = list;
        this.this$0 = gVar;
        this.$data$inlined = hallResponse;
        this.$lastShelfItem$inlined = hallBookShelf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 discoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$newList$inlined, this.this$0, this.$data$inlined, this.$lastShelfItem$inlined);
        discoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean zIsEmpty = this.$newList$inlined.isEmpty();
        g gVar = this.this$0;
        boolean z = true;
        if (zIsEmpty) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            int i2 = g.I;
            gVar.y(refreshScene, true);
        } else {
            int i3 = g.I;
            gVar.y = 1;
            g.w(gVar, this.$data$inlined, this.$lastShelfItem$inlined);
            HallBookShelf hallBookShelf = this.$lastShelfItem$inlined;
            if (hallBookShelf != null && hallBookShelf.isFinished() == 1) {
                g gVar2 = this.this$0;
                List list = this.$newList$inlined;
                Object objW = CollectionsKt.W(list);
                gVar2.getClass();
                com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(objW, list);
                z = false;
            }
            g gVar3 = this.this$0;
            List list2 = this.$newList$inlined;
            gVar3.getClass();
            if (xxa.a.j0()) {
                list2.add(0, tr7.a);
            }
            this.this$0.p.clear();
            this.this$0.f2035i.setNewData(this.$newList$inlined);
            this.this$0.r.setValue(Boxing.boxBoolean(z));
        }
        return Unit.a;
    }
}
