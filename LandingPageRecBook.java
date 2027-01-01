package com.newleaf.app.android.victor.hall.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020 J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/LandingPageRecBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "popupDisplayDuration", "", "recBook", "Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;", "buttonUrl", "bookId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/hall/bean/DefaultBook;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getPopupDisplayDuration", "()I", "setPopupDisplayDuration", "(I)V", "getRecBook", "()Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;", "setRecBook", "(Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;)V", "getButtonUrl", "setButtonUrl", "getBookId", "setBookId", "isValueValid", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LandingPageRecBook extends BaseBean {

    @Nullable
    private String bookId;

    @SerializedName("button_url")
    @Nullable
    private String buttonUrl;

    @SerializedName("popup_display_duration")
    private int popupDisplayDuration;

    @SerializedName("rec_book")
    @Nullable
    private DefaultBook recBook;

    @Nullable
    private String subtitle;

    @Nullable
    private String title;

    public /* synthetic */ LandingPageRecBook(String str, String str2, int i2, DefaultBook defaultBook, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : defaultBook, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4);
    }

    public static /* synthetic */ LandingPageRecBook copy$default(LandingPageRecBook landingPageRecBook, String str, String str2, int i2, DefaultBook defaultBook, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = landingPageRecBook.title;
        }
        if ((i3 & 2) != 0) {
            str2 = landingPageRecBook.subtitle;
        }
        if ((i3 & 4) != 0) {
            i2 = landingPageRecBook.popupDisplayDuration;
        }
        if ((i3 & 8) != 0) {
            defaultBook = landingPageRecBook.recBook;
        }
        if ((i3 & 16) != 0) {
            str3 = landingPageRecBook.buttonUrl;
        }
        if ((i3 & 32) != 0) {
            str4 = landingPageRecBook.bookId;
        }
        String str5 = str3;
        String str6 = str4;
        return landingPageRecBook.copy(str, str2, i2, defaultBook, str5, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPopupDisplayDuration() {
        return this.popupDisplayDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DefaultBook getRecBook() {
        return this.recBook;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final LandingPageRecBook copy(@Nullable String title, @Nullable String subtitle, int popupDisplayDuration, @Nullable DefaultBook recBook, @Nullable String buttonUrl, @Nullable String bookId) {
        return new LandingPageRecBook(title, subtitle, popupDisplayDuration, recBook, buttonUrl, bookId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LandingPageRecBook)) {
            return false;
        }
        LandingPageRecBook landingPageRecBook = (LandingPageRecBook) other;
        return Intrinsics.b(this.title, landingPageRecBook.title) && Intrinsics.b(this.subtitle, landingPageRecBook.subtitle) && this.popupDisplayDuration == landingPageRecBook.popupDisplayDuration && Intrinsics.b(this.recBook, landingPageRecBook.recBook) && Intrinsics.b(this.buttonUrl, landingPageRecBook.buttonUrl) && Intrinsics.b(this.bookId, landingPageRecBook.bookId);
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public final int getPopupDisplayDuration() {
        return this.popupDisplayDuration;
    }

    @Nullable
    public final DefaultBook getRecBook() {
        return this.recBook;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iD = ij6.d(this.popupDisplayDuration, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        DefaultBook defaultBook = this.recBook;
        int iHashCode2 = (iD + (defaultBook == null ? 0 : defaultBook.hashCode())) * 31;
        String str3 = this.buttonUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bookId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isValueValid() {
        DefaultBook defaultBook = this.recBook;
        if (defaultBook == null) {
            return false;
        }
        defaultBook.getClass();
        return !TextUtils.isEmpty(defaultBook.getBook_id());
    }

    public final void setBookId(@Nullable String str) {
        this.bookId = str;
    }

    public final void setButtonUrl(@Nullable String str) {
        this.buttonUrl = str;
    }

    public final void setPopupDisplayDuration(int i2) {
        this.popupDisplayDuration = i2;
    }

    public final void setRecBook(@Nullable DefaultBook defaultBook) {
        this.recBook = defaultBook;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        int i2 = this.popupDisplayDuration;
        DefaultBook defaultBook = this.recBook;
        String str3 = this.buttonUrl;
        String str4 = this.bookId;
        StringBuilder sbO = dv9.o("LandingPageRecBook(title=", str, ", subtitle=", str2, ", popupDisplayDuration=");
        sbO.append(i2);
        sbO.append(", recBook=");
        sbO.append(defaultBook);
        sbO.append(", buttonUrl=");
        return v10.j(sbO, str3, ", bookId=", str4, ")");
    }

    public LandingPageRecBook(@Nullable String str, @Nullable String str2, int i2, @Nullable DefaultBook defaultBook, @Nullable String str3, @Nullable String str4) {
        this.title = str;
        this.subtitle = str2;
        this.popupDisplayDuration = i2;
        this.recBook = defaultBook;
        this.buttonUrl = str3;
        this.bookId = str4;
    }

    public LandingPageRecBook() {
        this(null, null, 0, null, null, null, 63, null);
    }
}
