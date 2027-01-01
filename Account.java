package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\bi\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u008b\u0001B©\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b%\u0010&J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\u0011\u0010j\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\rHÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010`J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010`JÐ\u0002\u0010\u0083\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010\u0084\u0001J\u0018\u0010\u0085\u0001\u001a\u00030\u0086\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001HÖ\u0083\u0004J\u000b\u0010\u0089\u0001\u001a\u00020\u0003HÖ\u0081\u0004J\u000b\u0010\u008a\u0001\u001a\u00020\u001cHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010(\"\u0004\b4\u0010*R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010(\"\u0004\b:\u0010*R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010(\"\u0004\bB\u0010*R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010(\"\u0004\bD\u0010*R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010(R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010(R\u001e\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010(\"\u0004\bI\u0010*R\u001e\u0010\u0018\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010*R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010(\"\u0004\bM\u0010*R\u001e\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010(\"\u0004\bO\u0010*R \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR \u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR \u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR\u001e\u0010\u001f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010(\"\u0004\bY\u0010*R\u001e\u0010 \u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010(\"\u0004\b[\u0010*R\u001a\u0010!\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010(\"\u0004\b]\u0010*R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010QR\u001a\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010a\u001a\u0004\b_\u0010`R\u001e\u0010$\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010a\u001a\u0004\bb\u0010`\"\u0004\bc\u0010d¨\u0006\u008c\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/bean/Account;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "coins", "", "bonus", "ads_free_sec", "will_expire_bonus", "will_expire_days", "will_expire_list", "", "Lcom/newleaf/app/android/victor/bean/Account$WillExpireBonusInfo;", "sub_status", "paused_auto_resume_time", "", "sub_paused_status", "vip_sec", "vip_expire", "vip_status", "vip_type", "sub_type", "his_sub_type", "is_vip_renew", "pay_amount", "vipPoints", "vipCategory", "total_option_cards", "otpVip", "otpPhone", "", "vipText", "otpVipText", "otpSource", "otpVipType", "ad_free_status", "otpVipDesc", "appVipExpire", "pay_channel_type", "<init>", "(IIIIILjava/util/List;IJIIIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCoins", "()I", "setCoins", "(I)V", "getBonus", "setBonus", "getAds_free_sec", "setAds_free_sec", "getWill_expire_bonus", "getWill_expire_days", "getWill_expire_list", "()Ljava/util/List;", "getSub_status", "setSub_status", "getPaused_auto_resume_time", "()J", "setPaused_auto_resume_time", "(J)V", "getSub_paused_status", "setSub_paused_status", "getVip_sec", "setVip_sec", "getVip_expire", "setVip_expire", "getVip_status", "setVip_status", "getVip_type", "setVip_type", "getSub_type", "setSub_type", "getHis_sub_type", "setHis_sub_type", "getPay_amount", "getVipPoints", "setVipPoints", "getVipCategory", "setVipCategory", "getTotal_option_cards", "setTotal_option_cards", "getOtpVip", "setOtpVip", "getOtpPhone", "()Ljava/lang/String;", "setOtpPhone", "(Ljava/lang/String;)V", "getVipText", "setVipText", "getOtpVipText", "setOtpVipText", "getOtpSource", "setOtpSource", "getOtpVipType", "setOtpVipType", "getAd_free_status", "setAd_free_status", "getOtpVipDesc", "getAppVipExpire", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPay_channel_type", "setPay_channel_type", "(Ljava/lang/Integer;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(IIIIILjava/util/List;IJIIIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/Account;", "equals", "", "other", "", "hashCode", "toString", "WillExpireBonusInfo", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Account extends BaseBean {
    private int ad_free_status;
    private int ads_free_sec;

    @SerializedName("app_vip_expire")
    @Nullable
    private final Integer appVipExpire;
    private int bonus;
    private int coins;
    private int his_sub_type;
    private final int is_vip_renew;

    @SerializedName("otp_phone")
    @Nullable
    private String otpPhone;

    @SerializedName("otp_source")
    private int otpSource;

    @SerializedName("otp_vip")
    private int otpVip;

    @SerializedName("otp_vip_desc")
    @Nullable
    private final String otpVipDesc;

    @SerializedName("otp_vip_text")
    @Nullable
    private String otpVipText;

    @SerializedName("otp_vip_type")
    private int otpVipType;
    private long paused_auto_resume_time;
    private final int pay_amount;

    @Nullable
    private Integer pay_channel_type;
    private int sub_paused_status;
    private int sub_status;
    private int sub_type;
    private int total_option_cards;

    @SerializedName("vip_category")
    private int vipCategory;

    @SerializedName("vip_points")
    private int vipPoints;

    @SerializedName("vip_text")
    @Nullable
    private String vipText;
    private int vip_expire;
    private int vip_sec;
    private int vip_status;
    private int vip_type;
    private final int will_expire_bonus;
    private final int will_expire_days;

    @Nullable
    private final List<WillExpireBonusInfo> will_expire_list;

    public /* synthetic */ Account(int i2, int i3, int i4, int i5, int i6, List list, int i7, long j, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, String str, String str2, String str3, int i21, int i22, int i23, String str4, Integer num, Integer num2, int i24, DefaultConstructorMarker defaultConstructorMarker) {
        this((i24 & 1) != 0 ? 0 : i2, (i24 & 2) != 0 ? 0 : i3, i4, i5, i6, (i24 & 32) != 0 ? null : list, i7, (i24 & 128) != 0 ? 0L : j, (i24 & 256) != 0 ? 0 : i8, i9, i10, i11, i12, i13, i14, i15, (65536 & i24) != 0 ? 0 : i16, i17, i18, i19, i20, (2097152 & i24) != 0 ? "" : str, (4194304 & i24) != 0 ? "" : str2, (8388608 & i24) != 0 ? "" : str3, (16777216 & i24) != 0 ? 0 : i21, (33554432 & i24) != 0 ? 0 : i22, (67108864 & i24) != 0 ? 0 : i23, (134217728 & i24) != 0 ? null : str4, (268435456 & i24) != 0 ? 0 : num, (i24 & 536870912) != 0 ? 0 : num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Account copy$default(Account account, int i2, int i3, int i4, int i5, int i6, List list, int i7, long j, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, String str, String str2, String str3, int i21, int i22, int i23, String str4, Integer num, Integer num2, int i24, Object obj) {
        Integer num3;
        Integer num4;
        int i25 = (i24 & 1) != 0 ? account.coins : i2;
        int i26 = (i24 & 2) != 0 ? account.bonus : i3;
        int i27 = (i24 & 4) != 0 ? account.ads_free_sec : i4;
        int i28 = (i24 & 8) != 0 ? account.will_expire_bonus : i5;
        int i29 = (i24 & 16) != 0 ? account.will_expire_days : i6;
        List list2 = (i24 & 32) != 0 ? account.will_expire_list : list;
        int i30 = (i24 & 64) != 0 ? account.sub_status : i7;
        long j2 = (i24 & 128) != 0 ? account.paused_auto_resume_time : j;
        int i31 = (i24 & 256) != 0 ? account.sub_paused_status : i8;
        int i32 = (i24 & 512) != 0 ? account.vip_sec : i9;
        int i33 = (i24 & 1024) != 0 ? account.vip_expire : i10;
        int i34 = (i24 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? account.vip_status : i11;
        int i35 = (i24 & 4096) != 0 ? account.vip_type : i12;
        int i36 = i25;
        int i37 = (i24 & 8192) != 0 ? account.sub_type : i13;
        int i38 = (i24 & 16384) != 0 ? account.his_sub_type : i14;
        int i39 = (i24 & 32768) != 0 ? account.is_vip_renew : i15;
        int i40 = (i24 & 65536) != 0 ? account.pay_amount : i16;
        int i41 = (i24 & 131072) != 0 ? account.vipPoints : i17;
        int i42 = (i24 & 262144) != 0 ? account.vipCategory : i18;
        int i43 = (i24 & 524288) != 0 ? account.total_option_cards : i19;
        int i44 = (i24 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? account.otpVip : i20;
        String str5 = (i24 & 2097152) != 0 ? account.otpPhone : str;
        String str6 = (i24 & 4194304) != 0 ? account.vipText : str2;
        String str7 = (i24 & 8388608) != 0 ? account.otpVipText : str3;
        int i45 = (i24 & 16777216) != 0 ? account.otpSource : i21;
        int i46 = (i24 & 33554432) != 0 ? account.otpVipType : i22;
        int i47 = (i24 & 67108864) != 0 ? account.ad_free_status : i23;
        String str8 = (i24 & 134217728) != 0 ? account.otpVipDesc : str4;
        Integer num5 = (i24 & 268435456) != 0 ? account.appVipExpire : num;
        if ((i24 & 536870912) != 0) {
            num4 = num5;
            num3 = account.pay_channel_type;
        } else {
            num3 = num2;
            num4 = num5;
        }
        return account.copy(i36, i26, i27, i28, i29, list2, i30, j2, i31, i32, i33, i34, i35, i37, i38, i39, i40, i41, i42, i43, i44, str5, str6, str7, i45, i46, i47, str8, num4, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getVip_sec() {
        return this.vip_sec;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVip_expire() {
        return this.vip_expire;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getVip_status() {
        return this.vip_status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getVip_type() {
        return this.vip_type;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getSub_type() {
        return this.sub_type;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getHis_sub_type() {
        return this.his_sub_type;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getIs_vip_renew() {
        return this.is_vip_renew;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getPay_amount() {
        return this.pay_amount;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getVipPoints() {
        return this.vipPoints;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getVipCategory() {
        return this.vipCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getTotal_option_cards() {
        return this.total_option_cards;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getOtpVip() {
        return this.otpVip;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getOtpPhone() {
        return this.otpPhone;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getVipText() {
        return this.vipText;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getOtpVipText() {
        return this.otpVipText;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getOtpSource() {
        return this.otpSource;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getOtpVipType() {
        return this.otpVipType;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getAd_free_status() {
        return this.ad_free_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getOtpVipDesc() {
        return this.otpVipDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Integer getAppVipExpire() {
        return this.appVipExpire;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAds_free_sec() {
        return this.ads_free_sec;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getPay_channel_type() {
        return this.pay_channel_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWill_expire_bonus() {
        return this.will_expire_bonus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWill_expire_days() {
        return this.will_expire_days;
    }

    @Nullable
    public final List<WillExpireBonusInfo> component6() {
        return this.will_expire_list;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSub_status() {
        return this.sub_status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getPaused_auto_resume_time() {
        return this.paused_auto_resume_time;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSub_paused_status() {
        return this.sub_paused_status;
    }

    @NotNull
    public final Account copy(int coins, int bonus, int ads_free_sec, int will_expire_bonus, int will_expire_days, @Nullable List<WillExpireBonusInfo> will_expire_list, int sub_status, long paused_auto_resume_time, int sub_paused_status, int vip_sec, int vip_expire, int vip_status, int vip_type, int sub_type, int his_sub_type, int is_vip_renew, int pay_amount, int vipPoints, int vipCategory, int total_option_cards, int otpVip, @Nullable String otpPhone, @Nullable String vipText, @Nullable String otpVipText, int otpSource, int otpVipType, int ad_free_status, @Nullable String otpVipDesc, @Nullable Integer appVipExpire, @Nullable Integer pay_channel_type) {
        return new Account(coins, bonus, ads_free_sec, will_expire_bonus, will_expire_days, will_expire_list, sub_status, paused_auto_resume_time, sub_paused_status, vip_sec, vip_expire, vip_status, vip_type, sub_type, his_sub_type, is_vip_renew, pay_amount, vipPoints, vipCategory, total_option_cards, otpVip, otpPhone, vipText, otpVipText, otpSource, otpVipType, ad_free_status, otpVipDesc, appVipExpire, pay_channel_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return this.coins == account.coins && this.bonus == account.bonus && this.ads_free_sec == account.ads_free_sec && this.will_expire_bonus == account.will_expire_bonus && this.will_expire_days == account.will_expire_days && Intrinsics.b(this.will_expire_list, account.will_expire_list) && this.sub_status == account.sub_status && this.paused_auto_resume_time == account.paused_auto_resume_time && this.sub_paused_status == account.sub_paused_status && this.vip_sec == account.vip_sec && this.vip_expire == account.vip_expire && this.vip_status == account.vip_status && this.vip_type == account.vip_type && this.sub_type == account.sub_type && this.his_sub_type == account.his_sub_type && this.is_vip_renew == account.is_vip_renew && this.pay_amount == account.pay_amount && this.vipPoints == account.vipPoints && this.vipCategory == account.vipCategory && this.total_option_cards == account.total_option_cards && this.otpVip == account.otpVip && Intrinsics.b(this.otpPhone, account.otpPhone) && Intrinsics.b(this.vipText, account.vipText) && Intrinsics.b(this.otpVipText, account.otpVipText) && this.otpSource == account.otpSource && this.otpVipType == account.otpVipType && this.ad_free_status == account.ad_free_status && Intrinsics.b(this.otpVipDesc, account.otpVipDesc) && Intrinsics.b(this.appVipExpire, account.appVipExpire) && Intrinsics.b(this.pay_channel_type, account.pay_channel_type);
    }

    public final int getAd_free_status() {
        return this.ad_free_status;
    }

    public final int getAds_free_sec() {
        return this.ads_free_sec;
    }

    @Nullable
    public final Integer getAppVipExpire() {
        return this.appVipExpire;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getHis_sub_type() {
        return this.his_sub_type;
    }

    @Nullable
    public final String getOtpPhone() {
        return this.otpPhone;
    }

    public final int getOtpSource() {
        return this.otpSource;
    }

    public final int getOtpVip() {
        return this.otpVip;
    }

    @Nullable
    public final String getOtpVipDesc() {
        return this.otpVipDesc;
    }

    @Nullable
    public final String getOtpVipText() {
        return this.otpVipText;
    }

    public final int getOtpVipType() {
        return this.otpVipType;
    }

    public final long getPaused_auto_resume_time() {
        return this.paused_auto_resume_time;
    }

    public final int getPay_amount() {
        return this.pay_amount;
    }

    @Nullable
    public final Integer getPay_channel_type() {
        return this.pay_channel_type;
    }

    public final int getSub_paused_status() {
        return this.sub_paused_status;
    }

    public final int getSub_status() {
        return this.sub_status;
    }

    public final int getSub_type() {
        return this.sub_type;
    }

    public final int getTotal_option_cards() {
        return this.total_option_cards;
    }

    public final int getVipCategory() {
        return this.vipCategory;
    }

    public final int getVipPoints() {
        return this.vipPoints;
    }

    @Nullable
    public final String getVipText() {
        return this.vipText;
    }

    public final int getVip_expire() {
        return this.vip_expire;
    }

    public final int getVip_sec() {
        return this.vip_sec;
    }

    public final int getVip_status() {
        return this.vip_status;
    }

    public final int getVip_type() {
        return this.vip_type;
    }

    public final int getWill_expire_bonus() {
        return this.will_expire_bonus;
    }

    public final int getWill_expire_days() {
        return this.will_expire_days;
    }

    @Nullable
    public final List<WillExpireBonusInfo> getWill_expire_list() {
        return this.will_expire_list;
    }

    public int hashCode() {
        int iD = ij6.d(this.will_expire_days, ij6.d(this.will_expire_bonus, ij6.d(this.ads_free_sec, ij6.d(this.bonus, Integer.hashCode(this.coins) * 31, 31), 31), 31), 31);
        List<WillExpireBonusInfo> list = this.will_expire_list;
        int iD2 = ij6.d(this.otpVip, ij6.d(this.total_option_cards, ij6.d(this.vipCategory, ij6.d(this.vipPoints, ij6.d(this.pay_amount, ij6.d(this.is_vip_renew, ij6.d(this.his_sub_type, ij6.d(this.sub_type, ij6.d(this.vip_type, ij6.d(this.vip_status, ij6.d(this.vip_expire, ij6.d(this.vip_sec, ij6.d(this.sub_paused_status, y02.c(ij6.d(this.sub_status, (iD + (list == null ? 0 : list.hashCode())) * 31, 31), 31, this.paused_auto_resume_time), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.otpPhone;
        int iHashCode = (iD2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vipText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otpVipText;
        int iD3 = ij6.d(this.ad_free_status, ij6.d(this.otpVipType, ij6.d(this.otpSource, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31);
        String str4 = this.otpVipDesc;
        int iHashCode3 = (iD3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.appVipExpire;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pay_channel_type;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final int is_vip_renew() {
        return this.is_vip_renew;
    }

    public final void setAd_free_status(int i2) {
        this.ad_free_status = i2;
    }

    public final void setAds_free_sec(int i2) {
        this.ads_free_sec = i2;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setHis_sub_type(int i2) {
        this.his_sub_type = i2;
    }

    public final void setOtpPhone(@Nullable String str) {
        this.otpPhone = str;
    }

    public final void setOtpSource(int i2) {
        this.otpSource = i2;
    }

    public final void setOtpVip(int i2) {
        this.otpVip = i2;
    }

    public final void setOtpVipText(@Nullable String str) {
        this.otpVipText = str;
    }

    public final void setOtpVipType(int i2) {
        this.otpVipType = i2;
    }

    public final void setPaused_auto_resume_time(long j) {
        this.paused_auto_resume_time = j;
    }

    public final void setPay_channel_type(@Nullable Integer num) {
        this.pay_channel_type = num;
    }

    public final void setSub_paused_status(int i2) {
        this.sub_paused_status = i2;
    }

    public final void setSub_status(int i2) {
        this.sub_status = i2;
    }

    public final void setSub_type(int i2) {
        this.sub_type = i2;
    }

    public final void setTotal_option_cards(int i2) {
        this.total_option_cards = i2;
    }

    public final void setVipCategory(int i2) {
        this.vipCategory = i2;
    }

    public final void setVipPoints(int i2) {
        this.vipPoints = i2;
    }

    public final void setVipText(@Nullable String str) {
        this.vipText = str;
    }

    public final void setVip_expire(int i2) {
        this.vip_expire = i2;
    }

    public final void setVip_sec(int i2) {
        this.vip_sec = i2;
    }

    public final void setVip_status(int i2) {
        this.vip_status = i2;
    }

    public final void setVip_type(int i2) {
        this.vip_type = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.coins;
        int i3 = this.bonus;
        int i4 = this.ads_free_sec;
        int i5 = this.will_expire_bonus;
        int i6 = this.will_expire_days;
        List<WillExpireBonusInfo> list = this.will_expire_list;
        int i7 = this.sub_status;
        long j = this.paused_auto_resume_time;
        int i8 = this.sub_paused_status;
        int i9 = this.vip_sec;
        int i10 = this.vip_expire;
        int i11 = this.vip_status;
        int i12 = this.vip_type;
        int i13 = this.sub_type;
        int i14 = this.his_sub_type;
        int i15 = this.is_vip_renew;
        int i16 = this.pay_amount;
        int i17 = this.vipPoints;
        int i18 = this.vipCategory;
        int i19 = this.total_option_cards;
        int i20 = this.otpVip;
        String str = this.otpPhone;
        String str2 = this.vipText;
        String str3 = this.otpVipText;
        int i21 = this.otpSource;
        int i22 = this.otpVipType;
        int i23 = this.ad_free_status;
        String str4 = this.otpVipDesc;
        Integer num = this.appVipExpire;
        Integer num2 = this.pay_channel_type;
        StringBuilder sbM = jl5.m(i2, i3, "Account(coins=", ", bonus=", ", ads_free_sec=");
        dv9.r(i4, i5, ", will_expire_bonus=", ", will_expire_days=", sbM);
        sbM.append(i6);
        sbM.append(", will_expire_list=");
        sbM.append(list);
        sbM.append(", sub_status=");
        sbM.append(i7);
        sbM.append(", paused_auto_resume_time=");
        sbM.append(j);
        v10.p(i8, i9, ", sub_paused_status=", ", vip_sec=", sbM);
        v10.p(i10, i11, ", vip_expire=", ", vip_status=", sbM);
        v10.p(i12, i13, ", vip_type=", ", sub_type=", sbM);
        v10.p(i14, i15, ", his_sub_type=", ", is_vip_renew=", sbM);
        v10.p(i16, i17, ", pay_amount=", ", vipPoints=", sbM);
        v10.p(i18, i19, ", vipCategory=", ", total_option_cards=", sbM);
        v10.r(i20, ", otpVip=", ", otpPhone=", str, sbM);
        dv9.x(sbM, ", vipText=", str2, ", otpVipText=", str3);
        v10.p(i21, i22, ", otpSource=", ", otpVipType=", sbM);
        v10.r(i23, ", ad_free_status=", ", otpVipDesc=", str4, sbM);
        sbM.append(", appVipExpire=");
        sbM.append(num);
        sbM.append(", pay_channel_type=");
        sbM.append(num2);
        sbM.append(")");
        return sbM.toString();
    }

    public Account(int i2, int i3, int i4, int i5, int i6, @Nullable List<WillExpireBonusInfo> list, int i7, long j, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, @Nullable String str, @Nullable String str2, @Nullable String str3, int i21, int i22, int i23, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2) {
        this.coins = i2;
        this.bonus = i3;
        this.ads_free_sec = i4;
        this.will_expire_bonus = i5;
        this.will_expire_days = i6;
        this.will_expire_list = list;
        this.sub_status = i7;
        this.paused_auto_resume_time = j;
        this.sub_paused_status = i8;
        this.vip_sec = i9;
        this.vip_expire = i10;
        this.vip_status = i11;
        this.vip_type = i12;
        this.sub_type = i13;
        this.his_sub_type = i14;
        this.is_vip_renew = i15;
        this.pay_amount = i16;
        this.vipPoints = i17;
        this.vipCategory = i18;
        this.total_option_cards = i19;
        this.otpVip = i20;
        this.otpPhone = str;
        this.vipText = str2;
        this.otpVipText = str3;
        this.otpSource = i21;
        this.otpVipType = i22;
        this.ad_free_status = i23;
        this.otpVipDesc = str4;
        this.appVipExpire = num;
        this.pay_channel_type = num2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/Account$WillExpireBonusInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "num", "", "expire_time", "", "is_highlight", "count_down", "<init>", "(IJIJ)V", "getNum", "()I", "getExpire_time", "()J", "getCount_down", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WillExpireBonusInfo extends BaseBean {
        private final long count_down;
        private final long expire_time;
        private final int is_highlight;
        private final int num;

        public /* synthetic */ WillExpireBonusInfo(int i2, long j, int i3, long j2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0L : j, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? 0L : j2);
        }

        public static /* synthetic */ WillExpireBonusInfo copy$default(WillExpireBonusInfo willExpireBonusInfo, int i2, long j, int i3, long j2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = willExpireBonusInfo.num;
            }
            if ((i4 & 2) != 0) {
                j = willExpireBonusInfo.expire_time;
            }
            if ((i4 & 4) != 0) {
                i3 = willExpireBonusInfo.is_highlight;
            }
            if ((i4 & 8) != 0) {
                j2 = willExpireBonusInfo.count_down;
            }
            int i5 = i3;
            return willExpireBonusInfo.copy(i2, j, i5, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getNum() {
            return this.num;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpire_time() {
            return this.expire_time;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIs_highlight() {
            return this.is_highlight;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getCount_down() {
            return this.count_down;
        }

        @NotNull
        public final WillExpireBonusInfo copy(int num, long expire_time, int is_highlight, long count_down) {
            return new WillExpireBonusInfo(num, expire_time, is_highlight, count_down);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WillExpireBonusInfo)) {
                return false;
            }
            WillExpireBonusInfo willExpireBonusInfo = (WillExpireBonusInfo) other;
            return this.num == willExpireBonusInfo.num && this.expire_time == willExpireBonusInfo.expire_time && this.is_highlight == willExpireBonusInfo.is_highlight && this.count_down == willExpireBonusInfo.count_down;
        }

        public final long getCount_down() {
            return this.count_down;
        }

        public final long getExpire_time() {
            return this.expire_time;
        }

        public final int getNum() {
            return this.num;
        }

        public int hashCode() {
            return Long.hashCode(this.count_down) + ij6.d(this.is_highlight, y02.c(Integer.hashCode(this.num) * 31, 31, this.expire_time), 31);
        }

        public final int is_highlight() {
            return this.is_highlight;
        }

        @NotNull
        public String toString() {
            int i2 = this.num;
            long j = this.expire_time;
            int i3 = this.is_highlight;
            long j2 = this.count_down;
            StringBuilder sb = new StringBuilder("WillExpireBonusInfo(num=");
            sb.append(i2);
            sb.append(", expire_time=");
            sb.append(j);
            sb.append(", is_highlight=");
            sb.append(i3);
            sb.append(", count_down=");
            return jl5.g(j2, ")", sb);
        }

        public WillExpireBonusInfo(int i2, long j, int i3, long j2) {
            this.num = i2;
            this.expire_time = j;
            this.is_highlight = i3;
            this.count_down = j2;
        }

        public WillExpireBonusInfo() {
            this(0, 0L, 0, 0L, 15, null);
        }
    }
}
