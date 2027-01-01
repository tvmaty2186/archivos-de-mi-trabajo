package kotlinx.serialization.json.internal;

import defpackage.q53;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final q53 a;
    public boolean b;

    public a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.a = new q53(serialDescriptor, new JsonElementMarker$origin$1(this));
    }
}
