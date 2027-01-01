package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "userType", "", "sceneList", "", "Lcom/newleaf/app/android/victor/bean/SceneConfig;", "<init>", "(ILjava/util/List;)V", "getUserType", "()I", "setUserType", "(I)V", "getSceneList", "()Ljava/util/List;", "setSceneList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComebackPackagePop extends BaseBean {

    @SerializedName("scene_list")
    @NotNull
    private List<SceneConfig> sceneList;

    @SerializedName("user_type")
    private int userType;

    public ComebackPackagePop(int i2, @NotNull List<SceneConfig> list) {
        list.getClass();
        this.userType = i2;
        this.sceneList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComebackPackagePop copy$default(ComebackPackagePop comebackPackagePop, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = comebackPackagePop.userType;
        }
        if ((i3 & 2) != 0) {
            list = comebackPackagePop.sceneList;
        }
        return comebackPackagePop.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    @NotNull
    public final List<SceneConfig> component2() {
        return this.sceneList;
    }

    @NotNull
    public final ComebackPackagePop copy(int userType, @NotNull List<SceneConfig> sceneList) {
        sceneList.getClass();
        return new ComebackPackagePop(userType, sceneList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComebackPackagePop)) {
            return false;
        }
        ComebackPackagePop comebackPackagePop = (ComebackPackagePop) other;
        return this.userType == comebackPackagePop.userType && Intrinsics.b(this.sceneList, comebackPackagePop.sceneList);
    }

    @NotNull
    public final List<SceneConfig> getSceneList() {
        return this.sceneList;
    }

    public final int getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.sceneList.hashCode() + (Integer.hashCode(this.userType) * 31);
    }

    public final void setSceneList(@NotNull List<SceneConfig> list) {
        list.getClass();
        this.sceneList = list;
    }

    public final void setUserType(int i2) {
        this.userType = i2;
    }

    @NotNull
    public String toString() {
        return "ComebackPackagePop(userType=" + this.userType + ", sceneList=" + this.sceneList + ")";
    }
}
