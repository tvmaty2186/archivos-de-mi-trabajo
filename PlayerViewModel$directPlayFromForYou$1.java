package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlayFromForYou$1", f = "PlayerViewModel.kt", i = {0}, l = {958}, m = "invokeSuspend", n = {"bookRecord"}, nl = {993}, s = {"L$0"}, v = 2)
final class PlayerViewModel$directPlayFromForYou$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ HallBookBean $hallBookBean;
    final /* synthetic */ long $playDuration;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlayFromForYou$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlayFromForYou$1$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ CacheBookEntity $bookRecord;
        final /* synthetic */ int $generation;
        final /* synthetic */ HallBookBean $hallBookBean;
        final /* synthetic */ long $playDuration;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, int i2, HallBookBean hallBookBean, CacheBookEntity cacheBookEntity, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$hallBookBean = hallBookBean;
            this.$bookRecord = cacheBookEntity;
            this.$playDuration = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$generation, this.$hallBookBean, this.$bookRecord, this.$playDuration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String book_id = this.$hallBookBean.getBook_id();
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "forYou_apply", book_id)) {
                return Unit.a;
            }
            h hVar2 = this.this$0;
            String book_id2 = this.$hallBookBean.getBook_id();
            hVar2.getClass();
            book_id2.getClass();
            if (this.$hallBookBean.getVideo_type() == 3) {
                CacheBookEntity cacheBookEntity = this.$bookRecord;
                h hVar3 = this.this$0;
                HallBookBean hallBookBean = this.$hallBookBean;
                if (cacheBookEntity != null) {
                    h.g0(hVar3, hallBookBean.getBook_id(), this.$bookRecord, null, this.$generation, 8);
                } else {
                    h.l(hVar3, hallBookBean, false, 0L);
                }
            } else {
                String chapter_id = this.$hallBookBean.getChapter_id();
                boolean z = this.$bookRecord != null;
                rv.S("PlayDate", "[ForYou] dispatch chapterId=" + chapter_id + ",hasRecord=" + z + ",playDuration=" + this.$playDuration);
                long j = this.$playDuration;
                CacheBookEntity cacheBookEntity2 = this.$bookRecord;
                h hVar4 = this.this$0;
                if (j == -1) {
                    HallBookBean hallBookBean2 = this.$hallBookBean;
                    if (cacheBookEntity2 != null) {
                        int i3 = this.$generation;
                        hVar4.getClass();
                        hVar4.h(null, null, new PlayerViewModel$doFromForYouAndCache$1(hVar4, i3, hallBookBean2, false, 0L, null));
                    } else {
                        h.l(hVar4, hallBookBean2, false, 0L);
                    }
                } else {
                    HallBookBean hallBookBean3 = this.$hallBookBean;
                    if (cacheBookEntity2 != null) {
                        int i4 = this.$generation;
                        hVar4.getClass();
                        hVar4.h(null, null, new PlayerViewModel$doFromForYouAndCache$1(hVar4, i4, hallBookBean3, true, j, null));
                    } else {
                        h.l(hVar4, hallBookBean3, true, j);
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$directPlayFromForYou$1(h hVar, HallBookBean hallBookBean, int i2, long j, Continuation<? super PlayerViewModel$directPlayFromForYou$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$hallBookBean = hallBookBean;
        this.$generation = i2;
        this.$playDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$directPlayFromForYou$1(this.this$0, this.$hallBookBean, this.$generation, this.$playDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$directPlayFromForYou$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            rv.C("PlayDate", "[ForYou] begin time=" + System.currentTimeMillis() + ",playListId=" + this.this$0.S0);
            CacheBookEntity cacheBookEntityS = this.this$0.S(this.$hallBookBean.getBook_id());
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, this.$hallBookBean, cacheBookEntityS, this.$playDuration, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(cacheBookEntityS);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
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
