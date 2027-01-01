package com.newleaf.app.android.victor.bean;

import com.applovin.sdk.AppLovinEventTypes;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.Gson;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qc4;
import defpackage.yz0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012,\b\u0002\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010H\u001a\u00020\u0000J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010^\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001dHÆ\u0003J£\u0002\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052,\b\u0002\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001dHÆ\u0001J\u0014\u0010`\u001a\u00020a2\b\u0010b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010d\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010!\"\u0004\b9\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010%\"\u0004\bA\u0010'R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010%\"\u0004\bC\u0010'R>\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006e"}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "pop_type", "", "sub_type", "", "pop_id", "pop_title", "rights", "trigger_frequency", "pic", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "promotionMark", "priceText", "promotionText", "trigger_count", "app_type", "popup_order", "discount_style", "jump_type", "benefits_text", "count_down", "h5_url", "h5_version", "h5_activity_id", "h5_pop_json", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/bean/VipSkuDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getPop_type", "()I", "setPop_type", "(I)V", "getSub_type", "()Ljava/lang/String;", "setSub_type", "(Ljava/lang/String;)V", "getPop_id", "getPop_title", "getRights", "getTrigger_frequency", "getPic", "getProduct", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "getPromotionMark", "setPromotionMark", "getPriceText", "getPromotionText", "getTrigger_count", "getApp_type", "setApp_type", "getPopup_order", "getDiscount_style", "getJump_type", "setJump_type", "getBenefits_text", "setBenefits_text", "getCount_down", "setCount_down", "getH5_url", "setH5_url", "getH5_version", "setH5_version", "getH5_activity_id", "setH5_activity_id", "getH5_pop_json", "()Ljava/util/HashMap;", "setH5_pop_json", "(Ljava/util/HashMap;)V", "deepCopy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipDialogBean extends BaseBean {
    private int app_type;

    @Nullable
    private String benefits_text;
    private int count_down;
    private final int discount_style;

    @Nullable
    private String h5_activity_id;

    @Nullable
    private HashMap<String, Object> h5_pop_json;

    @Nullable
    private String h5_url;

    @Nullable
    private String h5_version;
    private int jump_type;

    @Nullable
    private final String pic;

    @Nullable
    private final String pop_id;

    @Nullable
    private final String pop_title;
    private int pop_type;
    private final int popup_order;

    @Nullable
    private final String priceText;

    @Nullable
    private final VipSkuDetail product;

    @Nullable
    private String promotionMark;

    @Nullable
    private final String promotionText;

    @Nullable
    private final String rights;

    @Nullable
    private String sub_type;
    private final int trigger_count;
    private final int trigger_frequency;

    public /* synthetic */ VipDialogBean(int i2, String str, String str2, String str3, String str4, int i3, String str5, VipSkuDetail vipSkuDetail, String str6, String str7, String str8, int i4, int i5, int i6, int i7, int i8, String str9, int i9, String str10, String str11, String str12, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1 : i2, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? 1 : i3, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? null : vipSkuDetail, (i10 & 256) != 0 ? "" : str6, (i10 & 512) != 0 ? "" : str7, (i10 & 1024) != 0 ? "" : str8, (i10 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 1 : i4, (i10 & 4096) != 0 ? 1 : i5, (i10 & 8192) != 0 ? 1 : i6, (i10 & 16384) != 0 ? 1 : i7, (i10 & 32768) != 0 ? 1 : i8, (i10 & 65536) != 0 ? "" : str9, (i10 & 131072) != 0 ? 0 : i9, (i10 & 262144) != 0 ? "" : str10, (i10 & 524288) != 0 ? "" : str11, (i10 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 0 ? str12 : "", (i10 & 2097152) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipDialogBean copy$default(VipDialogBean vipDialogBean, int i2, String str, String str2, String str3, String str4, int i3, String str5, VipSkuDetail vipSkuDetail, String str6, String str7, String str8, int i4, int i5, int i6, int i7, int i8, String str9, int i9, String str10, String str11, String str12, HashMap map, int i10, Object obj) {
        HashMap map2;
        String str13;
        int i11 = (i10 & 1) != 0 ? vipDialogBean.pop_type : i2;
        String str14 = (i10 & 2) != 0 ? vipDialogBean.sub_type : str;
        String str15 = (i10 & 4) != 0 ? vipDialogBean.pop_id : str2;
        String str16 = (i10 & 8) != 0 ? vipDialogBean.pop_title : str3;
        String str17 = (i10 & 16) != 0 ? vipDialogBean.rights : str4;
        int i12 = (i10 & 32) != 0 ? vipDialogBean.trigger_frequency : i3;
        String str18 = (i10 & 64) != 0 ? vipDialogBean.pic : str5;
        VipSkuDetail vipSkuDetail2 = (i10 & 128) != 0 ? vipDialogBean.product : vipSkuDetail;
        String str19 = (i10 & 256) != 0 ? vipDialogBean.promotionMark : str6;
        String str20 = (i10 & 512) != 0 ? vipDialogBean.priceText : str7;
        String str21 = (i10 & 1024) != 0 ? vipDialogBean.promotionText : str8;
        int i13 = (i10 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? vipDialogBean.trigger_count : i4;
        int i14 = (i10 & 4096) != 0 ? vipDialogBean.app_type : i5;
        int i15 = (i10 & 8192) != 0 ? vipDialogBean.popup_order : i6;
        int i16 = i11;
        int i17 = (i10 & 16384) != 0 ? vipDialogBean.discount_style : i7;
        int i18 = (i10 & 32768) != 0 ? vipDialogBean.jump_type : i8;
        String str22 = (i10 & 65536) != 0 ? vipDialogBean.benefits_text : str9;
        int i19 = (i10 & 131072) != 0 ? vipDialogBean.count_down : i9;
        String str23 = (i10 & 262144) != 0 ? vipDialogBean.h5_url : str10;
        String str24 = (i10 & 524288) != 0 ? vipDialogBean.h5_version : str11;
        String str25 = (i10 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? vipDialogBean.h5_activity_id : str12;
        if ((i10 & 2097152) != 0) {
            str13 = str25;
            map2 = vipDialogBean.h5_pop_json;
        } else {
            map2 = map;
            str13 = str25;
        }
        return vipDialogBean.copy(i16, str14, str15, str16, str17, i12, str18, vipSkuDetail2, str19, str20, str21, i13, i14, i15, i17, i18, str22, i19, str23, str24, str13, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPop_type() {
        return this.pop_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPriceText() {
        return this.priceText;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPromotionText() {
        return this.promotionText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getTrigger_count() {
        return this.trigger_count;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getApp_type() {
        return this.app_type;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getPopup_order() {
        return this.popup_order;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getDiscount_style() {
        return this.discount_style;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getJump_type() {
        return this.jump_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBenefits_text() {
        return this.benefits_text;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getH5_url() {
        return this.h5_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub_type() {
        return this.sub_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getH5_version() {
        return this.h5_version;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getH5_activity_id() {
        return this.h5_activity_id;
    }

    @Nullable
    public final HashMap<String, Object> component22() {
        return this.h5_pop_json;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPop_id() {
        return this.pop_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPop_title() {
        return this.pop_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRights() {
        return this.rights;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPromotionMark() {
        return this.promotionMark;
    }

    @NotNull
    public final VipDialogBean copy(int pop_type, @Nullable String sub_type, @Nullable String pop_id, @Nullable String pop_title, @Nullable String rights, int trigger_frequency, @Nullable String pic, @Nullable VipSkuDetail product, @Nullable String promotionMark, @Nullable String priceText, @Nullable String promotionText, int trigger_count, int app_type, int popup_order, int discount_style, int jump_type, @Nullable String benefits_text, int count_down, @Nullable String h5_url, @Nullable String h5_version, @Nullable String h5_activity_id, @Nullable HashMap<String, Object> h5_pop_json) {
        return new VipDialogBean(pop_type, sub_type, pop_id, pop_title, rights, trigger_frequency, pic, product, promotionMark, priceText, promotionText, trigger_count, app_type, popup_order, discount_style, jump_type, benefits_text, count_down, h5_url, h5_version, h5_activity_id, h5_pop_json);
    }

    @NotNull
    public final VipDialogBean deepCopy() {
        Gson gson = qc4.a;
        Object objFromJson = gson.fromJson(gson.toJson(this), (Class<Object>) VipDialogBean.class);
        objFromJson.getClass();
        return (VipDialogBean) objFromJson;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipDialogBean)) {
            return false;
        }
        VipDialogBean vipDialogBean = (VipDialogBean) other;
        return this.pop_type == vipDialogBean.pop_type && Intrinsics.b(this.sub_type, vipDialogBean.sub_type) && Intrinsics.b(this.pop_id, vipDialogBean.pop_id) && Intrinsics.b(this.pop_title, vipDialogBean.pop_title) && Intrinsics.b(this.rights, vipDialogBean.rights) && this.trigger_frequency == vipDialogBean.trigger_frequency && Intrinsics.b(this.pic, vipDialogBean.pic) && Intrinsics.b(this.product, vipDialogBean.product) && Intrinsics.b(this.promotionMark, vipDialogBean.promotionMark) && Intrinsics.b(this.priceText, vipDialogBean.priceText) && Intrinsics.b(this.promotionText, vipDialogBean.promotionText) && this.trigger_count == vipDialogBean.trigger_count && this.app_type == vipDialogBean.app_type && this.popup_order == vipDialogBean.popup_order && this.discount_style == vipDialogBean.discount_style && this.jump_type == vipDialogBean.jump_type && Intrinsics.b(this.benefits_text, vipDialogBean.benefits_text) && this.count_down == vipDialogBean.count_down && Intrinsics.b(this.h5_url, vipDialogBean.h5_url) && Intrinsics.b(this.h5_version, vipDialogBean.h5_version) && Intrinsics.b(this.h5_activity_id, vipDialogBean.h5_activity_id) && Intrinsics.b(this.h5_pop_json, vipDialogBean.h5_pop_json);
    }

    public final int getApp_type() {
        return this.app_type;
    }

    @Nullable
    public final String getBenefits_text() {
        return this.benefits_text;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    public final int getDiscount_style() {
        return this.discount_style;
    }

    @Nullable
    public final String getH5_activity_id() {
        return this.h5_activity_id;
    }

    @Nullable
    public final HashMap<String, Object> getH5_pop_json() {
        return this.h5_pop_json;
    }

    @Nullable
    public final String getH5_url() {
        return this.h5_url;
    }

    @Nullable
    public final String getH5_version() {
        return this.h5_version;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    public final String getPop_id() {
        return this.pop_id;
    }

    @Nullable
    public final String getPop_title() {
        return this.pop_title;
    }

    public final int getPop_type() {
        return this.pop_type;
    }

    public final int getPopup_order() {
        return this.popup_order;
    }

    @Nullable
    public final String getPriceText() {
        return this.priceText;
    }

    @Nullable
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    @Nullable
    public final String getPromotionMark() {
        return this.promotionMark;
    }

    @Nullable
    public final String getPromotionText() {
        return this.promotionText;
    }

    @Nullable
    public final String getRights() {
        return this.rights;
    }

    @Nullable
    public final String getSub_type() {
        return this.sub_type;
    }

    public final int getTrigger_count() {
        return this.trigger_count;
    }

    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.pop_type) * 31;
        String str = this.sub_type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pop_id;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pop_title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rights;
        int iD = ij6.d(this.trigger_frequency, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.pic;
        int iHashCode5 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        VipSkuDetail vipSkuDetail = this.product;
        int iHashCode6 = (iHashCode5 + (vipSkuDetail == null ? 0 : vipSkuDetail.hashCode())) * 31;
        String str6 = this.promotionMark;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.priceText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.promotionText;
        int iD2 = ij6.d(this.jump_type, ij6.d(this.discount_style, ij6.d(this.popup_order, ij6.d(this.app_type, ij6.d(this.trigger_count, (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31), 31), 31), 31);
        String str9 = this.benefits_text;
        int iD3 = ij6.d(this.count_down, (iD2 + (str9 == null ? 0 : str9.hashCode())) * 31, 31);
        String str10 = this.h5_url;
        int iHashCode9 = (iD3 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.h5_version;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.h5_activity_id;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        HashMap<String, Object> map = this.h5_pop_json;
        return iHashCode11 + (map != null ? map.hashCode() : 0);
    }

    public final void setApp_type(int i2) {
        this.app_type = i2;
    }

    public final void setBenefits_text(@Nullable String str) {
        this.benefits_text = str;
    }

    public final void setCount_down(int i2) {
        this.count_down = i2;
    }

    public final void setH5_activity_id(@Nullable String str) {
        this.h5_activity_id = str;
    }

    public final void setH5_pop_json(@Nullable HashMap<String, Object> map) {
        this.h5_pop_json = map;
    }

    public final void setH5_url(@Nullable String str) {
        this.h5_url = str;
    }

    public final void setH5_version(@Nullable String str) {
        this.h5_version = str;
    }

    public final void setJump_type(int i2) {
        this.jump_type = i2;
    }

    public final void setPop_type(int i2) {
        this.pop_type = i2;
    }

    public final void setPromotionMark(@Nullable String str) {
        this.promotionMark = str;
    }

    public final void setSub_type(@Nullable String str) {
        this.sub_type = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.pop_type;
        String str = this.sub_type;
        String str2 = this.pop_id;
        String str3 = this.pop_title;
        String str4 = this.rights;
        int i3 = this.trigger_frequency;
        String str5 = this.pic;
        VipSkuDetail vipSkuDetail = this.product;
        String str6 = this.promotionMark;
        String str7 = this.priceText;
        String str8 = this.promotionText;
        int i4 = this.trigger_count;
        int i5 = this.app_type;
        int i6 = this.popup_order;
        int i7 = this.discount_style;
        int i8 = this.jump_type;
        String str9 = this.benefits_text;
        int i9 = this.count_down;
        String str10 = this.h5_url;
        String str11 = this.h5_version;
        String str12 = this.h5_activity_id;
        HashMap<String, Object> map = this.h5_pop_json;
        StringBuilder sbN = dv9.n(i2, "VipDialogBean(pop_type=", ", sub_type=", str, ", pop_id=");
        dv9.x(sbN, str2, ", pop_title=", str3, ", rights=");
        yz0.l(i3, str4, ", trigger_frequency=", ", pic=", sbN);
        sbN.append(str5);
        sbN.append(", product=");
        sbN.append(vipSkuDetail);
        sbN.append(", promotionMark=");
        dv9.x(sbN, str6, ", priceText=", str7, ", promotionText=");
        yz0.l(i4, str8, ", trigger_count=", ", app_type=", sbN);
        dv9.r(i5, i6, ", popup_order=", ", discount_style=", sbN);
        dv9.r(i7, i8, ", jump_type=", ", benefits_text=", sbN);
        yz0.l(i9, str9, ", count_down=", ", h5_url=", sbN);
        dv9.x(sbN, str10, ", h5_version=", str11, ", h5_activity_id=");
        sbN.append(str12);
        sbN.append(", h5_pop_json=");
        sbN.append(map);
        sbN.append(")");
        return sbN.toString();
    }

    public VipDialogBean(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i3, @Nullable String str5, @Nullable VipSkuDetail vipSkuDetail, @Nullable String str6, @Nullable String str7, @Nullable String str8, int i4, int i5, int i6, int i7, int i8, @Nullable String str9, int i9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable HashMap<String, Object> map) {
        this.pop_type = i2;
        this.sub_type = str;
        this.pop_id = str2;
        this.pop_title = str3;
        this.rights = str4;
        this.trigger_frequency = i3;
        this.pic = str5;
        this.product = vipSkuDetail;
        this.promotionMark = str6;
        this.priceText = str7;
        this.promotionText = str8;
        this.trigger_count = i4;
        this.app_type = i5;
        this.popup_order = i6;
        this.discount_style = i7;
        this.jump_type = i8;
        this.benefits_text = str9;
        this.count_down = i9;
        this.h5_url = str10;
        this.h5_version = str11;
        this.h5_activity_id = str12;
        this.h5_pop_json = map;
    }

    public VipDialogBean() {
        this(0, null, null, null, null, 0, null, null, null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, null, null, 4194303, null);
    }
}
