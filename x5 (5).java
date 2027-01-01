package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.qub;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class x5 extends n5 {
    private final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f695i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b {
        void a(b0.b bVar, String str);

        void a(String str, String str2);
    }

    public x5(com.applovin.impl.sdk.l lVar, String str, b bVar) {
        super("TaskFetchAppAdsContent", lVar);
        this.f694h = str;
        this.g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.f694h).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || "m".equals(str)) {
                arrayList.remove(0);
            }
        }
        String strJoin = TextUtils.join(".", arrayList);
        Uri uriBuild = new Uri.Builder().scheme("https").authority(strJoin).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.a aVarA = com.applovin.impl.sdk.network.a.a(this.a).c("GET").b(uriBuild.toString()).a(new Uri.Builder().scheme(HttpHost.DEFAULT_SCHEME_NAME).authority(strJoin).appendPath("app-ads.txt").build().toString()).a((Object) "").a(false).a();
        this.f695i = uriBuild.toString();
        if (com.applovin.impl.sdk.p.a()) {
            qub.x(new StringBuilder("Looking up app-ads.txt at "), this.f695i, this.c, this.b);
        }
        this.a.s0().a(new a(aVarA, this.a));
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends r6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, String str2, int i2) {
            if (TextUtils.isEmpty(str2)) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "No app-ads.txt found");
                }
                x5.this.g.a(b0.b.APPADSTXT_NOT_FOUND, x5.this.f695i);
            } else {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Found app-ads.txt");
                }
                x5.this.g.a(str2, x5.this.f695i);
            }
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, int i2, String str2, String str3) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i2);
            }
            x5.this.g.a(b0.b.APPADSTXT_NOT_FOUND, x5.this.f695i);
        }
    }
}
