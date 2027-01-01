package com.pgl.ssdk;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes8.dex */
public class ap extends am {
    private Context n;
    private final int o;

    public ap(Context context, int i2) {
        super(context);
        this.n = context;
        this.o = i2;
    }

    @Override // com.pgl.ssdk.am
    public String a() {
        StringBuilder sb;
        String strA;
        int i2 = this.o;
        if (i2 == 222) {
            sb = new StringBuilder("/ssdk/v2/r?os=0&ver=8.1.0.0.overseas-rc.2&mode=1&app_ver=");
            sb.append(ab.h(this.n));
            sb.append("&region=");
            sb.append(ad.a());
            sb.append("&did=");
            sb.append(com.pgl.ssdk.ces.b.b());
            sb.append("&aid=");
            strA = com.pgl.ssdk.ces.b.a();
        } else {
            if (i2 != 301) {
                return null;
            }
            sb = new StringBuilder("/ssdk/sd/token?os=android&app_id=");
            sb.append(com.pgl.ssdk.ces.b.a());
            sb.append("&did=");
            sb.append(com.pgl.ssdk.ces.b.b());
            sb.append("&app_ver=");
            sb.append(ab.h(this.n));
            strA = "&platform=android&ver=8.1.0.0.overseas-rc.2&mode=1";
        }
        sb.append(strA);
        return sb.toString();
    }

    @Override // com.pgl.ssdk.am
    public void a(int i2, byte[] bArr) {
        try {
            int i3 = this.o;
            if (i3 == 222) {
                ((Integer) com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, null, bArr)).getClass();
            } else if (i3 == 301) {
                a4.a(bArr);
            }
        } catch (Throwable unused) {
        }
    }
}
