package defpackage;

import android.os.Bundle;
import com.newleaf.app.android.victor.notification.PushChannel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cx3 {
    public final String a;
    public final PushChannel b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2578i;
    public final Bundle j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final int o;
    public final String p;

    public cx3(String str, PushChannel pushChannel, String str2, String str3, String str4, int i2, int i3, int i4, int i5, Bundle bundle, String str5, String str6, String str7, String str8, int i6, String str9) {
        pushChannel.getClass();
        str2.getClass();
        str3.getClass();
        str9.getClass();
        this.a = str;
        this.b = pushChannel;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i2;
        this.g = i3;
        this.f2577h = i4;
        this.f2578i = i5;
        this.j = bundle;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = str8;
        this.o = i6;
        this.p = str9;
    }

    public final String a() {
        return this.l;
    }

    public final String b() {
        return this.n;
    }

    public final int c() {
        return this.o;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx3)) {
            return false;
        }
        cx3 cx3Var = (cx3) obj;
        return Intrinsics.b(this.a, cx3Var.a) && this.b == cx3Var.b && Intrinsics.b(this.c, cx3Var.c) && Intrinsics.b(this.d, cx3Var.d) && Intrinsics.b(this.e, cx3Var.e) && this.f == cx3Var.f && this.g == cx3Var.g && this.f2577h == cx3Var.f2577h && this.f2578i == cx3Var.f2578i && Intrinsics.b(this.j, cx3Var.j) && Intrinsics.b(this.k, cx3Var.k) && Intrinsics.b(this.l, cx3Var.l) && Intrinsics.b(this.m, cx3Var.m) && Intrinsics.b(this.n, cx3Var.n) && this.o == cx3Var.o && Intrinsics.b(this.p, cx3Var.p);
    }

    public final PushChannel f() {
        return this.b;
    }

    public final String g() {
        return this.m;
    }

    public final int h() {
        return this.f2578i;
    }

    public final int hashCode() {
        int iHashCode = (this.j.hashCode() + ij6.d(this.f2578i, ij6.d(this.f2577h, ij6.d(this.g, ij6.d(this.f, y02.d(y02.d(y02.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31), 31), 31), 31)) * 31;
        String str = this.k;
        return this.p.hashCode() + ij6.d(this.o, y02.d(y02.d(y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.l), 31, this.m), 31, this.n), 31);
    }

    public final int i() {
        return this.f2577h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForegroundNotificationParams(id=");
        sb.append(this.a);
        sb.append(", pushChannel=");
        sb.append(this.b);
        sb.append(", title=");
        dv9.x(sb, this.c, ", content=", this.d, ", image=");
        yz0.l(this.f, this.e, ", imageType=", ", uiType=", sb);
        dv9.r(this.g, this.f2577h, ", type=", ", triggerType=", sb);
        sb.append(this.f2578i);
        sb.append(", extras=");
        sb.append(this.j);
        sb.append(", btnContent=");
        dv9.x(sb, this.k, ", bookId=", this.l, ", tBookId=");
        dv9.x(sb, this.m, ", chapterId=", this.n, ", chapterOrderId=");
        sb.append(this.o);
        sb.append(", playTraceId=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ cx3(String str, PushChannel pushChannel, String str2, String str3, String str4, int i2, int i3, int i4, int i5, Bundle bundle, String str5) {
        this(str, pushChannel, str2, str3, str4, i2, i3, i4, i5, bundle, str5, "", "", "", 0, "");
    }
}
