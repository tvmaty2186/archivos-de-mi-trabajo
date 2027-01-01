package com.newleaf.app.android.victor.dialog.bean;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/PopScene;", "", "condition", "", "<init>", "(Ljava/lang/String;II)V", "getCondition", "()I", "REWARDS_TASK", "DISCOVER", "OUT_PLAYER_IN_DISCOVER", "FOR_YOU", "MY_LIST", "REWARDS_VIP", "PROFILE", "STORE", "H5_ACTIVITY", "PAYWALL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PopScene {
    REWARDS_TASK(1),
    DISCOVER(2),
    OUT_PLAYER_IN_DISCOVER(3),
    FOR_YOU(4),
    MY_LIST(5),
    REWARDS_VIP(6),
    PROFILE(7),
    STORE(8),
    H5_ACTIVITY(9),
    PAYWALL(10);

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final int condition;

    PopScene(int i2) {
        this.condition = i2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getCondition() {
        return this.condition;
    }
}
