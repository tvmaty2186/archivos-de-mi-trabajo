package com.aliyun.aio_stat;

import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private float a;
    private int b;

    /* JADX INFO: renamed from: com.aliyun.aio_stat.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class RunnableC0009a implements Runnable {
        public RunnableC0009a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            a.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c implements f {
        int a = -1;

        public c() {
        }

        @Override // com.aliyun.aio_stat.a.f
        public void a(String str) {
            LinkedList linkedListB;
            if (!str.contains(Process.myPid() + "") || (linkedListB = a.b(str.split(" "))) == null) {
                return;
            }
            if (this.a < 0) {
                for (int i2 = 0; i2 < linkedListB.size(); i2++) {
                    if (((String) linkedListB.get(i2)).contains("%")) {
                        this.a = i2;
                        break;
                    }
                }
            }
            int i3 = this.a;
            if (i3 >= 0) {
                String strSubstring = (String) linkedListB.get(i3);
                if (strSubstring.contains("%")) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf("%"));
                }
                try {
                    a.this.a = Float.parseFloat(strSubstring);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class d implements f {
        public d() {
        }

        @Override // com.aliyun.aio_stat.a.f
        public void a(String str) {
            try {
                float f = Float.parseFloat(str);
                if (a.this.b <= 0) {
                    a.this.b = a.a();
                }
                a aVar = a.this;
                aVar.a = (f * 1.0f) / aVar.b;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class e {
        private static a a = new a(null);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface f {
        void a(String str);
    }

    private a() {
        this.b = 0;
        new Thread(new RunnableC0009a()).start();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0046 A[Catch: all -> 0x004e, TryCatch #8 {all -> 0x004e, blocks: (B:27:0x0041, B:29:0x0046, B:31:0x004b), top: B:47:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x004b A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #8 {all -> 0x004e, blocks: (B:27:0x0041, B:29:0x0046, B:31:0x004b), top: B:47:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0053 A[Catch: all -> 0x0060, TRY_ENTER, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0025, B:36:0x0053, B:38:0x0058, B:40:0x005d), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0058 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0025, B:36:0x0053, B:38:0x0058, B:40:0x005d), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x005d A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:13:0x0025, B:36:0x0053, B:38:0x0058, B:40:0x005d), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    private void a(String str, f fVar) throws Throwable {
        Throwable th;
        Process processExec;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec(str);
                try {
                    InputStreamReader inputStreamReader2 = new InputStreamReader(processExec.getInputStream());
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader2);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    inputStreamReader2.close();
                                    bufferedReader.close();
                                    processExec.destroy();
                                    return;
                                } else if (fVar != null) {
                                    fVar.a(line);
                                }
                            } catch (Exception unused) {
                                inputStreamReader = inputStreamReader2;
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (processExec != null) {
                                    processExec.destroy();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamReader = inputStreamReader2;
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (processExec != null) {
                                            processExec.destroy();
                                        }
                                    } catch (Throwable unused2) {
                                        throw th;
                                    }
                                } else {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (processExec != null) {
                                        processExec.destroy();
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Exception unused3) {
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Exception unused4) {
                    bufferedReader = null;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (processExec != null) {
                            processExec.destroy();
                        }
                    } else {
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (processExec != null) {
                            processExec.destroy();
                        }
                    }
                    throw th;
                }
            } catch (Throwable unused5) {
            }
        } catch (Exception unused6) {
            processExec = null;
        } catch (Throwable th5) {
            th = th5;
            processExec = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LinkedList<String> b(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        LinkedList<String> linkedList = new LinkedList<>();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!strArr[i2].trim().equals("")) {
                linkedList.add(strArr[i2]);
            }
        }
        return linkedList;
    }

    private void c() throws Throwable {
        a("top", new c());
    }

    public static a d() {
        return e.a;
    }

    public float e() {
        return this.a;
    }

    public void f() throws Throwable {
        if (Build.VERSION.SDK_INT > 25) {
            b();
        } else {
            c();
        }
    }

    public /* synthetic */ a(RunnableC0009a runnableC0009a) {
        this();
    }

    private void b() throws Throwable {
        a("top -p " + Process.myPid() + " -o %CPU", new d());
    }

    public static int a() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new b()).length;
        } catch (Exception unused) {
            return 1;
        }
    }
}
