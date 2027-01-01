package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcz extends zzda {
    @Override // com.google.android.gms.internal.measurement.zzda
    public final URLConnection zza(URL url, String str) throws IOException {
        return url.openConnection();
    }

    private zzcz() {
    }
}
