package com.bytedance.sdk.openadsdk.uh;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static boolean ycx = true;
    private static final AtomicBoolean zb = new AtomicBoolean(false);

    public static void ycx(Context context) {
        if (context != null && ycx && zb.compareAndSet(false, true)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    if (thx.ycx(context)) {
                        if (lud.ycx("webview_defend", false)) {
                            zb(context);
                            return;
                        }
                        return;
                    }
                    String strZb = thx.zb(context);
                    try {
                        if (TextUtils.isEmpty(strZb)) {
                            strZb = context.getPackageName() + Process.myPid();
                        }
                        WebView.setDataDirectorySuffix(strZb);
                        htf.ycx("TTAD.TTMultiInitHelper", "init: WebView.setDataDirectorySuffix with ".concat(String.valueOf(strZb)));
                    } catch (IllegalStateException e) {
                        sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "UuAkgQ==", 68);
                        htf.ycx("TTAD.TTMultiInitHelper", "init: ", e);
                        ycx(strZb);
                    } catch (Exception e2) {
                        sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "UuAkgQ==", 72);
                        htf.ycx("TTAD.TTMultiInitHelper", "init: ", e2);
                    }
                }
            } catch (Throwable th) {
                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "UuAkgQ==", 77);
                htf.ycx("TTAD.TTMultiInitHelper", "init: ", th);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0050: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:81), block:B:15:0x0050 */
    private static void zb(Context context) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        Exception e;
        AbstractInterruptibleChannel abstractInterruptibleChannel;
        String strZb = zb();
        File file = new File(context.getDir(TextUtils.isEmpty(strZb) ? "webview" : "webview_".concat(String.valueOf(strZb)), 0).getPath(), "webview_data.lock");
        file.getAbsolutePath();
        if (file.exists()) {
            AbstractInterruptibleChannel abstractInterruptibleChannel2 = null;
            FileLock fileLockTryLock = null;
            abstractInterruptibleChannel2 = null;
            try {
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        channel = randomAccessFile.getChannel();
                        if (channel != null) {
                            try {
                                fileLockTryLock = channel.tryLock();
                            } catch (Exception e2) {
                                e = e2;
                                sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 150);
                                ycx(file);
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th) {
                                        sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 157);
                                        th.getMessage();
                                    }
                                }
                                if (randomAccessFile == null) {
                                    return;
                                }
                            }
                        }
                        if (fileLockTryLock != null) {
                            fileLockTryLock.close();
                        } else {
                            ycx(file);
                        }
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Throwable th2) {
                                sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 157);
                                th2.getMessage();
                            }
                        }
                    } catch (Exception e3) {
                        channel = null;
                        e = e3;
                    } catch (Throwable th3) {
                        th = th3;
                        if (abstractInterruptibleChannel2 != null) {
                            try {
                                abstractInterruptibleChannel2.close();
                            } catch (Throwable th4) {
                                sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 157);
                                th4.getMessage();
                            }
                        }
                        if (randomAccessFile == null) {
                            throw th;
                        }
                        try {
                            randomAccessFile.close();
                            throw th;
                        } catch (Throwable th5) {
                            sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 164);
                            th5.getMessage();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    abstractInterruptibleChannel2 = abstractInterruptibleChannel;
                }
            } catch (Exception e4) {
                channel = null;
                e = e4;
                randomAccessFile = null;
            } catch (Throwable th7) {
                th = th7;
                randomAccessFile = null;
            }
            try {
                randomAccessFile.close();
            } catch (Throwable th8) {
                sya.ycx(th8, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "WOYolgiLbMW2Q9JKqBC0KXfhLp4=", 164);
                th8.getMessage();
            }
        }
    }

    public static void ycx() {
        ycx = false;
    }

    private static void ycx(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "T/w0pgaoTcaUS/NUnhSjPFT8NKYWum/OmA==", 111);
            Log.e("TTAD.TTMultiInitHelper", "trySetDataDirectorySuffix: ", th);
        }
    }

    private static void ycx(File file) {
        ycx(file, file.exists() ? file.delete() : false);
    }

    private static void ycx(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "T/w0thG5aNOFZthehzepJF4=", 188);
            htf.sya("TTAD.TTMultiInitHelper", e.getMessage());
        }
    }

    private static String zb() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+a", "b9oAgA+oYO6OQ8N1iR2wLUk=", "T/w0sgaoRMaJRPNUniK1Ll3nNQ==", 207);
            return null;
        }
    }
}
