package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb;
import com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.ycx;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.pmi;
import defpackage.dv9;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class CacheDirFactory {
    public static volatile zb MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String ycx;

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(getRootDir());
        return dv9.l(sb, File.separator, str);
    }

    public static zb getICacheDir() {
        return ycx();
    }

    public static String getImageCacheDir(String str) {
        if (ycx == null) {
            ycx = getDiskCacheDirPath(str);
        }
        return ycx;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileYcx = ul.ycx(pmi.ycx(), "tt_ad");
        if (fileYcx.isFile()) {
            fileYcx.delete();
        }
        if (!fileYcx.exists()) {
            fileYcx.mkdirs();
        }
        String absolutePath = fileYcx.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    private static zb ycx() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        ycx ycxVar = new ycx();
                        MEDIA_CACHE_DIR = ycxVar;
                        ycxVar.ycx(getRootDir());
                        MEDIA_CACHE_DIR.dj();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }
}
