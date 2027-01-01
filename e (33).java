package io.bidmachine.analytics.internal.t;

import defpackage.px8;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e {
    private static final a d = new a(null);
    private final int a;
    private final Map b;
    private final Object c;

    public e(int i2) {
        this.a = i2;
        this.b = new LinkedHashMap();
        this.c = new Object();
    }

    public final InputStream a(String str) {
        Object objM806constructorimpl;
        synchronized (this.c) {
            try {
                px8 px8Var = Result.Companion;
                g gVar = (g) this.b.remove(str);
                objM806constructorimpl = Result.m806constructorimpl(new ByteArrayInputStream(gVar != null ? h.a(gVar) : null));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
        }
        return (InputStream) (Result.m812isFailureimpl(objM806constructorimpl) ? null : objM806constructorimpl);
    }

    public final String b(String str) {
        Object objM806constructorimpl;
        Long lA;
        synchronized (this.c) {
            try {
                px8 px8Var = Result.Companion;
                g gVar = (g) this.b.get(str);
                objM806constructorimpl = Result.m806constructorimpl((gVar == null || (lA = gVar.a()) == null) ? null : lA.toString());
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
        }
        return (String) (Result.m812isFailureimpl(objM806constructorimpl) ? null : objM806constructorimpl);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ e(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 2097152 : i2);
    }

    public final void a(String str, String str2) {
        synchronized (this.c) {
            try {
                px8 px8Var = Result.Companion;
                Map map = this.b;
                Object objA = map.get(str);
                if (objA == null) {
                    objA = a();
                    map.put(str, objA);
                }
                ((g) objA).a(str2);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th));
            }
        }
    }

    private final g a() {
        int i2 = this.a;
        return new g(i2 / 2, i2);
    }
}
