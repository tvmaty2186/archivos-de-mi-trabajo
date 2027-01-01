package defpackage;

import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class io4 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[IMAPlayerAdapterWithPreload$PlayerState.values().length];
        try {
            iArr[IMAPlayerAdapterWithPreload$PlayerState.PREPARED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IMAPlayerAdapterWithPreload$PlayerState.PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IMAPlayerAdapterWithPreload$PlayerState.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[IMAPlayerAdapterWithPreload$PlayerState.IDLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
