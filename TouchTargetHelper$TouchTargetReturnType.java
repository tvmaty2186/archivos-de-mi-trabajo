package com.facebook.react.uimanager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"com/facebook/react/uimanager/TouchTargetHelper$TouchTargetReturnType", "", "Lcom/facebook/react/uimanager/TouchTargetHelper$TouchTargetReturnType;", "SELF", "CHILD", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class TouchTargetHelper$TouchTargetReturnType {
    public static final TouchTargetHelper$TouchTargetReturnType CHILD;
    public static final TouchTargetHelper$TouchTargetReturnType SELF;
    public static final /* synthetic */ TouchTargetHelper$TouchTargetReturnType[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        TouchTargetHelper$TouchTargetReturnType touchTargetHelper$TouchTargetReturnType = new TouchTargetHelper$TouchTargetReturnType("SELF", 0);
        SELF = touchTargetHelper$TouchTargetReturnType;
        TouchTargetHelper$TouchTargetReturnType touchTargetHelper$TouchTargetReturnType2 = new TouchTargetHelper$TouchTargetReturnType("CHILD", 1);
        CHILD = touchTargetHelper$TouchTargetReturnType2;
        TouchTargetHelper$TouchTargetReturnType[] touchTargetHelper$TouchTargetReturnTypeArr = {touchTargetHelper$TouchTargetReturnType, touchTargetHelper$TouchTargetReturnType2};
        a = touchTargetHelper$TouchTargetReturnTypeArr;
        b = kotlin.enums.a.a(touchTargetHelper$TouchTargetReturnTypeArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static TouchTargetHelper$TouchTargetReturnType valueOf(String str) {
        return (TouchTargetHelper$TouchTargetReturnType) Enum.valueOf(TouchTargetHelper$TouchTargetReturnType.class, str);
    }

    public static TouchTargetHelper$TouchTargetReturnType[] values() {
        return (TouchTargetHelper$TouchTargetReturnType[]) a.clone();
    }
}
