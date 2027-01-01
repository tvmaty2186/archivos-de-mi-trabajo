package io.adjoe.protection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AdjoeProtectionException extends Exception {
    public AdjoeProtectionException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "AdjoeProtection: " + super.getMessage();
    }

    public AdjoeProtectionException(String str, Throwable th) {
        super(str, th);
    }
}
