package com.bykv.vk.openvk.ycx.ycx.zb.dj;

import com.bytedance.sdk.openadsdk.oty.sya;
import defpackage.do3;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public static File sya(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static long ycx(String str, String str2) {
        File fileSya = sya(str, str2);
        if (fileSya.exists()) {
            return fileSya.length();
        }
        File fileZb = zb(str, str2);
        if (fileZb.exists()) {
            return fileZb.length();
        }
        return 0L;
    }

    public static File zb(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, do3.i(str2, ".temp"));
    }

    public static void ycx(RandomAccessFile randomAccessFile, byte[] bArr, int i2, int i3, String str) throws IOException {
        try {
            randomAccessFile.seek(i2);
            randomAccessFile.write(bArr, 0, i3);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrU8UuI=", "becpkAyaYMuFWeJJhR2z", "Wv49kA24", 69);
        }
    }
}
