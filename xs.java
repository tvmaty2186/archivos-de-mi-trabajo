package defpackage;

import android.os.Process;
import com.vungle.ads.internal.session.b;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class xs implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ File b;

    public /* synthetic */ xs(File file, int i2) {
        this.a = i2;
        this.b = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final File file = this.b;
        switch (i2) {
            case 0:
                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: ys
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(1);
                                fileOutputStream.getFD().sync();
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
                        } catch (Throwable unused) {
                        }
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, th);
                            return;
                        }
                        Process.killProcess(Process.myPid());
                        System.exit(10);
                        my5.h("System.exit returned normally, while it was supposed to halt JVM.");
                    }
                });
                break;
            default:
                b.b(file);
                break;
        }
    }
}
