package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qt3 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zr6 c;

    public /* synthetic */ qt3(ArrayList arrayList, zr6 zr6Var, int i2) {
        this.a = i2;
        this.b = arrayList;
        this.c = zr6Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        zr6 zr6Var = this.c;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                e35 e35Var = (e35) obj;
                if (e35Var instanceof ot3) {
                    arrayList.add(e35Var);
                } else if (e35Var instanceof pt3) {
                    arrayList.remove(((pt3) e35Var).a);
                }
                zr6Var.setValue(Boxing.boxBoolean(!arrayList.isEmpty()));
                break;
            case 1:
                e35 e35Var2 = (e35) obj;
                if (e35Var2 instanceof bl4) {
                    arrayList.add(e35Var2);
                } else if (e35Var2 instanceof cl4) {
                    arrayList.remove(((cl4) e35Var2).a);
                }
                zr6Var.setValue(Boxing.boxBoolean(!arrayList.isEmpty()));
                break;
            default:
                e35 e35Var3 = (e35) obj;
                if (e35Var3 instanceof f68) {
                    arrayList.add(e35Var3);
                } else if (e35Var3 instanceof g68) {
                    arrayList.remove(((g68) e35Var3).a);
                } else if (e35Var3 instanceof e68) {
                    arrayList.remove(((e68) e35Var3).a);
                }
                zr6Var.setValue(Boxing.boxBoolean(!arrayList.isEmpty()));
                break;
        }
        return Unit.a;
    }
}
