package defpackage;

import com.google.android.gms.internal.measurement.zzo;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fec implements zzo {
    public final /* synthetic */ String a;
    public final /* synthetic */ cec b;

    public fec(cec cecVar, String str) {
        this.a = str;
        this.b = cecVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map map = (Map) this.b.e.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
