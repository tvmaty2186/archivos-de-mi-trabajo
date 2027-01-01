package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import defpackage.abc;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.uq1;
import io.ktor.client.HttpClient;
import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements c {
    public final HttpClient a;
    public final uq1 b;

    public d(HttpClient httpClient) {
        httpClient.getClass();
        this.a = httpClient;
        this.b = abc.b(ow2.a);
    }

    public static boolean b(Context context) {
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return networkCapabilities != null && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c
    public final void a(String str, byte[] bArr, ContentType contentType, String str2) {
        str.getClass();
        bArr.getClass();
        contentType.getClass();
        ki1.C(this.b, null, null, new g.b(this, str, bArr, contentType, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c
    public final void a(String str) {
        ki1.C(this.b, null, null, new g.a(this, str, null), 3);
    }
}
