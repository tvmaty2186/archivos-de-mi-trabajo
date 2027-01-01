package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import defpackage.ox2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JSRuntimeFactory {

    @ox2
    @NotNull
    private final HybridData mHybridData;

    static {
        SoLoader.i("rninstance");
    }

    public JSRuntimeFactory(HybridData hybridData) {
        hybridData.getClass();
        this.mHybridData = hybridData;
    }
}
