package defpackage;

import com.facebook.common.internal.ImmutableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class uv2 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public uv2(final vv2 vv2Var) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final int i2 = 1;
        this.a = a.a(lazyThreadSafetyMode, new sv2(vv2Var, i2));
        final int i3 = 0;
        this.b = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: tv2
            public final /* synthetic */ uv2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                vv2 vv2Var2 = vv2Var;
                uv2 uv2Var = this.b;
                switch (i4) {
                    case 0:
                        fw2 fw2Var = (fw2) uv2Var.a.getValue();
                        dy0 dy0Var = vv2Var2.b;
                        ah6 ah6VarC = dy0Var.c(0);
                        ah6VarC.getClass();
                        m10 m10VarD = dy0Var.d();
                        m10VarD.getClass();
                        x72 x72Var = vv2Var2.c;
                        ExecutorService executorService = (ExecutorService) x72Var.b;
                        executorService.getClass();
                        ExecutorService executorService2 = (ExecutorService) x72Var.b;
                        executorService2.getClass();
                        return new it0(fw2Var, ah6VarC, m10VarD, executorService, executorService2, vv2Var2.d);
                    case 1:
                        fw2 fw2Var2 = (fw2) uv2Var.c.getValue();
                        dy0 dy0Var2 = vv2Var2.b;
                        ah6 ah6VarC2 = dy0Var2.c(0);
                        ah6VarC2.getClass();
                        m10 m10VarD2 = dy0Var2.d();
                        m10VarD2.getClass();
                        x72 x72Var2 = vv2Var2.c;
                        ExecutorService executorService3 = (ExecutorService) x72Var2.b;
                        executorService3.getClass();
                        ExecutorService executorService4 = (ExecutorService) x72Var2.b;
                        executorService4.getClass();
                        return new it0(fw2Var2, ah6VarC2, m10VarD2, executorService3, executorService4, vv2Var2.d);
                    default:
                        dy0 dy0Var3 = vv2Var2.b;
                        Map map = (Map) uv2Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            fw2 fw2Var3 = (fw2) entry.getValue();
                            x72 x72Var3 = vv2Var2.c;
                            ah6 ah6VarC3 = dy0Var3.c(0);
                            ah6VarC3.getClass();
                            m10 m10VarD3 = dy0Var3.d();
                            m10VarD3.getClass();
                            ExecutorService executorService5 = (ExecutorService) x72Var3.b;
                            executorService5.getClass();
                            ExecutorService executorService6 = (ExecutorService) x72Var3.b;
                            executorService6.getClass();
                            linkedHashMap.put(key, new it0(fw2Var3, ah6VarC3, m10VarD3, executorService5, executorService6, vv2Var2.d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
        final int i4 = 2;
        this.c = a.a(lazyThreadSafetyMode, new sv2(vv2Var, i4));
        this.d = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: tv2
            public final /* synthetic */ uv2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                vv2 vv2Var2 = vv2Var;
                uv2 uv2Var = this.b;
                switch (i5) {
                    case 0:
                        fw2 fw2Var = (fw2) uv2Var.a.getValue();
                        dy0 dy0Var = vv2Var2.b;
                        ah6 ah6VarC = dy0Var.c(0);
                        ah6VarC.getClass();
                        m10 m10VarD = dy0Var.d();
                        m10VarD.getClass();
                        x72 x72Var = vv2Var2.c;
                        ExecutorService executorService = (ExecutorService) x72Var.b;
                        executorService.getClass();
                        ExecutorService executorService2 = (ExecutorService) x72Var.b;
                        executorService2.getClass();
                        return new it0(fw2Var, ah6VarC, m10VarD, executorService, executorService2, vv2Var2.d);
                    case 1:
                        fw2 fw2Var2 = (fw2) uv2Var.c.getValue();
                        dy0 dy0Var2 = vv2Var2.b;
                        ah6 ah6VarC2 = dy0Var2.c(0);
                        ah6VarC2.getClass();
                        m10 m10VarD2 = dy0Var2.d();
                        m10VarD2.getClass();
                        x72 x72Var2 = vv2Var2.c;
                        ExecutorService executorService3 = (ExecutorService) x72Var2.b;
                        executorService3.getClass();
                        ExecutorService executorService4 = (ExecutorService) x72Var2.b;
                        executorService4.getClass();
                        return new it0(fw2Var2, ah6VarC2, m10VarD2, executorService3, executorService4, vv2Var2.d);
                    default:
                        dy0 dy0Var3 = vv2Var2.b;
                        Map map = (Map) uv2Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            fw2 fw2Var3 = (fw2) entry.getValue();
                            x72 x72Var3 = vv2Var2.c;
                            ah6 ah6VarC3 = dy0Var3.c(0);
                            ah6VarC3.getClass();
                            m10 m10VarD3 = dy0Var3.d();
                            m10VarD3.getClass();
                            ExecutorService executorService5 = (ExecutorService) x72Var3.b;
                            executorService5.getClass();
                            ExecutorService executorService6 = (ExecutorService) x72Var3.b;
                            executorService6.getClass();
                            linkedHashMap.put(key, new it0(fw2Var3, ah6VarC3, m10VarD3, executorService5, executorService6, vv2Var2.d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
        this.e = a.a(lazyThreadSafetyMode, new nt2(vv2Var, this));
        this.f = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: tv2
            public final /* synthetic */ uv2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                vv2 vv2Var2 = vv2Var;
                uv2 uv2Var = this.b;
                switch (i5) {
                    case 0:
                        fw2 fw2Var = (fw2) uv2Var.a.getValue();
                        dy0 dy0Var = vv2Var2.b;
                        ah6 ah6VarC = dy0Var.c(0);
                        ah6VarC.getClass();
                        m10 m10VarD = dy0Var.d();
                        m10VarD.getClass();
                        x72 x72Var = vv2Var2.c;
                        ExecutorService executorService = (ExecutorService) x72Var.b;
                        executorService.getClass();
                        ExecutorService executorService2 = (ExecutorService) x72Var.b;
                        executorService2.getClass();
                        return new it0(fw2Var, ah6VarC, m10VarD, executorService, executorService2, vv2Var2.d);
                    case 1:
                        fw2 fw2Var2 = (fw2) uv2Var.c.getValue();
                        dy0 dy0Var2 = vv2Var2.b;
                        ah6 ah6VarC2 = dy0Var2.c(0);
                        ah6VarC2.getClass();
                        m10 m10VarD2 = dy0Var2.d();
                        m10VarD2.getClass();
                        x72 x72Var2 = vv2Var2.c;
                        ExecutorService executorService3 = (ExecutorService) x72Var2.b;
                        executorService3.getClass();
                        ExecutorService executorService4 = (ExecutorService) x72Var2.b;
                        executorService4.getClass();
                        return new it0(fw2Var2, ah6VarC2, m10VarD2, executorService3, executorService4, vv2Var2.d);
                    default:
                        dy0 dy0Var3 = vv2Var2.b;
                        Map map = (Map) uv2Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            fw2 fw2Var3 = (fw2) entry.getValue();
                            x72 x72Var3 = vv2Var2.c;
                            ah6 ah6VarC3 = dy0Var3.c(0);
                            ah6VarC3.getClass();
                            m10 m10VarD3 = dy0Var3.d();
                            m10VarD3.getClass();
                            ExecutorService executorService5 = (ExecutorService) x72Var3.b;
                            executorService5.getClass();
                            ExecutorService executorService6 = (ExecutorService) x72Var3.b;
                            executorService6.getClass();
                            linkedHashMap.put(key, new it0(fw2Var3, ah6VarC3, m10VarD3, executorService5, executorService6, vv2Var2.d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
    }

    public final ImmutableMap a() {
        Object value = this.f.getValue();
        value.getClass();
        return (ImmutableMap) value;
    }

    public final it0 b() {
        return (it0) this.b.getValue();
    }

    public final it0 c() {
        return (it0) this.d.getValue();
    }
}
