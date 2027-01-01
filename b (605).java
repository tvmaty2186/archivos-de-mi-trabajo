package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Camera;
import defpackage.bz0;
import defpackage.gf8;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final List a() {
        Object objR = gf8.R(1000L, new Function0<List<? extends bz0>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProviderImpl$getCameraInfo$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<bz0> invoke() {
                this.this$0.getClass();
                int numberOfCameras = Camera.getNumberOfCameras();
                LinkedList linkedList = new LinkedList();
                for (int i2 = 0; i2 < numberOfCameras; i2++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i2, cameraInfo);
                    int i3 = cameraInfo.facing;
                    linkedList.add(new bz0(String.valueOf(i2), i3 != 0 ? i3 != 1 ? "" : "front" : "back", String.valueOf(cameraInfo.orientation)));
                }
                return linkedList;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }
}
