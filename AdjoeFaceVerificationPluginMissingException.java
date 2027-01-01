package io.adjoe.protection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AdjoeFaceVerificationPluginMissingException extends AdjoeProtectionException {
    public AdjoeFaceVerificationPluginMissingException() {
        super("To use the face verification, you must add the dependency 'io.adjoe:adjoe-sdk-android-face-verification:1.1.0'");
    }
}
