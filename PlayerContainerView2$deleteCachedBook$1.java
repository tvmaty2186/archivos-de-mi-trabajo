package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.do3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2$deleteCachedBook$1", f = "PlayerContainerView2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayerContainerView2$deleteCachedBook$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ EpisodeEntity $entity;
    int label;
    final /* synthetic */ PlayerContainerView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$deleteCachedBook$1(PlayerContainerView2 playerContainerView2, EpisodeEntity episodeEntity, Continuation<? super PlayerContainerView2$deleteCachedBook$1> continuation) {
        super(2, continuation);
        this.this$0 = playerContainerView2;
        this.$entity = episodeEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerView2$deleteCachedBook$1(this.this$0, this.$entity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerView2$deleteCachedBook$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CacheBookEntity cacheBookEntity = new CacheBookEntity();
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        cacheBookEntity.userId = lVar.A();
        PlayletEntity playletEntity = this.this$0.getMViewModel().E;
        playletEntity.getClass();
        cacheBookEntity.playletId = playletEntity.getBook_id();
        String strA = lVar.A();
        PlayletEntity playletEntity2 = this.this$0.getMViewModel().E;
        playletEntity2.getClass();
        cacheBookEntity.uniqueId = do3.i(strA, playletEntity2.getBook_id());
        cacheBookEntity.chapterId = this.$entity.getChapter_id();
        cacheBookEntity.isLock = this.$entity.getIs_lock();
        cacheBookEntity.lockCoin = this.$entity.getUnlock_cost();
        cacheBookEntity.updateTime = System.currentTimeMillis();
        CacheBookRepository.INSTANCE.getInstance().deleteBook(cacheBookEntity);
        return Unit.a;
    }
}
