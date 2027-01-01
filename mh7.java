package defpackage;

import com.applovin.shadow.okio.Utf8;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mh7 extends gy9 {
    public static final byte[] p = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] q = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean o;

    public static boolean g(hl7 hl7Var, byte[] bArr) {
        if (hl7Var.a() < bArr.length) {
            return false;
        }
        int i2 = hl7Var.b;
        byte[] bArr2 = new byte[bArr.length];
        hl7Var.c(bArr2, 0, bArr.length);
        hl7Var.A(i2);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.gy9
    public final long c(hl7 hl7Var) {
        int i2;
        int i3;
        byte[] bArr = hl7Var.a;
        byte b = bArr[0];
        int i4 = b & 255;
        int i5 = b & 3;
        if (i5 != 0) {
            i2 = 2;
            if (i5 != 1 && i5 != 2) {
                i2 = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i2 = 1;
        }
        int i6 = i4 >> 3;
        int i7 = i6 & 3;
        if (i6 >= 16) {
            i3 = 2500 << i7;
        } else if (i6 >= 12) {
            i3 = 10000 << (i6 & 1);
        } else {
            i3 = i7 == 3 ? 60000 : 10000 << i7;
        }
        return (((long) this.f) * (((long) i2) * ((long) i3))) / 1000000;
    }

    @Override // defpackage.gy9
    public final boolean e(hl7 hl7Var, long j, ee6 ee6Var) {
        if (g(hl7Var, p)) {
            byte[] bArrCopyOf = Arrays.copyOf(hl7Var.a, hl7Var.c);
            int i2 = bArrCopyOf[9] & 255;
            ArrayList arrayListL = iw6.l(bArrCopyOf);
            if (((ox3) ee6Var.b) == null) {
                nx3 nx3Var = new nx3();
                nx3Var.k = MimeTypes.AUDIO_OPUS;
                nx3Var.x = i2;
                nx3Var.y = 48000;
                nx3Var.m = arrayListL;
                ee6Var.b = new ox3(nx3Var);
                return true;
            }
        } else {
            if (!g(hl7Var, q)) {
                jna.i((ox3) ee6Var.b);
                return false;
            }
            jna.i((ox3) ee6Var.b);
            if (!this.o) {
                this.o = true;
                hl7Var.B(8);
                Metadata metadataA = ajb.a(ImmutableList.copyOf((String[]) ajb.b(hl7Var, false, false).b));
                if (metadataA != null) {
                    nx3 nx3VarA = ((ox3) ee6Var.b).a();
                    nx3VarA.f3763i = metadataA.copyWithAppendedEntriesFrom(((ox3) ee6Var.b).j);
                    ee6Var.b = new ox3(nx3VarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // defpackage.gy9
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = false;
        }
    }
}
