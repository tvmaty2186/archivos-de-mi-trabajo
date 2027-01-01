package com.facebook.soloader;

import android.os.StrictMode;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends u {
    @Override // com.facebook.soloader.u
    public final String b() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e) {
            Log.e("SoLoader", "Error loading library: " + str, e);
            return 0;
        }
    }

    @Override // com.facebook.soloader.u
    public final String toString() {
        return "SystemLoadWrapperSoSource[" + v.getClassLoaderLdLoadLibrary() + "]";
    }
}
