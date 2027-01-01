package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class j18 implements SerialDescriptor, vx0 {
    public final String a;
    public final w64 b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f3358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f3359i;
    public final Lazy j;
    public final Lazy k;

    public j18(String str, w64 w64Var, int i2) {
        str.getClass();
        this.a = str;
        this.b = w64Var;
        this.c = i2;
        this.d = -1;
        String[] strArr = new String[i2];
        final int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            strArr[i4] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i5 = this.c;
        this.f = new List[i5];
        this.g = new boolean[i5];
        this.f3358h = b.d();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f3359i = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: i18
            public final /* synthetic */ j18 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i6 = i3;
                j18 j18Var = this.b;
                switch (i6) {
                    case 0:
                        w64 w64Var2 = j18Var.b;
                        return (w64Var2 == null || (kSerializerArrChildSerializers = w64Var2.childSerializers()) == null) ? hya.g : kSerializerArrChildSerializers;
                    case 1:
                        w64 w64Var3 = j18Var.b;
                        if (w64Var3 == null || (kSerializerArrTypeParametersSerializers = w64Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return qhc.p(arrayList);
                    default:
                        return Integer.valueOf(e94.A(j18Var, (SerialDescriptor[]) j18Var.j.getValue()));
                }
            }
        });
        final int i6 = 1;
        this.j = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: i18
            public final /* synthetic */ j18 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i7 = i6;
                j18 j18Var = this.b;
                switch (i7) {
                    case 0:
                        w64 w64Var2 = j18Var.b;
                        return (w64Var2 == null || (kSerializerArrChildSerializers = w64Var2.childSerializers()) == null) ? hya.g : kSerializerArrChildSerializers;
                    case 1:
                        w64 w64Var3 = j18Var.b;
                        if (w64Var3 == null || (kSerializerArrTypeParametersSerializers = w64Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return qhc.p(arrayList);
                    default:
                        return Integer.valueOf(e94.A(j18Var, (SerialDescriptor[]) j18Var.j.getValue()));
                }
            }
        });
        final int i7 = 2;
        this.k = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: i18
            public final /* synthetic */ j18 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i8 = i7;
                j18 j18Var = this.b;
                switch (i8) {
                    case 0:
                        w64 w64Var2 = j18Var.b;
                        return (w64Var2 == null || (kSerializerArrChildSerializers = w64Var2.childSerializers()) == null) ? hya.g : kSerializerArrChildSerializers;
                    case 1:
                        w64 w64Var3 = j18Var.b;
                        if (w64Var3 == null || (kSerializerArrTypeParametersSerializers = w64Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return qhc.p(arrayList);
                    default:
                        return Integer.valueOf(e94.A(j18Var, (SerialDescriptor[]) j18Var.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.vx0
    public final Set a() {
        return this.f3358h.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.f3358h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor d(int i2) {
        return ((KSerializer[]) this.f3359i.getValue())[i2].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j18) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.b(this.a, serialDescriptor.h()) && Arrays.equals((SerialDescriptor[]) this.j.getValue(), (SerialDescriptor[]) ((j18) obj).j.getValue())) {
                int iE = serialDescriptor.e();
                int i2 = this.c;
                if (i2 == iE) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (Intrinsics.b(d(i3).h(), serialDescriptor.d(i3).h()) && Intrinsics.b(d(i3).getKind(), serialDescriptor.d(i3).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.e[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        List list = this.f[i2];
        return list == null ? EmptyList.INSTANCE : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public c94 getKind() {
        return pz9.r;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i2) {
        return this.g[i2];
    }

    public final void j(String str, boolean z) {
        str.getClass();
        int i2 = this.d + 1;
        this.d = i2;
        String[] strArr = this.e;
        strArr[i2] = str;
        this.g[i2] = z;
        this.f[i2] = null;
        if (i2 == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                map.put(strArr[i3], Integer.valueOf(i3));
            }
            this.f3358h = map;
        }
    }

    public String toString() {
        return e94.N(this);
    }
}
