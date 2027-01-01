package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.n;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xa4 {
    public static final boolean b;
    public final n a;

    static {
        b = Random.Default.nextDouble() <= 1.0E-4d;
    }

    public xa4(Context context) {
        this.a = new n(context);
    }

    public final void a(Bundle bundle, String str) {
        if (b && StringsKt.M(str, "gps", false)) {
            this.a.c(bundle, str);
        }
    }
}
