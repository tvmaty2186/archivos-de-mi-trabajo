package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sk5 extends lk5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4132i;
    public boolean j;

    @Override // defpackage.lk5
    public final b K() {
        return new c((LinkedHashMap) this.f3570h);
    }

    @Override // defpackage.lk5
    public final void N(String str, b bVar) {
        str.getClass();
        bVar.getClass();
        if (!this.j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3570h;
            String str2 = this.f4132i;
            if (str2 == null) {
                Intrinsics.h("tag");
                throw null;
            }
            linkedHashMap.put(str2, bVar);
            this.j = true;
            return;
        }
        if (bVar instanceof d) {
            this.f4132i = ((d) bVar).b();
            this.j = false;
        } else {
            if (bVar instanceof c) {
                throw in7.e(fk5.b);
            }
            if (bVar instanceof a) {
                throw in7.e(hj5.b);
            }
            l2c.g();
        }
    }
}
