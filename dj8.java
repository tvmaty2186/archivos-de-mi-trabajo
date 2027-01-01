package defpackage;

import com.facebook.react.modules.fresco.ImageCacheControl;
import com.facebook.react.views.image.ImageResizeMethod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class dj8 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[ImageCacheControl.values().length];
        try {
            iArr[ImageCacheControl.ONLY_IF_CACHED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[ImageResizeMethod.values().length];
        try {
            iArr2[ImageResizeMethod.AUTO.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[ImageResizeMethod.RESIZE.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
