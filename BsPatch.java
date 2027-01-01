package com.bykv.vk.openvk.preload.geckox.utils;

import defpackage.js1;
import defpackage.m53;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class BsPatch {
    static {
        System.loadLibrary("geckox_bspatch");
    }

    public static void a(File file, File file2, File file3, String str) throws Exception {
        if (!file.exists()) {
            throw new FileNotFoundException("full package not exist：" + file.getAbsolutePath());
        }
        if (!file2.exists()) {
            throw new FileNotFoundException("patch package not exist：" + file2.getAbsolutePath());
        }
        file3.mkdirs();
        File file4 = new File(file3, str);
        file4.delete();
        int iPatch = patch(file.getAbsolutePath(), file4.getAbsolutePath(), file2.getAbsolutePath());
        if (iPatch == 0) {
            return;
        }
        StringBuilder sbM = js1.m(iPatch, "patch merged failed, code：", " full:");
        sbM.append(file.getAbsolutePath());
        sbM.append(" patch:");
        sbM.append(file2.getAbsolutePath());
        sbM.append(" dest:");
        m53.k(sbM, file4.getAbsolutePath());
    }

    private static native int patch(String str, String str2, String str3) throws Exception;
}
