package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u001d\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JY\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR2\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R2\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/bean/EcpmGrade;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "time_out", "", "advList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "sdkAdvList", "adv_type", "<init>", "(ILjava/util/ArrayList;Ljava/util/ArrayList;I)V", "getTime_out", "()I", "setTime_out", "(I)V", "getAdvList", "()Ljava/util/ArrayList;", "setAdvList", "(Ljava/util/ArrayList;)V", "getSdkAdvList", "setSdkAdvList", "getAdv_type", "setAdv_type", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EcpmGrade extends BaseBean {

    @SerializedName("adv_ids")
    @Nullable
    private ArrayList<String> advList;
    private int adv_type;

    @SerializedName("sdk_adv_ids")
    @Nullable
    private ArrayList<String> sdkAdvList;
    private int time_out;

    public /* synthetic */ EcpmGrade(int i2, ArrayList arrayList, ArrayList arrayList2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 30 : i2, (i4 & 2) != 0 ? null : arrayList, (i4 & 4) != 0 ? null : arrayList2, (i4 & 8) != 0 ? 1 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EcpmGrade copy$default(EcpmGrade ecpmGrade, int i2, ArrayList arrayList, ArrayList arrayList2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = ecpmGrade.time_out;
        }
        if ((i4 & 2) != 0) {
            arrayList = ecpmGrade.advList;
        }
        if ((i4 & 4) != 0) {
            arrayList2 = ecpmGrade.sdkAdvList;
        }
        if ((i4 & 8) != 0) {
            i3 = ecpmGrade.adv_type;
        }
        return ecpmGrade.copy(i2, arrayList, arrayList2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTime_out() {
        return this.time_out;
    }

    @Nullable
    public final ArrayList<String> component2() {
        return this.advList;
    }

    @Nullable
    public final ArrayList<String> component3() {
        return this.sdkAdvList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAdv_type() {
        return this.adv_type;
    }

    @NotNull
    public final EcpmGrade copy(int time_out, @Nullable ArrayList<String> advList, @Nullable ArrayList<String> sdkAdvList, int adv_type) {
        return new EcpmGrade(time_out, advList, sdkAdvList, adv_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcpmGrade)) {
            return false;
        }
        EcpmGrade ecpmGrade = (EcpmGrade) other;
        return this.time_out == ecpmGrade.time_out && Intrinsics.b(this.advList, ecpmGrade.advList) && Intrinsics.b(this.sdkAdvList, ecpmGrade.sdkAdvList) && this.adv_type == ecpmGrade.adv_type;
    }

    @Nullable
    public final ArrayList<String> getAdvList() {
        return this.advList;
    }

    public final int getAdv_type() {
        return this.adv_type;
    }

    @Nullable
    public final ArrayList<String> getSdkAdvList() {
        return this.sdkAdvList;
    }

    public final int getTime_out() {
        return this.time_out;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.time_out) * 31;
        ArrayList<String> arrayList = this.advList;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.sdkAdvList;
        return Integer.hashCode(this.adv_type) + ((iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31);
    }

    public final void setAdvList(@Nullable ArrayList<String> arrayList) {
        this.advList = arrayList;
    }

    public final void setAdv_type(int i2) {
        this.adv_type = i2;
    }

    public final void setSdkAdvList(@Nullable ArrayList<String> arrayList) {
        this.sdkAdvList = arrayList;
    }

    public final void setTime_out(int i2) {
        this.time_out = i2;
    }

    @NotNull
    public String toString() {
        return "EcpmGrade(time_out=" + this.time_out + ", advList=" + this.advList + ", sdkAdvList=" + this.sdkAdvList + ", adv_type=" + this.adv_type + ")";
    }

    public EcpmGrade(int i2, @Nullable ArrayList<String> arrayList, @Nullable ArrayList<String> arrayList2, int i3) {
        this.time_out = i2;
        this.advList = arrayList;
        this.sdkAdvList = arrayList2;
        this.adv_type = i3;
    }

    public EcpmGrade() {
        this(0, null, null, 0, 15, null);
    }
}
