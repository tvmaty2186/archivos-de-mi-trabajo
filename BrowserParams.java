package com.newleaf.app.android.victor.webReward;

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
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BrowserParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "url", "", "resourceId", "isInApp", "", "title", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getResourceId", "()I", "getTitle", "getVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BrowserParams extends BaseBean {
    private final int isInApp;

    @Nullable
    private final String resourceId;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    @Nullable
    private final String version;

    public BrowserParams(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4) {
        this.url = str;
        this.resourceId = str2;
        this.isInApp = i2;
        this.title = str3;
        this.version = str4;
    }

    public static /* synthetic */ BrowserParams copy$default(BrowserParams browserParams, String str, String str2, int i2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = browserParams.url;
        }
        if ((i3 & 2) != 0) {
            str2 = browserParams.resourceId;
        }
        if ((i3 & 4) != 0) {
            i2 = browserParams.isInApp;
        }
        if ((i3 & 8) != 0) {
            str3 = browserParams.title;
        }
        if ((i3 & 16) != 0) {
            str4 = browserParams.version;
        }
        String str5 = str4;
        int i4 = i2;
        return browserParams.copy(str, str2, i4, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsInApp() {
        return this.isInApp;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final BrowserParams copy(@Nullable String url, @Nullable String resourceId, int isInApp, @Nullable String title, @Nullable String version) {
        return new BrowserParams(url, resourceId, isInApp, title, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserParams)) {
            return false;
        }
        BrowserParams browserParams = (BrowserParams) other;
        return Intrinsics.b(this.url, browserParams.url) && Intrinsics.b(this.resourceId, browserParams.resourceId) && this.isInApp == browserParams.isInApp && Intrinsics.b(this.title, browserParams.title) && Intrinsics.b(this.version, browserParams.version);
    }

    @Nullable
    public final String getResourceId() {
        return this.resourceId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourceId;
        int iD = ij6.d(this.isInApp, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.title;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.version;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final int isInApp() {
        return this.isInApp;
    }

    @NotNull
    public String toString() {
        String str = this.url;
        String str2 = this.resourceId;
        int i2 = this.isInApp;
        String str3 = this.title;
        String str4 = this.version;
        StringBuilder sbO = dv9.o("BrowserParams(url=", str, ", resourceId=", str2, ", isInApp=");
        y02.p(i2, ", title=", str3, ", version=", sbO);
        return dv9.l(sbO, str4, ")");
    }
}
