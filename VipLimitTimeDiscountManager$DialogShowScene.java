package com.newleaf.app.android.victor.manager;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"com/newleaf/app/android/victor/manager/VipLimitTimeDiscountManager$DialogShowScene", "", "Lcom/newleaf/app/android/victor/manager/VipLimitTimeDiscountManager$DialogShowScene;", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "DISCOVER", "STORE", "MEMBER", "BEFORE_FIRST_PROCESS_PANEL", "BEFORE_UNLOCK_PANEL", "BEFORE_CHARGE_PANEL", "CLOSE_FIRST_PROCESS_PANEL", "CLOSE_UNLOCK_PANEL", "CLOSE_CHARGE_PANEL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VipLimitTimeDiscountManager$DialogShowScene {
    DISCOVER(1),
    STORE(2),
    MEMBER(3),
    BEFORE_FIRST_PROCESS_PANEL(4),
    BEFORE_UNLOCK_PANEL(5),
    BEFORE_CHARGE_PANEL(6),
    CLOSE_FIRST_PROCESS_PANEL(7),
    CLOSE_UNLOCK_PANEL(8),
    CLOSE_CHARGE_PANEL(9);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final int value;

    VipLimitTimeDiscountManager$DialogShowScene(int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
