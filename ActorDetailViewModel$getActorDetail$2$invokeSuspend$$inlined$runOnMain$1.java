package com.newleaf.app.android.victor.actor;

import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import com.newleaf.app.android.victor.actor.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.actor.ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1", f = "ActorDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $channelTab$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ mr6 $statueLiveData$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, mr6 mr6Var, d dVar, BaseResp baseResp, String str) {
        super(2, continuation);
        this.$statueLiveData$inlined = mr6Var;
        this.this$0 = dVar;
        this.$resp$inlined = baseResp;
        this.$channelTab$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1 actorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1 = new ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$statueLiveData$inlined, this.this$0, this.$resp$inlined, this.$channelTab$inlined);
        actorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return actorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActorDetailViewModel$getActorDetail$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<HallBookBean> books;
        BookInfoEntity bookInfoEntity;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.$statueLiveData$inlined.postValue(Boxing.boxInt(-1));
        d dVar = this.this$0;
        ActorDetailEntity actorDetailEntity = (ActorDetailEntity) this.$resp$inlined.data;
        dVar.m = actorDetailEntity;
        HashMap map = dVar.n;
        if (actorDetailEntity == null || (bookInfoEntity = actorDetailEntity.getBookInfoEntity()) == null || (books = bookInfoEntity.getBooks()) == null) {
            books = EmptyList.INSTANCE;
        }
        map.put(this.$channelTab$inlined, books);
        d dVar2 = this.this$0;
        dVar2.f1903i.setValue(dVar2.m);
        this.this$0.g = false;
        return Unit.a;
    }
}
