package com.facebook.react.uimanager;

import defpackage.x18;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/PointerEvents;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "x18", "NONE", "BOX_NONE", "BOX_ONLY", "AUTO", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PointerEvents {
    NONE,
    BOX_NONE,
    BOX_ONLY,
    AUTO;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final x18 Companion = new x18();

    public static final boolean canBeTouchTarget(@NotNull PointerEvents pointerEvents) {
        Companion.getClass();
        pointerEvents.getClass();
        return pointerEvents == AUTO || pointerEvents == BOX_ONLY;
    }

    public static final boolean canChildrenBeTouchTarget(@NotNull PointerEvents pointerEvents) {
        Companion.getClass();
        pointerEvents.getClass();
        return pointerEvents == AUTO || pointerEvents == BOX_NONE;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final PointerEvents parsePointerEvents(@Nullable String str) {
        Companion.getClass();
        return x18.a(str);
    }
}
