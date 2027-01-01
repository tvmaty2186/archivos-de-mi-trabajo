package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import androidx.privacysandbox.ads.adservices.measurement.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ra6 {
    public static final MeasurementManagerFutures$Api33Ext5JavaImpl a(Context context) {
        context.getClass();
        oa6 oa6VarA = a.a(context);
        if (oa6VarA != null) {
            return new MeasurementManagerFutures$Api33Ext5JavaImpl(oa6VarA);
        }
        return null;
    }

    public abstract zu5 b();

    public abstract zu5 c(Uri uri, InputEvent inputEvent);
}
