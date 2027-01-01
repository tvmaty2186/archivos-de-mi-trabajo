package com.crazymaple.reelshort.baseread;

import android.util.SparseIntArray;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.f6b;
import defpackage.my5;
import defpackage.o02;
import defpackage.p02;
import defpackage.w7b;
import defpackage.y02;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends o02 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.view_book_read_guide, 1);
    }

    @Override // defpackage.o02
    public final List a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.liulishuo.okdownload.DataBinderMapperImpl());
        arrayList.add(new com.maplehouse.common.DataBinderMapperImpl());
        arrayList.add(new com.permissionx.guolindev.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // defpackage.o02
    public final w7b b(int i2, View view) {
        int i3 = a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                my5.h("view must have a tag");
            } else if (i3 == 1) {
                if ("layout/view_book_read_guide_0".equals(tag)) {
                    return new f6b(view);
                }
                zg0.p(y02.m(tag, "The tag for view_book_read_guide is invalid. Received: "));
                return null;
            }
        }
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
        Integer num = (Integer) p02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
