package com.pgl.ssdk;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: loaded from: classes8.dex */
public class x {
    public static int a = -1;

    public static int a(Context context) {
        int i2 = a;
        if (i2 != -1) {
            return i2;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                a = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                a = -1;
            }
        } else {
            a = -2;
        }
        return a;
    }
}
