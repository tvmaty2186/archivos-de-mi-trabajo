package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface hi3 {
    default bi3[] a(Uri uri, Map map) {
        return createExtractors();
    }

    bi3[] createExtractors();
}
