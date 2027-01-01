package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.os.Build;
import defpackage.ne;
import defpackage.oa6;
import defpackage.oe;
import defpackage.pa6;
import defpackage.qa6;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static oa6 a(final Context context) {
        context.getClass();
        int i2 = Build.VERSION.SDK_INT;
        oe oeVar = oe.a;
        if (i2 >= 33) {
            oeVar.a();
        }
        if ((i2 >= 33 ? oeVar.a() : 0) >= 5) {
            return new qa6(context);
        }
        ne neVar = ne.a;
        Object objInvoke = null;
        if (((i2 == 31 || i2 == 32) ? neVar.a() : 0) < 9) {
            return null;
        }
        try {
            objInvoke = new Function1<Context, pa6>() { // from class: androidx.privacysandbox.ads.adservices.measurement.MeasurementManager$Companion$obtain$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final pa6 invoke(Context context2) {
                    context2.getClass();
                    return new pa6(context);
                }
            }.invoke(context);
        } catch (NoClassDefFoundError unused) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 == 31 || i3 == 32) {
                neVar.a();
            }
        }
        return (oa6) objInvoke;
    }
}
