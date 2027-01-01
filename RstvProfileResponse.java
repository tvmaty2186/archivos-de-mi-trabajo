package com.newleaf.app.android.victor.login.rstvauth;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/login/rstvauth/RstvProfileResponse;", "", "<init>", "()V", "code", "", "getCode", "()I", "setCode", "(I)V", "data", "Lcom/newleaf/app/android/victor/login/rstvauth/RstvPanelProfile;", "getData", "()Lcom/newleaf/app/android/victor/login/rstvauth/RstvPanelProfile;", "setData", "(Lcom/newleaf/app/android/victor/login/rstvauth/RstvPanelProfile;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RstvProfileResponse {

    @SerializedName("code")
    private int code = -1;

    @SerializedName("data")
    @Nullable
    private RstvPanelProfile data;

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final RstvPanelProfile getData() {
        return this.data;
    }

    public final void setCode(int i2) {
        this.code = i2;
    }

    public final void setData(@Nullable RstvPanelProfile rstvPanelProfile) {
        this.data = rstvPanelProfile;
    }
}
