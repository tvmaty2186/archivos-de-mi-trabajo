package io.adjoe.core.net;

import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class me implements le {
    public final /* synthetic */ cf a;
    public final /* synthetic */ double b;
    public final /* synthetic */ Point c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CharSequence f3056i;
    public final /* synthetic */ PackageInfo j;

    public me(cf cfVar, double d, Point point, boolean z, String str, boolean z2, String str2, String str3, CharSequence charSequence, PackageInfo packageInfo) {
        this.a = cfVar;
        this.b = d;
        this.c = point;
        this.d = z;
        this.e = str;
        this.f = z2;
        this.g = str2;
        this.f3055h = str3;
        this.f3056i = charSequence;
        this.j = packageInfo;
    }

    public final String a() {
        return Build.CPU_ABI;
    }
}
