package com.bytedance.sdk.openadsdk.dj;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static final String ycx = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.ycx;
    public static final String zb = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.zb;
    public static final String sya = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.sya;
    public static final String dj = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.dj;
    public static final String lud = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.lud;
    public static final String lt = com.bytedance.sdk.openadsdk.dj.sya.ycx.InterfaceC0127ycx.lt;
    public static final Set<String> ul = new HashSet(Arrays.asList("click", "show", "insight_log"));

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static String dj = "saLandingPageLinks";
        public static String sya = "direct";
        public static String ycx = "openDetailPage";
        public static String zb = "openAdLandPageLinks";
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dj.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0133zb {
        public static int sya = 100;
        public static int ycx = 1;
        public static int zb = 2;
    }

    public static boolean ycx(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
