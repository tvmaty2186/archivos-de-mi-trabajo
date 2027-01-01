package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001c\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b$\u0010%J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0007HÆ\u0003J\t\u0010W\u001a\u00020\tHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\t\u0010[\u001a\u00020\tHÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010_\u001a\u00020\tHÆ\u0003J\u0011\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010FJ\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u001cHÆ\u0003J\u0011\u0010g\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014HÆ\u0003J\t\u0010h\u001a\u00020\u001cHÆ\u0003J\t\u0010i\u001a\u00020\tHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¶\u0002\u0010m\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010nJ\u0014\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010rHÖ\u0083\u0004J\n\u0010s\u001a\u00020\tHÖ\u0081\u0004J\n\u0010t\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010-\"\u0004\b2\u00103R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010-\"\u0004\b6\u00103R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010-\"\u0004\b;\u00103R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010'R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010'R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\b\u0019\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010'R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010=R\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bN\u0010JR\u0016\u0010 \u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010'R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010'R\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010'¨\u0006u"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_pic", "book_title", "preLoad", "Lcom/newleaf/app/android/victor/player/bean/PreLoadBean;", "book_type", "", "share_text", "special_desc", NotificationCompat.CATEGORY_STATUS, "read_count", "t_book_id", "screen_mode", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "is_collect", "tag", "", "book_mark", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "recallLevel", "rankLevel", "isManual", "report", "startSeekPosition", "", "tag_list", "Lcom/newleaf/app/android/victor/player/bean/TagRecommendBean;", "score", "earnRewardTag", "earnRewardTagIcon", "earnRewardText", "earnRewardHighLight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/PreLoadBean;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;ILjava/util/List;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/util/List;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBook_id", "()Ljava/lang/String;", "getBook_pic", "getBook_title", "getPreLoad", "()Lcom/newleaf/app/android/victor/player/bean/PreLoadBean;", "getBook_type", "()I", "getShare_text", "getSpecial_desc", "getStatus", "getRead_count", "setRead_count", "(I)V", "getT_book_id", "getScreen_mode", "setScreen_mode", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "set_collect", "getTag", "()Ljava/util/List;", "setTag", "(Ljava/util/List;)V", "getBook_mark", "()Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "setBook_mark", "(Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;)V", "getRecallLevel", "getRankLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReport", "getStartSeekPosition", "()J", "setStartSeekPosition", "(J)V", "getTag_list", "getScore", "getEarnRewardTag", "getEarnRewardTagIcon", "getEarnRewardText", "getEarnRewardHighLight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/PreLoadBean;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;ILjava/util/List;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/util/List;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendBook extends BaseBean {

    @NotNull
    private final String book_id;

    @Nullable
    private BookMarkInfo book_mark;

    @NotNull
    private final String book_pic;

    @NotNull
    private final String book_title;
    private final int book_type;

    @SerializedName("earnReward_highLight")
    @Nullable
    private final String earnRewardHighLight;

    @SerializedName("earnReward_tag")
    private final int earnRewardTag;

    @SerializedName("earnReward_tag_icon")
    @Nullable
    private final String earnRewardTagIcon;

    @SerializedName("earnReward_text")
    @Nullable
    private final String earnRewardText;

    @SerializedName("is_manual")
    @Nullable
    private final Integer isManual;
    private int is_collect;

    @NotNull
    private final PreLoadBean preLoad;

    @SerializedName("rank_level")
    @Nullable
    private final String rankLevel;
    private int read_count;

    @SerializedName("recall_level")
    @Nullable
    private final String recallLevel;

    @Nullable
    private final String report;
    private final long score;
    private int screen_mode;

    @Nullable
    private final String share_text;

    @NotNull
    private final String special_desc;
    private long startSeekPosition;

    @Nullable
    private StartPlay start_play;
    private final int status;

    @NotNull
    private final String t_book_id;

    @Nullable
    private List<String> tag;

    @Nullable
    private final List<TagRecommendBean> tag_list;

    public /* synthetic */ RecommendBook(String str, String str2, String str3, PreLoadBean preLoadBean, int i2, String str4, String str5, int i3, int i4, String str6, int i5, StartPlay startPlay, int i6, List list, BookMarkInfo bookMarkInfo, String str7, String str8, Integer num, String str9, long j, List list2, long j2, int i7, String str10, String str11, String str12, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i8 & 4) != 0 ? "" : str3, preLoadBean, (i8 & 16) != 0 ? 1 : i2, (i8 & 32) != 0 ? null : str4, (i8 & 64) != 0 ? "" : str5, (i8 & 128) != 0 ? 0 : i3, (i8 & 256) != 0 ? 0 : i4, (i8 & 512) != 0 ? "" : str6, (i8 & 1024) != 0 ? 0 : i5, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : startPlay, (i8 & 4096) != 0 ? 0 : i6, (i8 & 8192) != 0 ? null : list, (i8 & 16384) != 0 ? null : bookMarkInfo, (32768 & i8) != 0 ? null : str7, (65536 & i8) != 0 ? null : str8, (131072 & i8) != 0 ? null : num, (262144 & i8) != 0 ? "" : str9, (524288 & i8) != 0 ? 0L : j, (1048576 & i8) != 0 ? null : list2, (2097152 & i8) != 0 ? 0L : j2, (4194304 & i8) != 0 ? 0 : i7, (8388608 & i8) != 0 ? null : str10, (16777216 & i8) != 0 ? null : str11, (i8 & 33554432) != 0 ? null : str12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendBook copy$default(RecommendBook recommendBook, String str, String str2, String str3, PreLoadBean preLoadBean, int i2, String str4, String str5, int i3, int i4, String str6, int i5, StartPlay startPlay, int i6, List list, BookMarkInfo bookMarkInfo, String str7, String str8, Integer num, String str9, long j, List list2, long j2, int i7, String str10, String str11, String str12, int i8, Object obj) {
        String str13;
        String str14;
        String str15 = (i8 & 1) != 0 ? recommendBook.book_id : str;
        String str16 = (i8 & 2) != 0 ? recommendBook.book_pic : str2;
        String str17 = (i8 & 4) != 0 ? recommendBook.book_title : str3;
        PreLoadBean preLoadBean2 = (i8 & 8) != 0 ? recommendBook.preLoad : preLoadBean;
        int i9 = (i8 & 16) != 0 ? recommendBook.book_type : i2;
        String str18 = (i8 & 32) != 0 ? recommendBook.share_text : str4;
        String str19 = (i8 & 64) != 0 ? recommendBook.special_desc : str5;
        int i10 = (i8 & 128) != 0 ? recommendBook.status : i3;
        int i11 = (i8 & 256) != 0 ? recommendBook.read_count : i4;
        String str20 = (i8 & 512) != 0 ? recommendBook.t_book_id : str6;
        int i12 = (i8 & 1024) != 0 ? recommendBook.screen_mode : i5;
        StartPlay startPlay2 = (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? recommendBook.start_play : startPlay;
        int i13 = (i8 & 4096) != 0 ? recommendBook.is_collect : i6;
        List list3 = (i8 & 8192) != 0 ? recommendBook.tag : list;
        String str21 = str15;
        BookMarkInfo bookMarkInfo2 = (i8 & 16384) != 0 ? recommendBook.book_mark : bookMarkInfo;
        String str22 = (i8 & 32768) != 0 ? recommendBook.recallLevel : str7;
        String str23 = (i8 & 65536) != 0 ? recommendBook.rankLevel : str8;
        Integer num2 = (i8 & 131072) != 0 ? recommendBook.isManual : num;
        String str24 = (i8 & 262144) != 0 ? recommendBook.report : str9;
        BookMarkInfo bookMarkInfo3 = bookMarkInfo2;
        long j3 = (i8 & 524288) != 0 ? recommendBook.startSeekPosition : j;
        List list4 = (i8 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? recommendBook.tag_list : list2;
        long j4 = (i8 & 2097152) != 0 ? recommendBook.score : j2;
        int i14 = (i8 & 4194304) != 0 ? recommendBook.earnRewardTag : i7;
        String str25 = (i8 & 8388608) != 0 ? recommendBook.earnRewardTagIcon : str10;
        int i15 = i14;
        String str26 = (i8 & 16777216) != 0 ? recommendBook.earnRewardText : str11;
        if ((i8 & 33554432) != 0) {
            str14 = str26;
            str13 = recommendBook.earnRewardHighLight;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return recommendBook.copy(str21, str16, str17, preLoadBean2, i9, str18, str19, i10, i11, str20, i12, startPlay2, i13, list3, bookMarkInfo3, str22, str23, num2, str24, j3, list4, j4, i15, str25, str14, str13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    @Nullable
    public final List<String> component14() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final BookMarkInfo getBook_mark() {
        return this.book_mark;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRecallLevel() {
        return this.recallLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRankLevel() {
        return this.rankLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getIsManual() {
        return this.isManual;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final long getStartSeekPosition() {
        return this.startSeekPosition;
    }

    @Nullable
    public final List<TagRecommendBean> component21() {
        return this.tag_list;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getEarnRewardTag() {
        return this.earnRewardTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getEarnRewardTagIcon() {
        return this.earnRewardTagIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getEarnRewardText() {
        return this.earnRewardText;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getEarnRewardHighLight() {
        return this.earnRewardHighLight;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PreLoadBean getPreLoad() {
        return this.preLoad;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShare_text() {
        return this.share_text;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getRead_count() {
        return this.read_count;
    }

    @NotNull
    public final RecommendBook copy(@NotNull String book_id, @NotNull String book_pic, @NotNull String book_title, @NotNull PreLoadBean preLoad, int book_type, @Nullable String share_text, @NotNull String special_desc, int status, int read_count, @NotNull String t_book_id, int screen_mode, @Nullable StartPlay start_play, int is_collect, @Nullable List<String> tag, @Nullable BookMarkInfo book_mark, @Nullable String recallLevel, @Nullable String rankLevel, @Nullable Integer isManual, @Nullable String report, long startSeekPosition, @Nullable List<TagRecommendBean> tag_list, long score, int earnRewardTag, @Nullable String earnRewardTagIcon, @Nullable String earnRewardText, @Nullable String earnRewardHighLight) {
        book_id.getClass();
        book_pic.getClass();
        book_title.getClass();
        preLoad.getClass();
        special_desc.getClass();
        t_book_id.getClass();
        return new RecommendBook(book_id, book_pic, book_title, preLoad, book_type, share_text, special_desc, status, read_count, t_book_id, screen_mode, start_play, is_collect, tag, book_mark, recallLevel, rankLevel, isManual, report, startSeekPosition, tag_list, score, earnRewardTag, earnRewardTagIcon, earnRewardText, earnRewardHighLight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendBook)) {
            return false;
        }
        RecommendBook recommendBook = (RecommendBook) other;
        return Intrinsics.b(this.book_id, recommendBook.book_id) && Intrinsics.b(this.book_pic, recommendBook.book_pic) && Intrinsics.b(this.book_title, recommendBook.book_title) && Intrinsics.b(this.preLoad, recommendBook.preLoad) && this.book_type == recommendBook.book_type && Intrinsics.b(this.share_text, recommendBook.share_text) && Intrinsics.b(this.special_desc, recommendBook.special_desc) && this.status == recommendBook.status && this.read_count == recommendBook.read_count && Intrinsics.b(this.t_book_id, recommendBook.t_book_id) && this.screen_mode == recommendBook.screen_mode && Intrinsics.b(this.start_play, recommendBook.start_play) && this.is_collect == recommendBook.is_collect && Intrinsics.b(this.tag, recommendBook.tag) && Intrinsics.b(this.book_mark, recommendBook.book_mark) && Intrinsics.b(this.recallLevel, recommendBook.recallLevel) && Intrinsics.b(this.rankLevel, recommendBook.rankLevel) && Intrinsics.b(this.isManual, recommendBook.isManual) && Intrinsics.b(this.report, recommendBook.report) && this.startSeekPosition == recommendBook.startSeekPosition && Intrinsics.b(this.tag_list, recommendBook.tag_list) && this.score == recommendBook.score && this.earnRewardTag == recommendBook.earnRewardTag && Intrinsics.b(this.earnRewardTagIcon, recommendBook.earnRewardTagIcon) && Intrinsics.b(this.earnRewardText, recommendBook.earnRewardText) && Intrinsics.b(this.earnRewardHighLight, recommendBook.earnRewardHighLight);
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final BookMarkInfo getBook_mark() {
        return this.book_mark;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getEarnRewardHighLight() {
        return this.earnRewardHighLight;
    }

    public final int getEarnRewardTag() {
        return this.earnRewardTag;
    }

    @Nullable
    public final String getEarnRewardTagIcon() {
        return this.earnRewardTagIcon;
    }

    @Nullable
    public final String getEarnRewardText() {
        return this.earnRewardText;
    }

    @NotNull
    public final PreLoadBean getPreLoad() {
        return this.preLoad;
    }

    @Nullable
    public final String getRankLevel() {
        return this.rankLevel;
    }

    public final int getRead_count() {
        return this.read_count;
    }

    @Nullable
    public final String getRecallLevel() {
        return this.recallLevel;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    public final long getScore() {
        return this.score;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    @NotNull
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    public final long getStartSeekPosition() {
        return this.startSeekPosition;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    @Nullable
    public final List<TagRecommendBean> getTag_list() {
        return this.tag_list;
    }

    public int hashCode() {
        int iD = ij6.d(this.book_type, (this.preLoad.hashCode() + y02.d(y02.d(this.book_id.hashCode() * 31, 31, this.book_pic), 31, this.book_title)) * 31, 31);
        String str = this.share_text;
        int iD2 = ij6.d(this.screen_mode, y02.d(ij6.d(this.read_count, ij6.d(this.status, y02.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.special_desc), 31), 31), 31, this.t_book_id), 31);
        StartPlay startPlay = this.start_play;
        int iD3 = ij6.d(this.is_collect, (iD2 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31);
        List<String> list = this.tag;
        int iHashCode = (iD3 + (list == null ? 0 : list.hashCode())) * 31;
        BookMarkInfo bookMarkInfo = this.book_mark;
        int iHashCode2 = (iHashCode + (bookMarkInfo == null ? 0 : bookMarkInfo.hashCode())) * 31;
        String str2 = this.recallLevel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rankLevel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.isManual;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.report;
        int iC = y02.c((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.startSeekPosition);
        List<TagRecommendBean> list2 = this.tag_list;
        int iD4 = ij6.d(this.earnRewardTag, y02.c((iC + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.score), 31);
        String str5 = this.earnRewardTagIcon;
        int iHashCode6 = (iD4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.earnRewardText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.earnRewardHighLight;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    public final Integer isManual() {
        return this.isManual;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final void setBook_mark(@Nullable BookMarkInfo bookMarkInfo) {
        this.book_mark = bookMarkInfo;
    }

    public final void setRead_count(int i2) {
        this.read_count = i2;
    }

    public final void setScreen_mode(int i2) {
        this.screen_mode = i2;
    }

    public final void setStartSeekPosition(long j) {
        this.startSeekPosition = j;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void setTag(@Nullable List<String> list) {
        this.tag = list;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.book_pic;
        String str3 = this.book_title;
        PreLoadBean preLoadBean = this.preLoad;
        int i2 = this.book_type;
        String str4 = this.share_text;
        String str5 = this.special_desc;
        int i3 = this.status;
        int i4 = this.read_count;
        String str6 = this.t_book_id;
        int i5 = this.screen_mode;
        StartPlay startPlay = this.start_play;
        int i6 = this.is_collect;
        List<String> list = this.tag;
        BookMarkInfo bookMarkInfo = this.book_mark;
        String str7 = this.recallLevel;
        String str8 = this.rankLevel;
        Integer num = this.isManual;
        String str9 = this.report;
        long j = this.startSeekPosition;
        List<TagRecommendBean> list2 = this.tag_list;
        long j2 = this.score;
        int i7 = this.earnRewardTag;
        String str10 = this.earnRewardTagIcon;
        String str11 = this.earnRewardText;
        String str12 = this.earnRewardHighLight;
        StringBuilder sbO = dv9.o("RecommendBook(book_id=", str, ", book_pic=", str2, ", book_title=");
        sbO.append(str3);
        sbO.append(", preLoad=");
        sbO.append(preLoadBean);
        sbO.append(", book_type=");
        y02.p(i2, ", share_text=", str4, ", special_desc=", sbO);
        yz0.l(i3, str5, ", status=", ", read_count=", sbO);
        y02.p(i4, ", t_book_id=", str6, ", screen_mode=", sbO);
        sbO.append(i5);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", is_collect=");
        sbO.append(i6);
        sbO.append(", tag=");
        sbO.append(list);
        sbO.append(", book_mark=");
        sbO.append(bookMarkInfo);
        sbO.append(", recallLevel=");
        sbO.append(str7);
        sbO.append(", rankLevel=");
        sbO.append(str8);
        sbO.append(", isManual=");
        sbO.append(num);
        sbO.append(", report=");
        qub.y(sbO, str9, ", startSeekPosition=", j);
        sbO.append(", tag_list=");
        sbO.append(list2);
        sbO.append(", score=");
        yz0.r(sbO, j2, ", earnRewardTag=", i7);
        dv9.x(sbO, ", earnRewardTagIcon=", str10, ", earnRewardText=", str11);
        return ij6.q(sbO, ", earnRewardHighLight=", str12, ")");
    }

    public RecommendBook(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull PreLoadBean preLoadBean, int i2, @Nullable String str4, @NotNull String str5, int i3, int i4, @NotNull String str6, int i5, @Nullable StartPlay startPlay, int i6, @Nullable List<String> list, @Nullable BookMarkInfo bookMarkInfo, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable String str9, long j, @Nullable List<TagRecommendBean> list2, long j2, int i7, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        preLoadBean.getClass();
        str5.getClass();
        str6.getClass();
        this.book_id = str;
        this.book_pic = str2;
        this.book_title = str3;
        this.preLoad = preLoadBean;
        this.book_type = i2;
        this.share_text = str4;
        this.special_desc = str5;
        this.status = i3;
        this.read_count = i4;
        this.t_book_id = str6;
        this.screen_mode = i5;
        this.start_play = startPlay;
        this.is_collect = i6;
        this.tag = list;
        this.book_mark = bookMarkInfo;
        this.recallLevel = str7;
        this.rankLevel = str8;
        this.isManual = num;
        this.report = str9;
        this.startSeekPosition = j;
        this.tag_list = list2;
        this.score = j2;
        this.earnRewardTag = i7;
        this.earnRewardTagIcon = str10;
        this.earnRewardText = str11;
        this.earnRewardHighLight = str12;
    }
}
