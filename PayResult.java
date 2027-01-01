package com.newleaf.app.android.victor.webReward;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.np4;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0013J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0013Jz\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0013J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b0\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b1\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b2\u0010\u0015R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u00106R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010:R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b;\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b<\u0010\u0013¨\u0006="}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PayResult;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", NotificationCompat.CATEGORY_STATUS, "", NotificationCompat.CATEGORY_MESSAGE, "Lnp4;", "callback", "repayJson", "sceneName", "pageName", "googleResultCode", "Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "webPayConfig", "payCoins", "bonus", "<init>", "(ILjava/lang/String;Lnp4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;II)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lnp4;", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "component9", "component10", "copy", "(ILjava/lang/String;Lnp4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;II)Lcom/newleaf/app/android/victor/webReward/PayResult;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "Ljava/lang/String;", "getMsg", "Lnp4;", "getCallback", "getRepayJson", "getSceneName", "getPageName", "Ljava/lang/Integer;", "getGoogleResultCode", "setGoogleResultCode", "(Ljava/lang/Integer;)V", "Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "getWebPayConfig", "setWebPayConfig", "(Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;)V", "getPayCoins", "getBonus", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayResult extends BaseBean {
    private final int bonus;

    @Nullable
    private final np4 callback;

    @Nullable
    private Integer googleResultCode;

    @NotNull
    private final String msg;

    @NotNull
    private final String pageName;
    private final int payCoins;

    @NotNull
    private final String repayJson;

    @NotNull
    private final String sceneName;
    private final int status;

    @Nullable
    private WebPayConfig webPayConfig;

    public /* synthetic */ PayResult(int i2, String str, np4 np4Var, String str2, String str3, String str4, Integer num, WebPayConfig webPayConfig, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, (i5 & 4) != 0 ? null : np4Var, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? "" : str3, (i5 & 32) != 0 ? "" : str4, (i5 & 64) != 0 ? Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK) : num, (i5 & 128) != 0 ? null : webPayConfig, (i5 & 256) != 0 ? 0 : i3, (i5 & 512) != 0 ? 0 : i4);
    }

    public static /* synthetic */ PayResult copy$default(PayResult payResult, int i2, String str, np4 np4Var, String str2, String str3, String str4, Integer num, WebPayConfig webPayConfig, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = payResult.status;
        }
        if ((i5 & 2) != 0) {
            str = payResult.msg;
        }
        if ((i5 & 4) != 0) {
            payResult.getClass();
            np4Var = null;
        }
        if ((i5 & 8) != 0) {
            str2 = payResult.repayJson;
        }
        if ((i5 & 16) != 0) {
            str3 = payResult.sceneName;
        }
        if ((i5 & 32) != 0) {
            str4 = payResult.pageName;
        }
        if ((i5 & 64) != 0) {
            num = payResult.googleResultCode;
        }
        if ((i5 & 128) != 0) {
            webPayConfig = payResult.webPayConfig;
        }
        if ((i5 & 256) != 0) {
            i3 = payResult.payCoins;
        }
        if ((i5 & 512) != 0) {
            i4 = payResult.bonus;
        }
        int i6 = i3;
        int i7 = i4;
        Integer num2 = num;
        WebPayConfig webPayConfig2 = webPayConfig;
        String str5 = str3;
        String str6 = str4;
        return payResult.copy(i2, str, np4Var, str2, str5, str6, num2, webPayConfig2, i6, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final np4 component3() {
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRepayJson() {
        return this.repayJson;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSceneName() {
        return this.sceneName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getGoogleResultCode() {
        return this.googleResultCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final WebPayConfig getWebPayConfig() {
        return this.webPayConfig;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPayCoins() {
        return this.payCoins;
    }

    @NotNull
    public final PayResult copy(int status, @NotNull String msg, @Nullable np4 callback, @NotNull String repayJson, @NotNull String sceneName, @NotNull String pageName, @Nullable Integer googleResultCode, @Nullable WebPayConfig webPayConfig, int payCoins, int bonus) {
        msg.getClass();
        repayJson.getClass();
        sceneName.getClass();
        pageName.getClass();
        return new PayResult(status, msg, callback, repayJson, sceneName, pageName, googleResultCode, webPayConfig, payCoins, bonus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayResult)) {
            return false;
        }
        PayResult payResult = (PayResult) other;
        return this.status == payResult.status && Intrinsics.b(this.msg, payResult.msg) && Intrinsics.b(this.repayJson, payResult.repayJson) && Intrinsics.b(this.sceneName, payResult.sceneName) && Intrinsics.b(this.pageName, payResult.pageName) && Intrinsics.b(this.googleResultCode, payResult.googleResultCode) && Intrinsics.b(this.webPayConfig, payResult.webPayConfig) && this.payCoins == payResult.payCoins && this.bonus == payResult.bonus;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final np4 getCallback() {
        return null;
    }

    @Nullable
    public final Integer getGoogleResultCode() {
        return this.googleResultCode;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final int getPayCoins() {
        return this.payCoins;
    }

    @NotNull
    public final String getRepayJson() {
        return this.repayJson;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final WebPayConfig getWebPayConfig() {
        return this.webPayConfig;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(y02.d(Integer.hashCode(this.status) * 31, 961, this.msg), 31, this.repayJson), 31, this.sceneName), 31, this.pageName);
        Integer num = this.googleResultCode;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        WebPayConfig webPayConfig = this.webPayConfig;
        return Integer.hashCode(this.bonus) + ij6.d(this.payCoins, (iHashCode + (webPayConfig != null ? webPayConfig.hashCode() : 0)) * 31, 31);
    }

    public final void setGoogleResultCode(@Nullable Integer num) {
        this.googleResultCode = num;
    }

    public final void setWebPayConfig(@Nullable WebPayConfig webPayConfig) {
        this.webPayConfig = webPayConfig;
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        String str = this.msg;
        String str2 = this.repayJson;
        String str3 = this.sceneName;
        String str4 = this.pageName;
        Integer num = this.googleResultCode;
        WebPayConfig webPayConfig = this.webPayConfig;
        int i3 = this.payCoins;
        int i4 = this.bonus;
        StringBuilder sbN = dv9.n(i2, "PayResult(status=", ", msg=", str, ", callback=null, repayJson=");
        dv9.x(sbN, str2, ", sceneName=", str3, ", pageName=");
        sbN.append(str4);
        sbN.append(", googleResultCode=");
        sbN.append(num);
        sbN.append(", webPayConfig=");
        sbN.append(webPayConfig);
        sbN.append(", payCoins=");
        sbN.append(i3);
        sbN.append(", bonus=");
        return js1.k(sbN, ")", i4);
    }

    public PayResult(int i2, @NotNull String str, @Nullable np4 np4Var, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Integer num, @Nullable WebPayConfig webPayConfig, int i3, int i4) {
        ij6.w(str, str2, str3, str4);
        this.status = i2;
        this.msg = str;
        this.repayJson = str2;
        this.sceneName = str3;
        this.pageName = str4;
        this.googleResultCode = num;
        this.webPayConfig = webPayConfig;
        this.payCoins = i3;
        this.bonus = i4;
    }
}
