package com.newleaf.app.android.victor.player.view;

import android.text.TextUtils;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import defpackage.b46;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlay$1", f = "PlayerViewModel.kt", i = {0}, l = {934}, m = "invokeSuspend", n = {"bookRecord"}, nl = {947}, s = {"L$0"}, v = 2)
final class PlayerViewModel$directPlay$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $generation;
    final /* synthetic */ StartPlay $startPlay;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlay$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$directPlay$1$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ CacheBookEntity $bookRecord;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ int $generation;
        final /* synthetic */ StartPlay $startPlay;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, int i2, String str, StartPlay startPlay, CacheBookEntity cacheBookEntity, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$startPlay = startPlay;
            this.$bookRecord = cacheBookEntity;
            this.$chapterId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$generation, this.$bookId, this.$startPlay, this.$bookRecord, this.$chapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StartPlay startPlay;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "directPlay_apply", str)) {
                return Unit.a;
            }
            StartPlay startPlay2 = this.$startPlay;
            String play_info = startPlay2 != null ? startPlay2.getPlay_info() : null;
            if (this.$bookRecord != null || TextUtils.isEmpty(this.$chapterId) || TextUtils.isEmpty(play_info) || (startPlay = this.$startPlay) == null) {
                h.g0(this.this$0, this.$bookId, this.$bookRecord, this.$chapterId, this.$generation, 4);
            } else {
                h.q(this.this$0, this.$bookId, this.$chapterId, startPlay);
                h.h0(this.this$0, this.$bookId, false, false, this.$generation, 4);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$directPlay$1(String str, StartPlay startPlay, h hVar, int i2, String str2, Continuation<? super PlayerViewModel$directPlay$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$startPlay = startPlay;
        this.this$0 = hVar;
        this.$generation = i2;
        this.$chapterId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$directPlay$1(this.$bookId, this.$startPlay, this.this$0, this.$generation, this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$directPlay$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            long jZ = xxa.a.z();
            String str = this.$bookId;
            long jCurrentTimeMillis = System.currentTimeMillis();
            StartPlay startPlay = this.$startPlay;
            String chapter_id = startPlay != null ? startPlay.getChapter_id() : null;
            String str2 = this.this$0.S0;
            StringBuilder sb = new StringBuilder("directPlay uid=");
            sb.append(jZ);
            sb.append(" bookId = ");
            sb.append(str);
            ij6.y(sb, jCurrentTimeMillis, ",time= ", ",startPlay=");
            sb.append(chapter_id);
            sb.append(",playListId=");
            sb.append(str2);
            rv.S("PlayDate", sb.toString());
            CacheBookEntity cacheBookEntityS = this.this$0.S(this.$bookId);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, this.$bookId, this.$startPlay, cacheBookEntityS, this.$chapterId, null);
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
