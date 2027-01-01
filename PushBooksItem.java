package com.newleaf.app.android.victor.notification;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/notification/PushBooksItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "bookTitle", "bookDesc", "shareText", "collectCount", "", "bookPic", "bookType", "reportInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getBookTitle", "getBookDesc", "getShareText", "getCollectCount", "()I", "getBookPic", "getBookType", "getReportInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PushBooksItem extends BaseBean {

    @SerializedName("book_desc")
    @Nullable
    private final String bookDesc;

    @SerializedName("book_pic")
    @Nullable
    private final String bookPic;

    @SerializedName("book_title")
    @Nullable
    private final String bookTitle;

    @SerializedName("book_type")
    private final int bookType;

    @SerializedName("collect_count")
    private final int collectCount;

    @Nullable
    private final String id;

    @SerializedName("report_info")
    @Nullable
    private final String reportInfo;

    @SerializedName("share_text")
    @Nullable
    private final String shareText;

    public PushBooksItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable String str5, int i3, @Nullable String str6) {
        this.id = str;
        this.bookTitle = str2;
        this.bookDesc = str3;
        this.shareText = str4;
        this.collectCount = i2;
        this.bookPic = str5;
        this.bookType = i3;
        this.reportInfo = str6;
    }

    public static /* synthetic */ PushBooksItem copy$default(PushBooksItem pushBooksItem, String str, String str2, String str3, String str4, int i2, String str5, int i3, String str6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = pushBooksItem.id;
        }
        if ((i4 & 2) != 0) {
            str2 = pushBooksItem.bookTitle;
        }
        if ((i4 & 4) != 0) {
            str3 = pushBooksItem.bookDesc;
        }
        if ((i4 & 8) != 0) {
            str4 = pushBooksItem.shareText;
        }
        if ((i4 & 16) != 0) {
            i2 = pushBooksItem.collectCount;
        }
        if ((i4 & 32) != 0) {
            str5 = pushBooksItem.bookPic;
        }
        if ((i4 & 64) != 0) {
            i3 = pushBooksItem.bookType;
        }
        if ((i4 & 128) != 0) {
            str6 = pushBooksItem.reportInfo;
        }
        int i5 = i3;
        String str7 = str6;
        int i6 = i2;
        String str8 = str5;
        return pushBooksItem.copy(str, str2, str3, str4, i6, str8, i5, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookTitle() {
        return this.bookTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookDesc() {
        return this.bookDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShareText() {
        return this.shareText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCollectCount() {
        return this.collectCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookPic() {
        return this.bookPic;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @NotNull
    public final PushBooksItem copy(@Nullable String id, @Nullable String bookTitle, @Nullable String bookDesc, @Nullable String shareText, int collectCount, @Nullable String bookPic, int bookType, @Nullable String reportInfo) {
        return new PushBooksItem(id, bookTitle, bookDesc, shareText, collectCount, bookPic, bookType, reportInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushBooksItem)) {
            return false;
        }
        PushBooksItem pushBooksItem = (PushBooksItem) other;
        return Intrinsics.b(this.id, pushBooksItem.id) && Intrinsics.b(this.bookTitle, pushBooksItem.bookTitle) && Intrinsics.b(this.bookDesc, pushBooksItem.bookDesc) && Intrinsics.b(this.shareText, pushBooksItem.shareText) && this.collectCount == pushBooksItem.collectCount && Intrinsics.b(this.bookPic, pushBooksItem.bookPic) && this.bookType == pushBooksItem.bookType && Intrinsics.b(this.reportInfo, pushBooksItem.reportInfo);
    }

    @Nullable
    public final String getBookDesc() {
        return this.bookDesc;
    }

    @Nullable
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    public final String getBookTitle() {
        return this.bookTitle;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final int getCollectCount() {
        return this.collectCount;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    public final String getShareText() {
        return this.shareText;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bookTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookDesc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shareText;
        int iD = ij6.d(this.collectCount, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.bookPic;
        int iD2 = ij6.d(this.bookType, (iD + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.reportInfo;
        return iD2 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.bookTitle;
        String str3 = this.bookDesc;
        String str4 = this.shareText;
        int i2 = this.collectCount;
        String str5 = this.bookPic;
        int i3 = this.bookType;
        String str6 = this.reportInfo;
        StringBuilder sbO = dv9.o("PushBooksItem(id=", str, ", bookTitle=", str2, ", bookDesc=");
        dv9.x(sbO, str3, ", shareText=", str4, ", collectCount=");
        y02.p(i2, ", bookPic=", str5, ", bookType=", sbO);
        sbO.append(i3);
        sbO.append(", reportInfo=");
        sbO.append(str6);
        sbO.append(")");
        return sbO.toString();
    }
}
