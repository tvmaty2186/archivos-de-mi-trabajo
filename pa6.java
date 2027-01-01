package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pa6 extends MeasurementManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public pa6(Context context) {
        context.getClass();
        MeasurementManager measurementManager = MeasurementManager.get(context);
        measurementManager.getClass();
        super(measurementManager);
    }
}
