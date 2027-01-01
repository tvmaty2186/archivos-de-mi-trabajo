package com.crazymaple.im.client;

import com.crazymaple.im.config.CmImConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/crazymaple/im/client/ClientLogger;", "", "Lcom/crazymaple/im/client/ClientLogger$Logger;", "logger", "", "setLogger", "(Lcom/crazymaple/im/client/ClientLogger$Logger;)V", "", "tag", "message", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)V", "defaultLoggerForTest$module_im_release", "()Lcom/crazymaple/im/client/ClientLogger$Logger;", "defaultLoggerForTest", "setDefaultLoggerForTest$module_im_release", "setDefaultLoggerForTest", "Logger", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClientLogger {
    public static volatile Logger a;

    @NotNull
    public static final ClientLogger INSTANCE = new ClientLogger();
    public static volatile Logger b = new zg0(21);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/im/client/ClientLogger$Logger;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "tag", "", "message", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Logger {
        void d(@NotNull String tag, @NotNull String message);
    }

    public static final void d(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
        if (Intrinsics.b(CmImConfig.getEnvironment(), "release")) {
            return;
        }
        Logger logger = a;
        if (logger == null) {
            logger = b;
        }
        logger.d(tag, message);
    }

    public static final void setLogger(@Nullable Logger logger) {
        a = logger;
    }

    @NotNull
    public final Logger defaultLoggerForTest$module_im_release() {
        return b;
    }

    public final void setDefaultLoggerForTest$module_im_release(@NotNull Logger logger) {
        logger.getClass();
        b = logger;
    }
}
