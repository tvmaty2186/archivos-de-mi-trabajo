package defpackage;

import android.widget.ImageView;
import coil.decode.DataSource;
import coil.size.Scale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;
    public static final /* synthetic */ int[] $EnumSwitchMapping$2;

    static {
        int[] iArr = new int[DataSource.values().length];
        iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
        iArr[DataSource.MEMORY.ordinal()] = 2;
        iArr[DataSource.DISK.ordinal()] = 3;
        iArr[DataSource.NETWORK.ordinal()] = 4;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[ImageView.ScaleType.values().length];
        iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
        iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
        iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
        iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
        $EnumSwitchMapping$1 = iArr2;
        int[] iArr3 = new int[Scale.values().length];
        iArr3[Scale.FILL.ordinal()] = 1;
        iArr3[Scale.FIT.ordinal()] = 2;
        $EnumSwitchMapping$2 = iArr3;
    }
}
