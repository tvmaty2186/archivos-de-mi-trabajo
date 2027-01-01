package defpackage;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cw2 implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f2575i;
    public int k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2574h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new xv2());
    public final wv2 n = new wv2(this, 0);
    public final int e = 1;
    public final int g = 1;

    public cw2(File file, long j) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static void Y(File file, File file2, boolean z) throws IOException {
        if (z) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(cw2 cw2Var, h20 h20Var, boolean z) {
        synchronized (cw2Var) {
            yv2 yv2Var = (yv2) h20Var.b;
            if (yv2Var.f != h20Var) {
                throw new IllegalStateException();
            }
            if (z && !yv2Var.e) {
                int i2 = 0;
                while (true) {
                    if (i2 >= cw2Var.g) {
                        break;
                    }
                    if (!((boolean[]) h20Var.c)[i2]) {
                        h20Var.b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                    if (!yv2Var.d[i2].exists()) {
                        h20Var.b();
                        return;
                    }
                    i2++;
                }
            }
            for (int i3 = 0; i3 < cw2Var.g; i3++) {
                File file = yv2Var.d[i3];
                if (!z) {
                    c(file);
                } else if (file.exists()) {
                    File file2 = yv2Var.c[i3];
                    file.renameTo(file2);
                    long j = yv2Var.b[i3];
                    long length = file2.length();
                    yv2Var.b[i3] = length;
                    cw2Var.f2574h = (cw2Var.f2574h - j) + length;
                }
            }
            cw2Var.k++;
            yv2Var.f = null;
            if (yv2Var.e || z) {
                yv2Var.e = true;
                cw2Var.f2575i.append((CharSequence) "CLEAN");
                cw2Var.f2575i.append(' ');
                cw2Var.f2575i.append((CharSequence) yv2Var.a);
                cw2Var.f2575i.append((CharSequence) yv2Var.a());
                cw2Var.f2575i.append('\n');
                if (z) {
                    cw2Var.l++;
                }
            } else {
                cw2Var.j.remove(yv2Var.a);
                cw2Var.f2575i.append((CharSequence) "REMOVE");
                cw2Var.f2575i.append(' ');
                cw2Var.f2575i.append((CharSequence) yv2Var.a);
                cw2Var.f2575i.append('\n');
            }
            h(cw2Var.f2575i);
            if (cw2Var.f2574h > cw2Var.f || cw2Var.k()) {
                cw2Var.m.submit(cw2Var.n);
            }
        }
    }

    public static void b(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void h(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static cw2 m(long j, File file) throws IOException {
        if (j <= 0) {
            zg0.p("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                Y(file2, file3, false);
            }
        }
        cw2 cw2Var = new cw2(file, j);
        if (cw2Var.b.exists()) {
            try {
                cw2Var.p();
                cw2Var.n();
                return cw2Var;
            } catch (IOException e) {
                PrintStream printStream = System.out;
                Objects.toString(file);
                e.getMessage();
                printStream.getClass();
                cw2Var.close();
                gya.a(cw2Var.a);
            }
        }
        file.mkdirs();
        cw2 cw2Var2 = new cw2(file, j);
        cw2Var2.s();
        return cw2Var2;
    }

    public final synchronized void U(String str) {
        try {
            if (this.f2575i == null) {
                throw new IllegalStateException("cache is closed");
            }
            yv2 yv2Var = (yv2) this.j.get(str);
            if (yv2Var != null && yv2Var.f == null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= this.g) {
                        this.k++;
                        this.f2575i.append((CharSequence) "REMOVE");
                        this.f2575i.append(' ');
                        this.f2575i.append((CharSequence) str);
                        this.f2575i.append('\n');
                        this.j.remove(str);
                        if (k()) {
                            this.m.submit(this.n);
                        }
                        return;
                    }
                    File file = yv2Var.c[i2];
                    if (file.exists() && !file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                    long j = this.f2574h;
                    long[] jArr = yv2Var.b;
                    this.f2574h = j - jArr[i2];
                    jArr[i2] = 0;
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void Z() {
        while (this.f2574h > this.f) {
            U((String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f2575i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.j.values());
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                h20 h20Var = ((yv2) obj).f;
                if (h20Var != null) {
                    h20Var.b();
                }
            }
            Z();
            b(this.f2575i);
            this.f2575i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final h20 d(String str) {
        synchronized (this) {
            try {
                if (this.f2575i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                yv2 yv2Var = (yv2) this.j.get(str);
                if (yv2Var == null) {
                    yv2Var = new yv2(this, str);
                    this.j.put(str, yv2Var);
                } else if (yv2Var.f != null) {
                    return null;
                }
                h20 h20Var = new h20(this, yv2Var);
                yv2Var.f = h20Var;
                this.f2575i.append((CharSequence) "DIRTY");
                this.f2575i.append(' ');
                this.f2575i.append((CharSequence) str);
                this.f2575i.append('\n');
                h(this.f2575i);
                return h20Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized h9c i(String str) {
        if (this.f2575i == null) {
            throw new IllegalStateException("cache is closed");
        }
        yv2 yv2Var = (yv2) this.j.get(str);
        if (yv2Var == null) {
            return null;
        }
        if (!yv2Var.e) {
            return null;
        }
        File[] fileArr = yv2Var.c;
        int length = fileArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                this.k++;
                this.f2575i.append((CharSequence) "READ");
                this.f2575i.append(' ');
                this.f2575i.append((CharSequence) str);
                this.f2575i.append('\n');
                if (k()) {
                    this.m.submit(this.n);
                }
                return new h9c(yv2Var.c, 19);
            }
            if (!fileArr[i2].exists()) {
                return null;
            }
            i2++;
        }
    }

    public final boolean k() {
        int i2 = this.k;
        return i2 >= 2000 && i2 >= this.j.size();
    }

    public final void n() throws IOException {
        c(this.c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            yv2 yv2Var = (yv2) it.next();
            h20 h20Var = yv2Var.f;
            int i2 = this.g;
            int i3 = 0;
            if (h20Var == null) {
                while (i3 < i2) {
                    this.f2574h += yv2Var.b[i3];
                    i3++;
                }
            } else {
                yv2Var.f = null;
                while (i3 < i2) {
                    c(yv2Var.c[i3]);
                    c(yv2Var.d[i3]);
                    i3++;
                }
                it.remove();
            }
        }
    }

    public final void p() {
        File file = this.b;
        oy9 oy9Var = new oy9(new FileInputStream(file), gya.a);
        try {
            String strD = oy9Var.d();
            String strD2 = oy9Var.d();
            String strD3 = oy9Var.d();
            String strD4 = oy9Var.d();
            String strD5 = oy9Var.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.e).equals(strD3) || !Integer.toString(this.g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    r(oy9Var.d());
                    i2++;
                } catch (EOFException unused) {
                    this.k = i2 - this.j.size();
                    if (oy9Var.e == -1) {
                        s();
                    } else {
                        this.f2575i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), gya.a));
                    }
                    try {
                        oy9Var.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                oy9Var.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void r(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            ho3.h("unexpected journal line: ".concat(str));
            return;
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i2);
        LinkedHashMap linkedHashMap = this.j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i2);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i2, iIndexOf2);
        }
        yv2 yv2Var = (yv2) linkedHashMap.get(strSubstring);
        if (yv2Var == null) {
            yv2Var = new yv2(this, strSubstring);
            linkedHashMap.put(strSubstring, yv2Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                yv2Var.f = new h20(this, yv2Var);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                ho3.h("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        yv2Var.e = true;
        yv2Var.f = null;
        if (strArrSplit.length != yv2Var.g.g) {
            ed6.e(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            try {
                yv2Var.b[i3] = Long.parseLong(strArrSplit[i3]);
            } catch (NumberFormatException unused) {
                ed6.e(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    public final synchronized void s() {
        try {
            BufferedWriter bufferedWriter = this.f2575i;
            if (bufferedWriter != null) {
                b(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), gya.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (yv2 yv2Var : this.j.values()) {
                    if (yv2Var.f != null) {
                        bufferedWriter2.write("DIRTY " + yv2Var.a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + yv2Var.a + yv2Var.a() + '\n');
                    }
                }
                b(bufferedWriter2);
                if (this.b.exists()) {
                    Y(this.b, this.d, true);
                }
                Y(this.c, this.b, false);
                this.d.delete();
                this.f2575i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), gya.a));
            } catch (Throwable th) {
                b(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
