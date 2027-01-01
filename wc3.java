package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wc3 extends jna {
    @Override // defpackage.jna
    public final Metadata p(zj6 zj6Var, ByteBuffer byteBuffer) {
        hl7 hl7Var = new hl7(byteBuffer.array(), byteBuffer.limit());
        String strL = hl7Var.l();
        strL.getClass();
        String strL2 = hl7Var.l();
        strL2.getClass();
        return new Metadata(new EventMessage(strL, strL2, hl7Var.k(), hl7Var.k(), Arrays.copyOfRange(hl7Var.a, hl7Var.b, hl7Var.c)));
    }
}
