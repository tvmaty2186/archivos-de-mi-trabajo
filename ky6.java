package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ky6 {
    public static final boolean a(File file, String str, long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = j * 1000;
        sb.append(j2);
        sb.append(str);
        sb.append("_startupcrash.json");
        if (new File(file, sb.toString()).length() > 0) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j2);
        sb2.append(str);
        sb2.append("_not-jvm.json");
        return new File(file, sb2.toString()).length() > 0;
    }

    public static void b(File file, File file2) {
        file.getClass();
        file2.getClass();
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = absolutePath.getBytes(charset);
        bytes.getClass();
        if (bytes.length > 140) {
            zg0.p("Native report path exceeds C buffer budget");
            return;
        }
        String absolutePath2 = file2.getAbsolutePath();
        absolutePath2.getClass();
        byte[] bytes2 = absolutePath2.getBytes(charset);
        bytes2.getClass();
        if (bytes2.length < 256) {
            return;
        }
        zg0.p("Last-run path exceeds C buffer budget");
    }
}
