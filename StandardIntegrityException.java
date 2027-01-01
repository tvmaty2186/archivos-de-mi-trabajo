package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.c1c;
import defpackage.dv9;
import defpackage.zg0;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class StandardIntegrityException extends ApiException {
    private final Throwable a;

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Illegal instructions before constructor call */
    public StandardIntegrityException(int i2, Throwable th) {
        String strK;
        Locale locale = Locale.ROOT;
        HashMap map = c1c.a;
        Integer numValueOf = Integer.valueOf(i2);
        if (map.containsKey(numValueOf)) {
            HashMap map2 = c1c.b;
            if (map2.containsKey(numValueOf)) {
                strK = dv9.k((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#", (String) map2.get(numValueOf), ")");
            } else {
                strK = "";
            }
        } else {
            strK = "";
        }
        super(new Status(i2, "Standard Integrity API error (" + i2 + "): " + strK + "."));
        if (i2 != 0) {
            this.a = th;
        } else {
            zg0.p("ErrorCode should not be 0.");
            throw null;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
