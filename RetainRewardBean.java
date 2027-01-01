package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003Je\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020\fHÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RetainRewardBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "button_url", "", "button_text", "title", "subtitle", "expires_text", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "book", "Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "reward_num", "", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/RecommendBook;II)V", "getButton_url", "()Ljava/lang/String;", "getButton_text", "setButton_text", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getSubtitle", "setSubtitle", "getExpires_text", "setExpires_text", "getDescription", "setDescription", "getBook", "()Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "setBook", "(Lcom/newleaf/app/android/victor/player/bean/RecommendBook;)V", "getReward_num", "()I", "setReward_num", "(I)V", "getExpires", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetainRewardBean extends BaseBean {

    @Nullable
    private RecommendBook book;

    @NotNull
    private String button_text;

    @NotNull
    private final String button_url;

    @NotNull
    private String description;
    private final int expires;

    @NotNull
    private String expires_text;
    private int reward_num;

    @NotNull
    private String subtitle;

    @NotNull
    private String title;

    public /* synthetic */ RetainRewardBean(String str, String str2, String str3, String str4, String str5, String str6, RecommendBook recommendBook, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i4 & 64) != 0 ? null : recommendBook, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3);
    }

    public static /* synthetic */ RetainRewardBean copy$default(RetainRewardBean retainRewardBean, String str, String str2, String str3, String str4, String str5, String str6, RecommendBook recommendBook, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = retainRewardBean.button_url;
        }
        if ((i4 & 2) != 0) {
            str2 = retainRewardBean.button_text;
        }
        if ((i4 & 4) != 0) {
            str3 = retainRewardBean.title;
        }
        if ((i4 & 8) != 0) {
            str4 = retainRewardBean.subtitle;
        }
        if ((i4 & 16) != 0) {
            str5 = retainRewardBean.expires_text;
        }
        if ((i4 & 32) != 0) {
            str6 = retainRewardBean.description;
        }
        if ((i4 & 64) != 0) {
            recommendBook = retainRewardBean.book;
        }
        if ((i4 & 128) != 0) {
            i2 = retainRewardBean.reward_num;
        }
        if ((i4 & 256) != 0) {
            i3 = retainRewardBean.expires;
        }
        int i5 = i2;
        int i6 = i3;
        String str7 = str6;
        RecommendBook recommendBook2 = recommendBook;
        String str8 = str5;
        String str9 = str3;
        return retainRewardBean.copy(str, str2, str9, str4, str8, str7, recommendBook2, i5, i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getButton_url() {
        return this.button_url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpires_text() {
        return this.expires_text;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RecommendBook getBook() {
        return this.book;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getReward_num() {
        return this.reward_num;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getExpires() {
        return this.expires;
    }

    @NotNull
    public final RetainRewardBean copy(@NotNull String button_url, @NotNull String button_text, @NotNull String title, @NotNull String subtitle, @NotNull String expires_text, @NotNull String description, @Nullable RecommendBook book, int reward_num, int expires) {
        do3.r(button_url, button_text, title, subtitle, expires_text);
        description.getClass();
        return new RetainRewardBean(button_url, button_text, title, subtitle, expires_text, description, book, reward_num, expires);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetainRewardBean)) {
            return false;
        }
        RetainRewardBean retainRewardBean = (RetainRewardBean) other;
        return Intrinsics.b(this.button_url, retainRewardBean.button_url) && Intrinsics.b(this.button_text, retainRewardBean.button_text) && Intrinsics.b(this.title, retainRewardBean.title) && Intrinsics.b(this.subtitle, retainRewardBean.subtitle) && Intrinsics.b(this.expires_text, retainRewardBean.expires_text) && Intrinsics.b(this.description, retainRewardBean.description) && Intrinsics.b(this.book, retainRewardBean.book) && this.reward_num == retainRewardBean.reward_num && this.expires == retainRewardBean.expires;
    }

    @Nullable
    public final RecommendBook getBook() {
        return this.book;
    }

    @NotNull
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    public final String getButton_url() {
        return this.button_url;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getExpires() {
        return this.expires;
    }

    @NotNull
    public final String getExpires_text() {
        return this.expires_text;
    }

    public final int getReward_num() {
        return this.reward_num;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(y02.d(y02.d(this.button_url.hashCode() * 31, 31, this.button_text), 31, this.title), 31, this.subtitle), 31, this.expires_text), 31, this.description);
        RecommendBook recommendBook = this.book;
        return Integer.hashCode(this.expires) + ij6.d(this.reward_num, (iD + (recommendBook == null ? 0 : recommendBook.hashCode())) * 31, 31);
    }

    public final void setBook(@Nullable RecommendBook recommendBook) {
        this.book = recommendBook;
    }

    public final void setButton_text(@NotNull String str) {
        str.getClass();
        this.button_text = str;
    }

    public final void setDescription(@NotNull String str) {
        str.getClass();
        this.description = str;
    }

    public final void setExpires_text(@NotNull String str) {
        str.getClass();
        this.expires_text = str;
    }

    public final void setReward_num(int i2) {
        this.reward_num = i2;
    }

    public final void setSubtitle(@NotNull String str) {
        str.getClass();
        this.subtitle = str;
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.button_url;
        String str2 = this.button_text;
        String str3 = this.title;
        String str4 = this.subtitle;
        String str5 = this.expires_text;
        String str6 = this.description;
        RecommendBook recommendBook = this.book;
        int i2 = this.reward_num;
        int i3 = this.expires;
        StringBuilder sbO = dv9.o("RetainRewardBean(button_url=", str, ", button_text=", str2, ", title=");
        dv9.x(sbO, str3, ", subtitle=", str4, ", expires_text=");
        dv9.x(sbO, str5, ", description=", str6, ", book=");
        sbO.append(recommendBook);
        sbO.append(", reward_num=");
        sbO.append(i2);
        sbO.append(", expires=");
        return js1.k(sbO, ")", i3);
    }

    public RetainRewardBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable RecommendBook recommendBook, int i2, int i3) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.button_url = str;
        this.button_text = str2;
        this.title = str3;
        this.subtitle = str4;
        this.expires_text = str5;
        this.description = str6;
        this.book = recommendBook;
        this.reward_num = i2;
        this.expires = i3;
    }
}
