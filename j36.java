package defpackage;

import com.tencent.mmkv.MMKV;
import java.util.LinkedHashMap;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j36 {
    public static volatile boolean b;
    public static final j36 a = new j36();
    public static final LinkedHashMap c = new LinkedHashMap();

    public static final boolean a(String str) {
        Object objH;
        j36 j36Var = a;
        try {
            px8 px8Var = Result.Companion;
            MMKV mmkvB = j36Var.b("cms_common_mmkv");
            objH = Result.m806constructorimpl(Boolean.valueOf(mmkvB != null ? mmkvB.a(str) : false));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        return ((Boolean) objH).booleanValue();
    }

    public static final int c(String str, int i2) {
        Object objH;
        j36 j36Var = a;
        try {
            px8 px8Var = Result.Companion;
            MMKV mmkvB = j36Var.b("cms_common_mmkv");
            objH = Result.m806constructorimpl(Integer.valueOf(mmkvB != null ? mmkvB.e(i2, str) : i2));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (Result.m812isFailureimpl(objH)) {
            objH = numValueOf;
        }
        return ((Number) objH).intValue();
    }

    public static final void d(int i2, String str) {
        j36 j36Var = a;
        try {
            px8 px8Var = Result.Companion;
            MMKV mmkvB = j36Var.b("cms_common_mmkv");
            Result.m806constructorimpl(mmkvB != null ? Boolean.valueOf(mmkvB.m(i2, str)) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final synchronized MMKV b(String str) {
        Object objM806constructorimpl;
        Object obj = null;
        if (!b) {
            return null;
        }
        LinkedHashMap linkedHashMap = c;
        MMKV mmkv = (MMKV) linkedHashMap.get(str);
        if (mmkv != null) {
            return mmkv;
        }
        try {
            px8 px8Var = Result.Companion;
            MMKV mmkvS = MMKV.s(str);
            mmkvS.i();
            linkedHashMap.put(str, mmkvS);
            objM806constructorimpl = Result.m806constructorimpl(mmkvS);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
        }
        if (!Result.m812isFailureimpl(objM806constructorimpl)) {
            obj = objM806constructorimpl;
        }
        return (MMKV) obj;
    }
}
