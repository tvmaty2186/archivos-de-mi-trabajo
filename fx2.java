package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.saveable.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fx2 implements m59 {
    public final /* synthetic */ int a;
    public final Object b;

    public fx2(n59 n59Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        n59Var.c("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.m59
    public final Bundle a() {
        Pair[] pairArr;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d59 d59Var = (d59) obj;
                LinkedHashMap linkedHashMapR = b.r(d59Var.b);
                loop1: for (Map.Entry entry : d59Var.c.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (list.size() != 1) {
                        int size = list.size();
                        ArrayList arrayList = new ArrayList(size);
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Object objInvoke = ((Function0) list.get(i3)).invoke();
                                if (objInvoke != null && !d59Var.b(objInvoke)) {
                                    zg0.u(a.a(objInvoke));
                                    linkedHashMapR = null;
                                    break;
                                }
                                arrayList.add(objInvoke);
                                i3++;
                            } else {
                                linkedHashMapR.put(str, arrayList);
                            }
                        }
                    } else {
                        Object objInvoke2 = ((Function0) list.get(0)).invoke();
                        if (objInvoke2 != null) {
                            if (!d59Var.b(objInvoke2)) {
                                zg0.u(a.a(objInvoke2));
                                linkedHashMapR = null;
                                break;
                            }
                            linkedHashMapR.put(str, cd1.e(objInvoke2));
                        } else {
                            continue;
                        }
                    }
                }
                Bundle bundle = new Bundle();
                for (Map.Entry entry2 : linkedHashMapR.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    List list2 = (List) entry2.getValue();
                    bundle.putParcelableArrayList(str2, list2 instanceof ArrayList ? (ArrayList) list2 : new ArrayList<>(list2));
                }
                return bundle;
            default:
                Map mapD = b.d();
                if (mapD.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList2 = new ArrayList(mapD.size());
                    for (Map.Entry entry3 : mapD.entrySet()) {
                        arrayList2.add(new Pair((String) entry3.getKey(), entry3.getValue()));
                    }
                    pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
                }
                Bundle bundleE = r32.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                List listQ0 = CollectionsKt.q0((LinkedHashSet) obj);
                listQ0.getClass();
                List list3 = listQ0;
                bundleE.putStringArrayList("classes_to_restore", list3 instanceof ArrayList ? (ArrayList) list3 : new ArrayList<>(list3));
                return bundleE;
        }
    }

    public void b(String str) {
        ((LinkedHashSet) this.b).add(str);
    }

    public fx2(d59 d59Var) {
        this.a = 0;
        this.b = d59Var;
    }
}
