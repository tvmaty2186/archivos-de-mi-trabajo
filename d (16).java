package kotlinx.serialization.json;

import defpackage.gc9;
import defpackage.mk5;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@gc9(with = mk5.class)
public abstract class d extends b {

    @NotNull
    public static final JsonPrimitive$Companion Companion = new JsonPrimitive$Companion();

    public abstract String b();

    public String toString() {
        return b();
    }
}
