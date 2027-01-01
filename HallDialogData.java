package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallDialogData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "popType", "", "isShow", "", "info", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;ILcom/google/gson/JsonObject;)V", "getPopType", "()Ljava/lang/String;", "setPopType", "(Ljava/lang/String;)V", "()I", "setShow", "(I)V", "getInfo", "()Lcom/google/gson/JsonObject;", "setInfo", "(Lcom/google/gson/JsonObject;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallDialogData extends BaseBean {

    @Nullable
    private JsonObject info;
    private int isShow;

    @Nullable
    private String popType;

    public HallDialogData(@Nullable String str, int i2, @Nullable JsonObject jsonObject) {
        this.popType = str;
        this.isShow = i2;
        this.info = jsonObject;
    }

    public static /* synthetic */ HallDialogData copy$default(HallDialogData hallDialogData, String str, int i2, JsonObject jsonObject, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hallDialogData.popType;
        }
        if ((i3 & 2) != 0) {
            i2 = hallDialogData.isShow;
        }
        if ((i3 & 4) != 0) {
            jsonObject = hallDialogData.info;
        }
        return hallDialogData.copy(str, i2, jsonObject);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPopType() {
        return this.popType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getInfo() {
        return this.info;
    }

    @NotNull
    public final HallDialogData copy(@Nullable String popType, int isShow, @Nullable JsonObject info) {
        return new HallDialogData(popType, isShow, info);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallDialogData)) {
            return false;
        }
        HallDialogData hallDialogData = (HallDialogData) other;
        return Intrinsics.b(this.popType, hallDialogData.popType) && this.isShow == hallDialogData.isShow && Intrinsics.b(this.info, hallDialogData.info);
    }

    @Nullable
    public final JsonObject getInfo() {
        return this.info;
    }

    @Nullable
    public final String getPopType() {
        return this.popType;
    }

    public int hashCode() {
        String str = this.popType;
        int iD = ij6.d(this.isShow, (str == null ? 0 : str.hashCode()) * 31, 31);
        JsonObject jsonObject = this.info;
        return iD + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final int isShow() {
        return this.isShow;
    }

    public final void setInfo(@Nullable JsonObject jsonObject) {
        this.info = jsonObject;
    }

    public final void setPopType(@Nullable String str) {
        this.popType = str;
    }

    public final void setShow(int i2) {
        this.isShow = i2;
    }

    @NotNull
    public String toString() {
        String str = this.popType;
        int i2 = this.isShow;
        JsonObject jsonObject = this.info;
        StringBuilder sbL = v10.l(i2, "HallDialogData(popType=", str, ", isShow=", ", info=");
        sbL.append(jsonObject);
        sbL.append(")");
        return sbL.toString();
    }
}
