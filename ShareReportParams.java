package com.newleaf.app.android.victor.share.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.a78;
import defpackage.do3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u00100\u001a\u00020\bJ\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/share/bean/ShareReportParams;", "Landroid/os/Parcelable;", "sceneName", "", "pageName", "bookId", "chapterId", "chapOrder", "", "tBookId", "traceId", "userScene", "reportInfo", "shareUrl", "isH5Share", "", "watchListId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "getPageName", "setPageName", "getBookId", "setBookId", "getChapterId", "setChapterId", "getChapOrder", "()I", "setChapOrder", "(I)V", "getTBookId", "setTBookId", "getTraceId", "setTraceId", "getUserScene", "setUserScene", "getReportInfo", "setReportInfo", "getShareUrl", "setShareUrl", "()Z", "setH5Share", "(Z)V", "getWatchListId", "setWatchListId", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShareReportParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ShareReportParams> CREATOR = new a78(16);

    @NotNull
    private String bookId;
    private int chapOrder;

    @NotNull
    private String chapterId;
    private boolean isH5Share;

    @NotNull
    private String pageName;

    @NotNull
    private String reportInfo;

    @NotNull
    private String sceneName;

    @NotNull
    private String shareUrl;

    @NotNull
    private String tBookId;

    @NotNull
    private String traceId;

    @NotNull
    private String userScene;

    @NotNull
    private String watchListId;

    public /* synthetic */ ShareReportParams(String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? -1 : i2, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? "" : str6, (i3 & 128) != 0 ? "" : str7, (i3 & 256) != 0 ? "" : str8, (i3 & 512) != 0 ? "" : str9, (i3 & 1024) != 0 ? false : z, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    public final int getChapOrder() {
        return this.chapOrder;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    @NotNull
    public final String getShareUrl() {
        return this.shareUrl;
    }

    @NotNull
    public final String getTBookId() {
        return this.tBookId;
    }

    @NotNull
    public final String getTraceId() {
        return this.traceId;
    }

    @NotNull
    public final String getUserScene() {
        return this.userScene;
    }

    @NotNull
    public final String getWatchListId() {
        return this.watchListId;
    }

    /* JADX INFO: renamed from: isH5Share, reason: from getter */
    public final boolean getIsH5Share() {
        return this.isH5Share;
    }

    public final void setBookId(@NotNull String str) {
        str.getClass();
        this.bookId = str;
    }

    public final void setChapOrder(int i2) {
        this.chapOrder = i2;
    }

    public final void setChapterId(@NotNull String str) {
        str.getClass();
        this.chapterId = str;
    }

    public final void setH5Share(boolean z) {
        this.isH5Share = z;
    }

    public final void setPageName(@NotNull String str) {
        str.getClass();
        this.pageName = str;
    }

    public final void setReportInfo(@NotNull String str) {
        str.getClass();
        this.reportInfo = str;
    }

    public final void setSceneName(@NotNull String str) {
        str.getClass();
        this.sceneName = str;
    }

    public final void setShareUrl(@NotNull String str) {
        str.getClass();
        this.shareUrl = str;
    }

    public final void setTBookId(@NotNull String str) {
        str.getClass();
        this.tBookId = str;
    }

    public final void setTraceId(@NotNull String str) {
        str.getClass();
        this.traceId = str;
    }

    public final void setUserScene(@NotNull String str) {
        str.getClass();
        this.userScene = str;
    }

    public final void setWatchListId(@NotNull String str) {
        str.getClass();
        this.watchListId = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.sceneName);
        dest.writeString(this.pageName);
        dest.writeString(this.bookId);
        dest.writeString(this.chapterId);
        dest.writeInt(this.chapOrder);
        dest.writeString(this.tBookId);
        dest.writeString(this.traceId);
        dest.writeString(this.userScene);
        dest.writeString(this.reportInfo);
        dest.writeString(this.shareUrl);
        dest.writeInt(this.isH5Share ? 1 : 0);
        dest.writeString(this.watchListId);
    }

    public ShareReportParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z, @NotNull String str10) {
        do3.r(str, str2, str3, str4, str5);
        do3.r(str6, str7, str8, str9, str10);
        this.sceneName = str;
        this.pageName = str2;
        this.bookId = str3;
        this.chapterId = str4;
        this.chapOrder = i2;
        this.tBookId = str5;
        this.traceId = str6;
        this.userScene = str7;
        this.reportInfo = str8;
        this.shareUrl = str9;
        this.isH5Share = z;
        this.watchListId = str10;
    }

    public ShareReportParams() {
        this(null, null, null, null, 0, null, null, null, null, null, false, null, 4095, null);
    }
}
