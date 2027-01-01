package defpackage;

import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ny9 {
    public static final Set a;

    static {
        dpa.b.getClass();
        jpa.b.getClass();
        qna.b.getClass();
        spa.b.getClass();
        a = oz.Q(new SerialDescriptor[]{hpa.b, npa.b, una.b, wpa.b});
    }

    public static final boolean a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return serialDescriptor.isInline() && a.contains(serialDescriptor);
    }
}
