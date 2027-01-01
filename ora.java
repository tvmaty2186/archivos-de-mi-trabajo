package defpackage;

import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface ora {
    default void onAdClicked() {
        ((AdProcessCallback) ((ve) this).b).processClicked(null, null);
    }
}
