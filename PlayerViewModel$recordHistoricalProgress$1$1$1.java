package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$recordHistoricalProgress$1$1$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayerViewModel$recordHistoricalProgress$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ EpisodeEntity $it;
    final /* synthetic */ PlayletEntity $playEntity;
    final /* synthetic */ int $position;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$recordHistoricalProgress$1$1$1(EpisodeEntity episodeEntity, int i2, PlayletEntity playletEntity, Continuation<? super PlayerViewModel$recordHistoricalProgress$1$1$1> continuation) {
        super(2, continuation);
        this.$it = episodeEntity;
        this.$position = i2;
        this.$playEntity = playletEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$recordHistoricalProgress$1$1$1(this.$it, this.$position, this.$playEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$recordHistoricalProgress$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        HistoryRepository.INSTANCE.getInstance().record(this.$it.convertHistoryDataBase(this.$position + 1, this.$playEntity.getBook_title(), this.$playEntity.getBook_pic(), this.$playEntity.getChapter_count()));
        return Unit.a;
    }
}
