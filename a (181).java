package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.a;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.ds5;
import defpackage.ea;
import defpackage.fa;
import defpackage.ga;
import defpackage.ih1;
import defpackage.qh1;
import defpackage.qr5;
import defpackage.rn1;
import defpackage.rv;
import defpackage.y64;
import defpackage.y9;
import defpackage.z9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i2, int i3, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        ea eaVar = (ea) this.e.get(str);
        if ((eaVar != null ? eaVar.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                eaVar.a.onActivityResult(eaVar.b.c(i3, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new ActivityResult(i3, intent));
        return true;
    }

    public abstract void b(int i2, z9 z9Var, Object obj);

    public final ga c(String str, z9 z9Var, y9 y9Var) {
        e(str);
        this.e.put(str, new ea(z9Var, y9Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            y9Var.onActivityResult(obj);
        }
        Bundle bundle = this.g;
        ActivityResult activityResult = (ActivityResult) rv.K(bundle, str, ActivityResult.class);
        if (activityResult != null) {
            bundle.remove(str);
            y9Var.onActivityResult(z9Var.c(activityResult.getResultCode(), activityResult.getData()));
        }
        return new ga(this, str, z9Var, 1);
    }

    public final ga d(final String str, ds5 ds5Var, final z9 z9Var, final y9 y9Var) {
        str.getClass();
        z9Var.getClass();
        y9Var.getClass();
        qr5 lifecycle = ds5Var.getLifecycle();
        if (lifecycle.b().isAtLeast(Lifecycle$State.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(ds5Var);
            Lifecycle$State lifecycle$StateB = lifecycle.b();
            sb.append(" is attempting to register while current state is ");
            sb.append(lifecycle$StateB);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        e(str);
        LinkedHashMap linkedHashMap = this.c;
        fa faVar = (fa) linkedHashMap.get(str);
        if (faVar == null) {
            faVar = new fa(lifecycle);
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: da
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(ds5 ds5Var2, Lifecycle$Event lifecycle$Event) {
                ds5Var2.getClass();
                lifecycle$Event.getClass();
                Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_START;
                a aVar = this.a;
                String str2 = str;
                if (lifecycle$Event2 != lifecycle$Event) {
                    if (Lifecycle$Event.ON_STOP == lifecycle$Event) {
                        aVar.e.remove(str2);
                        return;
                    } else {
                        if (Lifecycle$Event.ON_DESTROY == lifecycle$Event) {
                            aVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = aVar.e;
                Bundle bundle = aVar.g;
                LinkedHashMap linkedHashMap3 = aVar.f;
                z9 z9Var2 = z9Var;
                y9 y9Var2 = y9Var;
                linkedHashMap2.put(str2, new ea(z9Var2, y9Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    y9Var2.onActivityResult(obj);
                }
                ActivityResult activityResult = (ActivityResult) rv.K(bundle, str2, ActivityResult.class);
                if (activityResult != null) {
                    bundle.remove(str2);
                    y9Var2.onActivityResult(z9Var2.c(activityResult.getResultCode(), activityResult.getData()));
                }
            }
        };
        faVar.a.a(lifecycleEventObserver);
        faVar.b.add(lifecycleEventObserver);
        linkedHashMap.put(str, faVar);
        return new ga(this, str, z9Var, 0);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        ActivityResultRegistry$generateRandomNumber$1 activityResultRegistry$generateRandomNumber$1 = new Function0<Integer>() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(Random.Default.nextInt(2147418112) + 65536);
            }
        };
        activityResultRegistry$generateRandomNumber$1.getClass();
        for (Number number : new rn1(new y64(activityResultRegistry$generateRandomNumber$1, new ih1(9, activityResultRegistry$generateRandomNumber$1)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        qh1.d("Sequence contains no element matching the predicate.");
    }

    public final void f(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Objects.toString((ActivityResult) rv.K(bundle, str, ActivityResult.class));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        fa faVar = (fa) linkedHashMap2.get(str);
        if (faVar != null) {
            ArrayList arrayList = faVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                faVar.a.c((LifecycleEventObserver) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
