package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001f\u0010 J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010Y\u001a\u00020\rHÆ\u0003J\t\u0010Z\u001a\u00020\rHÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019HÆ\u0003J\u0011\u0010d\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008f\u0002\u0010h\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010lHÖ\u0083\u0004J\n\u0010m\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010n\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010&\"\u0004\b0\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010$R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010&\"\u0004\bF\u0010(R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010&\"\u0004\bH\u0010(R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010&\"\u0004\bJ\u0010(R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010&R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010MR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010&R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010&¨\u0006o"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_type", "", "book_id", "", "t_book_id", "book_title", "url", "book_pic", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "online_count_down", "", "online_at", "set_remind", "get_coupon_status", "today_received_coupons", "preLoad", "Lcom/newleaf/app/android/victor/bean/Preload;", "activity_id", "activity_url", "version", "report", "book_theme", "", "themeList", "Lcom/newleaf/app/android/victor/bean/BannerTagInfo;", "vote_id", "actorId", "playlistId", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;JJIIILcom/newleaf/app/android/victor/bean/Preload;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBook_type", "()I", "setBook_type", "(I)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getT_book_id", "setT_book_id", "getBook_title", "setBook_title", "getUrl", "setUrl", "getBook_pic", "setBook_pic", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getOnline_count_down", "()J", "setOnline_count_down", "(J)V", "getOnline_at", "setOnline_at", "getSet_remind", "setSet_remind", "getGet_coupon_status", "setGet_coupon_status", "getToday_received_coupons", "setToday_received_coupons", "getPreLoad", "()Lcom/newleaf/app/android/victor/bean/Preload;", "setPreLoad", "(Lcom/newleaf/app/android/victor/bean/Preload;)V", "getActivity_id", "setActivity_id", "getActivity_url", "setActivity_url", "getVersion", "setVersion", "getReport", "getBook_theme", "()Ljava/util/List;", "getThemeList", "getVote_id", "getActorId", "getPlaylistId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BannerJumpParam extends BaseBean {

    @Nullable
    private String activity_id;

    @Nullable
    private String activity_url;

    @SerializedName("actor_id")
    @Nullable
    private final String actorId;

    @Nullable
    private String book_id;

    @Nullable
    private String book_pic;

    @Nullable
    private final List<String> book_theme;

    @NotNull
    private String book_title;
    private int book_type;
    private int get_coupon_status;
    private long online_at;
    private long online_count_down;

    @SerializedName("playlist_id")
    @Nullable
    private final String playlistId;

    @Nullable
    private Preload preLoad;

    @Nullable
    private final String report;
    private int set_remind;

    @Nullable
    private StartPlay start_play;

    @Nullable
    private String t_book_id;

    @SerializedName("theme_list")
    @Nullable
    private final List<BannerTagInfo> themeList;
    private int today_received_coupons;

    @SerializedName(alternate = {"h5_url"}, value = "url")
    @Nullable
    private String url;

    @Nullable
    private String version;

    @Nullable
    private final String vote_id;

    public /* synthetic */ BannerJumpParam(int i2, String str, String str2, String str3, String str4, String str5, StartPlay startPlay, long j, long j2, int i3, int i4, int i5, Preload preload, String str6, String str7, String str8, String str9, List list, List list2, String str10, String str11, String str12, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 1 : i2, (i6 & 2) != 0 ? "" : str, (i6 & 4) != 0 ? "" : str2, (i6 & 8) != 0 ? "" : str3, (i6 & 16) != 0 ? "" : str4, (i6 & 32) != 0 ? "" : str5, (i6 & 64) != 0 ? null : startPlay, (i6 & 128) != 0 ? 0L : j, (i6 & 256) == 0 ? j2 : 0L, (i6 & 512) != 0 ? 0 : i3, (i6 & 1024) != 0 ? 0 : i4, (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i5, (i6 & 4096) != 0 ? null : preload, str6, str7, str8, (65536 & i6) != 0 ? "" : str9, list, (262144 & i6) != 0 ? null : list2, (524288 & i6) != 0 ? null : str10, (1048576 & i6) != 0 ? null : str11, (i6 & 2097152) != 0 ? null : str12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BannerJumpParam copy$default(BannerJumpParam bannerJumpParam, int i2, String str, String str2, String str3, String str4, String str5, StartPlay startPlay, long j, long j2, int i3, int i4, int i5, Preload preload, String str6, String str7, String str8, String str9, List list, List list2, String str10, String str11, String str12, int i6, Object obj) {
        String str13;
        String str14;
        int i7 = (i6 & 1) != 0 ? bannerJumpParam.book_type : i2;
        String str15 = (i6 & 2) != 0 ? bannerJumpParam.book_id : str;
        String str16 = (i6 & 4) != 0 ? bannerJumpParam.t_book_id : str2;
        String str17 = (i6 & 8) != 0 ? bannerJumpParam.book_title : str3;
        String str18 = (i6 & 16) != 0 ? bannerJumpParam.url : str4;
        String str19 = (i6 & 32) != 0 ? bannerJumpParam.book_pic : str5;
        StartPlay startPlay2 = (i6 & 64) != 0 ? bannerJumpParam.start_play : startPlay;
        long j3 = (i6 & 128) != 0 ? bannerJumpParam.online_count_down : j;
        long j4 = (i6 & 256) != 0 ? bannerJumpParam.online_at : j2;
        int i8 = (i6 & 512) != 0 ? bannerJumpParam.set_remind : i3;
        int i9 = (i6 & 1024) != 0 ? bannerJumpParam.get_coupon_status : i4;
        int i10 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bannerJumpParam.today_received_coupons : i5;
        int i11 = i7;
        Preload preload2 = (i6 & 4096) != 0 ? bannerJumpParam.preLoad : preload;
        String str20 = (i6 & 8192) != 0 ? bannerJumpParam.activity_id : str6;
        String str21 = (i6 & 16384) != 0 ? bannerJumpParam.activity_url : str7;
        String str22 = (i6 & 32768) != 0 ? bannerJumpParam.version : str8;
        String str23 = (i6 & 65536) != 0 ? bannerJumpParam.report : str9;
        List list3 = (i6 & 131072) != 0 ? bannerJumpParam.book_theme : list;
        List list4 = (i6 & 262144) != 0 ? bannerJumpParam.themeList : list2;
        String str24 = (i6 & 524288) != 0 ? bannerJumpParam.vote_id : str10;
        String str25 = (i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? bannerJumpParam.actorId : str11;
        if ((i6 & 2097152) != 0) {
            str14 = str25;
            str13 = bannerJumpParam.playlistId;
        } else {
            str13 = str12;
            str14 = str25;
        }
        return bannerJumpParam.copy(i11, str15, str16, str17, str18, str19, startPlay2, j3, j4, i8, i9, i10, preload2, str20, str21, str22, str23, list3, list4, str24, str14, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSet_remind() {
        return this.set_remind;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getGet_coupon_status() {
        return this.get_coupon_status;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getToday_received_coupons() {
        return this.today_received_coupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Preload getPreLoad() {
        return this.preLoad;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getActivity_url() {
        return this.activity_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    @Nullable
    public final List<String> component18() {
        return this.book_theme;
    }

    @Nullable
    public final List<BannerTagInfo> component19() {
        return this.themeList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getActorId() {
        return this.actorId;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getOnline_count_down() {
        return this.online_count_down;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getOnline_at() {
        return this.online_at;
    }

    @NotNull
    public final BannerJumpParam copy(int book_type, @Nullable String book_id, @Nullable String t_book_id, @NotNull String book_title, @Nullable String url, @Nullable String book_pic, @Nullable StartPlay start_play, long online_count_down, long online_at, int set_remind, int get_coupon_status, int today_received_coupons, @Nullable Preload preLoad, @Nullable String activity_id, @Nullable String activity_url, @Nullable String version, @Nullable String report, @Nullable List<String> book_theme, @Nullable List<BannerTagInfo> themeList, @Nullable String vote_id, @Nullable String actorId, @Nullable String playlistId) {
        book_title.getClass();
        return new BannerJumpParam(book_type, book_id, t_book_id, book_title, url, book_pic, start_play, online_count_down, online_at, set_remind, get_coupon_status, today_received_coupons, preLoad, activity_id, activity_url, version, report, book_theme, themeList, vote_id, actorId, playlistId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerJumpParam)) {
            return false;
        }
        BannerJumpParam bannerJumpParam = (BannerJumpParam) other;
        return this.book_type == bannerJumpParam.book_type && Intrinsics.b(this.book_id, bannerJumpParam.book_id) && Intrinsics.b(this.t_book_id, bannerJumpParam.t_book_id) && Intrinsics.b(this.book_title, bannerJumpParam.book_title) && Intrinsics.b(this.url, bannerJumpParam.url) && Intrinsics.b(this.book_pic, bannerJumpParam.book_pic) && Intrinsics.b(this.start_play, bannerJumpParam.start_play) && this.online_count_down == bannerJumpParam.online_count_down && this.online_at == bannerJumpParam.online_at && this.set_remind == bannerJumpParam.set_remind && this.get_coupon_status == bannerJumpParam.get_coupon_status && this.today_received_coupons == bannerJumpParam.today_received_coupons && Intrinsics.b(this.preLoad, bannerJumpParam.preLoad) && Intrinsics.b(this.activity_id, bannerJumpParam.activity_id) && Intrinsics.b(this.activity_url, bannerJumpParam.activity_url) && Intrinsics.b(this.version, bannerJumpParam.version) && Intrinsics.b(this.report, bannerJumpParam.report) && Intrinsics.b(this.book_theme, bannerJumpParam.book_theme) && Intrinsics.b(this.themeList, bannerJumpParam.themeList) && Intrinsics.b(this.vote_id, bannerJumpParam.vote_id) && Intrinsics.b(this.actorId, bannerJumpParam.actorId) && Intrinsics.b(this.playlistId, bannerJumpParam.playlistId);
    }

    @Nullable
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    public final String getActivity_url() {
        return this.activity_url;
    }

    @Nullable
    public final String getActorId() {
        return this.actorId;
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
    public final List<String> getBook_theme() {
        return this.book_theme;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getGet_coupon_status() {
        return this.get_coupon_status;
    }

    public final long getOnline_at() {
        return this.online_at;
    }

    public final long getOnline_count_down() {
        return this.online_count_down;
    }

    @Nullable
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    public final Preload getPreLoad() {
        return this.preLoad;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    public final int getSet_remind() {
        return this.set_remind;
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
    public final List<BannerTagInfo> getThemeList() {
        return this.themeList;
    }

    public final int getToday_received_coupons() {
        return this.today_received_coupons;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.book_type) * 31;
        String str = this.book_id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.t_book_id;
        int iD = y02.d((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.book_title);
        String str3 = this.url;
        int iHashCode3 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.book_pic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        StartPlay startPlay = this.start_play;
        int iD2 = ij6.d(this.today_received_coupons, ij6.d(this.get_coupon_status, ij6.d(this.set_remind, y02.c(y02.c((iHashCode4 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31, this.online_count_down), 31, this.online_at), 31), 31), 31);
        Preload preload = this.preLoad;
        int iHashCode5 = (iD2 + (preload == null ? 0 : preload.hashCode())) * 31;
        String str5 = this.activity_id;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.activity_url;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.version;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.report;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list = this.book_theme;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        List<BannerTagInfo> list2 = this.themeList;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str9 = this.vote_id;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.actorId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.playlistId;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public final void setActivity_id(@Nullable String str) {
        this.activity_id = str;
    }

    public final void setActivity_url(@Nullable String str) {
        this.activity_url = str;
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setBook_pic(@Nullable String str) {
        this.book_pic = str;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setGet_coupon_status(int i2) {
        this.get_coupon_status = i2;
    }

    public final void setOnline_at(long j) {
        this.online_at = j;
    }

    public final void setOnline_count_down(long j) {
        this.online_count_down = j;
    }

    public final void setPreLoad(@Nullable Preload preload) {
        this.preLoad = preload;
    }

    public final void setSet_remind(int i2) {
        this.set_remind = i2;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void setT_book_id(@Nullable String str) {
        this.t_book_id = str;
    }

    public final void setToday_received_coupons(int i2) {
        this.today_received_coupons = i2;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.book_type;
        String str = this.book_id;
        String str2 = this.t_book_id;
        String str3 = this.book_title;
        String str4 = this.url;
        String str5 = this.book_pic;
        StartPlay startPlay = this.start_play;
        long j = this.online_count_down;
        long j2 = this.online_at;
        int i3 = this.set_remind;
        int i4 = this.get_coupon_status;
        int i5 = this.today_received_coupons;
        Preload preload = this.preLoad;
        String str6 = this.activity_id;
        String str7 = this.activity_url;
        String str8 = this.version;
        String str9 = this.report;
        List<String> list = this.book_theme;
        List<BannerTagInfo> list2 = this.themeList;
        String str10 = this.vote_id;
        String str11 = this.actorId;
        String str12 = this.playlistId;
        StringBuilder sbN = dv9.n(i2, "BannerJumpParam(book_type=", ", book_id=", str, ", t_book_id=");
        dv9.x(sbN, str2, ", book_title=", str3, ", url=");
        dv9.x(sbN, str4, ", book_pic=", str5, ", start_play=");
        sbN.append(startPlay);
        sbN.append(", online_count_down=");
        sbN.append(j);
        ij6.y(sbN, j2, ", online_at=", ", set_remind=");
        dv9.r(i3, i4, ", get_coupon_status=", ", today_received_coupons=", sbN);
        sbN.append(i5);
        sbN.append(", preLoad=");
        sbN.append(preload);
        sbN.append(", activity_id=");
        dv9.x(sbN, str6, ", activity_url=", str7, ", version=");
        dv9.x(sbN, str8, ", report=", str9, ", book_theme=");
        sbN.append(list);
        sbN.append(", themeList=");
        sbN.append(list2);
        sbN.append(", vote_id=");
        dv9.x(sbN, str10, ", actorId=", str11, ", playlistId=");
        return dv9.l(sbN, str12, ")");
    }

    public BannerJumpParam(int i2, @Nullable String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable StartPlay startPlay, long j, long j2, int i3, int i4, int i5, @Nullable Preload preload, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<String> list, @Nullable List<BannerTagInfo> list2, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        str3.getClass();
        this.book_type = i2;
        this.book_id = str;
        this.t_book_id = str2;
        this.book_title = str3;
        this.url = str4;
        this.book_pic = str5;
        this.start_play = startPlay;
        this.online_count_down = j;
        this.online_at = j2;
        this.set_remind = i3;
        this.get_coupon_status = i4;
        this.today_received_coupons = i5;
        this.preLoad = preload;
        this.activity_id = str6;
        this.activity_url = str7;
        this.version = str8;
        this.report = str9;
        this.book_theme = list;
        this.themeList = list2;
        this.vote_id = str10;
        this.actorId = str11;
        this.playlistId = str12;
    }
}
