package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ List $newList$inlined;
    final /* synthetic */ HallBookShelf $shelfInfo$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, List list, a aVar, HallResponse hallResponse, HallBookShelf hallBookShelf) {
        super(2, continuation);
        this.$newList$inlined = list;
        this.this$0 = aVar;
        this.$data$inlined = hallResponse;
        this.$shelfInfo$inlined = hallBookShelf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$newList$inlined, this.this$0, this.$data$inlined, this.$shelfInfo$inlined);
        discoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HallBookShelf hallBookShelf;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        List list = this.$newList$inlined;
        if (list == null || !(!list.isEmpty())) {
            a aVar = this.this$0;
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            int i2 = a.M;
            aVar.x(refreshScene, true);
        } else {
            this.this$0.l = this.$data$inlined.getShow_session_id();
            a aVar2 = this.this$0;
            HallBookShelf hallBookShelf2 = this.$shelfInfo$inlined;
            aVar2.J = hallBookShelf2 != null ? hallBookShelf2.getLastBookId() : null;
            mr6 mr6Var = this.this$0.B;
            ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
            mr6Var.setValue(Boxing.boxInt((lists == null || (hallBookShelf = (HallBookShelf) CollectionsKt.W(lists)) == null) ? 0 : hallBookShelf.getUi_style()));
            this.this$0.f2035i.setNewData(this.$newList$inlined);
            this.this$0.r.setValue(Boxing.boxBoolean(true));
            this.this$0.C.setValue(Boxing.boxBoolean(true));
        }
        return Unit.a;
    }
}
