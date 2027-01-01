package com.google.android.gms.internal.ads;

import defpackage.ij6;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzigf extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzigf(long j, long j2, int i2, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbR = ij6.r(j, "Pos: ", ", limit: ");
        sbR.append(j2);
        sbR.append(", len: ");
        sbR.append(i2);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbR.toString()), th);
    }

    public zzigf() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzigf(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
