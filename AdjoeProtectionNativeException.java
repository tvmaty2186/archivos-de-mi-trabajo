package io.adjoe.protection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AdjoeProtectionNativeException extends AdjoeProtectionException {
    public AdjoeProtectionNativeException(Throwable th) {
        super("Init error", th);
    }

    @Override // io.adjoe.protection.AdjoeProtectionException, java.lang.Throwable
    public String getMessage() {
        return "AdjoeProtectionNative: " + super.getMessage();
    }
}
