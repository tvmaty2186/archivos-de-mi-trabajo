package com.newleaf.app.android.victor.view;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/view/ResolvedCoverDirection;", "", "LEFT", "RIGHT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ResolvedCoverDirection {
    public static final ResolvedCoverDirection LEFT;
    public static final ResolvedCoverDirection RIGHT;
    public static final /* synthetic */ ResolvedCoverDirection[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ResolvedCoverDirection resolvedCoverDirection = new ResolvedCoverDirection("LEFT", 0);
        LEFT = resolvedCoverDirection;
        ResolvedCoverDirection resolvedCoverDirection2 = new ResolvedCoverDirection("RIGHT", 1);
        RIGHT = resolvedCoverDirection2;
        ResolvedCoverDirection[] resolvedCoverDirectionArr = {resolvedCoverDirection, resolvedCoverDirection2};
        a = resolvedCoverDirectionArr;
        b = kotlin.enums.a.a(resolvedCoverDirectionArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static ResolvedCoverDirection valueOf(String str) {
        return (ResolvedCoverDirection) Enum.valueOf(ResolvedCoverDirection.class, str);
    }

    public static ResolvedCoverDirection[] values() {
        return (ResolvedCoverDirection[]) a.clone();
    }
}
