package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AppRateConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "freqType", "", "limitTimes", "intervalMin", "sceneList", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/bean/AppRateLocalInfo;", "Lkotlin/collections/ArrayList;", "<init>", "(IIILjava/util/ArrayList;)V", "getFreqType", "()I", "setFreqType", "(I)V", "getLimitTimes", "setLimitTimes", "getIntervalMin", "setIntervalMin", "getSceneList", "()Ljava/util/ArrayList;", "setSceneList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppRateConfig extends BaseBean {
    private int freqType;
    private int intervalMin;
    private int limitTimes;

    @Nullable
    private ArrayList<AppRateLocalInfo> sceneList;

    public AppRateConfig(int i2, int i3, int i4, @Nullable ArrayList<AppRateLocalInfo> arrayList) {
        this.freqType = i2;
        this.limitTimes = i3;
        this.intervalMin = i4;
        this.sceneList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppRateConfig copy$default(AppRateConfig appRateConfig, int i2, int i3, int i4, ArrayList arrayList, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = appRateConfig.freqType;
        }
        if ((i5 & 2) != 0) {
            i3 = appRateConfig.limitTimes;
        }
        if ((i5 & 4) != 0) {
            i4 = appRateConfig.intervalMin;
        }
        if ((i5 & 8) != 0) {
            arrayList = appRateConfig.sceneList;
        }
        return appRateConfig.copy(i2, i3, i4, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFreqType() {
        return this.freqType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLimitTimes() {
        return this.limitTimes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIntervalMin() {
        return this.intervalMin;
    }

    @Nullable
    public final ArrayList<AppRateLocalInfo> component4() {
        return this.sceneList;
    }

    @NotNull
    public final AppRateConfig copy(int freqType, int limitTimes, int intervalMin, @Nullable ArrayList<AppRateLocalInfo> sceneList) {
        return new AppRateConfig(freqType, limitTimes, intervalMin, sceneList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRateConfig)) {
            return false;
        }
        AppRateConfig appRateConfig = (AppRateConfig) other;
        return this.freqType == appRateConfig.freqType && this.limitTimes == appRateConfig.limitTimes && this.intervalMin == appRateConfig.intervalMin && Intrinsics.b(this.sceneList, appRateConfig.sceneList);
    }

    public final int getFreqType() {
        return this.freqType;
    }

    public final int getIntervalMin() {
        return this.intervalMin;
    }

    public final int getLimitTimes() {
        return this.limitTimes;
    }

    @Nullable
    public final ArrayList<AppRateLocalInfo> getSceneList() {
        return this.sceneList;
    }

    public int hashCode() {
        int iD = ij6.d(this.intervalMin, ij6.d(this.limitTimes, Integer.hashCode(this.freqType) * 31, 31), 31);
        ArrayList<AppRateLocalInfo> arrayList = this.sceneList;
        return iD + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final void setFreqType(int i2) {
        this.freqType = i2;
    }

    public final void setIntervalMin(int i2) {
        this.intervalMin = i2;
    }

    public final void setLimitTimes(int i2) {
        this.limitTimes = i2;
    }

    public final void setSceneList(@Nullable ArrayList<AppRateLocalInfo> arrayList) {
        this.sceneList = arrayList;
    }

    @NotNull
    public String toString() {
        int i2 = this.freqType;
        int i3 = this.limitTimes;
        int i4 = this.intervalMin;
        ArrayList<AppRateLocalInfo> arrayList = this.sceneList;
        StringBuilder sbM = jl5.m(i2, i3, "AppRateConfig(freqType=", ", limitTimes=", ", intervalMin=");
        sbM.append(i4);
        sbM.append(", sceneList=");
        sbM.append(arrayList);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ AppRateConfig(int i2, int i3, int i4, ArrayList arrayList, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, (i5 & 8) != 0 ? null : arrayList);
    }
}
