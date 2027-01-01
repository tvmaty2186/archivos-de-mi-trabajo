package com.newleaf.app.android.victor.apm.inter.achieve;

import android.app.ActivityManager;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Keep;
import defpackage.bzb;
import defpackage.czb;
import defpackage.e1c;
import defpackage.gzb;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J%\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/apm/inter/achieve/AnrMonitor;", "Le1c;", "Lczb;", "<init>", "()V", "", "checkCurrentProcessInAnr", "()Z", "", "anrFileDir", "", "registerAnrMonitorNative", "(Ljava/lang/String;)J", "nativePtr", "", "unregisterAnrMonitorNative", "(J)V", "Lgzb;", "apm", "onInit", "(Lgzb;)V", "onStart", "onStop", "time", "isSigFromMe", "anrTraceFile", "onAnr", "(JZLjava/lang/String;)V", "J", "isSupport", "Companion", "d/a", "apm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnrMonitor extends e1c {

    @NotNull
    public static final bzb Companion = new bzb();

    @NotNull
    public static final String TAG = "AnrMonitor";
    private long nativePtr;

    private final boolean checkCurrentProcessInAnr() {
        Object systemService = getApplication().getSystemService("activity");
        systemService.getClass();
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = ((ActivityManager) systemService).getProcessesInErrorState();
        if (processesInErrorState == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
            if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.uid == iMyUid && processErrorStateInfo.condition == 2) {
                return true;
            }
        }
        return false;
    }

    private static final void onStart$lambda$0(AnrMonitor anrMonitor, File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        canonicalPath.getClass();
        long jRegisterAnrMonitorNative = anrMonitor.registerAnrMonitorNative(canonicalPath);
        if (jRegisterAnrMonitorNative != 0) {
            anrMonitor.nativePtr = jRegisterAnrMonitorNative;
        } else {
            Log.e(TAG, "Start AnrMonitor failed.", null);
        }
    }

    private static final void onStop$lambda$1(AnrMonitor anrMonitor) {
        long j = anrMonitor.nativePtr;
        if (j == 0) {
            Log.e(TAG, "Stop AnrMonitor failed.", null);
        } else {
            anrMonitor.unregisterAnrMonitorNative(j);
            anrMonitor.nativePtr = 0L;
        }
    }

    private final native long registerAnrMonitorNative(String anrFileDir);

    private final native void unregisterAnrMonitorNative(long nativePtr);

    @Override // defpackage.e1c
    public boolean isSupport() {
        return getApm().get() != null;
    }

    public final void onAnr(long time, boolean isSigFromMe, @NotNull String anrTraceFile) {
        anrTraceFile.getClass();
        Log.e(TAG, "Receive SIGQUIT signal, isFromMe=" + isSigFromMe + ", anrTraceFilePath=" + anrTraceFile, null);
        if (isSigFromMe) {
            dispatchMonitorData(new czb(time, anrTraceFile, true), true);
        } else {
            dispatchMonitorData(new czb(time, anrTraceFile, false), true);
        }
    }

    public void onInit(@NotNull gzb apm) {
        throw null;
    }

    public void onStart(@NotNull gzb apm) {
        throw null;
    }

    public void onStop(@NotNull gzb apm) {
        throw null;
    }
}
