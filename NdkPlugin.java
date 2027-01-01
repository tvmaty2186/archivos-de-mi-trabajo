package com.crazymaple.apm.crash.internal.engine;

import android.os.Build;
import android.os.Process;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ar;
import defpackage.dv2;
import defpackage.ky6;
import defpackage.px8;
import defpackage.qub;
import defpackage.u44;
import defpackage.y02;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0000\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0003J\u0010\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0003R(\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010&\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\fR(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010!\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/NdkPlugin;", "", "<init>", "()V", "", "enableCrashReporting", "disableCrashReporting", "", "getBinaryArch", "()Ljava/lang/String;", "", "prepareAnrUnwinder", "()J", "Ljava/io/File;", "nativeDirectory", "lastRunFile", "", "launchCrashes", "", "nativeCrash", "oom", "Lar;", "session", "start", "(Ljava/io/File;Ljava/io/File;IZZLar;)V", "Ljava/lang/OutOfMemoryError;", "error", "reportOutOfMemory", "(Ljava/lang/OutOfMemoryError;)Z", "enableNativeCapture", "()Z", "stopNativeCapture", "Lcom/crazymaple/apm/crash/internal/engine/ndk/NativeBridge;", "value", "bridge", "Lcom/crazymaple/apm/crash/internal/engine/ndk/NativeBridge;", "getBridge", "()Lcom/crazymaple/apm/crash/internal/engine/ndk/NativeBridge;", "unwindFunction", "J", "getUnwindFunction", "", "failure", "Ljava/lang/Throwable;", "getFailure", "()Ljava/lang/Throwable;", "reportDirectory", "Ljava/io/File;", "reportSuffix", "Ljava/lang/String;", "Companion", "ky6", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NdkPlugin {

    @NotNull
    public static final ky6 Companion = new ky6();

    @NotNull
    private static final AtomicBoolean attempted = new AtomicBoolean(false);

    @Nullable
    private NativeBridge bridge;

    @Nullable
    private Throwable failure;

    @Nullable
    private File reportDirectory;

    @NotNull
    private String reportSuffix = "";
    private long unwindFunction;

    private final native void disableCrashReporting();

    private final native void enableCrashReporting();

    private final native String getBinaryArch();

    private final native long prepareAnrUnwinder();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(NativeBridge nativeBridge, File file, File file2, String str, int i2) {
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        String absolutePath2 = file2.getAbsolutePath();
        absolutePath2.getClass();
        nativeBridge.install("00000000000000000000000000000000", absolutePath, absolutePath2, str, i2, false, Build.VERSION.SDK_INT, !Process.is64Bit(), 1, 50);
        return Unit.a;
    }

    private static final Unit start$lambda$1(boolean z, NdkPlugin ndkPlugin) {
        if (z) {
            ndkPlugin.enableCrashReporting();
        }
        return Unit.a;
    }

    public final boolean enableNativeCapture() {
        try {
            if (this.bridge == null) {
                return false;
            }
            enableCrashReporting();
            return true;
        } catch (Throwable th) {
            this.failure = th;
            return false;
        }
    }

    @Nullable
    public final NativeBridge getBridge() {
        return this.bridge;
    }

    @Nullable
    public final Throwable getFailure() {
        return this.failure;
    }

    public final long getUnwindFunction() {
        return this.unwindFunction;
    }

    public final boolean reportOutOfMemory(@NotNull OutOfMemoryError error) {
        File file;
        error.getClass();
        NativeBridge nativeBridge = this.bridge;
        if (nativeBridge == null || (file = this.reportDirectory) == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            nativeBridge.reportOutOfMemory(error);
            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
            ky6 ky6Var = Companion;
            String str = this.reportSuffix;
            ky6Var.getClass();
            str.getClass();
            if (!ky6.a(file, str, jCurrentTimeMillis) && !ky6.a(file, str, jCurrentTimeMillis2)) {
                long jMin = Math.min(jCurrentTimeMillis, jCurrentTimeMillis2);
                long jMax = Math.max(jCurrentTimeMillis, jCurrentTimeMillis2);
                if (jMax - jMin > 1) {
                    do {
                        jMin++;
                        if (jMin < jMax) {
                        }
                    } while (!ky6.a(file, str, jMin));
                    return true;
                }
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void start(@NotNull File nativeDirectory, @NotNull File lastRunFile, int launchCrashes, boolean nativeCrash, boolean oom, @NotNull ar session) {
        nativeDirectory.getClass();
        lastRunFile.getClass();
        session.getClass();
        if (attempted.compareAndSet(false, true)) {
            try {
                System.loadLibrary("apm-ndk");
                if (!nativeCrash && !oom) {
                    this.unwindFunction = prepareAnrUnwinder();
                    return;
                }
                Companion.getClass();
                ky6.b(nativeDirectory, lastRunFile);
                if (!nativeDirectory.mkdirs() && !nativeDirectory.isDirectory()) {
                    throw new IllegalStateException("Check failed.");
                }
                File parentFile = lastRunFile.getParentFile();
                parentFile.getClass();
                if (!parentFile.mkdirs()) {
                    File parentFile2 = lastRunFile.getParentFile();
                    parentFile2.getClass();
                    if (!parentFile2.isDirectory()) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                NativeInterface.INSTANCE.setBinaryArch(getBinaryArch());
                NativeBridge nativeBridge = new NativeBridge();
                String string = UUID.randomUUID().toString();
                string.getClass();
                dv2 dv2Var = new dv2(nativeBridge, nativeDirectory, lastRunFile, string, launchCrashes);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(nativeBridge);
                String str = session.a;
                String str2 = session.b;
                if (StringsKt.V(str) || StringsKt.V(str2)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                dv2Var.invoke();
                anonymousClass2.invoke((Object) "cms_apm", (Object) MBridgeConstans.APP_ID, (Object) str);
                anonymousClass2.invoke((Object) "cms_apm", (Object) "launch_id", (Object) str2);
                start$lambda$1(nativeCrash, this);
                this.bridge = nativeBridge;
                this.reportDirectory = nativeDirectory;
                this.reportSuffix = "_00000000000000000000000000000000_c_".concat(string);
                this.unwindFunction = nativeBridge.getSignalUnwindStackFunction();
            } catch (Throwable th) {
                this.failure = th;
            }
        }
    }

    public final void stopNativeCapture() {
        Object objH;
        if (this.bridge != null) {
            try {
                px8 px8Var = Result.Companion;
                disableCrashReporting();
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                this.failure = thM809exceptionOrNullimpl;
            }
        }
    }

    /* JADX INFO: renamed from: com.crazymaple.apm.crash.internal.engine.NdkPlugin$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements u44 {
        public AnonymousClass2(Object obj) {
            super(3, obj, NativeBridge.class, "addMetadataString", "addMetadataString(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (String) obj3);
            return Unit.a;
        }

        public final void invoke(String str, String str2, String str3) {
            qub.D(str, str2, str3);
            ((NativeBridge) this.receiver).addMetadataString(str, str2, str3);
        }
    }
}
