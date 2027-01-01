package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gn0 implements px0 {
    public final String a;
    public final dw8 b;
    public final l09 c;
    public final es4 d;
    public final px0 e;
    public final String f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2870h;

    public gn0(String str, dw8 dw8Var, l09 l09Var, es4 es4Var, px0 px0Var, String str2) {
        str.getClass();
        l09Var.getClass();
        es4Var.getClass();
        this.a = str;
        this.b = dw8Var;
        this.c = l09Var;
        this.d = es4Var;
        this.e = px0Var;
        this.f = str2;
        this.f2870h = ((((es4Var.hashCode() + ((l09Var.hashCode() + (((str.hashCode() * 31) + (dw8Var != null ? dw8Var.hashCode() : 0)) * 31)) * 31)) * 31) + (px0Var != null ? px0Var.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // defpackage.px0
    public final String a() {
        return this.a;
    }

    @Override // defpackage.px0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.px0
    public final boolean c(Uri uri) {
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        return StringsKt.M(this.a, string, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!gn0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        gn0 gn0Var = (gn0) obj;
        return Intrinsics.b(this.a, gn0Var.a) && Intrinsics.b(this.b, gn0Var.b) && Intrinsics.b(this.c, gn0Var.c) && Intrinsics.b(this.d, gn0Var.d) && Intrinsics.b(this.e, gn0Var.e) && Intrinsics.b(this.f, gn0Var.f);
    }

    public final int hashCode() {
        return this.f2870h;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.a + ", resizeOptions=" + this.b + ", rotationOptions=" + this.c + ", imageDecodeOptions=" + this.d + ", postprocessorCacheKey=" + this.e + ", postprocessorName=" + this.f + ")";
    }
}
