package defpackage;

import com.facebook.react.uimanager.style.OutlineStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class ai7 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[OutlineStyle.values().length];
        try {
            iArr[OutlineStyle.SOLID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OutlineStyle.DASHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OutlineStyle.DOTTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
