package io.bidmachine;

import android.content.Context;
import defpackage.ij6;
import defpackage.l8c;
import defpackage.ofa;
import defpackage.qub;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0002\u001a\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e*\u00020\fH\u0002¢\u0006\u0002\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0011*\u00020\u0001H\u0002\u001a\u0014\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0002\u001a\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0014H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"CRASH_DEFAULT_EXTENDED_MESSAGE", "", "CRASH_DEFAULT_MESSAGE", "CRASH_DIR_NAME", "CRASH_FILE_KEY_EXTENDED_MESSAGE", "CRASH_FILE_KEY_FINISH_MS", "CRASH_FILE_KEY_MESSAGE", "CRASH_FILE_KEY_START_MS", "CRASH_FILE_PARAMETER_DELIMITER", "", "crashDir", "Ljava/io/File;", "Landroid/content/Context;", "crashFiles", "", "(Landroid/content/Context;)[Ljava/io/File;", "parseCrash", "", "saveCrashToFile", "", "", "applicationContext", "toErrorMessage", "bidmachine-android-sdk_ba_3_8_0"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CrashTrackerKt {

    @NotNull
    private static final String CRASH_DEFAULT_EXTENDED_MESSAGE = "Unknown";

    @NotNull
    private static final String CRASH_DEFAULT_MESSAGE = "Exception";

    @NotNull
    private static final String CRASH_DIR_NAME = "bidmachine/crashes";

    @NotNull
    private static final String CRASH_FILE_KEY_EXTENDED_MESSAGE = "extendedMessage";

    @NotNull
    private static final String CRASH_FILE_KEY_FINISH_MS = "finishMs";

    @NotNull
    private static final String CRASH_FILE_KEY_MESSAGE = "message";

    @NotNull
    private static final String CRASH_FILE_KEY_START_MS = "startMs";
    private static final char CRASH_FILE_PARAMETER_DELIMITER = '=';

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pair invoke(String str) {
            str.getClass();
            int iS = StringsKt.S(str, CrashTrackerKt.CRASH_FILE_PARAMETER_DELIMITER, 0, 6);
            if (iS < 0) {
                return null;
            }
            return new Pair(str.substring(0, iS), str.substring(iS + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File crashDir(Context context) {
        return new File(context.getFilesDir(), CRASH_DIR_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File[] crashFiles(Context context) {
        File[] fileArrListFiles = crashDir(context).listFiles();
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> parseCrash(String str) {
        return kotlin.collections.b.q(kotlin.sequences.a.k(StringsKt.Y(str), a.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    public static final void saveCrashToFile(Throwable th, Context context) throws IOException {
        String str;
        String errorMessage;
        File file = new File(context.getFilesDir(), CRASH_DIR_NAME);
        if (!ofa.k(file) && !file.mkdirs()) {
            file = null;
        }
        if (file == null) {
            return;
        }
        long sessionStartTime = SessionManager.get().getSessionStartTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String errorMessage2 = toErrorMessage(th);
        if (errorMessage2 == null) {
            errorMessage2 = CRASH_DEFAULT_MESSAGE;
        } else {
            if (StringsKt.V(errorMessage2)) {
                errorMessage2 = null;
            }
            if (errorMessage2 == null) {
                errorMessage2 = CRASH_DEFAULT_MESSAGE;
            }
        }
        Throwable cause = th.getCause();
        if (cause == null || (errorMessage = toErrorMessage(cause)) == null) {
            str = CRASH_DEFAULT_EXTENDED_MESSAGE;
        } else {
            str = StringsKt.V(errorMessage) ? null : errorMessage;
            if (str == null) {
                str = CRASH_DEFAULT_EXTENDED_MESSAGE;
            }
        }
        StringBuilder sbR = ij6.r(sessionStartTime, "startMs=", "\nfinishMs=");
        qub.w(sbR, jCurrentTimeMillis, "\nmessage=", errorMessage2);
        sbR.append("\nextendedMessage=");
        sbR.append(str);
        sbR.append('\n');
        String string = sbR.toString();
        FileOutputStream fileOutputStream = new FileOutputStream(new File(file, ij6.l(jCurrentTimeMillis, "crash_", ".txt")));
        try {
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStream.write(bytes);
            Unit unit = Unit.a;
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                l8c.b(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    private static final String toErrorMessage(Throwable th) {
        if (th == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(th.getClass().getName());
            String message = th.getMessage();
            if (message != null && message.length() != 0) {
                sb.append(": ");
                sb.append(th.getMessage());
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
