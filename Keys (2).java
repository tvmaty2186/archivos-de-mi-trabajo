package com.tiktok.open.sdk.core.constants;

import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/tiktok/open/sdk/core/constants/Keys;", "", "()V", "Base", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Keys {

    @NotNull
    public static final Keys INSTANCE = new Keys();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/tiktok/open/sdk/core/constants/Keys$Base;", "", "()V", "CALLER_BASE_OPEN_SDK_NAME", "", "CALLER_BASE_OPEN_SDK_VERSION", "ERROR_CODE", "ERROR_MSG", "EXTRA", CredentialProviderBaseController.TYPE_TAG, "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Base {

        @NotNull
        public static final String CALLER_BASE_OPEN_SDK_NAME = "_aweme_params_caller_open_sdk_name";

        @NotNull
        public static final String CALLER_BASE_OPEN_SDK_VERSION = "_aweme_params_caller_open_sdk_version";

        @NotNull
        public static final String ERROR_CODE = "_bytedance_params_error_code";

        @NotNull
        public static final String ERROR_MSG = "_bytedance_params_error_msg";

        @NotNull
        public static final String EXTRA = "_bytedance_params_extra";

        @NotNull
        public static final Base INSTANCE = new Base();

        @NotNull
        public static final String TYPE = "_bytedance_params_type";

        private Base() {
        }
    }

    private Keys() {
    }
}
