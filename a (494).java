package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends u implements t {
    public final int a;
    public e b;

    public a(Context context, int i2) {
        this.a = i2;
        this.b = new e(new File(context.getApplicationInfo().nativeLibraryDir), i2);
    }

    @Override // com.facebook.soloader.t
    public final u a(Context context) {
        this.b = new e(new File(context.getApplicationInfo().nativeLibraryDir), this.a | 1);
        return this;
    }

    @Override // com.facebook.soloader.u
    public final String b() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        return this.b.c(str, i2, threadPolicy);
    }

    @Override // com.facebook.soloader.u
    public final void d(int i2) {
        this.b.getClass();
    }

    @Override // com.facebook.soloader.u
    public final String toString() {
        return "ApplicationSoSource[" + this.b.toString() + "]";
    }
}
