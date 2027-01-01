package com.cicada.player.utils.webVtt;

import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class WebVttUtils {
    static {
        f.f();
    }

    private static native Object nParseWebVttDialogue(Object obj, String str);

    private static native Object nParseWebVttHeader(String str);

    public static WebVttDialogue parseWebVttDialogue(Object obj, String str) {
        return !f.b() ? new WebVttDialogue() : (WebVttDialogue) nParseWebVttDialogue(obj, str);
    }

    public static WebVttHeader parseWebVttHeader(String str) {
        return !f.b() ? new WebVttHeader() : (WebVttHeader) nParseWebVttHeader(str);
    }

    public static void loadClass() {
    }
}
