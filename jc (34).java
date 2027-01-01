package com.bytedance.sdk.component.utils;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    public static void ycx(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "csEYgQqweg==", "WOIihgaNfM6FXttE", 15);
                throw e;
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "csEYgQqweg==", "WOIihgaNfM6FXttE", 17);
            }
        }
    }
}
