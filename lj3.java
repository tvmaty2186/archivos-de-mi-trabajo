package defpackage;

import android.os.Bundle;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.appevents.j;
import com.facebook.appevents.k;
import com.newleaf.app.android.victor.config.AppConstants;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Currency;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class lj3 {
    public static final Lazy a = a.b(new nt2(20));

    public static void a(String str, double d) {
        Bundle bundle = new Bundle();
        bundle.putDouble("value", d);
        bundle.putString("book_id", str);
        ((j) a.getValue()).a.d(bundle, "watch_video");
        qc4.a.toJson(bundle);
    }

    public static void b() {
        k kVar = ((j) a.getValue()).a;
        kVar.getClass();
        if (st1.a.contains(kVar)) {
            return;
        }
        try {
            kVar.d(null, "D1_retain");
        } catch (Throwable th) {
            st1.a(kVar, th);
        }
    }

    public static void c(String str, double d) {
        try {
            String str2 = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format(d);
            str2.getClass();
            double d2 = Double.parseDouble(str2);
            Bundle bundle = new Bundle();
            bundle.putInt("fb_num_items", 1);
            bundle.putString("fb_content_type", AppLovinEventTypes.USER_VIEWED_PRODUCT);
            bundle.putString("fb_content_id", str);
            bundle.putString("fb_currency", AppConstants.CURRENCY_TYPE);
            j jVar = (j) a.getValue();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d2);
            Currency currency = Currency.getInstance(AppConstants.CURRENCY_TYPE);
            k kVar = jVar.a;
            kVar.getClass();
            Set set = st1.a;
            if (!set.contains(kVar)) {
                try {
                    if (!set.contains(k.class)) {
                        try {
                            kVar.h(bigDecimalValueOf, currency, bundle, false, null);
                        } catch (Throwable th) {
                            st1.a(k.class, th);
                        }
                    }
                } catch (Throwable th2) {
                    st1.a(kVar, th2);
                }
            }
            bundle.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
