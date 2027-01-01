package com.facebook.soloader;

import android.os.StrictMode;
import defpackage.j2b;
import defpackage.v10;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class e extends u {
    public final File a;
    public int b;
    public final List c = Arrays.asList(new String[0]);

    public e(File file, int i2) {
        this.a = file;
        this.b = i2;
    }

    @Override // com.facebook.soloader.u
    public String b() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.u
    public int c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.b == null) {
            j2b.h("SoLoader.init() not yet called");
            return 0;
        }
        boolean zContains = this.c.contains(str);
        File file = this.a;
        if (zContains) {
            file.getCanonicalPath();
            q.e(3, "SoLoader");
            return 0;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null) {
            file.getCanonicalPath();
            q.e(2, "SoLoader");
            return 0;
        }
        String canonicalPath = file2.getCanonicalPath();
        q.e(3, "SoLoader");
        if ((i2 & 1) != 0 && (this.b & 2) != 0) {
            q.e(3, "SoLoader");
            return 2;
        }
        if ((this.b & 1) != 0) {
            h hVar = new h();
            hVar.a = file2;
            FileInputStream fileInputStream = new FileInputStream(file2);
            hVar.b = fileInputStream;
            hVar.c = fileInputStream.getChannel();
            try {
                String[] strArrA = s.a(str, hVar);
                Arrays.toString(strArrA);
                q.e(3, "SoLoader");
                for (String str2 : strArrA) {
                    if (!str2.startsWith("/") && !s.a.contains(str2)) {
                        SoLoader.h(str2, i2, threadPolicy);
                    }
                }
                hVar.close();
            } catch (Throwable th) {
                try {
                    hVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            q.e(3, "SoLoader");
        }
        try {
            SoLoader.b.o(i2, canonicalPath);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw q.a(str, e);
        }
    }

    @Override // com.facebook.soloader.u
    public String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        sb.append("[root = ");
        sb.append(name);
        sb.append(" flags = ");
        return v10.g(sb, this.b, ']');
    }
}
