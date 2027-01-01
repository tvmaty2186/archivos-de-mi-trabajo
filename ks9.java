package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ks9 extends jna {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hl7 f3522h = new hl7();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b31 f3523i = new b31(3);
    public tda j;

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // defpackage.jna
    public final Metadata p(zj6 zj6Var, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        long j;
        hl7 hl7Var = this.f3522h;
        b31 b31Var = this.f3523i;
        tda tdaVar = this.j;
        if (tdaVar != null) {
            long j2 = zj6Var.f4743i;
            synchronized (tdaVar) {
                j = tdaVar.b;
            }
            if (j2 != j) {
                tda tdaVar2 = new tda(zj6Var.f);
                this.j = tdaVar2;
                tdaVar2.a(zj6Var.f - zj6Var.f4743i);
            }
        } else {
            tda tdaVar3 = new tda(zj6Var.f);
            this.j = tdaVar3;
            tdaVar3.a(zj6Var.f - zj6Var.f4743i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        hl7Var.y(bArrArray, iLimit);
        b31Var.p(bArrArray, iLimit);
        b31Var.t(39);
        long jI = (((long) b31Var.i(1)) << 32) | ((long) b31Var.i(32));
        b31Var.t(20);
        int i2 = b31Var.i(12);
        int i3 = b31Var.i(8);
        hl7Var.B(14);
        if (i3 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (i3 == 255) {
            spliceNullCommand = PrivateCommand.a(hl7Var, i2, jI);
        } else if (i3 == 4) {
            spliceNullCommand = SpliceScheduleCommand.a(hl7Var);
        } else if (i3 != 5) {
            spliceNullCommand = i3 != 6 ? null : TimeSignalCommand.a(hl7Var, jI, this.j);
        } else {
            spliceNullCommand = SpliceInsertCommand.a(hl7Var, jI, this.j);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
