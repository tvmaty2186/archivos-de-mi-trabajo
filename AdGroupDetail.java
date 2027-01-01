package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AdGroupDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "range", "", "", "value", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getRange", "()Ljava/util/List;", "setRange", "(Ljava/util/List;)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdGroupDetail extends BaseBean {

    @Nullable
    private List<Double> range;

    @Nullable
    private String value;

    public /* synthetic */ AdGroupDetail(List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? "" : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdGroupDetail copy$default(AdGroupDetail adGroupDetail, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = adGroupDetail.range;
        }
        if ((i2 & 2) != 0) {
            str = adGroupDetail.value;
        }
        return adGroupDetail.copy(list, str);
    }

    @Nullable
    public final List<Double> component1() {
        return this.range;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final AdGroupDetail copy(@Nullable List<Double> range, @Nullable String value) {
        return new AdGroupDetail(range, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdGroupDetail)) {
            return false;
        }
        AdGroupDetail adGroupDetail = (AdGroupDetail) other;
        return Intrinsics.b(this.range, adGroupDetail.range) && Intrinsics.b(this.value, adGroupDetail.value);
    }

    @Nullable
    public final List<Double> getRange() {
        return this.range;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        List<Double> list = this.range;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.value;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setRange(@Nullable List<Double> list) {
        this.range = list;
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
    }

    @NotNull
    public String toString() {
        return "AdGroupDetail(range=" + this.range + ", value=" + this.value + ")";
    }

    public AdGroupDetail(@Nullable List<Double> list, @Nullable String str) {
        this.range = list;
        this.value = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdGroupDetail() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
