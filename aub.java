package defpackage;

import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class aub {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[Lifecycle$Event.values().length];
        iArr[Lifecycle$Event.ON_CREATE.ordinal()] = 1;
        iArr[Lifecycle$Event.ON_START.ordinal()] = 2;
        iArr[Lifecycle$Event.ON_STOP.ordinal()] = 3;
        iArr[Lifecycle$Event.ON_DESTROY.ordinal()] = 4;
        iArr[Lifecycle$Event.ON_PAUSE.ordinal()] = 5;
        iArr[Lifecycle$Event.ON_RESUME.ordinal()] = 6;
        iArr[Lifecycle$Event.ON_ANY.ordinal()] = 7;
        $EnumSwitchMapping$0 = iArr;
    }
}
