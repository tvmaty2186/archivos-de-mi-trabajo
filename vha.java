package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class vha implements uha {

    @NonNull
    private final Object trackingKey;

    public vha(Object obj) {
        this.trackingKey = obj;
    }

    @Override // defpackage.uha
    @NonNull
    public Object getTrackingKey() {
        return this.trackingKey;
    }
}
