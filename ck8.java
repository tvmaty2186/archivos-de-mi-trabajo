package defpackage;

import android.R;
import android.content.Context;
import android.widget.ProgressBar;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ck8 {
    public static ProgressBar a(int i2, Context context) {
        ProgressBar progressBar;
        synchronized (ReactProgressBarViewManager.progressBarCtorLock) {
            progressBar = new ProgressBar(context, null, i2);
        }
        return progressBar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    public static int b(String str) {
        if (str == null) {
            xi3.o("ReactNative", "ProgressBar needs to have a style, null received");
            return R.attr.progressBarStyle;
        }
        switch (str) {
            case "Normal":
                if (!str.equals(ReactProgressBarViewManager.DEFAULT_STYLE)) {
                    xi3.o("ReactNative", "Unknown ProgressBar style: ".concat(str));
                }
                return R.attr.progressBarStyle;
            case "SmallInverse":
                return R.attr.progressBarStyleSmallInverse;
            case "Horizontal":
                return R.attr.progressBarStyleHorizontal;
            case "Inverse":
                return R.attr.progressBarStyleInverse;
            case "LargeInverse":
                return R.attr.progressBarStyleLargeInverse;
            case "Large":
                return R.attr.progressBarStyleLarge;
            case "Small":
                return R.attr.progressBarStyleSmall;
            default:
                xi3.o("ReactNative", "Unknown ProgressBar style: ".concat(str));
        }
    }
}
