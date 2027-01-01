package defpackage;

import android.content.Context;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.e;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface r1b {
    e a(q80 q80Var, f8a f8aVar, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, gb6 gb6Var);

    void b(Context context);

    boolean c(Context context);

    m1b getVersion();
}
