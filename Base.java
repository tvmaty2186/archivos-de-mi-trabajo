package com.tiktok.open.sdk.core.model;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.tiktok.open.sdk.core.constants.Keys;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/tiktok/open/sdk/core/model/Base;", "", "()V", "Request", "Response", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Base {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tiktok/open/sdk/core/model/Base$Request;", "Landroid/os/Parcelable;", "()V", "type", "", "getType", "()I", "toBundle", "Landroid/os/Bundle;", "sdkName", "", "sdkVersion", "validate", "", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Request implements Parcelable {
        public abstract int getType();

        @NotNull
        public abstract Bundle toBundle();

        @NotNull
        public final Bundle toBundle(@NotNull String sdkName, @NotNull String sdkVersion) {
            sdkName.getClass();
            sdkVersion.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt(Keys.Base.TYPE, getType());
            bundle.putString(Keys.Base.CALLER_BASE_OPEN_SDK_NAME, sdkName);
            bundle.putString(Keys.Base.CALLER_BASE_OPEN_SDK_VERSION, sdkVersion);
            return bundle;
        }

        public abstract boolean validate();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/tiktok/open/sdk/core/model/Base$Response;", "", "()V", ErrorResponseData.JSON_ERROR_CODE, "", "getErrorCode", "()I", "errorMsg", "", "getErrorMsg", "()Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_EXTRAS, "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "isSuccess", "", "()Z", "type", "getType", "toBundle", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Response {
        public abstract int getErrorCode();

        @Nullable
        public abstract String getErrorMsg();

        @Nullable
        public abstract Bundle getExtras();

        public abstract int getType();

        public final boolean isSuccess() {
            return getErrorCode() == 0;
        }

        @NotNull
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(Keys.Base.TYPE, getType());
            bundle.putInt(Keys.Base.ERROR_CODE, getErrorCode());
            String errorMsg = getErrorMsg();
            if (errorMsg != null) {
                bundle.putString(Keys.Base.ERROR_MSG, errorMsg);
            }
            bundle.putBundle(Keys.Base.EXTRA, getExtras());
            return bundle;
        }
    }
}
