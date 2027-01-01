package com.newleaf.app.android.victor.player.view;

import android.text.TextUtils;
import com.aliyun.loader.MediaLoaderV2;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.ji1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1", f = "EpisodePlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isBookDbPrefetch;
    final /* synthetic */ Long $playedDuration;
    final /* synthetic */ StartPlay $startPlay;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1(boolean z, String str, StartPlay startPlay, Long l, String str2, Continuation<? super EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1> continuation) {
        super(2, continuation);
        this.$isBookDbPrefetch = z;
        this.$bookId = str;
        this.$startPlay = startPlay;
        this.$playedDuration = l;
        this.$chapterId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1(this.$isBookDbPrefetch, this.$bookId, this.$startPlay, this.$playedDuration, this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zE;
        String str;
        List<String> vtt_lang;
        String play_info;
        String chapter_id;
        String str2;
        String str3;
        StartPlay startPlay;
        String str4;
        StartPlay startPlay2;
        String str5;
        StartPlay startPlay3;
        String str6;
        int screen_mode;
        StartPlay startPlay4;
        String str7;
        List<String> vtt_lang2;
        String play_info2;
        String chapter_id2;
        List<String> vtt_lang3;
        String play_info3;
        String chapter_id3;
        m55.getCOROUTINE_SUSPENDED();
        String str8 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (AppConfig.INSTANCE.getInitAliPlayerSDK() != 2) {
            return Unit.a;
        }
        if (this.$isBookDbPrefetch) {
            AtomicReference atomicReference = yi.a;
            String str9 = this.$bookId;
            String str10 = str9 == null ? "" : str9;
            StartPlay startPlay5 = this.$startPlay;
            String str11 = (startPlay5 == null || (chapter_id3 = startPlay5.getChapter_id()) == null) ? "" : chapter_id3;
            StartPlay startPlay6 = this.$startPlay;
            String str12 = (startPlay6 == null || (play_info3 = startPlay6.getPlay_info()) == null) ? "" : play_info3;
            Long l = this.$playedDuration;
            long jLongValue = l != null ? l.longValue() : 0L;
            StartPlay startPlay7 = this.$startPlay;
            String str13 = (startPlay7 == null || (vtt_lang3 = startPlay7.getVtt_lang()) == null) ? null : (String) CollectionsKt.R(0, vtt_lang3);
            StartPlay startPlay8 = this.$startPlay;
            int screen_mode2 = startPlay8 != null ? startPlay8.getScreen_mode() : 0;
            StartPlay startPlay9 = this.$startPlay;
            zE = yi.e(str10, str11, str12, jLongValue, false, str13, screen_mode2, startPlay9 != null ? startPlay9.getAspectRatio() : 0.0f);
        } else {
            zE = false;
        }
        if (!zE) {
            CacheBookRepository companion = CacheBookRepository.INSTANCE.getInstance();
            String str14 = this.$bookId;
            if (str14 == null) {
                str14 = "";
            }
            List<CacheBookEntity> listQueryByBookId = companion.queryByBookId(str14);
            if (!ji1.s(listQueryByBookId)) {
                String str15 = ex0.a;
                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                long jZ = lVar.z();
                String str16 = this.$bookId;
                StringBuilder sb = new StringBuilder();
                sb.append(str15);
                sb.append("/");
                sb.append(jZ);
                sb.append("/");
                if (new File(dv9.l(sb, str16, ".text")).exists()) {
                    PlayletEntity playletEntity = (PlayletEntity) qc4.a.fromJson(ex0.h(str15 + "/" + lVar.z() + "/" + this.$bookId + ".text"), PlayletEntity.class);
                    long j = listQueryByBookId.get(0).playedTime;
                    long jCurrentTimeMillis = System.currentTimeMillis() - listQueryByBookId.get(0).updateTime;
                    long j2 = jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L;
                    EpisodeEntity curEpisodeEntity = playletEntity.getCurEpisodeEntity();
                    String subtitleLanguage = curEpisodeEntity != null ? curEpisodeEntity.getSubtitleLanguage() : null;
                    if (subtitleLanguage == null || subtitleLanguage.length() == 0) {
                        EpisodeEntity curEpisodeEntity2 = playletEntity.getCurEpisodeEntity();
                        if (curEpisodeEntity2 != null && (vtt_lang = curEpisodeEntity2.getVtt_lang()) != null) {
                            str8 = (String) CollectionsKt.R(0, vtt_lang);
                        }
                        str = str8;
                    } else {
                        str = subtitleLanguage;
                    }
                    AtomicReference atomicReference2 = yi.a;
                    String str17 = this.$bookId;
                    String str18 = str17 == null ? "" : str17;
                    EpisodeEntity curEpisodeEntity3 = playletEntity.getCurEpisodeEntity();
                    String str19 = (curEpisodeEntity3 == null || (chapter_id = curEpisodeEntity3.getChapter_id()) == null) ? "" : chapter_id;
                    EpisodeEntity curEpisodeEntity4 = playletEntity.getCurEpisodeEntity();
                    String str20 = (curEpisodeEntity4 == null || (play_info = curEpisodeEntity4.getPlay_info()) == null) ? "" : play_info;
                    boolean z = j2 < 30000;
                    EpisodeEntity curEpisodeEntity5 = playletEntity.getCurEpisodeEntity();
                    int screen_mode3 = curEpisodeEntity5 != null ? curEpisodeEntity5.getScreen_mode() : 0;
                    EpisodeEntity curEpisodeEntity6 = playletEntity.getCurEpisodeEntity();
                    yi.e(str18, str19, str20, j, z, str, screen_mode3, curEpisodeEntity6 != null ? curEpisodeEntity6.getAspectRatio() : 0.0f);
                }
            } else if (TextUtils.isEmpty(this.$chapterId)) {
                StartPlay startPlay10 = this.$startPlay;
                if (!TextUtils.isEmpty(startPlay10 != null ? startPlay10.getChapter_id() : null)) {
                    AtomicReference atomicReference3 = yi.a;
                    str2 = this.$bookId;
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    startPlay = this.$startPlay;
                    if (startPlay != null) {
                        str4 = "";
                    } else {
                        str4 = "";
                    }
                    startPlay2 = this.$startPlay;
                    if (startPlay2 != null) {
                        str5 = "";
                    } else {
                        str5 = "";
                    }
                    startPlay3 = this.$startPlay;
                    if (startPlay3 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    StartPlay startPlay11 = this.$startPlay;
                    screen_mode = startPlay11 != null ? startPlay11.getScreen_mode() : 0;
                    startPlay4 = this.$startPlay;
                    if (!yi.e(str3, str4, str5, 0L, false, str6, screen_mode, startPlay4 != null ? startPlay4.getAspectRatio() : 0.0f)) {
                        MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                        str7 = this.$chapterId;
                        if (str7 == null) {
                            str7 = "episode";
                        }
                        StartPlay startPlay12 = this.$startPlay;
                        com.newleaf.app.android.victor.player.realPlayer.a.c(str7, startPlay12 != null ? startPlay12.getPlay_info() : null);
                    }
                }
            } else {
                AtomicReference atomicReference4 = yi.a;
                str2 = this.$bookId;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                startPlay = this.$startPlay;
                if (startPlay != null || (chapter_id2 = startPlay.getChapter_id()) == null) {
                    str4 = "";
                } else {
                    str4 = chapter_id2;
                }
                startPlay2 = this.$startPlay;
                if (startPlay2 != null || (play_info2 = startPlay2.getPlay_info()) == null) {
                    str5 = "";
                } else {
                    str5 = play_info2;
                }
                startPlay3 = this.$startPlay;
                if (startPlay3 != null || (vtt_lang2 = startPlay3.getVtt_lang()) == null) {
                    str6 = null;
                } else {
                    str6 = (String) CollectionsKt.R(0, vtt_lang2);
                }
                StartPlay startPlay13 = this.$startPlay;
                screen_mode = startPlay13 != null ? startPlay13.getScreen_mode() : 0;
                startPlay4 = this.$startPlay;
                if (!yi.e(str3, str4, str5, 0L, false, str6, screen_mode, startPlay4 != null ? startPlay4.getAspectRatio() : 0.0f)) {
                    MediaLoaderV2 mediaLoaderV3 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                    str7 = this.$chapterId;
                    if (str7 == null) {
                        str7 = "episode";
                    }
                    StartPlay startPlay14 = this.$startPlay;
                    com.newleaf.app.android.victor.player.realPlayer.a.c(str7, startPlay14 != null ? startPlay14.getPlay_info() : null);
                }
            }
        }
        return Unit.a;
    }
}
