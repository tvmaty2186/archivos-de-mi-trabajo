package com.facebook.soloader;

import android.os.StrictMode;
import defpackage.ij6;
import defpackage.j2b;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends u {
    public r a;
    public HashSet b;

    @Override // com.facebook.soloader.u
    public final String b() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        String strQ;
        HashSet hashSet = this.b;
        if (hashSet == null) {
            j2b.h("prepare not called");
            return 0;
        }
        if (hashSet.contains(str)) {
            HashSet hashSet2 = this.b;
            if (hashSet2 != null && this.a != null) {
                if (hashSet2.contains(str)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(SoLoader.d.getApplicationInfo().sourceDir);
                    sb.append("!/lib/");
                    strQ = ij6.q(sb, this.a.a, "/", str);
                } else {
                    strQ = null;
                }
                strQ.getClass();
                System.load(strQ);
                return 1;
            }
            j2b.h("prepare not called");
        }
        return 0;
    }

    @Override // com.facebook.soloader.u
    public final void d(int i2) throws IOException {
        InputStream inputStreamOpen = SoLoader.d.getAssets().open("base.soloader-manifest");
        try {
            this.a = r.a(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.b = new HashSet(this.a.b);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
