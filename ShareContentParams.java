package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/ShareContentParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "shareType", "", "title", "", "content", "report", "Lcom/newleaf/app/android/victor/webReward/WebShareReport;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/webReward/WebShareReport;)V", "getShareType", "()I", "getTitle", "()Ljava/lang/String;", "getContent", "getReport", "()Lcom/newleaf/app/android/victor/webReward/WebShareReport;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShareContentParams extends BaseBean {

    @Nullable
    private final String content;

    @Nullable
    private final WebShareReport report;
    private final int shareType;

    @Nullable
    private final String title;

    public ShareContentParams(int i2, @Nullable String str, @Nullable String str2, @Nullable WebShareReport webShareReport) {
        this.shareType = i2;
        this.title = str;
        this.content = str2;
        this.report = webShareReport;
    }

    public static /* synthetic */ ShareContentParams copy$default(ShareContentParams shareContentParams, int i2, String str, String str2, WebShareReport webShareReport, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = shareContentParams.shareType;
        }
        if ((i3 & 2) != 0) {
            str = shareContentParams.title;
        }
        if ((i3 & 4) != 0) {
            str2 = shareContentParams.content;
        }
        if ((i3 & 8) != 0) {
            webShareReport = shareContentParams.report;
        }
        return shareContentParams.copy(i2, str, str2, webShareReport);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getShareType() {
        return this.shareType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WebShareReport getReport() {
        return this.report;
    }

    @NotNull
    public final ShareContentParams copy(int shareType, @Nullable String title, @Nullable String content, @Nullable WebShareReport report) {
        return new ShareContentParams(shareType, title, content, report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareContentParams)) {
            return false;
        }
        ShareContentParams shareContentParams = (ShareContentParams) other;
        return this.shareType == shareContentParams.shareType && Intrinsics.b(this.title, shareContentParams.title) && Intrinsics.b(this.content, shareContentParams.content) && Intrinsics.b(this.report, shareContentParams.report);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final WebShareReport getReport() {
        return this.report;
    }

    public final int getShareType() {
        return this.shareType;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.shareType) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        WebShareReport webShareReport = this.report;
        return iHashCode3 + (webShareReport != null ? webShareReport.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.shareType;
        String str = this.title;
        String str2 = this.content;
        WebShareReport webShareReport = this.report;
        StringBuilder sbN = dv9.n(i2, "ShareContentParams(shareType=", ", title=", str, ", content=");
        sbN.append(str2);
        sbN.append(", report=");
        sbN.append(webShareReport);
        sbN.append(")");
        return sbN.toString();
    }
}
