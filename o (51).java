package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends b0 {
    public final File e;
    public final String f;

    public o(Context context, String str, File file) {
        super(context, str, true);
        this.e = file;
        this.f = "^lib/([^/]+)/([^/]+\\.so)$";
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String b() {
        return "ExtractFromZipSoSource";
    }

    @Override // com.facebook.soloader.b0
    public final a0 g() {
        return new n(this, this);
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String toString() {
        File file = this.e;
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return file.getName();
        }
    }
}
