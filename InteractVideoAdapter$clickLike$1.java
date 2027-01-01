package com.newleaf.app.android.victor.interackPlayer.fragment.adapter;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.y25;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.fragment.adapter.InteractVideoAdapter$clickLike$1", f = "InteractVideoAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class InteractVideoAdapter$clickLike$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ BaseEpisodeEntity $item;
    final /* synthetic */ y25 $this_clickLike;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractVideoAdapter$clickLike$1(boolean z, BaseEpisodeEntity baseEpisodeEntity, y25 y25Var, Continuation<? super InteractVideoAdapter$clickLike$1> continuation) {
        super(2, continuation);
        this.$isLike = z;
        this.$item = baseEpisodeEntity;
        this.$this_clickLike = y25Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractVideoAdapter$clickLike$1(this.$isLike, this.$item, this.$this_clickLike, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((InteractVideoAdapter$clickLike$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        boolean z = this.$isLike;
        BaseEpisodeEntity baseEpisodeEntity = this.$item;
        if (z) {
            baseEpisodeEntity.set_like(0);
            BaseEpisodeEntity baseEpisodeEntity2 = this.$item;
            baseEpisodeEntity2.setLike_count(baseEpisodeEntity2.getLike_count() - 1);
        } else {
            baseEpisodeEntity.set_like(1);
            BaseEpisodeEntity baseEpisodeEntity3 = this.$item;
            baseEpisodeEntity3.setLike_count(baseEpisodeEntity3.getLike_count() + 1);
        }
        this.$this_clickLike.d(this.$item);
        rea.g(R.string.network_exception_des);
        return Unit.a;
    }
}
