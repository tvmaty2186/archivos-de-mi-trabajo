package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/KoreanRating;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "gradeTag", "Lcom/newleaf/app/android/victor/hall/bean/KoGradeTag;", "gradeContent", "", "Lcom/newleaf/app/android/victor/hall/bean/KoGradeContent;", "gradeCompany", "", "gradeApprovalNum", "gradeShowSecond", "", "gradeTips", "<init>", "(Lcom/newleaf/app/android/victor/hall/bean/KoGradeTag;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getGradeTag", "()Lcom/newleaf/app/android/victor/hall/bean/KoGradeTag;", "getGradeContent", "()Ljava/util/List;", "getGradeCompany", "()Ljava/lang/String;", "getGradeApprovalNum", "getGradeShowSecond", "()I", "getGradeTips", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class KoreanRating extends BaseBean {

    @SerializedName("grade_approval_num")
    @Nullable
    private final String gradeApprovalNum;

    @SerializedName("grade_company")
    @Nullable
    private final String gradeCompany;

    @SerializedName("grade_content")
    @Nullable
    private final List<KoGradeContent> gradeContent;

    @SerializedName("grade_show_second")
    private final int gradeShowSecond;

    @SerializedName("grade_tag")
    @Nullable
    private final KoGradeTag gradeTag;

    @SerializedName("grade_tips")
    @Nullable
    private final String gradeTips;

    public KoreanRating(@Nullable KoGradeTag koGradeTag, @Nullable List<KoGradeContent> list, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3) {
        this.gradeTag = koGradeTag;
        this.gradeContent = list;
        this.gradeCompany = str;
        this.gradeApprovalNum = str2;
        this.gradeShowSecond = i2;
        this.gradeTips = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KoreanRating copy$default(KoreanRating koreanRating, KoGradeTag koGradeTag, List list, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            koGradeTag = koreanRating.gradeTag;
        }
        if ((i3 & 2) != 0) {
            list = koreanRating.gradeContent;
        }
        if ((i3 & 4) != 0) {
            str = koreanRating.gradeCompany;
        }
        if ((i3 & 8) != 0) {
            str2 = koreanRating.gradeApprovalNum;
        }
        if ((i3 & 16) != 0) {
            i2 = koreanRating.gradeShowSecond;
        }
        if ((i3 & 32) != 0) {
            str3 = koreanRating.gradeTips;
        }
        int i4 = i2;
        String str4 = str3;
        return koreanRating.copy(koGradeTag, list, str, str2, i4, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KoGradeTag getGradeTag() {
        return this.gradeTag;
    }

    @Nullable
    public final List<KoGradeContent> component2() {
        return this.gradeContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGradeCompany() {
        return this.gradeCompany;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGradeApprovalNum() {
        return this.gradeApprovalNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGradeShowSecond() {
        return this.gradeShowSecond;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGradeTips() {
        return this.gradeTips;
    }

    @NotNull
    public final KoreanRating copy(@Nullable KoGradeTag gradeTag, @Nullable List<KoGradeContent> gradeContent, @Nullable String gradeCompany, @Nullable String gradeApprovalNum, int gradeShowSecond, @Nullable String gradeTips) {
        return new KoreanRating(gradeTag, gradeContent, gradeCompany, gradeApprovalNum, gradeShowSecond, gradeTips);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KoreanRating)) {
            return false;
        }
        KoreanRating koreanRating = (KoreanRating) other;
        return Intrinsics.b(this.gradeTag, koreanRating.gradeTag) && Intrinsics.b(this.gradeContent, koreanRating.gradeContent) && Intrinsics.b(this.gradeCompany, koreanRating.gradeCompany) && Intrinsics.b(this.gradeApprovalNum, koreanRating.gradeApprovalNum) && this.gradeShowSecond == koreanRating.gradeShowSecond && Intrinsics.b(this.gradeTips, koreanRating.gradeTips);
    }

    @Nullable
    public final String getGradeApprovalNum() {
        return this.gradeApprovalNum;
    }

    @Nullable
    public final String getGradeCompany() {
        return this.gradeCompany;
    }

    @Nullable
    public final List<KoGradeContent> getGradeContent() {
        return this.gradeContent;
    }

    public final int getGradeShowSecond() {
        return this.gradeShowSecond;
    }

    @Nullable
    public final KoGradeTag getGradeTag() {
        return this.gradeTag;
    }

    @Nullable
    public final String getGradeTips() {
        return this.gradeTips;
    }

    public int hashCode() {
        KoGradeTag koGradeTag = this.gradeTag;
        int iHashCode = (koGradeTag == null ? 0 : koGradeTag.hashCode()) * 31;
        List<KoGradeContent> list = this.gradeContent;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.gradeCompany;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gradeApprovalNum;
        int iD = ij6.d(this.gradeShowSecond, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.gradeTips;
        return iD + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        KoGradeTag koGradeTag = this.gradeTag;
        List<KoGradeContent> list = this.gradeContent;
        String str = this.gradeCompany;
        String str2 = this.gradeApprovalNum;
        int i2 = this.gradeShowSecond;
        String str3 = this.gradeTips;
        StringBuilder sb = new StringBuilder("KoreanRating(gradeTag=");
        sb.append(koGradeTag);
        sb.append(", gradeContent=");
        sb.append(list);
        sb.append(", gradeCompany=");
        dv9.x(sb, str, ", gradeApprovalNum=", str2, ", gradeShowSecond=");
        sb.append(i2);
        sb.append(", gradeTips=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }
}
