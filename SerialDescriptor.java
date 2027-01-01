package kotlinx.serialization.descriptors;

import defpackage.c94;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface SerialDescriptor {
    default boolean b() {
        return false;
    }

    int c(String str);

    SerialDescriptor d(int i2);

    int e();

    String f(int i2);

    List g(int i2);

    default List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    c94 getKind();

    String h();

    boolean i(int i2);

    default boolean isInline() {
        return false;
    }
}
