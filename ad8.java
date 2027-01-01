package defpackage;

import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.notification.PushItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ad8 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ ad8(ArrayList arrayList, int i2) {
        this.a = i2;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                PushConfigEntity pushConfigEntity = (PushConfigEntity) obj;
                pushConfigEntity.getClass();
                boolean z = false;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        PushItemBean pushItemBean = (PushItemBean) obj2;
                        if (Intrinsics.b(pushItemBean.getId(), pushConfigEntity.pushId) && Intrinsics.b(pushItemBean.getMessageHash(), pushConfigEntity.messageHash) && Intrinsics.b(pushItemBean.getGroupId(), pushConfigEntity.groupId)) {
                            z = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                List list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    arrayList.addAll(list);
                }
                return Unit.a;
        }
    }
}
