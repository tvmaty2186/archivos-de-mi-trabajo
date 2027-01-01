package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d81 {
    public final String a;
    public List b = EmptyList.INSTANCE;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public d81(String str) {
        this.a = str;
    }

    public static void a(d81 d81Var, String str, SerialDescriptor serialDescriptor) {
        EmptyList emptyList = EmptyList.INSTANCE;
        d81Var.getClass();
        serialDescriptor.getClass();
        emptyList.getClass();
        if (!d81Var.d.add(str)) {
            StringBuilder sbO = js1.o("Element with name '", str, "' is already registered in ");
            sbO.append(d81Var.a);
            throw new IllegalArgumentException(sbO.toString().toString());
        }
        d81Var.c.add(str);
        d81Var.e.add(serialDescriptor);
        d81Var.f.add(emptyList);
        d81Var.g.add(false);
    }
}
