package com.facebook.internal;

import com.facebook.ads.internal.util.common.FbValidationUtils;
import defpackage.st1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends y0 {
    public final /* synthetic */ int b;

    public /* synthetic */ w0(int i2) {
        this.b = i2;
    }

    @Override // com.facebook.internal.y0
    public final String b() {
        switch (this.b) {
            case 0:
                return null;
            case 1:
                return "com.facebook.katana.ProxyAuth";
            case 2:
                return null;
            default:
                return "com.facebook.katana.ProxyAuth";
        }
    }

    @Override // com.facebook.internal.y0
    public final String c() {
        switch (this.b) {
            case 0:
                return "com.facebook.arstudio.player";
            case 1:
                return FbValidationUtils.FB_PACKAGE;
            case 2:
                return "com.facebook.orca";
            default:
                return FbValidationUtils.DEBUG_FB_PACKAGE;
        }
    }

    @Override // com.facebook.internal.y0
    public void e() {
        switch (this.b) {
            case 1:
                if (com.facebook.j0.a().getApplicationInfo().targetSdkVersion >= 30) {
                    st1.a.contains(z0.class);
                }
                break;
        }
    }
}
