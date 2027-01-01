package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.regex.PatternSyntaxException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0086\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/bean/OtpPhoneLoginConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "phone_dial_code", "", "phone_number_regex", "phone_number_length", "", "country_code", "vip_info_button_text", "vip_popup_logo_url", "vip_popup_title", "vip_popup_description", "activation_h5_url", "otp_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getPhone_dial_code", "()Ljava/lang/String;", "getPhone_number_regex", "getPhone_number_length", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCountry_code", "getVip_info_button_text", "getVip_popup_logo_url", "getVip_popup_title", "getVip_popup_description", "getActivation_h5_url", "getOtp_type", "value", "Lkotlin/text/Regex;", "numberRegex", "getNumberRegex", "()Lkotlin/text/Regex;", "prepareNumberRegex", "", "prepareNumberRegex$common", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/OtpPhoneLoginConfig;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OtpPhoneLoginConfig extends BaseBean {

    @Nullable
    private final String activation_h5_url;

    @Nullable
    private final String country_code;

    @Nullable
    private transient Regex numberRegex;

    @Nullable
    private final Integer otp_type;

    @Nullable
    private final String phone_dial_code;

    @Nullable
    private final Integer phone_number_length;

    @Nullable
    private final String phone_number_regex;

    @Nullable
    private final String vip_info_button_text;

    @Nullable
    private final String vip_popup_description;

    @Nullable
    private final String vip_popup_logo_url;

    @Nullable
    private final String vip_popup_title;

    public /* synthetic */ OtpPhoneLoginConfig(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : num2);
    }

    public static /* synthetic */ OtpPhoneLoginConfig copy$default(OtpPhoneLoginConfig otpPhoneLoginConfig, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = otpPhoneLoginConfig.phone_dial_code;
        }
        if ((i2 & 2) != 0) {
            str2 = otpPhoneLoginConfig.phone_number_regex;
        }
        if ((i2 & 4) != 0) {
            num = otpPhoneLoginConfig.phone_number_length;
        }
        if ((i2 & 8) != 0) {
            str3 = otpPhoneLoginConfig.country_code;
        }
        if ((i2 & 16) != 0) {
            str4 = otpPhoneLoginConfig.vip_info_button_text;
        }
        if ((i2 & 32) != 0) {
            str5 = otpPhoneLoginConfig.vip_popup_logo_url;
        }
        if ((i2 & 64) != 0) {
            str6 = otpPhoneLoginConfig.vip_popup_title;
        }
        if ((i2 & 128) != 0) {
            str7 = otpPhoneLoginConfig.vip_popup_description;
        }
        if ((i2 & 256) != 0) {
            str8 = otpPhoneLoginConfig.activation_h5_url;
        }
        if ((i2 & 512) != 0) {
            num2 = otpPhoneLoginConfig.otp_type;
        }
        String str9 = str8;
        Integer num3 = num2;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return otpPhoneLoginConfig.copy(str, str2, num, str3, str12, str13, str10, str11, str9, num3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhone_dial_code() {
        return this.phone_dial_code;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getOtp_type() {
        return this.otp_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhone_number_regex() {
        return this.phone_number_regex;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPhone_number_length() {
        return this.phone_number_length;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountry_code() {
        return this.country_code;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVip_info_button_text() {
        return this.vip_info_button_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVip_popup_logo_url() {
        return this.vip_popup_logo_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVip_popup_title() {
        return this.vip_popup_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVip_popup_description() {
        return this.vip_popup_description;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActivation_h5_url() {
        return this.activation_h5_url;
    }

    @NotNull
    public final OtpPhoneLoginConfig copy(@Nullable String phone_dial_code, @Nullable String phone_number_regex, @Nullable Integer phone_number_length, @Nullable String country_code, @Nullable String vip_info_button_text, @Nullable String vip_popup_logo_url, @Nullable String vip_popup_title, @Nullable String vip_popup_description, @Nullable String activation_h5_url, @Nullable Integer otp_type) {
        return new OtpPhoneLoginConfig(phone_dial_code, phone_number_regex, phone_number_length, country_code, vip_info_button_text, vip_popup_logo_url, vip_popup_title, vip_popup_description, activation_h5_url, otp_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtpPhoneLoginConfig)) {
            return false;
        }
        OtpPhoneLoginConfig otpPhoneLoginConfig = (OtpPhoneLoginConfig) other;
        return Intrinsics.b(this.phone_dial_code, otpPhoneLoginConfig.phone_dial_code) && Intrinsics.b(this.phone_number_regex, otpPhoneLoginConfig.phone_number_regex) && Intrinsics.b(this.phone_number_length, otpPhoneLoginConfig.phone_number_length) && Intrinsics.b(this.country_code, otpPhoneLoginConfig.country_code) && Intrinsics.b(this.vip_info_button_text, otpPhoneLoginConfig.vip_info_button_text) && Intrinsics.b(this.vip_popup_logo_url, otpPhoneLoginConfig.vip_popup_logo_url) && Intrinsics.b(this.vip_popup_title, otpPhoneLoginConfig.vip_popup_title) && Intrinsics.b(this.vip_popup_description, otpPhoneLoginConfig.vip_popup_description) && Intrinsics.b(this.activation_h5_url, otpPhoneLoginConfig.activation_h5_url) && Intrinsics.b(this.otp_type, otpPhoneLoginConfig.otp_type);
    }

    @Nullable
    public final String getActivation_h5_url() {
        return this.activation_h5_url;
    }

    @Nullable
    public final String getCountry_code() {
        return this.country_code;
    }

    @Nullable
    public final Regex getNumberRegex() {
        return this.numberRegex;
    }

    @Nullable
    public final Integer getOtp_type() {
        return this.otp_type;
    }

    @Nullable
    public final String getPhone_dial_code() {
        return this.phone_dial_code;
    }

    @Nullable
    public final Integer getPhone_number_length() {
        return this.phone_number_length;
    }

    @Nullable
    public final String getPhone_number_regex() {
        return this.phone_number_regex;
    }

    @Nullable
    public final String getVip_info_button_text() {
        return this.vip_info_button_text;
    }

    @Nullable
    public final String getVip_popup_description() {
        return this.vip_popup_description;
    }

    @Nullable
    public final String getVip_popup_logo_url() {
        return this.vip_popup_logo_url;
    }

    @Nullable
    public final String getVip_popup_title() {
        return this.vip_popup_title;
    }

    public int hashCode() {
        String str = this.phone_dial_code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phone_number_regex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.phone_number_length;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.country_code;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vip_info_button_text;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vip_popup_logo_url;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vip_popup_title;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.vip_popup_description;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.activation_h5_url;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.otp_type;
        return iHashCode9 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void prepareNumberRegex$common() {
        String str = this.phone_number_regex;
        if (str != null) {
            Regex regex = null;
            if (StringsKt.V(str)) {
                str = null;
            }
            if (str == null) {
                return;
            }
            try {
                regex = new Regex(str);
            } catch (PatternSyntaxException unused) {
            }
            this.numberRegex = regex;
        }
    }

    @NotNull
    public String toString() {
        String str = this.phone_dial_code;
        String str2 = this.phone_number_regex;
        Integer num = this.phone_number_length;
        String str3 = this.country_code;
        String str4 = this.vip_info_button_text;
        String str5 = this.vip_popup_logo_url;
        String str6 = this.vip_popup_title;
        String str7 = this.vip_popup_description;
        String str8 = this.activation_h5_url;
        Integer num2 = this.otp_type;
        StringBuilder sbO = dv9.o("OtpPhoneLoginConfig(phone_dial_code=", str, ", phone_number_regex=", str2, ", phone_number_length=");
        sbO.append(num);
        sbO.append(", country_code=");
        sbO.append(str3);
        sbO.append(", vip_info_button_text=");
        dv9.x(sbO, str4, ", vip_popup_logo_url=", str5, ", vip_popup_title=");
        dv9.x(sbO, str6, ", vip_popup_description=", str7, ", activation_h5_url=");
        sbO.append(str8);
        sbO.append(", otp_type=");
        sbO.append(num2);
        sbO.append(")");
        return sbO.toString();
    }

    public OtpPhoneLoginConfig(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num2) {
        this.phone_dial_code = str;
        this.phone_number_regex = str2;
        this.phone_number_length = num;
        this.country_code = str3;
        this.vip_info_button_text = str4;
        this.vip_popup_logo_url = str5;
        this.vip_popup_title = str6;
        this.vip_popup_description = str7;
        this.activation_h5_url = str8;
        this.otp_type = num2;
    }

    public OtpPhoneLoginConfig() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }
}
