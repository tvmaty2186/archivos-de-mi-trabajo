package com.crazymaple.eventtracking;

import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/crazymaple/eventtracking/UploadResult;", "", "", "a", "Z", "isSuccessful", "()Z", "", "b", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", ErrorResponseData.JSON_ERROR_MESSAGE, "", "c", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "cause", "Companion", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UploadResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isSuccessful;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String errorMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Throwable cause;

    public UploadResult(boolean z, String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this.isSuccessful = z;
        this.errorMessage = str;
        this.cause = th;
    }

    @NotNull
    public static final UploadResult failure(@NotNull String str) {
        return INSTANCE.failure(str);
    }

    @NotNull
    public static final UploadResult success() {
        return INSTANCE.success();
    }

    @Nullable
    public final Throwable getCause() {
        return this.cause;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: isSuccessful, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    @NotNull
    public static final UploadResult failure(@NotNull String str, @Nullable Throwable th) {
        return INSTANCE.failure(str, th);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/eventtracking/UploadResult$Companion;", "", "Lcom/crazymaple/eventtracking/UploadResult;", "success", "()Lcom/crazymaple/eventtracking/UploadResult;", "", "message", "", "cause", "failure", "(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/crazymaple/eventtracking/UploadResult;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ UploadResult failure$default(Companion companion, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            return companion.failure(str, th);
        }

        @NotNull
        public final UploadResult failure(@NotNull String message, @Nullable Throwable cause) {
            message.getClass();
            return new UploadResult(false, message, cause, null);
        }

        @NotNull
        public final UploadResult success() {
            return new UploadResult(true, null, null, null);
        }

        @NotNull
        public final UploadResult failure(@NotNull String str) {
            str.getClass();
            return failure$default(this, str, null, 2, null);
        }
    }
}
