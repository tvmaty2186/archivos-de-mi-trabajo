package com.newleaf.app.android.victor.library.widget;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.viewmodel.e;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class NewMyListWatchListEditView$initRecyclerView$1$2 extends FunctionReferenceImpl implements Function1<SeriesCombineInfo, Unit> {
    public NewMyListWatchListEditView$initRecyclerView$1$2(Object obj) {
        super(1, obj, NewMyListWatchListEditView.class, "toggleSelection", "toggleSelection(Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;)V", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(SeriesCombineInfo seriesCombineInfo) {
        e eVar;
        seriesCombineInfo.getClass();
        NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) this.receiver;
        LinkedHashSet linkedHashSet = newMyListWatchListEditView.v;
        String id = seriesCombineInfo.getId();
        if (id == null || (eVar = newMyListWatchListEditView.viewModel) == null) {
            return;
        }
        boolean z = false;
        if (eVar.A) {
            eVar.A = false;
            linkedHashSet.clear();
            ObservableArrayList observableArrayList = eVar.w;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                String id2 = ((SeriesCombineInfo) t).getId();
                if (id2 != null) {
                    linkedHashSet.add(id2);
                }
            }
            linkedHashSet.remove(id);
        } else if (!linkedHashSet.add(id)) {
            linkedHashSet.remove(id);
        }
        if (eVar.y > 0 && linkedHashSet.size() == eVar.y) {
            z = true;
        }
        eVar.A = z;
        newMyListWatchListEditView.t();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SeriesCombineInfo) obj);
        return Unit.a;
    }
}
