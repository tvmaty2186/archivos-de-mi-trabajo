package com.aliyun.utils;

import android.os.Build;
import android.os.Process;
import com.cicada.player.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static String a = "c";
    private int b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.f();
            } catch (Throwable th) {
                Logger.e(c.a, "Unexpected error in CpuProcessTracker thread. Error: " + th.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    /* JADX INFO: renamed from: com.aliyun.utils.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0013c implements e {
        int a = -1;

        public C0013c() {
        }

        @Override // com.aliyun.utils.c.e
        public void a(String str) {
            LinkedList linkedListB;
            if (!str.contains(Process.myPid() + "") || (linkedListB = c.b(str.split(" "))) == null) {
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
            if (i3 < 0) {
                Logger.v(c.a, "getCpuUsageBefore26 unknow ");
                return;
            }
            String strSubstring = (String) linkedListB.get(i3);
            if (strSubstring.contains("%")) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf("%"));
            }
            try {
                c.this.b = (int) Float.parseFloat(strSubstring);
                Logger.v(c.a, "getCpuUsageBefore26 mMyPidPercent update " + c.this.b);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class d implements e {
        public d() {
        }

        @Override // com.aliyun.utils.c.e
        public void a(String str) {
            try {
                c.this.b = (int) (Float.parseFloat(str) / c.b());
                Logger.v(c.a, "getCpuUsageAfter25 mMyPidPercent update " + c.this.b);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface e {
        void a(String str);
    }

    public c() {
        new Thread(new a()).start();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0060 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x005b A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    private void a(String str, e eVar) {
        Process processExec;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader = null;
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
                                try {
                                    break;
                                } catch (Throwable unused) {
                                }
                            } else if (eVar != null) {
                                eVar.a(line);
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader = inputStreamReader2;
                            try {
                                Logger.e(a, "runtimeExec failed for command: \"" + str + "\". Error: " + th.getMessage());
                            } finally {
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (processExec != null) {
                                    try {
                                        processExec.destroy();
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                    }
                    inputStreamReader2.close();
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused5) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                Logger.e(a, "runtimeExec failed for command: \"" + str + "\". Error: " + th.getMessage());
            }
        } catch (Throwable th4) {
            th = th4;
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

    private void c() {
        a("top -p " + Process.myPid() + " -o %CPU", new d());
    }

    private void d() {
        a("top", new C0013c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (Build.VERSION.SDK_INT > 25) {
            c();
        } else {
            d();
        }
    }

    public int e() {
        Logger.d(a, "getMyPicCpuPercent = " + this.b);
        return this.b;
    }

    public static int b() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new b()).length;
        } catch (Exception unused) {
            return 1;
        }
    }
}
