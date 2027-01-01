package defpackage;

import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i33 implements KSerializer {
    public static final i33 a = new i33();
    public static final p68 b = new p68("kotlin.time.Duration", l68.z);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        c33 c33Var = d33.b;
        String strO = decoder.o();
        c33Var.getClass();
        strO.getClass();
        try {
            long jZ = rv.Z(strO);
            if (d33.e(jZ, d33.e)) {
                throw new IllegalStateException("invariant failed");
            }
            return new d33(jZ);
        } catch (IllegalArgumentException e) {
            l2c.l(yz0.h("Invalid ISO duration string format: '", strO, "'."), e);
            return null;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j = ((d33) obj).a;
        c33 c33Var = d33.b;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jM = j < 0 ? d33.m(j) : j;
        long jK = d33.k(jM, DurationUnit.HOURS);
        boolean z = false;
        int iK = d33.h(jM) ? 0 : (int) (d33.k(jM, DurationUnit.MINUTES) % 60);
        int iK2 = d33.h(jM) ? 0 : (int) (d33.k(jM, DurationUnit.SECONDS) % 60);
        int iG = d33.g(jM);
        if (d33.h(j)) {
            jK = 9999999999999L;
        }
        boolean z2 = jK != 0;
        boolean z3 = (iK2 == 0 && iG == 0) ? false : true;
        if (iK != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jK);
            sb.append('H');
        }
        if (z) {
            sb.append(iK);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            d33.b(sb, iK2, iG, 9, "S", true);
        }
        encoder.t(sb.toString());
    }
}
