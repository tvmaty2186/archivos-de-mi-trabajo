package defpackage;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g58 {
    public final MMKV a;

    public g58(String str, int i2) {
        this.a = MMKV.s(str);
        c().i();
    }

    public final Boolean a(String str, boolean z) {
        str.getClass();
        return Boolean.valueOf(c().b(str, z));
    }

    public final Integer b(int i2, String str) {
        str.getClass();
        return Integer.valueOf(c().e(i2, str));
    }

    public final MMKV c() {
        MMKV mmkv = this.a;
        if (mmkv != null) {
            return mmkv;
        }
        Intrinsics.h("kv");
        throw null;
    }

    public final Long d(long j, String str) {
        str.getClass();
        return Long.valueOf(c().f(j, str));
    }

    public final String e(String str) {
        String strG = c().g(str);
        return strG == null ? "" : strG;
    }

    public final String f(String str, String str2) {
        str.getClass();
        str2.getClass();
        String strH = c().h(str, str2);
        return strH == null ? "" : strH;
    }

    public final void g(String str, boolean z) {
        str.getClass();
        c().l(str, z);
    }

    public final void h(int i2, String str) {
        str.getClass();
        c().m(i2, str);
    }

    public final void i(long j, String str) {
        str.getClass();
        c().n(j, str);
    }

    public final void j(String str, String str2) {
        str.getClass();
        MMKV mmkvC = c();
        if (str2 == null) {
            str2 = "";
        }
        mmkvC.o(str, str2);
    }
}
