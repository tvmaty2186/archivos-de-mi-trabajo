package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/AdJumpParam;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "url", "", "app_title", "url_title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getApp_title", "getUrl_title", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdJumpParam extends BaseBean {

    @NotNull
    private final String app_title;

    @NotNull
    private final String url;

    @NotNull
    private final String url_title;

    public AdJumpParam(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.url = str;
        this.app_title = str2;
        this.url_title = str3;
    }

    public static /* synthetic */ AdJumpParam copy$default(AdJumpParam adJumpParam, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adJumpParam.url;
        }
        if ((i2 & 2) != 0) {
            str2 = adJumpParam.app_title;
        }
        if ((i2 & 4) != 0) {
            str3 = adJumpParam.url_title;
        }
        return adJumpParam.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApp_title() {
        return this.app_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl_title() {
        return this.url_title;
    }

    @NotNull
    public final AdJumpParam copy(@NotNull String url, @NotNull String app_title, @NotNull String url_title) {
        url.getClass();
        app_title.getClass();
        url_title.getClass();
        return new AdJumpParam(url, app_title, url_title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdJumpParam)) {
            return false;
        }
        AdJumpParam adJumpParam = (AdJumpParam) other;
        return Intrinsics.b(this.url, adJumpParam.url) && Intrinsics.b(this.app_title, adJumpParam.app_title) && Intrinsics.b(this.url_title, adJumpParam.url_title);
    }

    @NotNull
    public final String getApp_title() {
        return this.app_title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getUrl_title() {
        return this.url_title;
    }

    public int hashCode() {
        return this.url_title.hashCode() + y02.d(this.url.hashCode() * 31, 31, this.app_title);
    }

    @NotNull
    public String toString() {
        String str = this.url;
        String str2 = this.app_title;
        return dv9.l(dv9.o("AdJumpParam(url=", str, ", app_title=", str2, ", url_title="), this.url_title, ")");
    }
}
