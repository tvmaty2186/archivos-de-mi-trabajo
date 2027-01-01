package com.getkeepsafe.relinker;

import defpackage.dv9;
import defpackage.js1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MissingLibraryException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public MissingLibraryException(String str, String[] strArr, String[] strArr2) {
        StringBuilder sbO = js1.o("Could not find '", str, "'. Looked for: ");
        sbO.append(Arrays.toString(strArr));
        sbO.append(", but only found: ");
        super(dv9.l(sbO, Arrays.toString(strArr2), "."));
    }
}
