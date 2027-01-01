package defpackage;

import androidx.activity.result.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ga extends ca {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ z9 d;

    public /* synthetic */ ga(a aVar, String str, z9 z9Var, int i2) {
        this.a = i2;
        this.b = aVar;
        this.c = str;
        this.d = z9Var;
    }

    @Override // defpackage.ca
    public final void b(Object obj) {
        int i2 = this.a;
        z9 z9Var = this.d;
        String str = this.c;
        a aVar = this.b;
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = aVar.b;
                ArrayList arrayList = aVar.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    ed6.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", z9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    aVar.b(iIntValue, z9Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = aVar.d;
                Object obj3 = aVar.b.get(str);
                if (obj3 == null) {
                    ed6.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", z9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    aVar.b(iIntValue2, z9Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    @Override // defpackage.ca
    public final void c() {
        int i2 = this.a;
        String str = this.c;
        a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.f(str);
                break;
            default:
                aVar.f(str);
                break;
        }
    }
}
