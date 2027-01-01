package defpackage;

import com.crazymaple.eventtracking.apm.DiagnosticFileType;
import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class qi2 implements Internal.EnumVerifier {
    public static final qi2 a = new qi2();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return DiagnosticFileType.forNumber(i2) != null;
    }
}
