package com.newleaf.app.android.victor.apm.inter.achieve;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import defpackage.e1c;
import defpackage.f1c;
import defpackage.gzb;
import defpackage.j2c;
import defpackage.l8c;
import defpackage.qub;
import defpackage.v10;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.text.Charsets;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\fH\u0096 ¢\u0006\u0004\b\u0015\u0010\u0004JU\u0010 \u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010$\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/apm/inter/achieve/NativeCrashMonitor;", "Le1c;", "Lf1c;", "<init>", "()V", "", "crashFileDir", "fingerprint", "", "registerNativeCrashMonitorNative", "(Ljava/lang/String;Ljava/lang/String;)J", "nativePtr", "", "unregisterNativeCrashMonitorNative", "(J)V", "Lgzb;", "apm", "onInit", "(Lgzb;)V", "onStart", "onStop", "testNativeCrash", "", "sig", "sigCode", "crashPid", "crashTid", "crashUid", "startTime", "crashTime", "crashTraceFilePath", "writeTraceFileResult", "onNativeCrash", "(IIIIIJJLjava/lang/String;I)V", "J", "", "isSupport", "()Z", "Companion", "d/c", "apm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeCrashMonitor extends e1c {

    @NotNull
    public static final j2c Companion = new j2c();

    @NotNull
    private static final String TAG = "NativeCrashMonitor";
    private long nativePtr;

    private static final void onStart$lambda$0(NativeCrashMonitor nativeCrashMonitor, File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        canonicalPath.getClass();
        String str = Build.FINGERPRINT;
        str.getClass();
        long jRegisterNativeCrashMonitorNative = nativeCrashMonitor.registerNativeCrashMonitorNative(canonicalPath, str);
        if (jRegisterNativeCrashMonitorNative != 0) {
            nativeCrashMonitor.nativePtr = jRegisterNativeCrashMonitorNative;
        } else {
            Log.e(TAG, "Start NativeCrashMonitor failed.", null);
        }
    }

    private static final void onStop$lambda$1(NativeCrashMonitor nativeCrashMonitor) {
        long j = nativeCrashMonitor.nativePtr;
        if (j == 0) {
            Log.e(TAG, "Stop NativeCrashMonitor failed.", null);
        } else {
            nativeCrashMonitor.unregisterNativeCrashMonitorNative(j);
            nativeCrashMonitor.nativePtr = 0L;
        }
    }

    private final native long registerNativeCrashMonitorNative(String crashFileDir, String fingerprint);

    private final native void unregisterNativeCrashMonitorNative(long nativePtr);

    @Override // defpackage.e1c
    public boolean isSupport() {
        return getApm().get() != null;
    }

    public void onInit(@NotNull gzb apm) {
        throw null;
    }

    public final void onNativeCrash(int sig, int sigCode, int crashPid, int crashTid, int crashUid, long startTime, long crashTime, @NotNull String crashTraceFilePath, int writeTraceFileResult) {
        String string;
        crashTraceFilePath.getClass();
        StringBuilder sb = new StringBuilder("NativeCrash: Sig=");
        sb.append(sig);
        sb.append(", SigCode=");
        sb.append(sigCode);
        v10.p(crashPid, crashTid, ", CrashPid=", ", CrashTid=", sb);
        sb.append(", CrashUid=");
        sb.append(crashUid);
        sb.append(", ProcessUptime=");
        qub.w(sb, crashTime - startTime, "ms, CrashTraceFile=", crashTraceFilePath);
        sb.append(", WriteCrashTraceFileRet=");
        sb.append(writeTraceFileResult);
        Log.e(TAG, sb.toString(), null);
        File file = new File(crashTraceFilePath);
        if (file.exists()) {
            StringBuilder sb2 = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null || d.y(line, "---", false)) {
                            break;
                            break;
                        } else {
                            sb2.append(line);
                            sb2.append('\n');
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            l8c.b(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                Unit unit = Unit.a;
                bufferedReader.close();
            } catch (Throwable th3) {
                Log.e(TAG, "Read trace file fail: " + th3, null);
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        if (string != null) {
            Log.e(TAG, string, null);
        }
        dispatchMonitorData(new f1c(sig, sigCode, crashPid, startTime, crashTime, string, writeTraceFileResult == 0 ? crashTraceFilePath : null, crashTid, crashUid), true);
    }

    public void onStart(@NotNull gzb apm) {
        throw null;
    }

    public void onStop(@NotNull gzb apm) {
        throw null;
    }

    public native void testNativeCrash();
}
