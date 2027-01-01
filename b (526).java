package com.mbridge.msdk.config.component.load.downloader;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    private Object a;
    private int b;
    private String c;
    private Map<String, Object> d;
    private int e = 0;
    private String f = "";
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f1221i;
    private int j;
    private String k;
    private String l;
    private long m;
    private long n;

    public b(Object obj, String str, String str2, String str3, int i2) {
        this.a = obj;
        this.g = str3;
        this.b = i2;
        this.c = str;
        this.k = str2;
        try {
            if (TextUtils.isEmpty(str2)) {
                URL url = new URL(str);
                this.k = url.getProtocol() + "://" + url.getHost() + url.getPath();
            }
        } catch (MalformedURLException e) {
            q0.b("DownloadMessage", e.getMessage(), e);
        }
    }

    public void a(String str, Object obj) {
        if (this.d == null) {
            this.d = new HashMap(4);
        }
        this.d.put(str, obj);
    }

    public void b(int i2) {
        this.b = i2;
    }

    public long c() {
        return this.f1221i;
    }

    public int d() {
        return this.j;
    }

    public int e() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public long g() {
        return this.m;
    }

    public String h() {
        return this.g;
    }

    public long i() {
        return this.n;
    }

    public String j() {
        return this.f;
    }

    public boolean k() {
        return this.f1220h;
    }

    public void b(String str) {
        this.f = str;
    }

    public void c(long j) {
        this.n = j;
    }

    public String b() {
        return this.k;
    }

    public void b(long j) {
        this.m = j;
    }

    public void a(boolean z) {
        this.f1220h = z;
    }

    public void a(long j) {
        this.f1221i = j;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public String a() {
        return this.l;
    }

    public void a(String str) {
        this.l = str;
    }
}
