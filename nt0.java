package defpackage;

import android.os.Build;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nt0 {

    @NotNull
    public static final nt0 a = new nt0();
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        int i2 = Build.VERSION.SDK_INT;
        b = i2 >= 30 ? mt0.a.a(30) : 0;
        c = i2 >= 30 ? mt0.a.a(31) : 0;
        d = i2 >= 30 ? mt0.a.a(33) : 0;
        e = i2 >= 30 ? mt0.a.a(1000000) : 0;
    }

    private nt0() {
    }

    public static final boolean a(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        String upperCase2 = str.toUpperCase(locale);
        upperCase2.getClass();
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @ff2
    public static final boolean b() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            return true;
        }
        if (i2 < 33) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return a("UpsideDownCake", str);
    }

    public static final boolean c() {
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return a("VanillaIceCream", str);
    }
}
