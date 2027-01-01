package defpackage;

import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zya implements KSerializer {
    public static final zya a = new zya();
    public static final p68 b = new p68("kotlin.uuid.Uuid", l68.z);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        xya xyaVar = Uuid.Companion;
        String strO = decoder.o();
        xyaVar.getClass();
        strO.getClass();
        int length = strO.length();
        int i2 = 0;
        if (length == 32) {
            long j = 0;
            while (i2 < 16) {
                long j2 = j << 4;
                char cCharAt = strO.charAt(i2);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = vi4.b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i2++;
                    }
                }
                n39.L(i2, strO, "a hexadecimal digit");
                throw null;
            }
            long j4 = 0;
            for (int i3 = 16; i3 < 32; i3++) {
                long j5 = j4 << 4;
                char cCharAt2 = strO.charAt(i3);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j6 = vi4.b[cCharAt2];
                    if (j6 >= 0) {
                        j4 = j5 | j6;
                    }
                }
                n39.L(i3, strO, "a hexadecimal digit");
                throw null;
            }
            Uuid.Companion.getClass();
            return xya.a(j, j4);
        }
        if (length != 36) {
            StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
            sb.append(strO.length() <= 64 ? strO : strO.substring(0, 64).concat("..."));
            sb.append("\" of length ");
            sb.append(strO.length());
            throw new IllegalArgumentException(sb.toString());
        }
        long j7 = 0;
        while (i2 < 8) {
            long j8 = j7 << 4;
            char cCharAt3 = strO.charAt(i2);
            if ((cCharAt3 >>> '\b') == 0) {
                long j9 = vi4.b[cCharAt3];
                if (j9 >= 0) {
                    j7 = j8 | j9;
                    i2++;
                }
            }
            n39.L(i2, strO, "a hexadecimal digit");
            throw null;
        }
        if (strO.charAt(8) != '-') {
            n39.L(8, strO, "'-' (hyphen)");
            throw null;
        }
        long j10 = 0;
        for (int i4 = 9; i4 < 13; i4++) {
            long j11 = j10 << 4;
            char cCharAt4 = strO.charAt(i4);
            if ((cCharAt4 >>> '\b') == 0) {
                long j12 = vi4.b[cCharAt4];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                }
            }
            n39.L(i4, strO, "a hexadecimal digit");
            throw null;
        }
        if (strO.charAt(13) != '-') {
            n39.L(13, strO, "'-' (hyphen)");
            throw null;
        }
        long j13 = 0;
        for (int i5 = 14; i5 < 18; i5++) {
            long j14 = j13 << 4;
            char cCharAt5 = strO.charAt(i5);
            if ((cCharAt5 >>> '\b') == 0) {
                long j15 = vi4.b[cCharAt5];
                if (j15 >= 0) {
                    j13 = j14 | j15;
                }
            }
            n39.L(i5, strO, "a hexadecimal digit");
            throw null;
        }
        if (strO.charAt(18) != '-') {
            n39.L(18, strO, "'-' (hyphen)");
            throw null;
        }
        long j16 = 0;
        for (int i6 = 19; i6 < 23; i6++) {
            long j17 = j16 << 4;
            char cCharAt6 = strO.charAt(i6);
            if ((cCharAt6 >>> '\b') == 0) {
                long j18 = vi4.b[cCharAt6];
                if (j18 >= 0) {
                    j16 = j17 | j18;
                }
            }
            n39.L(i6, strO, "a hexadecimal digit");
            throw null;
        }
        if (strO.charAt(23) != '-') {
            n39.L(23, strO, "'-' (hyphen)");
            throw null;
        }
        long j19 = 0;
        for (int i7 = 24; i7 < 36; i7++) {
            long j20 = j19 << 4;
            char cCharAt7 = strO.charAt(i7);
            if ((cCharAt7 >>> '\b') == 0) {
                long j21 = vi4.b[cCharAt7];
                if (j21 >= 0) {
                    j19 = j20 | j21;
                }
            }
            n39.L(i7, strO, "a hexadecimal digit");
            throw null;
        }
        Uuid.Companion.getClass();
        return xya.a((j7 << 32) | (j10 << 16) | j13, (j16 << 48) | j19);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Uuid uuid = (Uuid) obj;
        uuid.getClass();
        encoder.t(uuid.toString());
    }
}
