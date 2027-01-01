package com.newleaf.app.android.victor.ad.backup;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import defpackage.zb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0001wBÿ\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010(J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010(J\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010(J\u0010\u00100\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0012\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b3\u0010(J\u0010\u00104\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b4\u0010&J\u0012\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b5\u0010(J\u0010\u00106\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0012\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b:\u0010(J\u0012\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b=\u0010&J\u0010\u0010>\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b>\u0010&J\u0012\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b?\u0010(J\u0010\u0010@\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b@\u0010(J\u0010\u0010A\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bA\u0010(J\u0010\u0010B\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bB\u0010(J\u0010\u0010C\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bC\u0010(J\u0010\u0010D\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bD\u0010(J\u0010\u0010E\u001a\u00020 HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bG\u0010&J¼\u0002\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bJ\u0010(J\u0010\u0010K\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bK\u0010&J\u001a\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010LHÖ\u0003¢\u0006\u0004\bO\u0010PR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010Q\u001a\u0004\bR\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010S\u001a\u0004\bT\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010Q\u001a\u0004\bU\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010Q\u001a\u0004\bV\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010Q\u001a\u0004\bW\u0010(R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010S\u001a\u0004\bX\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010Q\u001a\u0004\bY\u0010(R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\b\f\u0010&\"\u0004\bZ\u0010[R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\\\u001a\u0004\b]\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010Q\u001a\u0004\b^\u0010(R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010S\u001a\u0004\b_\u0010&R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010Q\u001a\u0004\b`\u0010(R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010S\u001a\u0004\ba\u0010&R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010b\u001a\u0004\bc\u00108R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010S\u001a\u0004\bd\u0010&R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010Q\u001a\u0004\be\u0010(R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010f\u001a\u0004\bg\u0010<\"\u0004\bh\u0010iR\"\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010S\u001a\u0004\bj\u0010&\"\u0004\bk\u0010[R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010S\u001a\u0004\b'\u0010&\"\u0004\bl\u0010[R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010Q\u001a\u0004\bm\u0010(R\u0017\u0010\u001b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010Q\u001a\u0004\bn\u0010(R\u0017\u0010\u001c\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010Q\u001a\u0004\bo\u0010(R\u0017\u0010\u001d\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010Q\u001a\u0004\bp\u0010(R\u0017\u0010\u001e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010Q\u001a\u0004\bq\u0010(R\u0017\u0010\u001f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010Q\u001a\u0004\br\u0010(R\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010s\u001a\u0004\bt\u0010FR\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010S\u001a\u0004\bu\u0010&¨\u0006x"}, d2 = {"Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lcom/google/android/gms/ads/rewarded/RewardItem;", "", "t_book_id", "", "count_down", "book_title", "book_pic", "special_desc", "book_type", "book_id", "is_collect", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "start_play", "chapter_id", "duration", "play_info", "screen_mode", "", "tag", "collect_count", "report", "ad_type", "ad_content_type", "type", "ad_id", "title", "content", "landing_page", "video_pic", "play_url", "", "expired_at", "jump_type", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;ILjava/lang/String;ILjava/util/List;ILjava/lang/String;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "getAmount", "()I", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component10", "component11", "component12", "component13", "component14", "()Ljava/util/List;", "component15", "component16", "component17", "()Ljava/lang/Integer;", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "()J", "component27", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;ILjava/lang/String;ILjava/util/List;ILjava/lang/String;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getT_book_id", "I", "getCount_down", "getBook_title", "getBook_pic", "getSpecial_desc", "getBook_type", "getBook_id", "set_collect", "(I)V", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "getChapter_id", "getDuration", "getPlay_info", "getScreen_mode", "Ljava/util/List;", "getTag", "getCollect_count", "getReport", "Ljava/lang/Integer;", "getAd_type", "setAd_type", "(Ljava/lang/Integer;)V", "getAd_content_type", "setAd_content_type", "setType", "getAd_id", "getTitle", "getContent", "getLanding_page", "getVideo_pic", "getPlay_url", "J", "getExpired_at", "getJump_type", "Companion", "zb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdBackupBean extends BaseBean implements RewardItem {

    @NotNull
    public static final zb Companion = new zb();
    public static final int TYPE_BACKUP = 1;
    public static final int TYPE_MAPLE = 2;
    private int ad_content_type;

    @Nullable
    private final String ad_id;

    @Nullable
    private Integer ad_type;

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;

    @Nullable
    private final String chapter_id;
    private final int collect_count;

    @NotNull
    private final String content;
    private final int count_down;
    private final int duration;
    private final long expired_at;
    private int is_collect;
    private final int jump_type;

    @NotNull
    private final String landing_page;

    @Nullable
    private final String play_info;

    @NotNull
    private final String play_url;

    @Nullable
    private final String report;
    private final int screen_mode;

    @Nullable
    private final String special_desc;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final List<String> tag;

    @NotNull
    private final String title;
    private int type;

    @NotNull
    private final String video_pic;

    public AdBackupBean(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i3, @Nullable String str5, int i4, @Nullable StartPlay startPlay, @Nullable String str6, int i5, @Nullable String str7, int i6, @Nullable List<String> list, int i7, @Nullable String str8, @Nullable Integer num, int i8, int i9, @Nullable String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, long j, int i10) {
        do3.r(str10, str11, str12, str13, str14);
        this.t_book_id = str;
        this.count_down = i2;
        this.book_title = str2;
        this.book_pic = str3;
        this.special_desc = str4;
        this.book_type = i3;
        this.book_id = str5;
        this.is_collect = i4;
        this.start_play = startPlay;
        this.chapter_id = str6;
        this.duration = i5;
        this.play_info = str7;
        this.screen_mode = i6;
        this.tag = list;
        this.collect_count = i7;
        this.report = str8;
        this.ad_type = num;
        this.ad_content_type = i8;
        this.type = i9;
        this.ad_id = str9;
        this.title = str10;
        this.content = str11;
        this.landing_page = str12;
        this.video_pic = str13;
        this.play_url = str14;
        this.expired_at = j;
        this.jump_type = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdBackupBean copy$default(AdBackupBean adBackupBean, String str, int i2, String str2, String str3, String str4, int i3, String str5, int i4, StartPlay startPlay, String str6, int i5, String str7, int i6, List list, int i7, String str8, Integer num, int i8, int i9, String str9, String str10, String str11, String str12, String str13, String str14, long j, int i10, int i11, Object obj) {
        int i12;
        long j2;
        String str15 = (i11 & 1) != 0 ? adBackupBean.t_book_id : str;
        int i13 = (i11 & 2) != 0 ? adBackupBean.count_down : i2;
        String str16 = (i11 & 4) != 0 ? adBackupBean.book_title : str2;
        String str17 = (i11 & 8) != 0 ? adBackupBean.book_pic : str3;
        String str18 = (i11 & 16) != 0 ? adBackupBean.special_desc : str4;
        int i14 = (i11 & 32) != 0 ? adBackupBean.book_type : i3;
        String str19 = (i11 & 64) != 0 ? adBackupBean.book_id : str5;
        int i15 = (i11 & 128) != 0 ? adBackupBean.is_collect : i4;
        StartPlay startPlay2 = (i11 & 256) != 0 ? adBackupBean.start_play : startPlay;
        String str20 = (i11 & 512) != 0 ? adBackupBean.chapter_id : str6;
        int i16 = (i11 & 1024) != 0 ? adBackupBean.duration : i5;
        String str21 = (i11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? adBackupBean.play_info : str7;
        int i17 = (i11 & 4096) != 0 ? adBackupBean.screen_mode : i6;
        List list2 = (i11 & 8192) != 0 ? adBackupBean.tag : list;
        String str22 = str15;
        int i18 = (i11 & 16384) != 0 ? adBackupBean.collect_count : i7;
        String str23 = (i11 & 32768) != 0 ? adBackupBean.report : str8;
        Integer num2 = (i11 & 65536) != 0 ? adBackupBean.ad_type : num;
        int i19 = (i11 & 131072) != 0 ? adBackupBean.ad_content_type : i8;
        int i20 = (i11 & 262144) != 0 ? adBackupBean.type : i9;
        String str24 = (i11 & 524288) != 0 ? adBackupBean.ad_id : str9;
        String str25 = (i11 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? adBackupBean.title : str10;
        String str26 = (i11 & 2097152) != 0 ? adBackupBean.content : str11;
        String str27 = (i11 & 4194304) != 0 ? adBackupBean.landing_page : str12;
        String str28 = (i11 & 8388608) != 0 ? adBackupBean.video_pic : str13;
        String str29 = (i11 & 16777216) != 0 ? adBackupBean.play_url : str14;
        int i21 = i18;
        long j3 = (i11 & 33554432) != 0 ? adBackupBean.expired_at : j;
        if ((i11 & 67108864) != 0) {
            j2 = j3;
            i12 = adBackupBean.jump_type;
        } else {
            i12 = i10;
            j2 = j3;
        }
        return adBackupBean.copy(str22, i13, str16, str17, str18, i14, str19, i15, startPlay2, str20, i16, str21, i17, list2, i21, str23, num2, i19, i20, str24, str25, str26, str27, str28, str29, j2, i12);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPlay_info() {
        return this.play_info;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Nullable
    public final List<String> component14() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCollect_count() {
        return this.collect_count;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getAd_type() {
        return this.ad_type;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getAd_content_type() {
        return this.ad_content_type;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAd_id() {
        return this.ad_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getLanding_page() {
        return this.landing_page;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getVideo_pic() {
        return this.video_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPlay_url() {
        return this.play_url;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final long getExpired_at() {
        return this.expired_at;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getJump_type() {
        return this.jump_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final AdBackupBean copy(@Nullable String t_book_id, int count_down, @Nullable String book_title, @Nullable String book_pic, @Nullable String special_desc, int book_type, @Nullable String book_id, int is_collect, @Nullable StartPlay start_play, @Nullable String chapter_id, int duration, @Nullable String play_info, int screen_mode, @Nullable List<String> tag, int collect_count, @Nullable String report, @Nullable Integer ad_type, int ad_content_type, int type, @Nullable String ad_id, @NotNull String title, @NotNull String content, @NotNull String landing_page, @NotNull String video_pic, @NotNull String play_url, long expired_at, int jump_type) {
        title.getClass();
        content.getClass();
        landing_page.getClass();
        video_pic.getClass();
        play_url.getClass();
        return new AdBackupBean(t_book_id, count_down, book_title, book_pic, special_desc, book_type, book_id, is_collect, start_play, chapter_id, duration, play_info, screen_mode, tag, collect_count, report, ad_type, ad_content_type, type, ad_id, title, content, landing_page, video_pic, play_url, expired_at, jump_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdBackupBean)) {
            return false;
        }
        AdBackupBean adBackupBean = (AdBackupBean) other;
        return Intrinsics.b(this.t_book_id, adBackupBean.t_book_id) && this.count_down == adBackupBean.count_down && Intrinsics.b(this.book_title, adBackupBean.book_title) && Intrinsics.b(this.book_pic, adBackupBean.book_pic) && Intrinsics.b(this.special_desc, adBackupBean.special_desc) && this.book_type == adBackupBean.book_type && Intrinsics.b(this.book_id, adBackupBean.book_id) && this.is_collect == adBackupBean.is_collect && Intrinsics.b(this.start_play, adBackupBean.start_play) && Intrinsics.b(this.chapter_id, adBackupBean.chapter_id) && this.duration == adBackupBean.duration && Intrinsics.b(this.play_info, adBackupBean.play_info) && this.screen_mode == adBackupBean.screen_mode && Intrinsics.b(this.tag, adBackupBean.tag) && this.collect_count == adBackupBean.collect_count && Intrinsics.b(this.report, adBackupBean.report) && Intrinsics.b(this.ad_type, adBackupBean.ad_type) && this.ad_content_type == adBackupBean.ad_content_type && this.type == adBackupBean.type && Intrinsics.b(this.ad_id, adBackupBean.ad_id) && Intrinsics.b(this.title, adBackupBean.title) && Intrinsics.b(this.content, adBackupBean.content) && Intrinsics.b(this.landing_page, adBackupBean.landing_page) && Intrinsics.b(this.video_pic, adBackupBean.video_pic) && Intrinsics.b(this.play_url, adBackupBean.play_url) && this.expired_at == adBackupBean.expired_at && this.jump_type == adBackupBean.jump_type;
    }

    public final int getAd_content_type() {
        return this.ad_content_type;
    }

    @Nullable
    public final String getAd_id() {
        return this.ad_id;
    }

    @Nullable
    public final Integer getAd_type() {
        return this.ad_type;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public int getAmount() {
        return 0;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int getCollect_count() {
        return this.collect_count;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final long getExpired_at() {
        return this.expired_at;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @NotNull
    public final String getLanding_page() {
        return this.landing_page;
    }

    @Nullable
    public final String getPlay_info() {
        return this.play_info;
    }

    @NotNull
    public final String getPlay_url() {
        return this.play_url;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Nullable
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public int hashCode() {
        String str = this.t_book_id;
        int iD = ij6.d(this.count_down, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.book_title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.special_desc;
        int iD2 = ij6.d(this.book_type, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.book_id;
        int iD3 = ij6.d(this.is_collect, (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        int iHashCode3 = (iD3 + (startPlay == null ? 0 : startPlay.hashCode())) * 31;
        String str6 = this.chapter_id;
        int iD4 = ij6.d(this.duration, (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.play_info;
        int iD5 = ij6.d(this.screen_mode, (iD4 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        List<String> list = this.tag;
        int iD6 = ij6.d(this.collect_count, (iD5 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str8 = this.report;
        int iHashCode4 = (iD6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.ad_type;
        int iD7 = ij6.d(this.type, ij6.d(this.ad_content_type, (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
        String str9 = this.ad_id;
        return Integer.hashCode(this.jump_type) + y02.c(y02.d(y02.d(y02.d(y02.d(y02.d((iD7 + (str9 != null ? str9.hashCode() : 0)) * 31, 31, this.title), 31, this.content), 31, this.landing_page), 31, this.video_pic), 31, this.play_url), 31, this.expired_at);
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final void setAd_content_type(int i2) {
        this.ad_content_type = i2;
    }

    public final void setAd_type(@Nullable Integer num) {
        this.ad_type = num;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @NotNull
    public String toString() {
        String str = this.t_book_id;
        int i2 = this.count_down;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        String str4 = this.special_desc;
        int i3 = this.book_type;
        String str5 = this.book_id;
        int i4 = this.is_collect;
        StartPlay startPlay = this.start_play;
        String str6 = this.chapter_id;
        int i5 = this.duration;
        String str7 = this.play_info;
        int i6 = this.screen_mode;
        List<String> list = this.tag;
        int i7 = this.collect_count;
        String str8 = this.report;
        Integer num = this.ad_type;
        int i8 = this.ad_content_type;
        int i9 = this.type;
        String str9 = this.ad_id;
        String str10 = this.title;
        String str11 = this.content;
        String str12 = this.landing_page;
        String str13 = this.video_pic;
        String str14 = this.play_url;
        long j = this.expired_at;
        int i10 = this.jump_type;
        StringBuilder sbL = v10.l(i2, "AdBackupBean(t_book_id=", str, ", count_down=", ", book_title=");
        dv9.x(sbL, str2, ", book_pic=", str3, ", special_desc=");
        yz0.l(i3, str4, ", book_type=", ", book_id=", sbL);
        yz0.l(i4, str5, ", is_collect=", ", start_play=", sbL);
        sbL.append(startPlay);
        sbL.append(", chapter_id=");
        sbL.append(str6);
        sbL.append(", duration=");
        y02.p(i5, ", play_info=", str7, ", screen_mode=", sbL);
        sbL.append(i6);
        sbL.append(", tag=");
        sbL.append(list);
        sbL.append(", collect_count=");
        y02.p(i7, ", report=", str8, ", ad_type=", sbL);
        sbL.append(num);
        sbL.append(", ad_content_type=");
        sbL.append(i8);
        sbL.append(", type=");
        y02.p(i9, ", ad_id=", str9, ", title=", sbL);
        dv9.x(sbL, str10, ", content=", str11, ", landing_page=");
        dv9.x(sbL, str12, ", video_pic=", str13, ", play_url=");
        qub.y(sbL, str14, ", expired_at=", j);
        return v10.i(sbL, ", jump_type=", i10, ")");
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    @NotNull
    /* JADX INFO: renamed from: getType, reason: collision with other method in class */
    public String mo484getType() {
        return "pocket";
    }

    public /* synthetic */ AdBackupBean(String str, int i2, String str2, String str3, String str4, int i3, String str5, int i4, StartPlay startPlay, String str6, int i5, String str7, int i6, List list, int i7, String str8, Integer num, int i8, int i9, String str9, String str10, String str11, String str12, String str13, String str14, long j, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, str3, str4, i3, str5, i4, startPlay, str6, i5, str7, i6, list, i7, str8, num, i8, (i11 & 262144) != 0 ? 1 : i9, str9, str10, str11, str12, str13, str14, j, i10);
    }
}
