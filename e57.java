package defpackage;

import android.animation.ObjectAnimator;
import android.util.SparseArray;
import android.view.View;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e57 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewVipListView b;

    public /* synthetic */ e57(NewVipListView newVipListView, int i2) {
        this.a = i2;
        this.b = newVipListView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewVipListView newVipListView = this.b;
        switch (i2) {
            case 0:
                int i3 = NewVipListView.q;
                newVipListView.i();
                break;
            default:
                int i4 = NewVipListView.q;
                newVipListView.getClass();
                ArrayList arrayList = new ArrayList();
                SparseArray sparseArray = newVipListView.o;
                int size = sparseArray.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        break;
                    }
                    sparseArray.keyAt(i5);
                    ObjectAnimator objectAnimator = (ObjectAnimator) sparseArray.valueAt(i5);
                    Object target = objectAnimator.getTarget();
                    View view = target instanceof View ? (View) target : null;
                    if (Intrinsics.b(view != null ? view.getTag() : null, "discount")) {
                        arrayList.add(objectAnimator);
                    }
                    i5++;
                }
                if (arrayList.isEmpty()) {
                    int size2 = sparseArray.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        sparseArray.keyAt(i6);
                        ObjectAnimator objectAnimator2 = (ObjectAnimator) sparseArray.valueAt(i6);
                        Object target2 = objectAnimator2.getTarget();
                        View view2 = target2 instanceof View ? (View) target2 : null;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        objectAnimator2.start();
                    }
                } else {
                    int size3 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ObjectAnimator objectAnimator3 = (ObjectAnimator) obj;
                        Object target3 = objectAnimator3.getTarget();
                        View view3 = target3 instanceof View ? (View) target3 : null;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        objectAnimator3.start();
                    }
                }
                break;
        }
        return Unit.a;
    }
}
