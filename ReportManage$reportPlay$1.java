package com.newleaf.app.android.victor.report.kissreport;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rd8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportPlay$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportPlay$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $adPositionId;
    final /* synthetic */ Map<String, Object> $algorithmAdProperties;
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapSessionId;
    final /* synthetic */ long $chapterDuration;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $chapterPosition;
    final /* synthetic */ String $clipId;
    final /* synthetic */ Integer $clipNum;
    final /* synthetic */ long $clipTotalDuration;
    final /* synthetic */ Integer $cornerMarkId;
    final /* synthetic */ Long $curDuration;
    final /* synthetic */ String $defaultClarity;
    final /* synthetic */ String $gifUrl;
    final /* synthetic */ int $hallDataId;
    final /* synthetic */ int $isFree;
    final /* synthetic */ boolean $isInteractStory;
    final /* synthetic */ Integer $isLoopAutoPlay;
    final /* synthetic */ Integer $isManual;
    final /* synthetic */ int $isPreviewPlay;
    final /* synthetic */ String $jump;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $picUrl;
    final /* synthetic */ long $playDuration;
    final /* synthetic */ String $playSpeed;
    final /* synthetic */ int $playStatus;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $prePageName;
    final /* synthetic */ String $preVideoId;
    final /* synthetic */ int $process;
    final /* synthetic */ String $rankLevel;
    final /* synthetic */ String $realClarity;
    final /* synthetic */ String $recallLevel;
    final /* synthetic */ String $referrerStoryId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ int $screenOrientation;
    final /* synthetic */ int $shelfId;
    final /* synthetic */ String $sonTabId;
    final /* synthetic */ String $subEventName;
    final /* synthetic */ int $subPageId;
    final /* synthetic */ String $subtitlesCountry;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ String $target;
    final /* synthetic */ String $type;
    final /* synthetic */ String $videoClarity;
    final /* synthetic */ String $videoId;
    final /* synthetic */ int $videoLevel;
    final /* synthetic */ int $videoRank;
    final /* synthetic */ int $videoType;
    final /* synthetic */ String $volume;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportPlay$1(c cVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, long j, int i3, long j2, String str8, String str9, int i4, int i5, int i6, String str10, int i7, int i8, String str11, String str12, Integer num, String str13, String str14, String str15, String str16, String str17, String str18, boolean z, String str19, String str20, String str21, int i9, Map<String, ? extends Object> map, int i10, String str22, String str23, Integer num2, String str24, long j3, Integer num3, String str25, String str26, String str27, int i11, Integer num4, Long l, int i12, int i13, int i14, String str28, Continuation<? super ReportManage$reportPlay$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$subEventName = str;
        this.$sceneName = str2;
        this.$pageName = str3;
        this.$prePageName = str4;
        this.$chapSessionId = str5;
        this.$bookId = str6;
        this.$chapterId = str7;
        this.$chapterPosition = i2;
        this.$playDuration = j;
        this.$isFree = i3;
        this.$chapterDuration = j2;
        this.$videoId = str8;
        this.$type = str9;
        this.$process = i4;
        this.$shelfId = i5;
        this.$videoType = i6;
        this.$tBookId = str10;
        this.$videoRank = i7;
        this.$videoLevel = i8;
        this.$preVideoId = str11;
        this.$playTraceId = str12;
        this.$isLoopAutoPlay = num;
        this.$volume = str13;
        this.$playSpeed = str14;
        this.$videoClarity = str15;
        this.$defaultClarity = str16;
        this.$realClarity = str17;
        this.$subtitlesCountry = str18;
        this.$isInteractStory = z;
        this.$reportInfo = str19;
        this.$gifUrl = str20;
        this.$picUrl = str21;
        this.$playStatus = i9;
        this.$algorithmAdProperties = map;
        this.$adPositionId = i10;
        this.$recallLevel = str22;
        this.$rankLevel = str23;
        this.$isManual = num2;
        this.$clipId = str24;
        this.$clipTotalDuration = j3;
        this.$clipNum = num3;
        this.$jump = str25;
        this.$target = str26;
        this.$referrerStoryId = str27;
        this.$isPreviewPlay = i11;
        this.$cornerMarkId = num4;
        this.$curDuration = l;
        this.$screenOrientation = i12;
        this.$hallDataId = i13;
        this.$subPageId = i14;
        this.$sonTabId = str28;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportPlay$1(this.this$0, this.$subEventName, this.$sceneName, this.$pageName, this.$prePageName, this.$chapSessionId, this.$bookId, this.$chapterId, this.$chapterPosition, this.$playDuration, this.$isFree, this.$chapterDuration, this.$videoId, this.$type, this.$process, this.$shelfId, this.$videoType, this.$tBookId, this.$videoRank, this.$videoLevel, this.$preVideoId, this.$playTraceId, this.$isLoopAutoPlay, this.$volume, this.$playSpeed, this.$videoClarity, this.$defaultClarity, this.$realClarity, this.$subtitlesCountry, this.$isInteractStory, this.$reportInfo, this.$gifUrl, this.$picUrl, this.$playStatus, this.$algorithmAdProperties, this.$adPositionId, this.$recallLevel, this.$rankLevel, this.$isManual, this.$clipId, this.$clipTotalDuration, this.$clipNum, this.$jump, this.$target, this.$referrerStoryId, this.$isPreviewPlay, this.$cornerMarkId, this.$curDuration, this.$screenOrientation, this.$hallDataId, this.$subPageId, this.$sonTabId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportPlay$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$sceneName;
        String str2 = this.$pageName;
        String str3 = this.$prePageName;
        String str4 = this.$chapSessionId;
        String str5 = this.$bookId;
        String str6 = this.$chapterId;
        int i2 = this.$chapterPosition;
        long j = this.$playDuration;
        int i3 = this.$isFree;
        long j2 = this.$chapterDuration;
        String str7 = this.$videoId;
        String str8 = this.$type;
        int i4 = this.$process;
        int i5 = this.$shelfId;
        int i6 = this.$videoType;
        String str9 = this.$tBookId;
        int i7 = this.$videoRank;
        int i8 = this.$videoLevel;
        String str10 = this.$preVideoId;
        String str11 = this.$playTraceId;
        Integer num = this.$isLoopAutoPlay;
        String str12 = this.$volume;
        String str13 = this.$playSpeed;
        String str14 = this.$videoClarity;
        String str15 = this.$defaultClarity;
        String str16 = this.$realClarity;
        String str17 = this.$subtitlesCountry;
        boolean z = this.$isInteractStory;
        String str18 = this.$reportInfo;
        String str19 = this.$gifUrl;
        String str20 = this.$picUrl;
        int i9 = this.$playStatus;
        String str21 = this.$subEventName;
        Map<String, Object> map = this.$algorithmAdProperties;
        int i10 = this.$adPositionId;
        String str22 = this.$recallLevel;
        String str23 = this.$rankLevel;
        Integer num2 = this.$isManual;
        String str24 = this.$clipId;
        long j3 = this.$clipTotalDuration;
        Integer num3 = this.$clipNum;
        String str25 = this.$jump;
        String str26 = this.$target;
        String str27 = this.$referrerStoryId;
        int i11 = this.$isPreviewPlay;
        Integer num4 = this.$cornerMarkId;
        Long l = this.$curDuration;
        int i12 = this.$screenOrientation;
        int i13 = this.$hallDataId;
        int i14 = this.$subPageId;
        String str28 = this.$sonTabId;
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_pre_page_name", str3);
        linkedHashMap.put("session_id", str4);
        linkedHashMap.put("_story_id", str5);
        linkedHashMap.put("_chap_id", str6);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("_event_duration", Boxing.boxLong(j));
        linkedHashMap.put("is_free", Boxing.boxInt(i3));
        linkedHashMap.put("chap_total_duration", Boxing.boxLong(j2));
        linkedHashMap.put("video_id", str7);
        linkedHashMap.put("type", str8);
        if (i4 > 100) {
            i4 = 100;
        }
        linkedHashMap.put("process", Boxing.boxInt(i4));
        linkedHashMap.put("shelf_id", Boxing.boxInt(i5));
        linkedHashMap.put("video_type", Boxing.boxInt(i6));
        linkedHashMap.put("t_book_id", str9);
        linkedHashMap.put("video_rank", Boxing.boxInt(i7));
        linkedHashMap.put("video_level", Boxing.boxInt(i8));
        linkedHashMap.put("pre_video_id", str10);
        linkedHashMap.put("play_trace_id", str11);
        linkedHashMap.put("is_loop_autoplay", num);
        linkedHashMap.put("volume_set", str12);
        linkedHashMap.put("play_speed", str13);
        linkedHashMap.put("video_clarity", str14);
        linkedHashMap.put("default_clarity", str15);
        linkedHashMap.put("real_clarity", str16);
        linkedHashMap.put("subtitles_id", str17);
        linkedHashMap.put("player_engine", AppConfig.INSTANCE.getPlayerEngine());
        linkedHashMap.put("is_interactive_story", Boxing.boxInt(z ? 1 : 0));
        LinkedHashMap linkedHashMapA = rd8.a(str18);
        Object obj2 = linkedHashMapA;
        if (linkedHashMapA == null) {
            obj2 = str18;
        }
        linkedHashMap.put("report_info", obj2);
        linkedHashMap.put(CampaignEx.JSON_KEY_GIF_URL, str19);
        linkedHashMap.put("pic_url", str20);
        linkedHashMap.put("playStatus", Boxing.boxInt(i9));
        if (Intrinsics.b(str21, "play_start")) {
            linkedHashMap.putAll(map);
        }
        if (i10 > -3) {
            linkedHashMap.put("ad_play_position", Boxing.boxInt(i10));
        }
        if (str22 != null) {
            linkedHashMap.put("recall_level", str22);
        }
        if (str23 != null) {
            linkedHashMap.put("rank_level", str23);
        }
        if (num2 != null) {
            linkedHashMap.put("is_manual", num2);
        }
        if (z) {
            linkedHashMap.put("clip_id", str24);
            linkedHashMap.put("clip_total_duration", Boxing.boxLong(j3));
            linkedHashMap.put("clip_num", num3);
            linkedHashMap.put("jump", str25);
            linkedHashMap.put("target", str26);
        }
        if (str27 != null && str27.length() != 0) {
            linkedHashMap.put("referrer_story_id", str27);
        }
        linkedHashMap.put("is_preview_play", Boxing.boxInt(i11));
        linkedHashMap.put("cornermark_id", Boxing.boxInt(num4 != null ? num4.intValue() : 0));
        linkedHashMap.put(RequestParameters.POSITION, l);
        if (Intrinsics.b(str21, "play_end") || Intrinsics.b(str21, "play_start")) {
            linkedHashMap.put("is_vip", Boxing.boxInt(xxa.a.I()));
        }
        linkedHashMap.put("screen_play_type", Boxing.boxInt(i12));
        if (i13 > -1) {
            linkedHashMap.put("hall_id", Boxing.boxInt(i13));
        }
        if (i14 > -1) {
            linkedHashMap.put("sub_page_id", Boxing.boxInt(i14));
        }
        if (str28 != null && str28.length() != 0) {
            linkedHashMap.put("son_tab_id", str28);
        }
        this.this$0.I("m_play_event", this.$subEventName, linkedHashMap);
        return Unit.a;
    }
}
