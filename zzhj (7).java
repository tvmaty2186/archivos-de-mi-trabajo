package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhj extends IOException {
    public zzhj(String str, Throwable th) {
        super("Error in decoding CborValue from bytes", th);
    }

    public zzhj(String str) {
        super(str);
    }
}
