package com.newleaf.app.android.victor.player.ad;

import com.google.gson.JsonElement;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.px8;
import defpackage.qc4;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bc\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0017J\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010\u0017J\u0011\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u0017J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0010\u0010'\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u0014J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010\u0014J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010\u0017J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u0017J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010\u0017Jl\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b0\u0010\u0017J\u0010\u00101\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b1\u0010\u0014J\u001a\u00104\u001a\u00020\"2\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b7\u00108R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b=\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b>\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\b@\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\bA\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\bB\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bC\u0010\u0017¨\u0006D"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "background_img", "header_img", "", "jump_type", "app_page", "Lcom/google/gson/JsonElement;", "jump_param", "button_background_img", "button_text", "button_text_color", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStartPlay", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "actionType", "()I", "appPage", "bookId", "()Ljava/lang/String;", "tBookId", "reportInfo", "url", "title", "bookType", "activityUrl", "activityId", "activityVersion", "getVoteId", "getActorId", "", "isDirectShowBookDetailDialog", "()Z", "component1", "component2", "component3", "component4", "component5", "()Lcom/google/gson/JsonElement;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;IILcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/player/ad/CommonVideoCardData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jumpParam", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "Ljava/lang/String;", "getBackground_img", "getHeader_img", "I", "getJump_type", "getApp_page", "Lcom/google/gson/JsonElement;", "getJump_param", "getButton_background_img", "getButton_text", "getButton_text_color", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CommonVideoCardData extends BaseBean implements ep4 {
    private final int app_page;

    @Nullable
    private final String background_img;

    @Nullable
    private final String button_background_img;

    @Nullable
    private final String button_text;

    @Nullable
    private final String button_text_color;

    @Nullable
    private final String header_img;

    @Nullable
    private final JsonElement jump_param;
    private final int jump_type;

    public /* synthetic */ CommonVideoCardData(String str, String str2, int i2, int i3, JsonElement jsonElement, String str3, String str4, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? null : jsonElement, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? null : str5);
    }

    public static /* synthetic */ CommonVideoCardData copy$default(CommonVideoCardData commonVideoCardData, String str, String str2, int i2, int i3, JsonElement jsonElement, String str3, String str4, String str5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = commonVideoCardData.background_img;
        }
        if ((i4 & 2) != 0) {
            str2 = commonVideoCardData.header_img;
        }
        if ((i4 & 4) != 0) {
            i2 = commonVideoCardData.jump_type;
        }
        if ((i4 & 8) != 0) {
            i3 = commonVideoCardData.app_page;
        }
        if ((i4 & 16) != 0) {
            jsonElement = commonVideoCardData.jump_param;
        }
        if ((i4 & 32) != 0) {
            str3 = commonVideoCardData.button_background_img;
        }
        if ((i4 & 64) != 0) {
            str4 = commonVideoCardData.button_text;
        }
        if ((i4 & 128) != 0) {
            str5 = commonVideoCardData.button_text_color;
        }
        String str6 = str4;
        String str7 = str5;
        JsonElement jsonElement2 = jsonElement;
        String str8 = str3;
        return commonVideoCardData.copy(str, str2, i2, i3, jsonElement2, str8, str6, str7);
    }

    private final BannerJumpParam jumpParam() {
        Object objH;
        JsonElement jsonElement = this.jump_param;
        if (jsonElement == null) {
            return null;
        }
        if (!jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        if (jsonElement == null) {
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl((BannerJumpParam) qc4.a.fromJson(jsonElement, BannerJumpParam.class));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (BannerJumpParam) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityId() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getActivity_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityUrl() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getActivity_url();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityVersion() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getVersion();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.app_page;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId */
    public String getBook_id() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getBook_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBook_type() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getBook_type();
        }
        return 1;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackground_img() {
        return this.background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader_img() {
        return this.header_img;
    }

    public final int component3() {
        return this.jump_type;
    }

    public final int component4() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonElement getJump_param() {
        return this.jump_param;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButton_background_img() {
        return this.button_background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @NotNull
    public final CommonVideoCardData copy(@Nullable String background_img, @Nullable String header_img, int jump_type, int app_page, @Nullable JsonElement jump_param, @Nullable String button_background_img, @Nullable String button_text, @Nullable String button_text_color) {
        return new CommonVideoCardData(background_img, header_img, jump_type, app_page, jump_param, button_background_img, button_text, button_text_color);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonVideoCardData)) {
            return false;
        }
        CommonVideoCardData commonVideoCardData = (CommonVideoCardData) other;
        return Intrinsics.b(this.background_img, commonVideoCardData.background_img) && Intrinsics.b(this.header_img, commonVideoCardData.header_img) && this.jump_type == commonVideoCardData.jump_type && this.app_page == commonVideoCardData.app_page && Intrinsics.b(this.jump_param, commonVideoCardData.jump_param) && Intrinsics.b(this.button_background_img, commonVideoCardData.button_background_img) && Intrinsics.b(this.button_text, commonVideoCardData.button_text) && Intrinsics.b(this.button_text_color, commonVideoCardData.button_text_color);
    }

    @Override // defpackage.ep4
    @Nullable
    public String getActorId() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getActorId();
        }
        return null;
    }

    public final int getApp_page() {
        return this.app_page;
    }

    @Nullable
    public final String getBackground_img() {
        return this.background_img;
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
    public final String getHeader_img() {
        return this.header_img;
    }

    @Nullable
    public final JsonElement getJump_param() {
        return this.jump_param;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    @Nullable
    public final StartPlay getStartPlay() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getStart_play();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getVoteId() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getVote_id();
        }
        return null;
    }

    public int hashCode() {
        String str = this.background_img;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.header_img;
        int iD = ij6.d(this.app_page, ij6.d(this.jump_type, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        JsonElement jsonElement = this.jump_param;
        int iHashCode2 = (iD + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str3 = this.button_background_img;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.button_text;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.button_text_color;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public boolean isDirectShowBookDetailDialog() {
        return true;
    }

    @Override // defpackage.ep4
    @Nullable
    public String reportInfo() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getReport();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getT_book_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getBook_title();
        }
        return null;
    }

    @NotNull
    public String toString() {
        String str = this.background_img;
        String str2 = this.header_img;
        int i2 = this.jump_type;
        int i3 = this.app_page;
        JsonElement jsonElement = this.jump_param;
        String str3 = this.button_background_img;
        String str4 = this.button_text;
        String str5 = this.button_text_color;
        StringBuilder sbO = dv9.o("CommonVideoCardData(background_img=", str, ", header_img=", str2, ", jump_type=");
        dv9.r(i2, i3, ", app_page=", ", jump_param=", sbO);
        sbO.append(jsonElement);
        sbO.append(", button_background_img=");
        sbO.append(str3);
        sbO.append(", button_text=");
        return v10.j(sbO, str4, ", button_text_color=", str5, ")");
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        BannerJumpParam bannerJumpParamJumpParam = jumpParam();
        if (bannerJumpParamJumpParam != null) {
            return bannerJumpParamJumpParam.getUrl();
        }
        return null;
    }

    public CommonVideoCardData(@Nullable String str, @Nullable String str2, int i2, int i3, @Nullable JsonElement jsonElement, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.background_img = str;
        this.header_img = str2;
        this.jump_type = i2;
        this.app_page = i3;
        this.jump_param = jsonElement;
        this.button_background_img = str3;
        this.button_text = str4;
        this.button_text_color = str5;
    }

    public CommonVideoCardData() {
        this(null, null, 0, 0, null, null, null, null, 255, null);
    }
}
