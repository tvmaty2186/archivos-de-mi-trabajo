package com.newleaf.app.android.victor.upload;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0000J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0099\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0014\u0010B\u001a\u0002022\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0083\u0004J\n\u0010E\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0014\"\u0004\b0\u0010\u0016¨\u0006G"}, d2 = {"Lcom/newleaf/app/android/victor/upload/BookInfoBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_title", "book_pic", "special_desc", Keys.WebAuth.QUERY_LANGUAGE, "tag", "", "theme", "activity_tag", "contact_email", "content_rating", "", "update_status", "t_book_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;IILjava/lang/String;)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getBook_title", "setBook_title", "getBook_pic", "setBook_pic", "getSpecial_desc", "setSpecial_desc", "getLang", "setLang", "getTag", "()Ljava/util/List;", "setTag", "(Ljava/util/List;)V", "getTheme", "setTheme", "getActivity_tag", "setActivity_tag", "getContact_email", "setContact_email", "getContent_rating", "()I", "setContent_rating", "(I)V", "getUpdate_status", "setUpdate_status", "getT_book_id", "setT_book_id", "checkEnable", "", "compare", "bookInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookInfoBean extends BaseBean {

    @Nullable
    private List<String> activity_tag;

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_title;

    @NotNull
    private String contact_email;
    private int content_rating;

    @NotNull
    private String lang;

    @NotNull
    private String special_desc;

    @NotNull
    private String t_book_id;

    @Nullable
    private List<String> tag;

    @Nullable
    private List<String> theme;
    private int update_status;

    public /* synthetic */ BookInfoBean(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, String str6, int i2, int i3, String str7, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? "" : str5, (i4 & 32) != 0 ? null : list, (i4 & 64) != 0 ? null : list2, (i4 & 128) == 0 ? list3 : null, (i4 & 256) != 0 ? "" : str6, (i4 & 512) != 0 ? -1 : i2, (i4 & 1024) == 0 ? i3 : -1, (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookInfoBean copy$default(BookInfoBean bookInfoBean, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, String str6, int i2, int i3, String str7, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = bookInfoBean.book_id;
        }
        if ((i4 & 2) != 0) {
            str2 = bookInfoBean.book_title;
        }
        if ((i4 & 4) != 0) {
            str3 = bookInfoBean.book_pic;
        }
        if ((i4 & 8) != 0) {
            str4 = bookInfoBean.special_desc;
        }
        if ((i4 & 16) != 0) {
            str5 = bookInfoBean.lang;
        }
        if ((i4 & 32) != 0) {
            list = bookInfoBean.tag;
        }
        if ((i4 & 64) != 0) {
            list2 = bookInfoBean.theme;
        }
        if ((i4 & 128) != 0) {
            list3 = bookInfoBean.activity_tag;
        }
        if ((i4 & 256) != 0) {
            str6 = bookInfoBean.contact_email;
        }
        if ((i4 & 512) != 0) {
            i2 = bookInfoBean.content_rating;
        }
        if ((i4 & 1024) != 0) {
            i3 = bookInfoBean.update_status;
        }
        if ((i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            str7 = bookInfoBean.t_book_id;
        }
        int i5 = i3;
        String str8 = str7;
        String str9 = str6;
        int i6 = i2;
        List list4 = list2;
        List list5 = list3;
        String str10 = str5;
        List list6 = list;
        return bookInfoBean.copy(str, str2, str3, str4, str10, list6, list4, list5, str9, i6, i5, str8);
    }

    public final boolean checkEnable() {
        List<String> list;
        List<String> list2;
        return (this.book_title.length() <= 0 || this.book_pic.length() <= 0 || this.special_desc.length() <= 0 || this.lang.length() <= 0 || (list = this.tag) == null || list.isEmpty() || (list2 = this.theme) == null || list2.isEmpty() || this.contact_email.length() <= 0 || this.content_rating == -1 || this.update_status == -1) ? false : true;
    }

    public final boolean compare(@NotNull BookInfoBean bookInfo) {
        bookInfo.getClass();
        return Intrinsics.b(this.book_title, bookInfo.book_title) && Intrinsics.b(this.book_pic, bookInfo.book_pic) && Intrinsics.b(this.special_desc, bookInfo.special_desc) && Intrinsics.b(this.lang, bookInfo.lang) && Intrinsics.b(this.tag, bookInfo.tag) && Intrinsics.b(this.theme, bookInfo.theme) && Intrinsics.b(this.activity_tag, bookInfo.activity_tag) && Intrinsics.b(this.contact_email, bookInfo.contact_email) && this.content_rating == bookInfo.content_rating && this.update_status == bookInfo.update_status;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getContent_rating() {
        return this.content_rating;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getUpdate_status() {
        return this.update_status;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    public final List<String> component6() {
        return this.tag;
    }

    @Nullable
    public final List<String> component7() {
        return this.theme;
    }

    @Nullable
    public final List<String> component8() {
        return this.activity_tag;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getContact_email() {
        return this.contact_email;
    }

    @NotNull
    public final BookInfoBean copy(@NotNull String book_id, @NotNull String book_title, @NotNull String book_pic, @NotNull String special_desc, @NotNull String lang, @Nullable List<String> tag, @Nullable List<String> theme, @Nullable List<String> activity_tag, @NotNull String contact_email, int content_rating, int update_status, @NotNull String t_book_id) {
        do3.r(book_id, book_title, book_pic, special_desc, lang);
        contact_email.getClass();
        t_book_id.getClass();
        return new BookInfoBean(book_id, book_title, book_pic, special_desc, lang, tag, theme, activity_tag, contact_email, content_rating, update_status, t_book_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookInfoBean)) {
            return false;
        }
        BookInfoBean bookInfoBean = (BookInfoBean) other;
        return Intrinsics.b(this.book_id, bookInfoBean.book_id) && Intrinsics.b(this.book_title, bookInfoBean.book_title) && Intrinsics.b(this.book_pic, bookInfoBean.book_pic) && Intrinsics.b(this.special_desc, bookInfoBean.special_desc) && Intrinsics.b(this.lang, bookInfoBean.lang) && Intrinsics.b(this.tag, bookInfoBean.tag) && Intrinsics.b(this.theme, bookInfoBean.theme) && Intrinsics.b(this.activity_tag, bookInfoBean.activity_tag) && Intrinsics.b(this.contact_email, bookInfoBean.contact_email) && this.content_rating == bookInfoBean.content_rating && this.update_status == bookInfoBean.update_status && Intrinsics.b(this.t_book_id, bookInfoBean.t_book_id);
    }

    @Nullable
    public final List<String> getActivity_tag() {
        return this.activity_tag;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    public final String getContact_email() {
        return this.contact_email;
    }

    public final int getContent_rating() {
        return this.content_rating;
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
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    @Nullable
    public final List<String> getTheme() {
        return this.theme;
    }

    public final int getUpdate_status() {
        return this.update_status;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(y02.d(this.book_id.hashCode() * 31, 31, this.book_title), 31, this.book_pic), 31, this.special_desc), 31, this.lang);
        List<String> list = this.tag;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.theme;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.activity_tag;
        return this.t_book_id.hashCode() + ij6.d(this.update_status, ij6.d(this.content_rating, y02.d((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31, 31, this.contact_email), 31), 31);
    }

    public final void setActivity_tag(@Nullable List<String> list) {
        this.activity_tag = list;
    }

    public final void setBook_id(@NotNull String str) {
        str.getClass();
        this.book_id = str;
    }

    public final void setBook_pic(@NotNull String str) {
        str.getClass();
        this.book_pic = str;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setContact_email(@NotNull String str) {
        str.getClass();
        this.contact_email = str;
    }

    public final void setContent_rating(int i2) {
        this.content_rating = i2;
    }

    public final void setLang(@NotNull String str) {
        str.getClass();
        this.lang = str;
    }

    public final void setSpecial_desc(@NotNull String str) {
        str.getClass();
        this.special_desc = str;
    }

    public final void setT_book_id(@NotNull String str) {
        str.getClass();
        this.t_book_id = str;
    }

    public final void setTag(@Nullable List<String> list) {
        this.tag = list;
    }

    public final void setTheme(@Nullable List<String> list) {
        this.theme = list;
    }

    public final void setUpdate_status(int i2) {
        this.update_status = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        String str4 = this.special_desc;
        String str5 = this.lang;
        List<String> list = this.tag;
        List<String> list2 = this.theme;
        List<String> list3 = this.activity_tag;
        String str6 = this.contact_email;
        int i2 = this.content_rating;
        int i3 = this.update_status;
        String str7 = this.t_book_id;
        StringBuilder sbO = dv9.o("BookInfoBean(book_id=", str, ", book_title=", str2, ", book_pic=");
        dv9.x(sbO, str3, ", special_desc=", str4, ", lang=");
        js1.t(sbO, str5, ", tag=", list, ", theme=");
        sbO.append(list2);
        sbO.append(", activity_tag=");
        sbO.append(list3);
        sbO.append(", contact_email=");
        yz0.l(i2, str6, ", content_rating=", ", update_status=", sbO);
        sbO.append(i3);
        sbO.append(", t_book_id=");
        sbO.append(str7);
        sbO.append(")");
        return sbO.toString();
    }

    public BookInfoBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @NotNull String str6, int i2, int i3, @NotNull String str7) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.book_id = str;
        this.book_title = str2;
        this.book_pic = str3;
        this.special_desc = str4;
        this.lang = str5;
        this.tag = list;
        this.theme = list2;
        this.activity_tag = list3;
        this.contact_email = str6;
        this.content_rating = i2;
        this.update_status = i3;
        this.t_book_id = str7;
    }

    public BookInfoBean() {
        this(null, null, null, null, null, null, null, null, null, 0, 0, null, 4095, null);
    }
}
