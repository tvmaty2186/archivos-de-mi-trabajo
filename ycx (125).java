package com.bytedance.sdk.openadsdk.core.xkz.sya;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static final Set<String> ycx = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> zb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.2
        {
            add("application/x-javascript");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.xkz.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum EnumC0124ycx {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum zb {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    @NonNull
    public static Point ycx(Context context, int i2, int i3, zb zbVar) {
        if (context == null) {
            context = pmi.ycx();
        }
        Point point = new Point(i2, i3);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int iZb = dc.zb(context, i2);
        int iZb2 = dc.zb(context, i3);
        if (iZb > width || iZb2 > height) {
            Point point2 = new Point();
            if (zb.HTML_RESOURCE == zbVar) {
                point2.x = Math.min(width, iZb);
                point2.y = Math.min(height, iZb2);
            } else {
                float f = iZb;
                float f2 = f / width;
                float f3 = iZb2;
                float f4 = f3 / height;
                if (f2 >= f4) {
                    point2.x = width;
                    point2.y = (int) (f3 / f2);
                } else {
                    point2.x = (int) (f / f4);
                    point2.y = height;
                }
            }
            int i4 = point2.x;
            if (i4 >= 0 && point2.y >= 0) {
                point2.x = dc.sya(context, i4);
                point2.y = dc.sya(context, point2.y);
                return point2;
            }
        }
        return point;
    }
}
