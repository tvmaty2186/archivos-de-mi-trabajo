package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/bean/NovelBenefitJumpParam;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "firstChannelId", "", "secondChannelId", "<init>", "(II)V", "getFirstChannelId", "()I", "getSecondChannelId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NovelBenefitJumpParam extends BaseBean {

    @SerializedName("current_level1_tab_id")
    private final int firstChannelId;

    @SerializedName("current_level2_tab_id")
    private final int secondChannelId;

    public /* synthetic */ NovelBenefitJumpParam(int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public static /* synthetic */ NovelBenefitJumpParam copy$default(NovelBenefitJumpParam novelBenefitJumpParam, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = novelBenefitJumpParam.firstChannelId;
        }
        if ((i4 & 2) != 0) {
            i3 = novelBenefitJumpParam.secondChannelId;
        }
        return novelBenefitJumpParam.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFirstChannelId() {
        return this.firstChannelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSecondChannelId() {
        return this.secondChannelId;
    }

    @NotNull
    public final NovelBenefitJumpParam copy(int firstChannelId, int secondChannelId) {
        return new NovelBenefitJumpParam(firstChannelId, secondChannelId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NovelBenefitJumpParam)) {
            return false;
        }
        NovelBenefitJumpParam novelBenefitJumpParam = (NovelBenefitJumpParam) other;
        return this.firstChannelId == novelBenefitJumpParam.firstChannelId && this.secondChannelId == novelBenefitJumpParam.secondChannelId;
    }

    public final int getFirstChannelId() {
        return this.firstChannelId;
    }

    public final int getSecondChannelId() {
        return this.secondChannelId;
    }

    public int hashCode() {
        return Integer.hashCode(this.secondChannelId) + (Integer.hashCode(this.firstChannelId) * 31);
    }

    @NotNull
    public String toString() {
        return ij6.j(this.firstChannelId, this.secondChannelId, "NovelBenefitJumpParam(firstChannelId=", ", secondChannelId=", ")");
    }

    public NovelBenefitJumpParam(int i2, int i3) {
        this.firstChannelId = i2;
        this.secondChannelId = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NovelBenefitJumpParam() {
        int i2 = 0;
        this(i2, i2, 3, null);
    }
}
