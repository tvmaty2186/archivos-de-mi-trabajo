package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class am {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;
    public static final /* synthetic */ int[] $EnumSwitchMapping$2;

    static {
        int[] iArr = new int[Paint.Style.values().length];
        iArr[Paint.Style.STROKE.ordinal()] = 1;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[Paint.Cap.values().length];
        iArr2[Paint.Cap.BUTT.ordinal()] = 1;
        iArr2[Paint.Cap.ROUND.ordinal()] = 2;
        iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
        $EnumSwitchMapping$1 = iArr2;
        int[] iArr3 = new int[Paint.Join.values().length];
        iArr3[Paint.Join.MITER.ordinal()] = 1;
        iArr3[Paint.Join.BEVEL.ordinal()] = 2;
        iArr3[Paint.Join.ROUND.ordinal()] = 3;
        $EnumSwitchMapping$2 = iArr3;
    }
}
