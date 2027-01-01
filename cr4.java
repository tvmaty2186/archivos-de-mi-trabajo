package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.CreativeLoadingMethod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class cr4 {
    public static final CacheControl a = CacheControl.FullLoad;

    public static CacheControl a(Object obj) {
        CreativeLoadingMethod creativeLoadingMethodValueOf;
        CacheControl cacheControl = a;
        if (obj == null) {
            return cacheControl;
        }
        if (obj instanceof CacheControl) {
            return (CacheControl) obj;
        }
        if (obj instanceof CreativeLoadingMethod) {
            creativeLoadingMethodValueOf = (CreativeLoadingMethod) obj;
        } else if (obj instanceof String) {
            try {
                creativeLoadingMethodValueOf = CreativeLoadingMethod.valueOf((String) obj);
            } catch (Throwable unused) {
                creativeLoadingMethodValueOf = null;
            }
        } else {
            creativeLoadingMethodValueOf = null;
        }
        int i2 = creativeLoadingMethodValueOf == null ? -1 : br4.$EnumSwitchMapping$0[creativeLoadingMethodValueOf.ordinal()];
        if (i2 == -1) {
            return cacheControl;
        }
        if (i2 != 1) {
            return i2 != 2 ? cacheControl : CacheControl.PartialLoad;
        }
        return CacheControl.Stream;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:8:0x006b  */
    public static IabElementStyle b(Object obj) {
        Integer num;
        Integer num2;
        if (obj instanceof AdExtension.ControlAsset) {
            AdExtension.ControlAsset controlAsset = (AdExtension.ControlAsset) obj;
            try {
                IabElementStyle iabElementStyle = new IabElementStyle();
                iabElementStyle.setMargin(controlAsset.getMargin());
                iabElementStyle.setPadding(controlAsset.getPadding());
                iabElementStyle.setContent(controlAsset.getContent());
                iabElementStyle.setFillColor(x20.E(controlAsset.getFill()));
                iabElementStyle.setFontStyle(Integer.valueOf(controlAsset.getFontStyle()));
                iabElementStyle.setWidth(Integer.valueOf(controlAsset.getWidth()));
                iabElementStyle.setHeight(Integer.valueOf(controlAsset.getHeight()));
                iabElementStyle.setHideAfter(Float.valueOf(controlAsset.getHideafter()));
                String x = controlAsset.getX();
                Handler handler = rya.a;
                if (!TextUtils.isEmpty(x)) {
                    x.getClass();
                    switch (x) {
                        case "center":
                            num = 1;
                            break;
                        case "left":
                            num = 3;
                            break;
                        case "right":
                            num = 5;
                            break;
                        default:
                            num = null;
                            break;
                    }
                } else {
                    num = null;
                }
                iabElementStyle.setHorizontalPosition(num);
                String y = controlAsset.getY();
                if (!TextUtils.isEmpty(y)) {
                    y.getClass();
                    switch (y) {
                        case "bottom":
                            num2 = 80;
                            break;
                        case "center":
                            num2 = 16;
                            break;
                        case "top":
                            num2 = 48;
                            break;
                        default:
                            num2 = null;
                            break;
                    }
                } else {
                    num2 = null;
                }
                iabElementStyle.setVerticalPosition(num2);
                iabElementStyle.setOpacity(Float.valueOf(controlAsset.getOpacity()));
                iabElementStyle.setOutlined(Boolean.valueOf(controlAsset.getOutlined()));
                iabElementStyle.setStrokeColor(x20.E(controlAsset.getStroke()));
                iabElementStyle.setStrokeWidth(Float.valueOf(controlAsset.getStrokeWidth()));
                iabElementStyle.setStyle(controlAsset.getStyle());
                iabElementStyle.setVisible(Boolean.valueOf(controlAsset.getVisible()));
                return iabElementStyle;
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
