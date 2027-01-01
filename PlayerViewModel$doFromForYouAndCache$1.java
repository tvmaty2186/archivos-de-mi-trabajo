package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.b46;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yg4;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$doFromForYouAndCache$1", f = "PlayerViewModel.kt", i = {0}, l = {3940}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {3943}, s = {"I$0"}, v = 2)
final class PlayerViewModel$doFromForYouAndCache$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ HallBookBean $hallBookBean;
    final /* synthetic */ boolean $isCurEntity;
    final /* synthetic */ long $playDuration;
    int I$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$doFromForYouAndCache$1(h hVar, int i2, HallBookBean hallBookBean, boolean z, long j, Continuation<? super PlayerViewModel$doFromForYouAndCache$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$generation = i2;
        this.$hallBookBean = hallBookBean;
        this.$isCurEntity = z;
        this.$playDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$doFromForYouAndCache$1(this.this$0, this.$generation, this.$hallBookBean, this.$isCurEntity, this.$playDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$doFromForYouAndCache$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EpisodeEntity curEpisodeEntity;
        List<String> vtt_lang;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            try {
                h hVar = this.this$0;
                int i3 = this.$generation;
                String book_id = this.$hallBookBean.getBook_id();
                mr6 mr6Var = h.h2;
                if (hVar.a0(i3, "forYouCache_io", book_id)) {
                    return Unit.a;
                }
                String str = ex0.a;
                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                if (new File(str + "/" + lVar.z() + "/" + this.$hallBookBean.getBook_id() + ".text").exists()) {
                    this.this$0.E = (PlayletEntity) qc4.a.fromJson(ex0.h(str + "/" + lVar.z() + "/" + this.$hallBookBean.getBook_id() + ".text"), PlayletEntity.class);
                    PlayletEntity playletEntity = this.this$0.E;
                    if (playletEntity != null && (curEpisodeEntity = playletEntity.getCurEpisodeEntity()) != null) {
                        h hVar2 = this.this$0;
                        hVar2.D1 = new Pair(curEpisodeEntity.getChapter_id(), Boxing.boxInt(curEpisodeEntity.getSerial_number()));
                        if (curEpisodeEntity.getPlay_info() == null || (vtt_lang = curEpisodeEntity.getVtt_lang()) == null || !(!vtt_lang.isEmpty())) {
                            String chapter_id = curEpisodeEntity.getChapter_id();
                            boolean z = curEpisodeEntity.getPlay_info() != null;
                            List<String> vtt_lang2 = curEpisodeEntity.getVtt_lang();
                            rv.C("PlayDate", "[Subtitle] forYouCache invalid chapterId=" + chapter_id + ",playInfo=" + z + ",vtt=" + (vtt_lang2 != null && (vtt_lang2.isEmpty() ^ true)));
                        } else {
                            Boxing.boxInt(hVar2.z0(curEpisodeEntity, "sdcardForYouCache"));
                        }
                    }
                }
                h hVar3 = this.this$0;
                int i4 = this.$generation;
                HallBookBean hallBookBean = this.$hallBookBean;
                boolean z2 = this.$isCurEntity;
                long j = this.$playDuration;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1 playerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1 = new PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1(null, hVar3, i4, hallBookBean, z2, j);
                this.I$0 = 0;
                this.label = 1;
                if (ki1.S(yg4Var, playerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                e.printStackTrace();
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
