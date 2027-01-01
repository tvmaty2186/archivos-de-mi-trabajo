package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ih4 extends k0 {
    public final KSerializer a;
    public final KSerializer b;
    public final /* synthetic */ int c;
    public final hh4 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ih4(KSerializer kSerializer, KSerializer kSerializer2, int i2) {
        this(kSerializer, kSerializer2, (byte) 0);
        this.c = i2;
        kSerializer.getClass();
        kSerializer2.getClass();
        switch (i2) {
            case 1:
                this(kSerializer, kSerializer2, (byte) 0);
                SerialDescriptor descriptor = kSerializer.getDescriptor();
                SerialDescriptor descriptor2 = kSerializer2.getDescriptor();
                descriptor.getClass();
                descriptor2.getClass();
                this.d = new hh4("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
                break;
            default:
                SerialDescriptor descriptor3 = kSerializer.getDescriptor();
                SerialDescriptor descriptor4 = kSerializer2.getDescriptor();
                descriptor3.getClass();
                descriptor4.getClass();
                this.d = new hh4("kotlin.collections.HashMap", descriptor3, descriptor4);
                break;
        }
    }

    @Override // defpackage.k0
    public final Object a() {
        switch (this.c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // defpackage.k0
    public final int b(Object obj) {
        int size;
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // defpackage.k0
    public final Iterator c(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objD = jl1Var.D(getDescriptor(), i2, this.a, null);
        int iT = jl1Var.t(getDescriptor());
        if (iT != i2 + 1) {
            gha.i(jl5.e(i2, iT, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objD);
        KSerializer kSerializer = this.b;
        map.put(objD, (!zContainsKey || (kSerializer.getDescriptor().getKind() instanceof l68)) ? jl1Var.D(getDescriptor(), iT, kSerializer, null) : jl1Var.D(getDescriptor(), iT, kSerializer, s76.a(objD, map)));
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        switch (this.c) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.k0
    public final Object h(Object obj) {
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d(obj);
        SerialDescriptor descriptor = getDescriptor();
        kl1 kl1VarR = encoder.r(descriptor);
        Iterator itC = c(obj);
        int i2 = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i3 = i2 + 1;
            kl1VarR.e(getDescriptor(), i2, this.a, key);
            i2 += 2;
            kl1VarR.e(getDescriptor(), i3, this.b, value);
        }
        kl1VarR.c(descriptor);
    }

    public ih4(KSerializer kSerializer, KSerializer kSerializer2, byte b) {
        this.a = kSerializer;
        this.b = kSerializer2;
    }
}
