package com.newleaf.app.android.victor.player.ad;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/VipSubscribeVideoCardContent;", "Lcom/newleaf/app/android/victor/base/BaseBean;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "normal_background_img", "", "button_background_img", "button_text", "button_text_color", "cardData", "Lcom/google/gson/JsonElement;", "<init>", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getProduct", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "getNormal_background_img", "()Ljava/lang/String;", "getButton_background_img", "getButton_text", "getButton_text_color", "getCardData", "()Lcom/google/gson/JsonElement;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipSubscribeVideoCardContent extends BaseBean {

    @Nullable
    private final String button_background_img;

    @Nullable
    private final String button_text;

    @Nullable
    private final String button_text_color;

    @SerializedName("card_data")
    @Nullable
    private final JsonElement cardData;

    @Nullable
    private final String normal_background_img;

    @Nullable
    private final VipSkuDetail product;

    public /* synthetic */ VipSubscribeVideoCardContent(VipSkuDetail vipSkuDetail, String str, String str2, String str3, String str4, JsonElement jsonElement, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : vipSkuDetail, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : jsonElement);
    }

    public static /* synthetic */ VipSubscribeVideoCardContent copy$default(VipSubscribeVideoCardContent vipSubscribeVideoCardContent, VipSkuDetail vipSkuDetail, String str, String str2, String str3, String str4, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vipSkuDetail = vipSubscribeVideoCardContent.product;
        }
        if ((i2 & 2) != 0) {
            str = vipSubscribeVideoCardContent.normal_background_img;
        }
        if ((i2 & 4) != 0) {
            str2 = vipSubscribeVideoCardContent.button_background_img;
        }
        if ((i2 & 8) != 0) {
            str3 = vipSubscribeVideoCardContent.button_text;
        }
        if ((i2 & 16) != 0) {
            str4 = vipSubscribeVideoCardContent.button_text_color;
        }
        if ((i2 & 32) != 0) {
            jsonElement = vipSubscribeVideoCardContent.cardData;
        }
        String str5 = str4;
        JsonElement jsonElement2 = jsonElement;
        return vipSubscribeVideoCardContent.copy(vipSkuDetail, str, str2, str3, str5, jsonElement2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNormal_background_img() {
        return this.normal_background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButton_background_img() {
        return this.button_background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final JsonElement getCardData() {
        return this.cardData;
    }

    @NotNull
    public final VipSubscribeVideoCardContent copy(@Nullable VipSkuDetail product, @Nullable String normal_background_img, @Nullable String button_background_img, @Nullable String button_text, @Nullable String button_text_color, @Nullable JsonElement cardData) {
        return new VipSubscribeVideoCardContent(product, normal_background_img, button_background_img, button_text, button_text_color, cardData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipSubscribeVideoCardContent)) {
            return false;
        }
        VipSubscribeVideoCardContent vipSubscribeVideoCardContent = (VipSubscribeVideoCardContent) other;
        return Intrinsics.b(this.product, vipSubscribeVideoCardContent.product) && Intrinsics.b(this.normal_background_img, vipSubscribeVideoCardContent.normal_background_img) && Intrinsics.b(this.button_background_img, vipSubscribeVideoCardContent.button_background_img) && Intrinsics.b(this.button_text, vipSubscribeVideoCardContent.button_text) && Intrinsics.b(this.button_text_color, vipSubscribeVideoCardContent.button_text_color) && Intrinsics.b(this.cardData, vipSubscribeVideoCardContent.cardData);
    }

    @Nullable
    public final String getButton_background_img() {
        return this.button_background_img;
    }

    @Nullable
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @Nullable
    public final JsonElement getCardData() {
        return this.cardData;
    }

    @Nullable
    public final String getNormal_background_img() {
        return this.normal_background_img;
    }

    @Nullable
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    public int hashCode() {
        VipSkuDetail vipSkuDetail = this.product;
        int iHashCode = (vipSkuDetail == null ? 0 : vipSkuDetail.hashCode()) * 31;
        String str = this.normal_background_img;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.button_background_img;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.button_text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.button_text_color;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonElement jsonElement = this.cardData;
        return iHashCode5 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        VipSkuDetail vipSkuDetail = this.product;
        String str = this.normal_background_img;
        String str2 = this.button_background_img;
        String str3 = this.button_text;
        String str4 = this.button_text_color;
        JsonElement jsonElement = this.cardData;
        StringBuilder sb = new StringBuilder("VipSubscribeVideoCardContent(product=");
        sb.append(vipSkuDetail);
        sb.append(", normal_background_img=");
        sb.append(str);
        sb.append(", button_background_img=");
        dv9.x(sb, str2, ", button_text=", str3, ", button_text_color=");
        sb.append(str4);
        sb.append(", cardData=");
        sb.append(jsonElement);
        sb.append(")");
        return sb.toString();
    }

    public VipSubscribeVideoCardContent(@Nullable VipSkuDetail vipSkuDetail, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JsonElement jsonElement) {
        this.product = vipSkuDetail;
        this.normal_background_img = str;
        this.button_background_img = str2;
        this.button_text = str3;
        this.button_text_color = str4;
        this.cardData = jsonElement;
    }

    public VipSubscribeVideoCardContent() {
        this(null, null, null, null, null, null, 63, null);
    }
}
