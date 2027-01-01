package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y80 extends sg3 {
    public final byte[] a;
    public final byte[] b;

    public y80(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    @Override // defpackage.sg3
    public final byte[] b() {
        return this.a;
    }

    @Override // defpackage.sg3
    public final byte[] c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sg3) {
            sg3 sg3Var = (sg3) obj;
            boolean z = sg3Var instanceof y80;
            y80 y80Var = (y80) sg3Var;
            if (Arrays.equals(this.a, z ? y80Var.a : y80Var.a)) {
                y80 y80Var2 = (y80) sg3Var;
                if (Arrays.equals(this.b, z ? y80Var2.b : y80Var2.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((Arrays.hashCode(this.a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}
