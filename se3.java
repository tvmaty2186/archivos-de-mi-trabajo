package defpackage;

import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class se3 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ExitEvidenceDispatcher$Route.values().length];
        try {
            iArr[ExitEvidenceDispatcher$Route.JAVA_CRASH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ExitEvidenceDispatcher$Route.NATIVE_CRASH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ExitEvidenceDispatcher$Route.ANR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ExitEvidenceDispatcher$Route.LOW_MEMORY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ExitEvidenceDispatcher$Route.OTHER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
