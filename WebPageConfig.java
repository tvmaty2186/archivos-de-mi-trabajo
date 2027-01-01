package com.newleaf.app.android.victor.config;

import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jq\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0014\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0019\"\u0004\b$\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00069"}, d2 = {"Lcom/newleaf/app/android/victor/config/WebPageConfig;", "Ljava/io/Serializable;", "pageTitle", "", "pageUrl", "jsName", "isCanExitPage", "", "jsClass", "Ljava/lang/Class;", "fromSrc", "fromPage", "isHiddenNavBar", "webPayConfig", "Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;Ljava/lang/String;Ljava/lang/String;ZLcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;)V", "getPageTitle", "()Ljava/lang/String;", "setPageTitle", "(Ljava/lang/String;)V", "getPageUrl", "setPageUrl", "getJsName", "setJsName", "()Z", "setCanExitPage", "(Z)V", "getJsClass", "()Ljava/lang/Class;", "setJsClass", "(Ljava/lang/Class;)V", "getFromSrc", "setFromSrc", "getFromPage", "setFromPage", "setHiddenNavBar", "getWebPayConfig", "()Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "setWebPayConfig", "(Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebPageConfig implements Serializable {

    @NotNull
    private String fromPage;

    @NotNull
    private String fromSrc;
    private boolean isCanExitPage;
    private boolean isHiddenNavBar;

    @Nullable
    private Class<?> jsClass;

    @Nullable
    private String jsName;

    @Nullable
    private String pageTitle;

    @Nullable
    private String pageUrl;

    @Nullable
    private WebPayConfig webPayConfig;

    public /* synthetic */ WebPageConfig(String str, String str2, String str3, boolean z, Class cls, String str4, String str5, boolean z2, WebPayConfig webPayConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : cls, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? null : webPayConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebPageConfig copy$default(WebPageConfig webPageConfig, String str, String str2, String str3, boolean z, Class cls, String str4, String str5, boolean z2, WebPayConfig webPayConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webPageConfig.pageTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = webPageConfig.pageUrl;
        }
        if ((i2 & 4) != 0) {
            str3 = webPageConfig.jsName;
        }
        if ((i2 & 8) != 0) {
            z = webPageConfig.isCanExitPage;
        }
        if ((i2 & 16) != 0) {
            cls = webPageConfig.jsClass;
        }
        if ((i2 & 32) != 0) {
            str4 = webPageConfig.fromSrc;
        }
        if ((i2 & 64) != 0) {
            str5 = webPageConfig.fromPage;
        }
        if ((i2 & 128) != 0) {
            z2 = webPageConfig.isHiddenNavBar;
        }
        if ((i2 & 256) != 0) {
            webPayConfig = webPageConfig.webPayConfig;
        }
        boolean z3 = z2;
        WebPayConfig webPayConfig2 = webPayConfig;
        String str6 = str4;
        String str7 = str5;
        Class cls2 = cls;
        String str8 = str3;
        return webPageConfig.copy(str, str2, str8, z, cls2, str6, str7, z3, webPayConfig2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageUrl() {
        return this.pageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJsName() {
        return this.jsName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCanExitPage() {
        return this.isCanExitPage;
    }

    @Nullable
    public final Class<?> component5() {
        return this.jsClass;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFromSrc() {
        return this.fromSrc;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFromPage() {
        return this.fromPage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsHiddenNavBar() {
        return this.isHiddenNavBar;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WebPayConfig getWebPayConfig() {
        return this.webPayConfig;
    }

    @NotNull
    public final WebPageConfig copy(@Nullable String pageTitle, @Nullable String pageUrl, @Nullable String jsName, boolean isCanExitPage, @Nullable Class<?> jsClass, @NotNull String fromSrc, @NotNull String fromPage, boolean isHiddenNavBar, @Nullable WebPayConfig webPayConfig) {
        fromSrc.getClass();
        fromPage.getClass();
        return new WebPageConfig(pageTitle, pageUrl, jsName, isCanExitPage, jsClass, fromSrc, fromPage, isHiddenNavBar, webPayConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPageConfig)) {
            return false;
        }
        WebPageConfig webPageConfig = (WebPageConfig) other;
        return Intrinsics.b(this.pageTitle, webPageConfig.pageTitle) && Intrinsics.b(this.pageUrl, webPageConfig.pageUrl) && Intrinsics.b(this.jsName, webPageConfig.jsName) && this.isCanExitPage == webPageConfig.isCanExitPage && Intrinsics.b(this.jsClass, webPageConfig.jsClass) && Intrinsics.b(this.fromSrc, webPageConfig.fromSrc) && Intrinsics.b(this.fromPage, webPageConfig.fromPage) && this.isHiddenNavBar == webPageConfig.isHiddenNavBar && Intrinsics.b(this.webPayConfig, webPageConfig.webPayConfig);
    }

    @NotNull
    public final String getFromPage() {
        return this.fromPage;
    }

    @NotNull
    public final String getFromSrc() {
        return this.fromSrc;
    }

    @Nullable
    public final Class<?> getJsClass() {
        return this.jsClass;
    }

    @Nullable
    public final String getJsName() {
        return this.jsName;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageUrl() {
        return this.pageUrl;
    }

    @Nullable
    public final WebPayConfig getWebPayConfig() {
        return this.webPayConfig;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jsName;
        int iA = qub.a((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isCanExitPage);
        Class<?> cls = this.jsClass;
        int iA2 = qub.a(y02.d(y02.d((iA + (cls == null ? 0 : cls.hashCode())) * 31, 31, this.fromSrc), 31, this.fromPage), 31, this.isHiddenNavBar);
        WebPayConfig webPayConfig = this.webPayConfig;
        return iA2 + (webPayConfig != null ? webPayConfig.hashCode() : 0);
    }

    public final boolean isCanExitPage() {
        return this.isCanExitPage;
    }

    public final boolean isHiddenNavBar() {
        return this.isHiddenNavBar;
    }

    public final void setCanExitPage(boolean z) {
        this.isCanExitPage = z;
    }

    public final void setFromPage(@NotNull String str) {
        str.getClass();
        this.fromPage = str;
    }

    public final void setFromSrc(@NotNull String str) {
        str.getClass();
        this.fromSrc = str;
    }

    public final void setHiddenNavBar(boolean z) {
        this.isHiddenNavBar = z;
    }

    public final void setJsClass(@Nullable Class<?> cls) {
        this.jsClass = cls;
    }

    public final void setJsName(@Nullable String str) {
        this.jsName = str;
    }

    public final void setPageTitle(@Nullable String str) {
        this.pageTitle = str;
    }

    public final void setPageUrl(@Nullable String str) {
        this.pageUrl = str;
    }

    public final void setWebPayConfig(@Nullable WebPayConfig webPayConfig) {
        this.webPayConfig = webPayConfig;
    }

    @NotNull
    public String toString() {
        String str = this.pageTitle;
        String str2 = this.pageUrl;
        String str3 = this.jsName;
        boolean z = this.isCanExitPage;
        Class<?> cls = this.jsClass;
        String str4 = this.fromSrc;
        String str5 = this.fromPage;
        boolean z2 = this.isHiddenNavBar;
        WebPayConfig webPayConfig = this.webPayConfig;
        StringBuilder sbO = dv9.o("WebPageConfig(pageTitle=", str, ", pageUrl=", str2, ", jsName=");
        dv9.y(sbO, str3, ", isCanExitPage=", z, ", jsClass=");
        sbO.append(cls);
        sbO.append(", fromSrc=");
        sbO.append(str4);
        sbO.append(", fromPage=");
        dv9.y(sbO, str5, ", isHiddenNavBar=", z2, ", webPayConfig=");
        sbO.append(webPayConfig);
        sbO.append(")");
        return sbO.toString();
    }

    public WebPageConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable Class<?> cls, @NotNull String str4, @NotNull String str5, boolean z2, @Nullable WebPayConfig webPayConfig) {
        str4.getClass();
        str5.getClass();
        this.pageTitle = str;
        this.pageUrl = str2;
        this.jsName = str3;
        this.isCanExitPage = z;
        this.jsClass = cls;
        this.fromSrc = str4;
        this.fromPage = str5;
        this.isHiddenNavBar = z2;
        this.webPayConfig = webPayConfig;
    }

    public WebPageConfig() {
        this(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
    }
}
