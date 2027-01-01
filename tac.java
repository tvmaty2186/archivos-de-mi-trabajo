package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tac {
    public int a = 1;
    public dl4 b;
    public final String c;

    public tac(String str, dl4 dl4Var) {
        this.c = str;
        this.b = dl4Var;
    }

    public final boolean a(int i2) {
        int i3 = this.a;
        if (i3 == i2 || i3 == 4) {
            return false;
        }
        boolean zIsLoggable = Log.isLoggable("HsdpOverlay", 4);
        String str = this.c;
        if (zIsLoggable) {
            StringBuilder sbL = v10.l(this.a, "targetPackage: ", str, " status: ", "->");
            sbL.append(i2);
            Log.i("HsdpOverlay", sbL.toString());
        }
        if (i2 == 2) {
            this.b.onShown(k5c.f("targetPackage", str));
        } else if (i2 == 3) {
            this.b.onDismissed(k5c.f("targetPackage", str));
        } else if (i2 != 4) {
            Bundle bundle = new Bundle();
            bundle.putString("targetPackage", str);
            bundle.putBoolean("dldpRedirect", true);
            this.b.onDismissed(bundle);
        } else if (this.a == 2) {
            this.b.onDismissed(yz0.c("targetPackage", str, ErrorResponseData.JSON_ERROR_MESSAGE, "HSDP overlay destroyed"));
        }
        this.a = i2;
        return true;
    }

    public final String toString() {
        int i2 = this.a;
        String strValueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder("HsdpOverlay{'");
        yz0.l(i2, this.c, "': ", ", ", sb);
        return dv9.l(sb, strValueOf, "}");
    }
}
