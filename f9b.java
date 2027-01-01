package defpackage;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f9b {
    public final ReactViewGroup a;
    public int b;
    public int[] c;

    public f9b(ReactViewGroup reactViewGroup) {
        this.a = reactViewGroup;
    }

    public final int a(int i2, int i3) {
        ReactViewGroup reactViewGroup;
        int[] iArr = this.c;
        if (iArr != null && (i3 >= iArr.length || iArr[i3] >= i2)) {
            xi3.p("ReactNative", "getChildDrawingOrder index out of bounds! Please check any custom view manipulations you may have done. childCount = %d, index = %d", Integer.valueOf(i2), Integer.valueOf(i3));
            b();
        }
        if (iArr == null) {
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (true) {
                reactViewGroup = this.a;
                if (i4 >= i2) {
                    break;
                }
                arrayList.add(reactViewGroup.getChildAt(i4));
                i4++;
            }
            gd1.r(arrayList, new si1(new lm4(17), 4));
            int[] iArr2 = new int[i2];
            for (int i5 = 0; i5 < i2; i5++) {
                Object obj = arrayList.get(i5);
                obj.getClass();
                iArr2[i5] = reactViewGroup.indexOfChild((View) obj);
            }
            this.c = iArr2;
            iArr = iArr2;
        }
        return iArr[i3];
    }

    public final void b() {
        this.b = 0;
        ReactViewGroup reactViewGroup = this.a;
        int childCount = reactViewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = reactViewGroup.getChildAt(i2);
            ViewGroupManager.Companion.getClass();
            if (i9b.a(childAt) != null) {
                this.b++;
            }
        }
        this.c = null;
    }
}
