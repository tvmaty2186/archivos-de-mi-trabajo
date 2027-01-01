package defpackage;

import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberFormat;
import android.icu.text.UFormat;
import android.icu.util.MeasureUnit;
import android.os.Build;
import com.facebook.hermes.intl.IPlatformNumberFormatter$SignDisplay;
import com.facebook.hermes.intl.IPlatformNumberFormatter$Style;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gs7 {
    public UFormat a;
    public NumberFormat b;
    public xx5 c;
    public IPlatformNumberFormatter$Style d;
    public MeasureUnit e;

    public final gs7 a(IPlatformNumberFormatter$SignDisplay iPlatformNumberFormatter$SignDisplay) {
        NumberFormat numberFormat = this.b;
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            if (Build.VERSION.SDK_INT >= 31) {
                int i2 = fs7.a[iPlatformNumberFormatter$SignDisplay.ordinal()];
                if (i2 == 1) {
                    decimalFormat.setSignAlwaysShown(false);
                    return this;
                }
                if (i2 == 2 || i2 == 3) {
                    decimalFormat.setSignAlwaysShown(true);
                    return this;
                }
            } else {
                int i3 = fs7.a[iPlatformNumberFormatter$SignDisplay.ordinal()];
                if (i3 == 1) {
                    decimalFormat.setPositivePrefix("");
                    decimalFormat.setPositiveSuffix("");
                    decimalFormat.setNegativePrefix("");
                    decimalFormat.setNegativeSuffix("");
                } else if (i3 == 2 || i3 == 3) {
                    if (!decimalFormat.getNegativePrefix().isEmpty()) {
                        decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                    }
                    if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                        decimalFormat.setPositiveSuffix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        return this;
                    }
                }
            }
        }
        return this;
    }
}
