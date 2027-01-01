package com.vungle.ads.internal.model;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import defpackage.px8;
import defpackage.qub;
import defpackage.y02;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final Integer e;
    public a f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2517i;
    public long j;
    public Long k;
    public final Object l;
    public final AtomicBoolean m;

    public b(String str, String str2, String str3, boolean z, Integer num) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = num;
        this.f = a.NEW;
        this.g = OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE;
        this.l = new Object();
        this.m = new AtomicBoolean(false);
    }

    public final void a(a aVar) {
        aVar.getClass();
        this.f = aVar;
    }

    public final void b(long j) {
        this.f2516h = j;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.g;
    }

    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !b.class.equals(obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f == bVar.f && this.f2516h == bVar.f2516h && this.d == bVar.d && Intrinsics.b(this.a, bVar.a) && Intrinsics.b(this.b, bVar.b) && this.f2517i == bVar.f2517i && Intrinsics.b(this.e, bVar.e)) {
            return Intrinsics.b(this.c, bVar.c);
        }
        return false;
    }

    public final Long f() {
        return this.k;
    }

    public final long g() {
        return this.j;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31;
        long j = this.f2516h;
        int iA = qub.a((iHashCode + ((int) (j ^ (j >>> 32)))) * 31, 31, this.d);
        long j2 = this.f2517i;
        int i2 = (iA + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.e;
        return i2 + (num != null ? num.hashCode() : 0);
    }

    public final boolean i() {
        return Intrinsics.b(this.a, "VUNGLE_AI_LABEL_ICON_URL");
    }

    public final boolean j() {
        return this.f == a.DOWNLOAD_SUCCESS;
    }

    public final boolean k() {
        return Intrinsics.b(this.a, "vmURL");
    }

    public final boolean l() {
        return Intrinsics.b(this.a, "MAIN_IMAGE") || Intrinsics.b(this.a, "MAIN_VIDEO");
    }

    public final boolean m() {
        return Intrinsics.b(this.a, "MAIN_VIDEO");
    }

    public final boolean n() {
        return Intrinsics.b(this.a, "VUNGLE_PRIVACY_ICON_URL");
    }

    public final boolean o() {
        return this.d;
    }

    public final boolean p() {
        return this.m.get();
    }

    public final void q() {
        if (this.m.getAndSet(false)) {
            synchronized (this.l) {
                this.l.notifyAll();
                Unit unit = Unit.a;
            }
        }
    }

    public final void r() {
        Object objM806constructorimpl;
        this.m.set(true);
        synchronized (this.l) {
            try {
                px8 px8Var = Result.Companion;
                this.l.wait();
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl != null) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdAsset", "Interrupted while waiting for file download: " + this, thM809exceptionOrNullimpl);
            }
        }
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdAsset(adIdentifier=");
        sbA.append(this.a);
        sbA.append(", serverPath=");
        sbA.append(this.b);
        sbA.append(", localPath=");
        sbA.append(this.c);
        sbA.append(", status=");
        sbA.append(this.f);
        sbA.append(", fileSize=");
        sbA.append(this.f2516h);
        sbA.append(", contentLength=");
        sbA.append(this.f2517i);
        sbA.append(", isRequired=");
        sbA.append(this.d);
        sbA.append(", percentage=");
        return qub.i(sbA, this.e, ')');
    }

    public final long b() {
        return this.f2517i;
    }

    public final void c(long j) {
        this.j = j;
    }

    public final String a() {
        return this.a;
    }

    public final void a(String str) {
        str.getClass();
        this.g = str;
    }

    public final void a(long j) {
        this.f2517i = j;
    }

    public final void a(Long l) {
        this.k = l;
    }

    public /* synthetic */ b(String str, String str2) {
        this("vmURL", str, str2, true, null);
    }
}
