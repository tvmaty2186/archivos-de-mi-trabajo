package com.newleaf.app.android.victor.interackPlayer.fragment;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.manager.l;
import defpackage.do3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$deleteCachedBook$1", f = "PlayerContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayerContainerFragment$deleteCachedBook$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PlayerContainerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerFragment$deleteCachedBook$1(PlayerContainerFragment playerContainerFragment, Continuation<? super PlayerContainerFragment$deleteCachedBook$1> continuation) {
        super(2, continuation);
        this.this$0 = playerContainerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerFragment$deleteCachedBook$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerFragment$deleteCachedBook$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        CacheBookEntity cacheBookEntity = new CacheBookEntity();
        l lVar = xxa.a;
        cacheBookEntity.userId = lVar.A();
        InteractPlayletEntity interactPlayletEntity = this.this$0.J().r;
        cacheBookEntity.playletId = interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null;
        String strA = lVar.A();
        InteractPlayletEntity interactPlayletEntity2 = this.this$0.J().r;
        cacheBookEntity.uniqueId = do3.i(strA, interactPlayletEntity2 != null ? interactPlayletEntity2.getBook_id() : null);
        InteractEntity interactEntity = this.this$0.J().s;
        cacheBookEntity.chapterId = interactEntity != null ? interactEntity.getChapter_id() : null;
        InteractEntity interactEntity2 = this.this$0.J().s;
        cacheBookEntity.isLock = interactEntity2 != null ? interactEntity2.getIs_lock() : 0;
        InteractEntity interactEntity3 = this.this$0.J().s;
        cacheBookEntity.lockCoin = interactEntity3 != null ? interactEntity3.getUnlock_cost() : 0;
        cacheBookEntity.updateTime = System.currentTimeMillis();
        CacheBookRepository.INSTANCE.getInstance().deleteBook(cacheBookEntity);
        return Unit.a;
    }
}
