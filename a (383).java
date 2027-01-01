package com.newleaf.app.android.victor.library.fragment;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import defpackage.jc7;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseVMFragment b;

    public /* synthetic */ a(BaseVMFragment baseVMFragment, int i2) {
        this.a = i2;
        this.b = baseVMFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        BaseVMFragment baseVMFragment = this.b;
        switch (i2) {
            case 0:
                HistoryNewFragment historyNewFragment = (HistoryNewFragment) baseVMFragment;
                if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof Pair)) {
                    Pair pair = (Pair) obj;
                    if ((pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                        Object second = pair.getSecond();
                        second.getClass();
                        Object first = pair.getFirst();
                        first.getClass();
                        historyNewFragment.l().h(null, null, new HistoryNewFragment$notifyItemCollect$1((String) second, historyNewFragment, ((Boolean) first).booleanValue(), null));
                        break;
                    }
                }
                break;
            default:
                NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) baseVMFragment;
                if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof Pair)) {
                    Pair pair2 = (Pair) obj;
                    if ((pair2.getFirst() instanceof Boolean) && (pair2.getSecond() instanceof String)) {
                        Object second2 = pair2.getSecond();
                        second2.getClass();
                        Object first2 = pair2.getFirst();
                        first2.getClass();
                        newHistoryViewAllFragment.l().h(null, null, new NewHistoryViewAllFragment$notifyItemCollect$1((String) second2, newHistoryViewAllFragment, ((Boolean) first2).booleanValue(), null));
                        break;
                    }
                }
                break;
        }
    }
}
