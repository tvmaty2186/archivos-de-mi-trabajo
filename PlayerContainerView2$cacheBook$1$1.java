package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2$cacheBook$1$1", f = "PlayerContainerView2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayerContainerView2$cacheBook$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CacheBookEntity $cacheBookEntity;
    final /* synthetic */ String $cacheBookId;
    final /* synthetic */ Ref$ObjectRef<PlayletEntity> $fallbackEntity;
    final /* synthetic */ String $playletJson;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$cacheBook$1$1(CacheBookEntity cacheBookEntity, String str, Ref$ObjectRef<PlayletEntity> ref$ObjectRef, String str2, Continuation<? super PlayerContainerView2$cacheBook$1$1> continuation) {
        super(2, continuation);
        this.$cacheBookEntity = cacheBookEntity;
        this.$playletJson = str;
        this.$fallbackEntity = ref$ObjectRef;
        this.$cacheBookId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerView2$cacheBook$1$1(this.$cacheBookEntity, this.$playletJson, this.$fallbackEntity, this.$cacheBookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerView2$cacheBook$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        String json = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CacheBookRepository.INSTANCE.getInstance().insertBook(this.$cacheBookEntity);
        String str = this.$playletJson;
        if (str == null) {
            PlayletEntity playletEntity = this.$fallbackEntity.element;
            if (playletEntity != null) {
                json = qc4.a.toJson(playletEntity);
            }
        } else {
            json = str;
        }
        if (json != null && this.$cacheBookId != null) {
            String str2 = ex0.a;
            long jZ = xxa.a.z();
            String str3 = this.$cacheBookId;
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("/");
            sb.append(jZ);
            sb.append("/");
            ex0.e.execute(new ng(dv9.l(sb, str3, ".text"), json, 1));
        }
        return Unit.a;
    }
}
