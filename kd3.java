package defpackage;

import com.crazymaple.eventtracking.apm.EventType;
import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class kd3 implements Internal.EnumVerifier {
    public static final kd3 a = new kd3();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return EventType.forNumber(i2) != null;
    }
}
