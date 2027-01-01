package defpackage;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nc9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ nc9(ArrayList arrayList, int i2) {
        this.a = i2;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = 0;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                return ((KType) arrayList.get(0)).getClassifier();
            case 1:
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((ViewManager) obj).invalidate();
                }
                return Unit.a;
            default:
                int size2 = arrayList.size();
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ViewManager) obj2).trimMemory();
                }
                return Unit.a;
        }
    }
}
