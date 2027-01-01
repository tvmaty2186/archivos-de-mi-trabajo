package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ek1 implements m59 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ek1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.m59
    public final Bundle a() {
        Pair[] pairArr;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ComponentActivity.c((ComponentActivity) obj);
            case 1:
                return ((w) obj).Y();
            default:
                x72 x72Var = (x72) obj;
                for (Map.Entry entry : b.p((LinkedHashMap) x72Var.e).entrySet()) {
                    x72Var.h((String) entry.getKey(), ((f0) ((as6) entry.getValue())).getValue());
                }
                for (Map.Entry entry2 : b.p((LinkedHashMap) x72Var.c).entrySet()) {
                    x72Var.h((String) entry2.getKey(), ((m59) entry2.getValue()).a());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) x72Var.b;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                return r32.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
