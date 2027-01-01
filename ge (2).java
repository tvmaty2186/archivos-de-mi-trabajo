package io.adjoe.core.net;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ge {
    public static final AtomicReference a = new AtomicReference();

    public static String a() {
        AtomicReference atomicReference = a;
        if (TextUtils.isEmpty((String) atomicReference.get())) {
            atomicReference.set((String) ((cf) z3.Z.getValue()).a("ADJOE_SDK_WRAPPER_NAME", String.class, null));
        }
        return (String) atomicReference.get();
    }
}
