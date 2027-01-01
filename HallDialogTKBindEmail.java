package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallDialogTKBindEmail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "text", "", "popNum", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getPopNum", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallDialogTKBindEmail extends BaseBean {

    @SerializedName("pop_num")
    private final int popNum;

    @Nullable
    private final String text;

    public HallDialogTKBindEmail(@Nullable String str, int i2) {
        this.text = str;
        this.popNum = i2;
    }

    public static /* synthetic */ HallDialogTKBindEmail copy$default(HallDialogTKBindEmail hallDialogTKBindEmail, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hallDialogTKBindEmail.text;
        }
        if ((i3 & 2) != 0) {
            i2 = hallDialogTKBindEmail.popNum;
        }
        return hallDialogTKBindEmail.copy(str, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPopNum() {
        return this.popNum;
    }

    @NotNull
    public final HallDialogTKBindEmail copy(@Nullable String text, int popNum) {
        return new HallDialogTKBindEmail(text, popNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallDialogTKBindEmail)) {
            return false;
        }
        HallDialogTKBindEmail hallDialogTKBindEmail = (HallDialogTKBindEmail) other;
        return Intrinsics.b(this.text, hallDialogTKBindEmail.text) && this.popNum == hallDialogTKBindEmail.popNum;
    }

    public final int getPopNum() {
        return this.popNum;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        return Integer.hashCode(this.popNum) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.popNum, "HallDialogTKBindEmail(text=", this.text, ", popNum=", ")");
    }
}
