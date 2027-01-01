package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfo implements zzfn {
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f A[RETURN] */
    @Override // com.google.android.gms.internal.fido.zzfn
    public final StackTraceElement zza(Class cls, int i2) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = cls.getName();
        int i3 = 3;
        boolean z = false;
        while (i3 < stackTrace.length) {
            if (stackTrace[i3].getClassName().equals(name)) {
                z = true;
            } else {
                if (z) {
                    if (i3 != -1) {
                        return stackTrace[i3];
                    }
                    return null;
                }
                z = false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 != -1) {
            return stackTrace[i3];
        }
        return null;
    }
}
