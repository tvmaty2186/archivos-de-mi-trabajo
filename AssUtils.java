package com.cicada.player.utils.ass;

import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AssUtils {
    static {
        f.f();
    }

    private static native Object nParseAssDialogue(Object obj, String str);

    private static native Object nParseAssHeader(String str);

    public static AssDialogue parseAssDialogue(AssHeader assHeader, String str) {
        return !f.b() ? new AssDialogue() : (AssDialogue) nParseAssDialogue(assHeader, str);
    }

    public static AssHeader parseAssHeader(String str) {
        return !f.b() ? new AssHeader() : (AssHeader) nParseAssHeader(str);
    }

    public static void loadClass() {
    }
}
