package com.bytedance.sdk.component.adexpress.dj;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*"),
        VIDEO(MimeTypes.VIDEO_MP4);

        private String lt;

        ycx(String str) {
            this.lt = str;
        }

        public String ycx() {
            return this.lt;
        }
    }

    public static ycx ycx(String str) {
        ycx ycxVar = ycx.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        return ycx.CSS;
                    }
                    if (path.endsWith(".js")) {
                        return ycx.JS;
                    }
                    if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico")) {
                        if (path.endsWith(".html")) {
                            return ycx.HTML;
                        }
                        if (path.endsWith(".mp4")) {
                            return ycx.VIDEO;
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ804lGxA==", "bvwhoBe1ZdQ=", "XOs5uAqxbA==", 42);
            }
        }
        return ycxVar;
    }
}
