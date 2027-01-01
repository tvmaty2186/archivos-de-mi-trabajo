package defpackage;

import com.crazymaple.eventtracking.apm.IngestStatus;
import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ox4 implements Internal.EnumVerifier {
    public static final ox4 a = new ox4();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return IngestStatus.forNumber(i2) != null;
    }
}
