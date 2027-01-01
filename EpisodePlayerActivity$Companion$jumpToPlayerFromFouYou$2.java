package com.newleaf.app.android.victor.player.view;

import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yi;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2", f = "EpisodePlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBookBean $hallBookBean;
    final /* synthetic */ long $playedDuration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2(HallBookBean hallBookBean, long j, Continuation<? super EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2> continuation) {
        super(2, continuation);
        this.$hallBookBean = hallBookBean;
        this.$playedDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2(this.$hallBookBean, this.$playedDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        List<String> vtt_lang;
        String str4;
        String play_info;
        String chapter_id;
        List<String> vtt_lang2;
        String play_info2;
        String chapter_id2;
        List<String> vtt_lang3;
        String play_info3;
        String chapter_id3;
        m55.getCOROUTINE_SUSPENDED();
        String str5 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (AppConfig.INSTANCE.getInitAliPlayerSDK() != 2) {
            return Unit.a;
        }
        CacheBookEntity cacheBookEntity = (CacheBookEntity) CollectionsKt.R(0, CacheBookRepository.INSTANCE.getInstance().queryByBookId(this.$hallBookBean.getBook_id()));
        if (this.$hallBookBean.getVideo_type() == 3) {
            if (cacheBookEntity != null) {
                String str6 = ex0.a;
                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                long jZ = lVar.z();
                String book_id = this.$hallBookBean.getBook_id();
                StringBuilder sb = new StringBuilder();
                sb.append(str6);
                sb.append("/");
                sb.append(jZ);
                sb.append("/");
                if (new File(dv9.l(sb, book_id, ".text")).exists()) {
                    PlayletEntity playletEntity = (PlayletEntity) qc4.a.fromJson(ex0.h(str6 + "/" + lVar.z() + "/" + this.$hallBookBean.getBook_id() + ".text"), PlayletEntity.class);
                    long j = cacheBookEntity.playedTime;
                    long jCurrentTimeMillis = System.currentTimeMillis() - cacheBookEntity.updateTime;
                    if (jCurrentTimeMillis < 0) {
                        jCurrentTimeMillis = 0;
                    }
                    EpisodeEntity curEpisodeEntity = playletEntity.getCurEpisodeEntity();
                    String subtitleLanguage = curEpisodeEntity != null ? curEpisodeEntity.getSubtitleLanguage() : null;
                    if (subtitleLanguage == null || subtitleLanguage.length() == 0) {
                        EpisodeEntity curEpisodeEntity2 = playletEntity.getCurEpisodeEntity();
                        if (curEpisodeEntity2 != null && (vtt_lang3 = curEpisodeEntity2.getVtt_lang()) != null) {
                            str5 = (String) CollectionsKt.R(0, vtt_lang3);
                        }
                        subtitleLanguage = str5;
                    }
                    AtomicReference atomicReference = yi.a;
                    String book_id2 = this.$hallBookBean.getBook_id();
                    EpisodeEntity curEpisodeEntity3 = playletEntity.getCurEpisodeEntity();
                    String str7 = (curEpisodeEntity3 == null || (chapter_id3 = curEpisodeEntity3.getChapter_id()) == null) ? "" : chapter_id3;
                    EpisodeEntity curEpisodeEntity4 = playletEntity.getCurEpisodeEntity();
                    String str8 = (curEpisodeEntity4 == null || (play_info3 = curEpisodeEntity4.getPlay_info()) == null) ? "" : play_info3;
                    boolean z = jCurrentTimeMillis < 30000;
                    EpisodeEntity curEpisodeEntity5 = playletEntity.getCurEpisodeEntity();
                    int screen_mode = curEpisodeEntity5 != null ? curEpisodeEntity5.getScreen_mode() : 0;
                    EpisodeEntity curEpisodeEntity6 = playletEntity.getCurEpisodeEntity();
                    yi.e(book_id2, str7, str8, j, z, subtitleLanguage, screen_mode, curEpisodeEntity6 != null ? curEpisodeEntity6.getAspectRatio() : 0.0f);
                }
            } else {
                AtomicReference atomicReference2 = yi.a;
                String book_id3 = this.$hallBookBean.getBook_id();
                StartPlay start_play = this.$hallBookBean.getStart_play();
                String str9 = (start_play == null || (chapter_id2 = start_play.getChapter_id()) == null) ? "" : chapter_id2;
                StartPlay start_play2 = this.$hallBookBean.getStart_play();
                String str10 = (start_play2 == null || (play_info2 = start_play2.getPlay_info()) == null) ? "" : play_info2;
                StartPlay start_play3 = this.$hallBookBean.getStart_play();
                if (start_play3 != null && (vtt_lang2 = start_play3.getVtt_lang()) != null) {
                    str5 = (String) CollectionsKt.R(0, vtt_lang2);
                }
                String str11 = str5;
                StartPlay start_play4 = this.$hallBookBean.getStart_play();
                int screen_mode2 = start_play4 != null ? start_play4.getScreen_mode() : 0;
                StartPlay start_play5 = this.$hallBookBean.getStart_play();
                yi.e(book_id3, str9, str10, 0L, true, str11, screen_mode2, start_play5 != null ? start_play5.getAspectRatio() : 0.0f);
            }
        } else if (this.$playedDuration == -1) {
            AtomicReference atomicReference3 = yi.a;
            String book_id4 = this.$hallBookBean.getBook_id();
            StartPlay start_play6 = this.$hallBookBean.getStart_play();
            String str12 = (start_play6 == null || (chapter_id = start_play6.getChapter_id()) == null) ? "" : chapter_id;
            StartPlay start_play7 = this.$hallBookBean.getStart_play();
            String str13 = (start_play7 == null || (play_info = start_play7.getPlay_info()) == null) ? "" : play_info;
            if (cacheBookEntity == null || (str4 = cacheBookEntity.subtitleLang) == null) {
                StartPlay start_play8 = this.$hallBookBean.getStart_play();
                if (start_play8 != null && (vtt_lang = start_play8.getVtt_lang()) != null) {
                    str5 = (String) CollectionsKt.R(0, vtt_lang);
                }
                str3 = str5;
            } else {
                str3 = str4;
            }
            StartPlay start_play9 = this.$hallBookBean.getStart_play();
            int screen_mode3 = start_play9 != null ? start_play9.getScreen_mode() : 0;
            StartPlay start_play10 = this.$hallBookBean.getStart_play();
            yi.e(book_id4, str12, str13, 0L, true, str3, screen_mode3, start_play10 != null ? start_play10.getAspectRatio() : 0.0f);
        } else {
            AtomicReference atomicReference4 = yi.a;
            String book_id5 = this.$hallBookBean.getBook_id();
            String chapter_id4 = this.$hallBookBean.getChapter_id();
            String play_info4 = this.$hallBookBean.getPlay_info();
            String str14 = play_info4 == null ? "" : play_info4;
            long j2 = this.$playedDuration;
            if (cacheBookEntity == null || (str2 = cacheBookEntity.subtitleLang) == null) {
                List<String> vtt_lang4 = this.$hallBookBean.getVtt_lang();
                str = vtt_lang4 != null ? (String) CollectionsKt.R(0, vtt_lang4) : null;
            } else {
                str = str2;
            }
            yi.e(book_id5, chapter_id4, str14, j2, true, str, this.$hallBookBean.getScreen_mode(), this.$hallBookBean.getAspectRatio());
        }
        return Unit.a;
    }
}
