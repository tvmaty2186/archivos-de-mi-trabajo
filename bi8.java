package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bi8 {
    public final boolean a;
    public final int b;

    public bi8(int i2, int i3) {
        i2 = i2 == -1 ? 0 : i2;
        this.a = (i2 & 2) != 0;
        this.b = i3 == -1 ? (i2 & 1) != 0 ? Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE : 400 : i3;
    }

    public final Typeface a(Typeface typeface) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        boolean z = this.a;
        int i4 = this.b;
        if (i3 >= 28) {
            Typeface typefaceCreate = Typeface.create(typeface, i4, z);
            typefaceCreate.getClass();
            return typefaceCreate;
        }
        if (i4 < 700) {
            i2 = z ? 2 : 0;
        } else {
            i2 = z ? 3 : 1;
        }
        Typeface typefaceCreate2 = Typeface.create(typeface, i2);
        typefaceCreate2.getClass();
        return typefaceCreate2;
    }
}
