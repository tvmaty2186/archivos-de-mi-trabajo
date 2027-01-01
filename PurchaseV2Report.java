package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J)\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0003J[\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR1\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PurchaseV2Report;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "orderSrc", "", "sceneName", "pageName", "reportInfo", "additionalInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getOrderSrc", "()Ljava/lang/String;", "getSceneName", "getPageName", "getReportInfo", "getAdditionalInfo", "()Ljava/util/HashMap;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PurchaseV2Report extends BaseBean {

    @Nullable
    private final HashMap<String, Object> additionalInfo;

    @NotNull
    private final String orderSrc;

    @NotNull
    private final String pageName;

    @NotNull
    private final String reportInfo;

    @NotNull
    private final String sceneName;

    public PurchaseV2Report(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable HashMap<String, Object> map) {
        ij6.w(str, str2, str3, str4);
        this.orderSrc = str;
        this.sceneName = str2;
        this.pageName = str3;
        this.reportInfo = str4;
        this.additionalInfo = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchaseV2Report copy$default(PurchaseV2Report purchaseV2Report, String str, String str2, String str3, String str4, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = purchaseV2Report.orderSrc;
        }
        if ((i2 & 2) != 0) {
            str2 = purchaseV2Report.sceneName;
        }
        if ((i2 & 4) != 0) {
            str3 = purchaseV2Report.pageName;
        }
        if ((i2 & 8) != 0) {
            str4 = purchaseV2Report.reportInfo;
        }
        if ((i2 & 16) != 0) {
            map = purchaseV2Report.additionalInfo;
        }
        HashMap map2 = map;
        String str5 = str3;
        return purchaseV2Report.copy(str, str2, str5, str4, map2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderSrc() {
        return this.orderSrc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSceneName() {
        return this.sceneName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    public final HashMap<String, Object> component5() {
        return this.additionalInfo;
    }

    @NotNull
    public final PurchaseV2Report copy(@NotNull String orderSrc, @NotNull String sceneName, @NotNull String pageName, @NotNull String reportInfo, @Nullable HashMap<String, Object> additionalInfo) {
        orderSrc.getClass();
        sceneName.getClass();
        pageName.getClass();
        reportInfo.getClass();
        return new PurchaseV2Report(orderSrc, sceneName, pageName, reportInfo, additionalInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseV2Report)) {
            return false;
        }
        PurchaseV2Report purchaseV2Report = (PurchaseV2Report) other;
        return Intrinsics.b(this.orderSrc, purchaseV2Report.orderSrc) && Intrinsics.b(this.sceneName, purchaseV2Report.sceneName) && Intrinsics.b(this.pageName, purchaseV2Report.pageName) && Intrinsics.b(this.reportInfo, purchaseV2Report.reportInfo) && Intrinsics.b(this.additionalInfo, purchaseV2Report.additionalInfo);
    }

    @Nullable
    public final HashMap<String, Object> getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final String getOrderSrc() {
        return this.orderSrc;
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

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(this.orderSrc.hashCode() * 31, 31, this.sceneName), 31, this.pageName), 31, this.reportInfo);
        HashMap<String, Object> map = this.additionalInfo;
        return iD + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.orderSrc;
        String str2 = this.sceneName;
        String str3 = this.pageName;
        String str4 = this.reportInfo;
        HashMap<String, Object> map = this.additionalInfo;
        StringBuilder sbO = dv9.o("PurchaseV2Report(orderSrc=", str, ", sceneName=", str2, ", pageName=");
        dv9.x(sbO, str3, ", reportInfo=", str4, ", additionalInfo=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ PurchaseV2Report(String str, String str2, String str3, String str4, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : map);
    }
}
