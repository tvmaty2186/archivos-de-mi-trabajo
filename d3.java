package defpackage;

import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends yia {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3(Iterator it, int i2) {
        super(it);
        this.b = i2;
    }

    @Override // defpackage.yia
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                return ((o6a) obj).getValue();
            case 1:
                return ((Map.Entry) obj).getValue();
            case 2:
                return new qq6((Map.Entry) obj);
            case 3:
                return ((wq6) obj).getElement();
            default:
                return MutableClassToInstanceMap.checkedEntry((Map.Entry) obj);
        }
    }
}
