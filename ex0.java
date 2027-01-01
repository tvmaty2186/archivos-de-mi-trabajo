package defpackage;

import android.text.TextUtils;
import com.crazymaple.common.base.AppConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ex0 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final ExecutorService e;

    static {
        String str = AppConfig.INSTANCE.getApplication().getCacheDir().getPath() + "/data/";
        a = str;
        b = do3.i(str, "hall_list_dataV2.text");
        c = do3.i(str, "hall_list_dataV4.text");
        d = do3.i(str, "store_info.text");
        e = Executors.newSingleThreadExecutor();
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            try {
                if (!file.isDirectory()) {
                    file.delete();
                    return;
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        a(file2.getAbsolutePath());
                    } else {
                        file2.delete();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean b(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = do3.i(str, str2);
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zB = true;
        for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
            if (fileArrListFiles[i2].isFile()) {
                zB = c(fileArrListFiles[i2].getAbsolutePath());
                if (!zB) {
                    break;
                }
            } else {
                zB = b(fileArrListFiles[i2].getAbsolutePath());
                if (!zB) {
                    break;
                }
            }
        }
        if (zB) {
            return file.delete();
        }
        return false;
    }

    public static boolean c(String str) {
        File file = new File(str);
        if (file.isFile() && file.exists()) {
            return file.delete();
        }
        return false;
    }

    public static boolean d(File file) {
        if (file.exists()) {
            return file.isFile() ? c(file.getAbsolutePath()) : b(file.getAbsolutePath());
        }
        return false;
    }

    public static String e(String str) {
        File file = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "notice");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, jl5.h("resource_", str)).getAbsolutePath();
    }

    public static File f() {
        File file = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "splash_" + xxa.a.A() + "/" + r32.s());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String g(String str) {
        return new File(f(), "resource_".concat(str)).getAbsolutePath();
    }

    public static String h(String str) {
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists() && file.length() != 0) {
                try {
                    z00 z00VarS = sa2.S(file);
                    try {
                        bt0 bt0Var = new bt0();
                        try {
                            bt0Var.j(z00VarS);
                            String utf8 = bt0Var.readUtf8();
                            z00VarS.close();
                            bt0Var.k();
                            z00VarS.close();
                            return utf8;
                        } catch (Throwable th) {
                            try {
                                z00VarS.close();
                                bt0Var.k();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            z00VarS.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void i(FileOutputStream fileOutputStream, InputStream inputStream) {
        try {
            try {
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 <= 0) {
                            fileOutputStream.close();
                            inputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th4;
        }
    }

    public static void j(String str, String str2) {
        File file = new File(str);
        File file2 = new File(file.getParent());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        try {
            Logger logger = qd7.a;
            y00 y00VarR = sa2.R(file);
            try {
                hn8 hn8Var = new hn8(y00VarR);
                try {
                    hn8Var.writeUtf8(str2);
                    hn8Var.close();
                    y00VarR.close();
                } catch (Throwable th) {
                    try {
                        hn8Var.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    y00VarR.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean k(InputStream inputStream, String str) {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 <= 0) {
                            fileOutputStream.close();
                            inputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th4;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
