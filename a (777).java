package com.mbridge.msdk.config.component.common.network.result;

import com.mbridge.msdk.config.component.nori.monitor.b;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private int a;
    private String b;
    private int c;
    private String d;
    private int e;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private com.mbridge.msdk.config.component.nori.monitor.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f1208h;

    public void a(String str) {
        this.b = str;
    }

    public void b(int i2) {
        this.a = i2;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    public int e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public boolean h() {
        return this.f.get();
    }

    public boolean i() {
        return this.f.compareAndSet(false, true);
    }

    public void a(int i2) {
        this.c = i2;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(int i2) {
        this.e = i2;
    }

    public void a(com.mbridge.msdk.config.component.nori.monitor.a aVar) {
        this.g = aVar;
    }

    public com.mbridge.msdk.config.component.nori.monitor.a b() {
        return this.g;
    }

    public b a() {
        return this.f1208h;
    }

    public void a(b bVar) {
        this.f1208h = bVar;
    }
}
