package defpackage;

import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class r28 extends l2 {
    public final KClass a;
    public final EmptyList b;
    public final Lazy c;

    public r28(KClass kClass) {
        kClass.getClass();
        this.a = kClass;
        this.b = EmptyList.INSTANCE;
        this.c = a.a(LazyThreadSafetyMode.PUBLICATION, new l25(this, 28));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + ')';
    }
}
