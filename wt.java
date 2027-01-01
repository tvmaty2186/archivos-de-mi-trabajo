package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wt {
    public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static tx5 b(Configuration configuration) {
        return tx5.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(tx5 tx5Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(tx5Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, tx5 tx5Var) {
        configuration.setLocales(LocaleList.forLanguageTags(tx5Var.a.a.toLanguageTags()));
    }
}
