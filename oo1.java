package defpackage;

import android.net.NetworkRequest;
import androidx.work.NetworkType;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oo1 {
    public static final oo1 j = new oo1();
    public final NetworkType a;
    public final k07 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f3828i;

    public oo1(oo1 oo1Var) {
        oo1Var.getClass();
        this.c = oo1Var.c;
        this.d = oo1Var.d;
        this.b = oo1Var.b;
        this.a = oo1Var.a;
        this.e = oo1Var.e;
        this.f = oo1Var.f;
        this.f3828i = oo1Var.f3828i;
        this.g = oo1Var.g;
        this.f3827h = oo1Var.f3827h;
    }

    public final long a() {
        return this.f3827h;
    }

    public final long b() {
        return this.g;
    }

    public final Set c() {
        return this.f3828i;
    }

    public final NetworkRequest d() {
        return (NetworkRequest) this.b.a;
    }

    public final k07 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !oo1.class.equals(obj.getClass())) {
            return false;
        }
        oo1 oo1Var = (oo1) obj;
        if (this.c == oo1Var.c && this.d == oo1Var.d && this.e == oo1Var.e && this.f == oo1Var.f && this.g == oo1Var.g && this.f3827h == oo1Var.f3827h && Intrinsics.b(d(), oo1Var.d()) && this.a == oo1Var.a) {
            return Intrinsics.b(this.f3828i, oo1Var.f3828i);
        }
        return false;
    }

    public final NetworkType f() {
        return this.a;
    }

    public final boolean g() {
        return !this.f3828i.isEmpty();
    }

    public final boolean h() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31;
        long j2 = this.g;
        int i2 = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f3827h;
        int iHashCode2 = (this.f3828i.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestD = d();
        return iHashCode2 + (networkRequestD != null ? networkRequestD.hashCode() : 0);
    }

    public final boolean i() {
        return this.c;
    }

    public final boolean j() {
        return this.d;
    }

    public final boolean k() {
        return this.f;
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.a + ", requiresCharging=" + this.c + ", requiresDeviceIdle=" + this.d + ", requiresBatteryNotLow=" + this.e + ", requiresStorageNotLow=" + this.f + ", contentTriggerUpdateDelayMillis=" + this.g + ", contentTriggerMaxDelayMillis=" + this.f3827h + ", contentUriTriggers=" + this.f3828i + ", }";
    }

    public oo1(k07 k07Var, NetworkType networkType, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        networkType.getClass();
        set.getClass();
        this.b = k07Var;
        this.a = networkType;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.f3827h = j3;
        this.f3828i = set;
    }

    public oo1() {
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        networkType.getClass();
        EmptySet emptySet = EmptySet.INSTANCE;
        emptySet.getClass();
        this.b = new k07(null);
        this.a = networkType;
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = -1L;
        this.f3827h = -1L;
        this.f3828i = emptySet;
    }
}
