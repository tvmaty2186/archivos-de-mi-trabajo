package com.newleaf.app.android.victor.startup;

import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/newleaf/app/android/victor/startup/MainActivityStartupTaskOrchestrator$Priority", "", "Lcom/newleaf/app/android/victor/startup/MainActivityStartupTaskOrchestrator$Priority;", "", TJAdUnitConstants.String.WEIGHT, "<init>", "(Ljava/lang/String;II)V", "I", "getWeight", "()I", "P0", "P1", "P2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MainActivityStartupTaskOrchestrator$Priority {
    P0(0),
    P1(1),
    P2(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final int weight;

    MainActivityStartupTaskOrchestrator$Priority(int i2) {
        this.weight = i2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getWeight() {
        return this.weight;
    }
}
