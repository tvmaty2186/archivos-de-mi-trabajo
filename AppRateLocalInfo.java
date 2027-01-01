package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AppRateLocalInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sceneType", "", "preNum", "<init>", "(II)V", "getSceneType", "()I", "setSceneType", "(I)V", "getPreNum", "setPreNum", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppRateLocalInfo extends BaseBean {
    private int preNum;
    private int sceneType;

    public AppRateLocalInfo(int i2, int i3) {
        this.sceneType = i2;
        this.preNum = i3;
    }

    public static /* synthetic */ AppRateLocalInfo copy$default(AppRateLocalInfo appRateLocalInfo, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = appRateLocalInfo.sceneType;
        }
        if ((i4 & 2) != 0) {
            i3 = appRateLocalInfo.preNum;
        }
        return appRateLocalInfo.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSceneType() {
        return this.sceneType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPreNum() {
        return this.preNum;
    }

    @NotNull
    public final AppRateLocalInfo copy(int sceneType, int preNum) {
        return new AppRateLocalInfo(sceneType, preNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRateLocalInfo)) {
            return false;
        }
        AppRateLocalInfo appRateLocalInfo = (AppRateLocalInfo) other;
        return this.sceneType == appRateLocalInfo.sceneType && this.preNum == appRateLocalInfo.preNum;
    }

    public final int getPreNum() {
        return this.preNum;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public int hashCode() {
        return Integer.hashCode(this.preNum) + (Integer.hashCode(this.sceneType) * 31);
    }

    public final void setPreNum(int i2) {
        this.preNum = i2;
    }

    public final void setSceneType(int i2) {
        this.sceneType = i2;
    }

    @NotNull
    public String toString() {
        return ij6.j(this.sceneType, this.preNum, "AppRateLocalInfo(sceneType=", ", preNum=", ")");
    }
}
