package defpackage;

import io.bidmachine.rendering.model.MediaSource$DeliveryType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tc0 extends bf6 {
    public final String a;

    public tc0(String str) {
        MediaSource$DeliveryType mediaSource$DeliveryType = MediaSource$DeliveryType.PRELOAD;
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tc0) && Intrinsics.b(this.a, ((tc0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ij6.i(')', this.a, new StringBuilder("Base64MediaSource(base64="));
    }
}
