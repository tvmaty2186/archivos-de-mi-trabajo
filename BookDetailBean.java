package com.newleaf.app.android.victor.upload;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bR\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bé\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\f\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0004\b \u0010!J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\fHÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\fHÆ\u0003J\t\u0010b\u001a\u00020\fHÆ\u0003J\t\u0010c\u001a\u00020\fHÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010f\u001a\u00020\fHÆ\u0003J\t\u0010g\u001a\u00020\fHÆ\u0003J\t\u0010h\u001a\u00020\fHÆ\u0003J\t\u0010i\u001a\u00020\fHÆ\u0003J\t\u0010j\u001a\u00020\fHÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\fHÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\u0019\u0010o\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fHÆ\u0003J\u009b\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\u0018\b\u0002\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fHÆ\u0001J\u0014\u0010q\u001a\u00020r2\b\u0010s\u001a\u0004\u0018\u00010tHÖ\u0083\u0004J\n\u0010u\u001a\u00020\fHÖ\u0081\u0004J\n\u0010v\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010#\"\u0004\b/\u0010%R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010#\"\u0004\b3\u0010%R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010#\"\u0004\b9\u0010%R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00105\"\u0004\b=\u00107R\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00105\"\u0004\b?\u00107R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010#\"\u0004\bA\u0010%R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010'\"\u0004\bC\u0010)R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00105\"\u0004\bG\u00107R\u001a\u0010\u0015\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00105\"\u0004\bI\u00107R\u001a\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00105\"\u0004\bK\u00107R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00105R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010#\"\u0004\bM\u0010%R\u001a\u0010\u0019\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00105\"\u0004\bO\u00107R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010#\"\u0004\bQ\u0010%R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010#\"\u0004\bS\u0010%R*\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006w"}, d2 = {"Lcom/newleaf/app/android/victor/upload/BookDetailBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", DynamicRoomEventStore.ID_COLUMN, "", "theme", "", "book_title", "book_pic", "special_desc", "tag", Keys.WebAuth.QUERY_LANGUAGE, "content_rating", "", "contact_email", "introduce", "update_status", "author_uid", "author_name", "activity_tag", "chapter_count", "chapter_all_count", "check_time", "check_status", "is_draft", "check_reason", "created_time", "video_upload_path", "video_image_upload_path", "video_list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/upload/UploadVideoBean;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/util/List;IIIIILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "get_id", "()Ljava/lang/String;", "set_id", "(Ljava/lang/String;)V", "getTheme", "()Ljava/util/List;", "setTheme", "(Ljava/util/List;)V", "getBook_title", "setBook_title", "getBook_pic", "setBook_pic", "getSpecial_desc", "setSpecial_desc", "getTag", "setTag", "getLang", "setLang", "getContent_rating", "()I", "setContent_rating", "(I)V", "getContact_email", "setContact_email", "getIntroduce", "setIntroduce", "getUpdate_status", "setUpdate_status", "getAuthor_uid", "setAuthor_uid", "getAuthor_name", "setAuthor_name", "getActivity_tag", "setActivity_tag", "getChapter_count", "setChapter_count", "getChapter_all_count", "setChapter_all_count", "getCheck_time", "setCheck_time", "getCheck_status", "setCheck_status", "getCheck_reason", "setCheck_reason", "getCreated_time", "setCreated_time", "getVideo_upload_path", "setVideo_upload_path", "getVideo_image_upload_path", "setVideo_image_upload_path", "getVideo_list", "()Ljava/util/ArrayList;", "setVideo_list", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailBean extends BaseBean {

    @NotNull
    private String _id;

    @NotNull
    private List<String> activity_tag;

    @NotNull
    private String author_name;
    private int author_uid;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_title;
    private int chapter_all_count;
    private int chapter_count;

    @NotNull
    private String check_reason;
    private int check_status;
    private int check_time;

    @NotNull
    private String contact_email;
    private int content_rating;
    private int created_time;
    private int introduce;
    private final int is_draft;

    @NotNull
    private String lang;

    @NotNull
    private String special_desc;

    @NotNull
    private List<String> tag;

    @NotNull
    private List<String> theme;
    private int update_status;

    @NotNull
    private String video_image_upload_path;

    @NotNull
    private ArrayList<UploadVideoBean> video_list;

    @NotNull
    private String video_upload_path;

    public BookDetailBean(@NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list2, @NotNull String str5, int i2, @NotNull String str6, int i3, int i4, int i5, @NotNull String str7, @NotNull List<String> list3, int i6, int i7, int i8, int i9, int i10, @NotNull String str8, int i11, @NotNull String str9, @NotNull String str10, @NotNull ArrayList<UploadVideoBean> arrayList) {
        str.getClass();
        list.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list2.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list3.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        arrayList.getClass();
        this._id = str;
        this.theme = list;
        this.book_title = str2;
        this.book_pic = str3;
        this.special_desc = str4;
        this.tag = list2;
        this.lang = str5;
        this.content_rating = i2;
        this.contact_email = str6;
        this.introduce = i3;
        this.update_status = i4;
        this.author_uid = i5;
        this.author_name = str7;
        this.activity_tag = list3;
        this.chapter_count = i6;
        this.chapter_all_count = i7;
        this.check_time = i8;
        this.check_status = i9;
        this.is_draft = i10;
        this.check_reason = str8;
        this.created_time = i11;
        this.video_upload_path = str9;
        this.video_image_upload_path = str10;
        this.video_list = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookDetailBean copy$default(BookDetailBean bookDetailBean, String str, List list, String str2, String str3, String str4, List list2, String str5, int i2, String str6, int i3, int i4, int i5, String str7, List list3, int i6, int i7, int i8, int i9, int i10, String str8, int i11, String str9, String str10, ArrayList arrayList, int i12, Object obj) {
        ArrayList arrayList2;
        String str11;
        String str12 = (i12 & 1) != 0 ? bookDetailBean._id : str;
        List list4 = (i12 & 2) != 0 ? bookDetailBean.theme : list;
        String str13 = (i12 & 4) != 0 ? bookDetailBean.book_title : str2;
        String str14 = (i12 & 8) != 0 ? bookDetailBean.book_pic : str3;
        String str15 = (i12 & 16) != 0 ? bookDetailBean.special_desc : str4;
        List list5 = (i12 & 32) != 0 ? bookDetailBean.tag : list2;
        String str16 = (i12 & 64) != 0 ? bookDetailBean.lang : str5;
        int i13 = (i12 & 128) != 0 ? bookDetailBean.content_rating : i2;
        String str17 = (i12 & 256) != 0 ? bookDetailBean.contact_email : str6;
        int i14 = (i12 & 512) != 0 ? bookDetailBean.introduce : i3;
        int i15 = (i12 & 1024) != 0 ? bookDetailBean.update_status : i4;
        int i16 = (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookDetailBean.author_uid : i5;
        String str18 = (i12 & 4096) != 0 ? bookDetailBean.author_name : str7;
        List list6 = (i12 & 8192) != 0 ? bookDetailBean.activity_tag : list3;
        String str19 = str12;
        int i17 = (i12 & 16384) != 0 ? bookDetailBean.chapter_count : i6;
        int i18 = (i12 & 32768) != 0 ? bookDetailBean.chapter_all_count : i7;
        int i19 = (i12 & 65536) != 0 ? bookDetailBean.check_time : i8;
        int i20 = (i12 & 131072) != 0 ? bookDetailBean.check_status : i9;
        int i21 = (i12 & 262144) != 0 ? bookDetailBean.is_draft : i10;
        String str20 = (i12 & 524288) != 0 ? bookDetailBean.check_reason : str8;
        int i22 = (i12 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? bookDetailBean.created_time : i11;
        String str21 = (i12 & 2097152) != 0 ? bookDetailBean.video_upload_path : str9;
        String str22 = (i12 & 4194304) != 0 ? bookDetailBean.video_image_upload_path : str10;
        if ((i12 & 8388608) != 0) {
            str11 = str22;
            arrayList2 = bookDetailBean.video_list;
        } else {
            arrayList2 = arrayList;
            str11 = str22;
        }
        return bookDetailBean.copy(str19, list4, str13, str14, str15, list5, str16, i13, str17, i14, i15, i16, str18, list6, i17, i18, i19, i20, i21, str20, i22, str21, str11, arrayList2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getIntroduce() {
        return this.introduce;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getUpdate_status() {
        return this.update_status;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getAuthor_uid() {
        return this.author_uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAuthor_name() {
        return this.author_name;
    }

    @NotNull
    public final List<String> component14() {
        return this.activity_tag;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getChapter_all_count() {
        return this.chapter_all_count;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getCheck_time() {
        return this.check_time;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getCheck_status() {
        return this.check_status;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getIs_draft() {
        return this.is_draft;
    }

    @NotNull
    public final List<String> component2() {
        return this.theme;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCheck_reason() {
        return this.check_reason;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getCreated_time() {
        return this.created_time;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getVideo_upload_path() {
        return this.video_upload_path;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getVideo_image_upload_path() {
        return this.video_image_upload_path;
    }

    @NotNull
    public final ArrayList<UploadVideoBean> component24() {
        return this.video_list;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @NotNull
    public final List<String> component6() {
        return this.tag;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getContent_rating() {
        return this.content_rating;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getContact_email() {
        return this.contact_email;
    }

    @NotNull
    public final BookDetailBean copy(@NotNull String _id, @NotNull List<String> theme, @NotNull String book_title, @NotNull String book_pic, @NotNull String special_desc, @NotNull List<String> tag, @NotNull String lang, int content_rating, @NotNull String contact_email, int introduce, int update_status, int author_uid, @NotNull String author_name, @NotNull List<String> activity_tag, int chapter_count, int chapter_all_count, int check_time, int check_status, int is_draft, @NotNull String check_reason, int created_time, @NotNull String video_upload_path, @NotNull String video_image_upload_path, @NotNull ArrayList<UploadVideoBean> video_list) {
        _id.getClass();
        theme.getClass();
        book_title.getClass();
        book_pic.getClass();
        special_desc.getClass();
        tag.getClass();
        lang.getClass();
        contact_email.getClass();
        author_name.getClass();
        activity_tag.getClass();
        check_reason.getClass();
        video_upload_path.getClass();
        video_image_upload_path.getClass();
        video_list.getClass();
        return new BookDetailBean(_id, theme, book_title, book_pic, special_desc, tag, lang, content_rating, contact_email, introduce, update_status, author_uid, author_name, activity_tag, chapter_count, chapter_all_count, check_time, check_status, is_draft, check_reason, created_time, video_upload_path, video_image_upload_path, video_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailBean)) {
            return false;
        }
        BookDetailBean bookDetailBean = (BookDetailBean) other;
        return Intrinsics.b(this._id, bookDetailBean._id) && Intrinsics.b(this.theme, bookDetailBean.theme) && Intrinsics.b(this.book_title, bookDetailBean.book_title) && Intrinsics.b(this.book_pic, bookDetailBean.book_pic) && Intrinsics.b(this.special_desc, bookDetailBean.special_desc) && Intrinsics.b(this.tag, bookDetailBean.tag) && Intrinsics.b(this.lang, bookDetailBean.lang) && this.content_rating == bookDetailBean.content_rating && Intrinsics.b(this.contact_email, bookDetailBean.contact_email) && this.introduce == bookDetailBean.introduce && this.update_status == bookDetailBean.update_status && this.author_uid == bookDetailBean.author_uid && Intrinsics.b(this.author_name, bookDetailBean.author_name) && Intrinsics.b(this.activity_tag, bookDetailBean.activity_tag) && this.chapter_count == bookDetailBean.chapter_count && this.chapter_all_count == bookDetailBean.chapter_all_count && this.check_time == bookDetailBean.check_time && this.check_status == bookDetailBean.check_status && this.is_draft == bookDetailBean.is_draft && Intrinsics.b(this.check_reason, bookDetailBean.check_reason) && this.created_time == bookDetailBean.created_time && Intrinsics.b(this.video_upload_path, bookDetailBean.video_upload_path) && Intrinsics.b(this.video_image_upload_path, bookDetailBean.video_image_upload_path) && Intrinsics.b(this.video_list, bookDetailBean.video_list);
    }

    @NotNull
    public final List<String> getActivity_tag() {
        return this.activity_tag;
    }

    @NotNull
    public final String getAuthor_name() {
        return this.author_name;
    }

    public final int getAuthor_uid() {
        return this.author_uid;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getChapter_all_count() {
        return this.chapter_all_count;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @NotNull
    public final String getCheck_reason() {
        return this.check_reason;
    }

    public final int getCheck_status() {
        return this.check_status;
    }

    public final int getCheck_time() {
        return this.check_time;
    }

    @NotNull
    public final String getContact_email() {
        return this.contact_email;
    }

    public final int getContent_rating() {
        return this.content_rating;
    }

    public final int getCreated_time() {
        return this.created_time;
    }

    public final int getIntroduce() {
        return this.introduce;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    @NotNull
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @NotNull
    public final List<String> getTag() {
        return this.tag;
    }

    @NotNull
    public final List<String> getTheme() {
        return this.theme;
    }

    public final int getUpdate_status() {
        return this.update_status;
    }

    @NotNull
    public final String getVideo_image_upload_path() {
        return this.video_image_upload_path;
    }

    @NotNull
    public final ArrayList<UploadVideoBean> getVideo_list() {
        return this.video_list;
    }

    @NotNull
    public final String getVideo_upload_path() {
        return this.video_upload_path;
    }

    @NotNull
    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        return this.video_list.hashCode() + y02.d(y02.d(ij6.d(this.created_time, y02.d(ij6.d(this.is_draft, ij6.d(this.check_status, ij6.d(this.check_time, ij6.d(this.chapter_all_count, ij6.d(this.chapter_count, dv9.a(y02.d(ij6.d(this.author_uid, ij6.d(this.update_status, ij6.d(this.introduce, y02.d(ij6.d(this.content_rating, y02.d(dv9.a(y02.d(y02.d(y02.d(dv9.a(this._id.hashCode() * 31, 31, this.theme), 31, this.book_title), 31, this.book_pic), 31, this.special_desc), 31, this.tag), 31, this.lang), 31), 31, this.contact_email), 31), 31), 31), 31, this.author_name), 31, this.activity_tag), 31), 31), 31), 31), 31), 31, this.check_reason), 31), 31, this.video_upload_path), 31, this.video_image_upload_path);
    }

    public final int is_draft() {
        return this.is_draft;
    }

    public final void setActivity_tag(@NotNull List<String> list) {
        list.getClass();
        this.activity_tag = list;
    }

    public final void setAuthor_name(@NotNull String str) {
        str.getClass();
        this.author_name = str;
    }

    public final void setAuthor_uid(int i2) {
        this.author_uid = i2;
    }

    public final void setBook_pic(@NotNull String str) {
        str.getClass();
        this.book_pic = str;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setChapter_all_count(int i2) {
        this.chapter_all_count = i2;
    }

    public final void setChapter_count(int i2) {
        this.chapter_count = i2;
    }

    public final void setCheck_reason(@NotNull String str) {
        str.getClass();
        this.check_reason = str;
    }

    public final void setCheck_status(int i2) {
        this.check_status = i2;
    }

    public final void setCheck_time(int i2) {
        this.check_time = i2;
    }

    public final void setContact_email(@NotNull String str) {
        str.getClass();
        this.contact_email = str;
    }

    public final void setContent_rating(int i2) {
        this.content_rating = i2;
    }

    public final void setCreated_time(int i2) {
        this.created_time = i2;
    }

    public final void setIntroduce(int i2) {
        this.introduce = i2;
    }

    public final void setLang(@NotNull String str) {
        str.getClass();
        this.lang = str;
    }

    public final void setSpecial_desc(@NotNull String str) {
        str.getClass();
        this.special_desc = str;
    }

    public final void setTag(@NotNull List<String> list) {
        list.getClass();
        this.tag = list;
    }

    public final void setTheme(@NotNull List<String> list) {
        list.getClass();
        this.theme = list;
    }

    public final void setUpdate_status(int i2) {
        this.update_status = i2;
    }

    public final void setVideo_image_upload_path(@NotNull String str) {
        str.getClass();
        this.video_image_upload_path = str;
    }

    public final void setVideo_list(@NotNull ArrayList<UploadVideoBean> arrayList) {
        arrayList.getClass();
        this.video_list = arrayList;
    }

    public final void setVideo_upload_path(@NotNull String str) {
        str.getClass();
        this.video_upload_path = str;
    }

    public final void set_id(@NotNull String str) {
        str.getClass();
        this._id = str;
    }

    @NotNull
    public String toString() {
        String str = this._id;
        List<String> list = this.theme;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        String str4 = this.special_desc;
        List<String> list2 = this.tag;
        String str5 = this.lang;
        int i2 = this.content_rating;
        String str6 = this.contact_email;
        int i3 = this.introduce;
        int i4 = this.update_status;
        int i5 = this.author_uid;
        String str7 = this.author_name;
        List<String> list3 = this.activity_tag;
        int i6 = this.chapter_count;
        int i7 = this.chapter_all_count;
        int i8 = this.check_time;
        int i9 = this.check_status;
        int i10 = this.is_draft;
        String str8 = this.check_reason;
        int i11 = this.created_time;
        String str9 = this.video_upload_path;
        String str10 = this.video_image_upload_path;
        ArrayList<UploadVideoBean> arrayList = this.video_list;
        StringBuilder sb = new StringBuilder("BookDetailBean(_id=");
        sb.append(str);
        sb.append(", theme=");
        sb.append(list);
        sb.append(", book_title=");
        dv9.x(sb, str2, ", book_pic=", str3, ", special_desc=");
        js1.t(sb, str4, ", tag=", list2, ", lang=");
        yz0.l(i2, str5, ", content_rating=", ", contact_email=", sb);
        yz0.l(i3, str6, ", introduce=", ", update_status=", sb);
        dv9.r(i4, i5, ", author_uid=", ", author_name=", sb);
        js1.t(sb, str7, ", activity_tag=", list3, ", chapter_count=");
        dv9.r(i6, i7, ", chapter_all_count=", ", check_time=", sb);
        dv9.r(i8, i9, ", check_status=", ", is_draft=", sb);
        y02.p(i10, ", check_reason=", str8, ", created_time=", sb);
        y02.p(i11, ", video_upload_path=", str9, ", video_image_upload_path=", sb);
        sb.append(str10);
        sb.append(", video_list=");
        sb.append(arrayList);
        sb.append(")");
        return sb.toString();
    }
}
