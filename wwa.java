package defpackage;

import io.bidmachine.rendering.model.MediaSource$DeliveryType;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wwa extends bf6 {
    public final List a;
    public final MediaSource$DeliveryType b;

    public wwa(List list, MediaSource$DeliveryType mediaSource$DeliveryType) {
        list.getClass();
        mediaSource$DeliveryType.getClass();
        this.a = list;
        this.b = mediaSource$DeliveryType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wwa)) {
            return false;
        }
        wwa wwaVar = (wwa) obj;
        return Intrinsics.b(this.a, wwaVar.a) && this.b == wwaVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UrlMediaSource(urls=" + this.a + ", deliveryType=" + this.b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wwa(String str, MediaSource$DeliveryType mediaSource$DeliveryType) {
        this(a.b(str), mediaSource$DeliveryType);
        str.getClass();
        mediaSource$DeliveryType.getClass();
    }
}
