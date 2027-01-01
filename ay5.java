package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.location.zzaf;
import com.google.android.gms.internal.location.zzbi;
import com.google.android.gms.internal.location.zzz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ay5 {
    public static final Api a;
    public static final Api.ClientKey b;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        b = clientKey;
        a = new Api("LocationServices.API", new rbc(), clientKey);
        new zzz();
        new zzaf();
        new zzbi();
    }
}
