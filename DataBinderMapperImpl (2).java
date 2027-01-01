package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import defpackage.my5;
import defpackage.o02;
import defpackage.w02;
import defpackage.w7b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class DataBinderMapperImpl extends o02 {
    public static final SparseIntArray a = new SparseIntArray(0);

    @Override // defpackage.o02
    public final List a() {
        return new ArrayList(0);
    }

    @Override // defpackage.o02
    public final w7b b(int i2, View view) {
        if (a.get(i2) <= 0 || view.getTag() != null) {
            return null;
        }
        my5.h("view must have a tag");
        return null;
    }

    @Override // defpackage.o02
    public final w7b c(View[] viewArr, int i2) {
        if (viewArr.length != 0 && a.get(i2) > 0 && viewArr[0].getTag() == null) {
            my5.h("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.o02
    public final int d(String str) {
        Integer num = (Integer) w02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
