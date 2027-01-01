package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public final LinkedHashMap a;

    public a() {
        final float f = 1.0f;
        final boolean z = false;
        final int i2 = 5;
        final int i3 = 4;
        this.a = new LinkedHashMap<Uri, byte[]>(i2, f, z) { // from class: io.bidmachine.media3.exoplayer.hls.FullSegmentEncryptionKeyCache$1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                return size() > i3;
            }
        };
    }
}
