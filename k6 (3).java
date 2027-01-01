package com.moloco.sdk;

import android.os.Build;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k6 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(String str) {
        copyOnWrite();
        n6.a((n6) this.instance, str);
    }

    public final void b(UserIntent$UserAdInteractionExt$Device$OsType userIntent$UserAdInteractionExt$Device$OsType) {
        copyOnWrite();
        n6.b((n6) this.instance, userIntent$UserAdInteractionExt$Device$OsType);
    }

    public final void c() {
        String str = Build.VERSION.RELEASE;
        copyOnWrite();
        n6.c((n6) this.instance);
    }

    public final void d(float f) {
        copyOnWrite();
        n6.d((n6) this.instance, f);
    }
}
