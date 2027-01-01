package defpackage;

import android.os.Build;
import com.facebook.react.views.textinput.ReactEditText;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ll8 {
    public static final void a(ll8 ll8Var, ReactEditText reactEditText) {
        ll8Var.getClass();
        if ((reactEditText.getStagedInputType() & 12290) == 0 || (reactEditText.getStagedInputType() & 128) == 0) {
            return;
        }
        c(reactEditText, 128, 16);
    }

    public static final boolean b(ll8 ll8Var) {
        ll8Var.getClass();
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return Build.VERSION.SDK_INT == 29 && StringsKt.M(lowerCase, "xiaomi", false);
    }

    public static void c(ReactEditText reactEditText, int i2, int i3) {
        reactEditText.setStagedInputType(((~i2) & reactEditText.getStagedInputType()) | i3);
    }
}
