package defpackage;

import android.content.Context;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.opensource.svgaplayer.SVGACache$Type;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class q29 {
    public static SVGACache$Type a = SVGACache$Type.DEFAULT;
    public static String b = "/";

    public static File a(String str) {
        str.getClass();
        return new File(e() + str + '/');
    }

    public static String b(String str) {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        charsetForName.getClass();
        byte[] bytes = str.getBytes(charsetForName);
        bytes.getClass();
        messageDigest.update(bytes);
        String strConcat = "";
        for (byte b2 : messageDigest.digest()) {
            strConcat = strConcat.concat(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
        }
        return strConcat;
    }

    public static File c(String str) {
        str.getClass();
        return new File(e() + str + ".svga");
    }

    public static void d(String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(str);
            if (!file.exists()) {
                file = null;
            }
            if (file == null || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.exists()) {
                    if (file2.isDirectory()) {
                        String absolutePath = file2.getAbsolutePath();
                        absolutePath.getClass();
                        d(absolutePath);
                    }
                    file2.delete();
                }
            }
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder("Clear svga cache path: ");
            sb.append(str);
            sb.append(" fail");
        }
    }

    public static String e() {
        if (!Intrinsics.b(b, "/")) {
            File file = new File(b);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return b;
    }

    public static void f(Context context, SVGACache$Type sVGACache$Type) {
        sVGACache$Type.getClass();
        if (("/".equals(e()) || !new File(e()).exists()) && context != null) {
            StringBuilder sb = new StringBuilder();
            File cacheDir = context.getCacheDir();
            cacheDir.getClass();
            sb.append(cacheDir.getAbsolutePath());
            sb.append("/svga/");
            b = sb.toString();
            File file = new File(e());
            if (file.exists()) {
                file = null;
            }
            if (file != null) {
                file.mkdirs();
            }
            a = sVGACache$Type;
        }
    }
}
