package io.bidmachine.media3.exoplayer.hls;

import androidx.annotation.Nullable;
import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String str) {
        super(yz0.h("Unable to bind a sample queue to TrackGroup with MIME type ", str, "."));
    }
}
