package com.newleaf.app.android.victor.login.email;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/BindEmailResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "result", "", "reward_coin", "", "<init>", "(ZI)V", "getResult", "()Z", "getReward_coin", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BindEmailResp extends BaseBean {
    private final boolean result;
    private final int reward_coin;

    public BindEmailResp(boolean z, int i2) {
        this.result = z;
        this.reward_coin = i2;
    }

    public static /* synthetic */ BindEmailResp copy$default(BindEmailResp bindEmailResp, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = bindEmailResp.result;
        }
        if ((i3 & 2) != 0) {
            i2 = bindEmailResp.reward_coin;
        }
        return bindEmailResp.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getReward_coin() {
        return this.reward_coin;
    }

    @NotNull
    public final BindEmailResp copy(boolean result, int reward_coin) {
        return new BindEmailResp(result, reward_coin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindEmailResp)) {
            return false;
        }
        BindEmailResp bindEmailResp = (BindEmailResp) other;
        return this.result == bindEmailResp.result && this.reward_coin == bindEmailResp.reward_coin;
    }

    public final boolean getResult() {
        return this.result;
    }

    public final int getReward_coin() {
        return this.reward_coin;
    }

    public int hashCode() {
        return Integer.hashCode(this.reward_coin) + (Boolean.hashCode(this.result) * 31);
    }

    @NotNull
    public String toString() {
        return "BindEmailResp(result=" + this.result + ", reward_coin=" + this.reward_coin + ")";
    }
}
