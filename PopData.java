package com.newleaf.app.android.victor.dialog.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/PopData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "type", "condition", "frequency", "data", "", "report", "", "<init>", "(IIIILjava/lang/Object;Ljava/lang/String;)V", "getId", "()I", "getType", "getCondition", "getFrequency", "getData", "()Ljava/lang/Object;", "getReport", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopData extends BaseBean {
    private final int condition;

    @Nullable
    private final Object data;
    private final int frequency;
    private final int id;

    @Nullable
    private final String report;
    private final int type;

    public PopData(int i2, int i3, int i4, int i5, @Nullable Object obj, @Nullable String str) {
        this.id = i2;
        this.type = i3;
        this.condition = i4;
        this.frequency = i5;
        this.data = obj;
        this.report = str;
    }

    public static /* synthetic */ PopData copy$default(PopData popData, int i2, int i3, int i4, int i5, Object obj, String str, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            i2 = popData.id;
        }
        if ((i6 & 2) != 0) {
            i3 = popData.type;
        }
        if ((i6 & 4) != 0) {
            i4 = popData.condition;
        }
        if ((i6 & 8) != 0) {
            i5 = popData.frequency;
        }
        if ((i6 & 16) != 0) {
            obj = popData.data;
        }
        if ((i6 & 32) != 0) {
            str = popData.report;
        }
        Object obj3 = obj;
        String str2 = str;
        return popData.copy(i2, i3, i4, i5, obj3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    @NotNull
    public final PopData copy(int id, int type, int condition, int frequency, @Nullable Object data, @Nullable String report) {
        return new PopData(id, type, condition, frequency, data, report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopData)) {
            return false;
        }
        PopData popData = (PopData) other;
        return this.id == popData.id && this.type == popData.type && this.condition == popData.condition && this.frequency == popData.frequency && Intrinsics.b(this.data, popData.data) && Intrinsics.b(this.report, popData.report);
    }

    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = ij6.d(this.frequency, ij6.d(this.condition, ij6.d(this.type, Integer.hashCode(this.id) * 31, 31), 31), 31);
        Object obj = this.data;
        int iHashCode = (iD + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.report;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.id;
        int i3 = this.type;
        int i4 = this.condition;
        int i5 = this.frequency;
        Object obj = this.data;
        String str = this.report;
        StringBuilder sbM = jl5.m(i2, i3, "PopData(id=", ", type=", ", condition=");
        dv9.r(i4, i5, ", frequency=", ", data=", sbM);
        sbM.append(obj);
        sbM.append(", report=");
        sbM.append(str);
        sbM.append(")");
        return sbM.toString();
    }
}
