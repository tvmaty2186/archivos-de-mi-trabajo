package com.newleaf.app.android.victor.bean;

import com.crazymaple.im.config.CmImConfig;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003Je\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/bean/InterestDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "name", "", "img", "type", CmImConfig.ENV_GRAY, "", "vote_id", CampaignEx.JSON_KEY_DESC, "benefitType", "novelJumpParam", "Lcom/newleaf/app/android/victor/bean/NovelBenefitJumpParam;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/NovelBenefitJumpParam;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getImg", "setImg", "getType", "setType", "getGray", "()I", "setGray", "(I)V", "getVote_id", "getDesc", "getBenefitType", "getNovelJumpParam", "()Lcom/newleaf/app/android/victor/bean/NovelBenefitJumpParam;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InterestDetail extends BaseBean {

    @SerializedName("type")
    private final int benefitType;

    @SerializedName(CampaignEx.JSON_KEY_DESC)
    @Nullable
    private final String desc;
    private int gray;

    @Nullable
    private String img;

    @Nullable
    private String name;

    @SerializedName("jump_param")
    @Nullable
    private final NovelBenefitJumpParam novelJumpParam;

    @SerializedName("jump_type")
    @Nullable
    private String type;

    @Nullable
    private final String vote_id;

    public /* synthetic */ InterestDetail(String str, String str2, String str3, int i2, String str4, String str5, int i3, NovelBenefitJumpParam novelBenefitJumpParam, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? null : str4, (i4 & 32) != 0 ? null : str5, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? null : novelBenefitJumpParam);
    }

    public static /* synthetic */ InterestDetail copy$default(InterestDetail interestDetail, String str, String str2, String str3, int i2, String str4, String str5, int i3, NovelBenefitJumpParam novelBenefitJumpParam, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = interestDetail.name;
        }
        if ((i4 & 2) != 0) {
            str2 = interestDetail.img;
        }
        if ((i4 & 4) != 0) {
            str3 = interestDetail.type;
        }
        if ((i4 & 8) != 0) {
            i2 = interestDetail.gray;
        }
        if ((i4 & 16) != 0) {
            str4 = interestDetail.vote_id;
        }
        if ((i4 & 32) != 0) {
            str5 = interestDetail.desc;
        }
        if ((i4 & 64) != 0) {
            i3 = interestDetail.benefitType;
        }
        if ((i4 & 128) != 0) {
            novelBenefitJumpParam = interestDetail.novelJumpParam;
        }
        int i5 = i3;
        NovelBenefitJumpParam novelBenefitJumpParam2 = novelBenefitJumpParam;
        String str6 = str4;
        String str7 = str5;
        return interestDetail.copy(str, str2, str3, i2, str6, str7, i5, novelBenefitJumpParam2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getGray() {
        return this.gray;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBenefitType() {
        return this.benefitType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final NovelBenefitJumpParam getNovelJumpParam() {
        return this.novelJumpParam;
    }

    @NotNull
    public final InterestDetail copy(@Nullable String name, @Nullable String img, @Nullable String type, int gray, @Nullable String vote_id, @Nullable String desc, int benefitType, @Nullable NovelBenefitJumpParam novelJumpParam) {
        return new InterestDetail(name, img, type, gray, vote_id, desc, benefitType, novelJumpParam);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterestDetail)) {
            return false;
        }
        InterestDetail interestDetail = (InterestDetail) other;
        return Intrinsics.b(this.name, interestDetail.name) && Intrinsics.b(this.img, interestDetail.img) && Intrinsics.b(this.type, interestDetail.type) && this.gray == interestDetail.gray && Intrinsics.b(this.vote_id, interestDetail.vote_id) && Intrinsics.b(this.desc, interestDetail.desc) && this.benefitType == interestDetail.benefitType && Intrinsics.b(this.novelJumpParam, interestDetail.novelJumpParam);
    }

    public final int getBenefitType() {
        return this.benefitType;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    public final int getGray() {
        return this.gray;
    }

    @Nullable
    public final String getImg() {
        return this.img;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final NovelBenefitJumpParam getNovelJumpParam() {
        return this.novelJumpParam;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.img;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iD = ij6.d(this.gray, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.vote_id;
        int iHashCode3 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.desc;
        int iD2 = ij6.d(this.benefitType, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        NovelBenefitJumpParam novelBenefitJumpParam = this.novelJumpParam;
        return iD2 + (novelBenefitJumpParam != null ? novelBenefitJumpParam.hashCode() : 0);
    }

    public final void setGray(int i2) {
        this.gray = i2;
    }

    public final void setImg(@Nullable String str) {
        this.img = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.img;
        String str3 = this.type;
        int i2 = this.gray;
        String str4 = this.vote_id;
        String str5 = this.desc;
        int i3 = this.benefitType;
        NovelBenefitJumpParam novelBenefitJumpParam = this.novelJumpParam;
        StringBuilder sbO = dv9.o("InterestDetail(name=", str, ", img=", str2, ", type=");
        yz0.l(i2, str3, ", gray=", ", vote_id=", sbO);
        dv9.x(sbO, str4, ", desc=", str5, ", benefitType=");
        sbO.append(i3);
        sbO.append(", novelJumpParam=");
        sbO.append(novelBenefitJumpParam);
        sbO.append(")");
        return sbO.toString();
    }

    public InterestDetail(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, @Nullable String str5, int i3, @Nullable NovelBenefitJumpParam novelBenefitJumpParam) {
        this.name = str;
        this.img = str2;
        this.type = str3;
        this.gray = i2;
        this.vote_id = str4;
        this.desc = str5;
        this.benefitType = i3;
        this.novelJumpParam = novelBenefitJumpParam;
    }

    public InterestDetail() {
        this(null, null, null, 0, null, null, 0, null, 255, null);
    }
}
