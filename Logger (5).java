package com.cms.ad.sdk.api;

import android.util.Log;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/api/Logger;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Logger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "CmsAdSdk";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0086\bø\u0001\u0000J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0086\bø\u0001\u0000J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0086\bø\u0001\u0000J\"\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0086\bø\u0001\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/cms/ad/sdk/api/Logger$Companion;", "", "<init>", "()V", "TAG", "", "i", "", "tag", "message", "Lkotlin/Function0;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "v", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void d(@NotNull String tag, @NotNull Function0<String> message) {
            tag.getClass();
            message.getClass();
            if (AdSdkCoreKt.getDebugLog()) {
                Thread.currentThread().getName();
            }
        }

        public final void e(@NotNull String tag, @NotNull Function0<String> message) {
            tag.getClass();
            message.getClass();
            if (AdSdkCoreKt.getDebugLog()) {
                Log.e(jl5.h("CmsAdSdk_", tag), " thread: " + Thread.currentThread().getName() + ' ' + ((String) message.invoke()));
            }
        }

        public final void i(@NotNull String tag, @NotNull Function0<String> message) {
            tag.getClass();
            message.getClass();
            if (AdSdkCoreKt.getDebugLog()) {
                Log.i(jl5.h("CmsAdSdk_", tag), " thread: " + Thread.currentThread().getName() + ' ' + ((String) message.invoke()));
            }
        }

        public final void v(@NotNull String tag, @NotNull Function0<String> message) {
            tag.getClass();
            message.getClass();
            if (AdSdkCoreKt.getDebugLog()) {
                Thread.currentThread().getName();
            }
        }

        private Companion() {
        }
    }
}
