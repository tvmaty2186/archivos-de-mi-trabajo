package com.vungle.ads.internal.util;

import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f2562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.vungle.ads.internal.h f2563i;
    public Boolean j;
    public String k;
    public Long l;
    public String m;

    public static int a(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void b(String str) {
        this.d = str;
    }

    public final void c(String str) {
        this.b = str;
    }

    public final void d(String str) {
        this.c = str;
    }

    public final void e(String str) {
        this.k = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!s.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        s sVar = (s) obj;
        return Intrinsics.b(this.a, sVar.a) && Intrinsics.b(this.b, sVar.b) && Intrinsics.b(this.c, sVar.c) && Intrinsics.b(this.d, sVar.d) && Intrinsics.b(this.e, sVar.e) && Intrinsics.b(this.f, sVar.f) && Intrinsics.b(this.g, sVar.g) && Intrinsics.b(this.f2562h, sVar.f2562h) && this.f2563i == sVar.f2563i && Intrinsics.b(this.j, sVar.j) && Intrinsics.b(this.k, sVar.k) && Intrinsics.b(this.l, sVar.l) && Intrinsics.b(this.m, sVar.m);
    }

    public final void f(String str) {
        this.e = str;
    }

    public final void g(String str) {
        this.a = str;
    }

    public final String h() {
        return this.c;
    }

    public final int hashCode() {
        int iA = (a(this.f) + ((a(this.e) + ((a(this.d) + ((a(this.c) + ((a(this.b) + (a(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.g;
        int iHashCode = (iA + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f2562h;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        com.vungle.ads.internal.h hVar = this.f2563i;
        int iHashCode3 = (iHashCode2 + (hVar != null ? hVar.hashCode() : 0)) * 31;
        Boolean bool3 = this.j;
        int iA2 = (a(this.k) + ((iHashCode3 + (bool3 != null ? bool3.hashCode() : 0)) * 31)) * 31;
        Long l = this.l;
        return a(this.m) + ((iA2 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.k;
    }

    public final String j() {
        return this.e;
    }

    public final Boolean k() {
        return this.g;
    }

    public final String l() {
        return this.a;
    }

    public final String m() {
        return this.f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEntry(placementRefId=");
        sb.append(this.a);
        sb.append(", creativeId=");
        sb.append(this.b);
        sb.append(", eventId=");
        sb.append(this.c);
        sb.append(", adSource=");
        sb.append(this.d);
        sb.append(", mediationName=");
        sb.append(this.e);
        sb.append(", vmVersion=");
        sb.append(this.f);
        sb.append(", partialDownloadEnabled=");
        sb.append(this.g);
        sb.append(", adoEnabled=");
        sb.append(this.f2562h);
        sb.append(", adState=");
        sb.append(this.f2563i);
        sb.append(" adPoddingEnabled=");
        sb.append(this.j);
        sb.append(", experiments=");
        sb.append(this.k);
        sb.append(", adLoadType=");
        sb.append(this.l);
        sb.append(", adapterAdFormat=");
        return ij6.i(')', this.m, sb);
    }

    public final void b(Boolean bool) {
        this.f2562h = bool;
    }

    public final String c() {
        return this.d;
    }

    public final com.vungle.ads.internal.h d() {
        return this.f2563i;
    }

    public final String e() {
        return this.m;
    }

    public final Boolean f() {
        return this.f2562h;
    }

    public final String g() {
        return this.b;
    }

    public final void h(String str) {
        this.f = str;
    }

    public final Boolean b() {
        return this.j;
    }

    public final void c(Boolean bool) {
        this.g = bool;
    }

    public final void a(Boolean bool) {
        this.j = bool;
    }

    public final Long a() {
        return this.l;
    }

    public final void a(Long l) {
        this.l = l;
    }

    public final void a(com.vungle.ads.internal.h hVar) {
        this.f2563i = hVar;
    }
}
