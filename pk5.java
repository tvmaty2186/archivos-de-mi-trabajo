package defpackage;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class pk5 extends c1 {
    public final c f;
    public final SerialDescriptor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3888i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk5(fj5 fj5Var, c cVar, String str, SerialDescriptor serialDescriptor) {
        super(fj5Var, str);
        fj5Var.getClass();
        this.f = cVar;
        this.g = serialDescriptor;
    }

    @Override // defpackage.c1, kotlinx.serialization.encoding.Decoder
    public final boolean A() {
        return !this.f3888i && super.A();
    }

    @Override // defpackage.c1
    public b F(String str) {
        str.getClass();
        return (b) kotlin.collections.b.e(str, T());
    }

    @Override // defpackage.c1
    public String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        fj5 fj5Var = this.c;
        l55.T(fj5Var, serialDescriptor);
        String strF = serialDescriptor.f(i2);
        if (this.e.f3504i && !T().a.keySet().contains(strF)) {
            wt9 wt9Var = fj5Var.c;
            k53 k53Var = l55.c;
            r55 r55Var = new r55(2, serialDescriptor, fj5Var);
            wt9Var.getClass();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) wt9Var.b;
            Map map = (Map) concurrentHashMap.get(serialDescriptor);
            Object obj = null;
            Object objInvoke = map != null ? map.get(k53Var) : null;
            if (objInvoke == null) {
                objInvoke = null;
            }
            if (objInvoke == null) {
                objInvoke = r55Var.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(k53Var, objInvoke);
            }
            Map map2 = (Map) objInvoke;
            for (Object obj2 : T().a.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i2) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strF;
    }

    @Override // defpackage.c1
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public c T() {
        return this.f;
    }

    @Override // defpackage.c1, kotlinx.serialization.encoding.Decoder
    public final jl1 b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        SerialDescriptor serialDescriptor2 = this.g;
        if (serialDescriptor != serialDescriptor2) {
            return super.b(serialDescriptor);
        }
        b bVarG = G();
        String strH = serialDescriptor2.h();
        if (bVarG instanceof c) {
            return new pk5(this.c, (c) bVarG, this.d, serialDescriptor2);
        }
        throw in7.g("Expected " + wq8.a(c.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + V(), bVarG.toString(), -1);
    }

    @Override // defpackage.c1, defpackage.jl1
    public void c(SerialDescriptor serialDescriptor) {
        Set setE;
        serialDescriptor.getClass();
        fj5 fj5Var = this.c;
        if (l55.M(fj5Var, serialDescriptor) || (serialDescriptor.getKind() instanceof p28)) {
            return;
        }
        l55.T(fj5Var, serialDescriptor);
        if (this.e.f3504i) {
            Set setM = qhc.m(serialDescriptor);
            wt9 wt9Var = fj5Var.c;
            k53 k53Var = l55.c;
            wt9Var.getClass();
            Map map = (Map) ((ConcurrentHashMap) wt9Var.b).get(serialDescriptor);
            Object obj = map != null ? map.get(k53Var) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.INSTANCE;
            }
            setE = dg9.e(setM, setKeySet);
        } else {
            setE = qhc.m(serialDescriptor);
        }
        for (String str : T().a.keySet()) {
            if (!setE.contains(str) && !Intrinsics.b(str, this.d)) {
                StringBuilder sbO = js1.o("Encountered an unknown key '", str, "' at element: ");
                sbO.append(V());
                sbO.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbO.append((Object) in7.A0(T().toString(), -1));
                throw in7.f(-1, sbO.toString());
            }
        }
    }

    @Override // defpackage.jl1
    public int t(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        while (this.f3887h < serialDescriptor.e()) {
            int i2 = this.f3887h;
            this.f3887h = i2 + 1;
            String strS = S(serialDescriptor, i2);
            int i3 = this.f3887h - 1;
            this.f3888i = false;
            if (!T().containsKey(strS)) {
                boolean z = (this.c.a.f || serialDescriptor.i(i3) || !serialDescriptor.d(i3).b()) ? false : true;
                this.f3888i = z;
                if (z) {
                }
            }
            this.e.getClass();
            return i3;
        }
        return -1;
    }

    public /* synthetic */ pk5(fj5 fj5Var, c cVar, String str, int i2) {
        this(fj5Var, cVar, (i2 & 4) != 0 ? null : str, (SerialDescriptor) null);
    }
}
