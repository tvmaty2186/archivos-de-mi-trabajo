package com.newleaf.app.android.victor.interackPlayer.fragment;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ng;
import defpackage.qc4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$cacheBook$1$1", f = "PlayerContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayerContainerFragment$cacheBook$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CacheBookEntity $cacheBookEntity;
    final /* synthetic */ boolean $needCacheToFile;
    final /* synthetic */ InteractPlayletEntity $playEntity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerFragment$cacheBook$1$1(CacheBookEntity cacheBookEntity, boolean z, InteractPlayletEntity interactPlayletEntity, Continuation<? super PlayerContainerFragment$cacheBook$1$1> continuation) {
        super(2, continuation);
        this.$cacheBookEntity = cacheBookEntity;
        this.$needCacheToFile = z;
        this.$playEntity = interactPlayletEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerFragment$cacheBook$1$1(this.$cacheBookEntity, this.$needCacheToFile, this.$playEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerFragment$cacheBook$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InteractPlayletEntity interactPlayletEntity;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        CacheBookRepository.INSTANCE.getInstance().insertBook(this.$cacheBookEntity);
        if (this.$needCacheToFile && (interactPlayletEntity = this.$playEntity) != null) {
            String json = qc4.a.toJson(interactPlayletEntity);
            String str = ex0.a;
            long jZ = xxa.a.z();
            String book_id = this.$playEntity.getBook_id();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("/");
            sb.append(jZ);
            sb.append("/");
            ex0.e.execute(new ng(dv9.l(sb, book_id, ".text"), json, 1));
        }
        return Unit.a;
    }
}
