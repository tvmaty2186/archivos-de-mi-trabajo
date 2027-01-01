package com.crazymaple.reelshort.novel;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import defpackage.f14;
import defpackage.ip5;
import defpackage.j9;
import defpackage.my5;
import defpackage.o02;
import defpackage.r02;
import defpackage.sw4;
import defpackage.vb5;
import defpackage.w7b;
import defpackage.wb5;
import defpackage.y02;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends o02 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_novel, 1);
        sparseIntArray.put(R.layout.fragment_novel_read, 2);
        sparseIntArray.put(R.layout.include_novel_title_bar, 3);
        sparseIntArray.put(R.layout.item_novel_color_layout, 4);
        sparseIntArray.put(R.layout.item_novel_pre_text, 5);
        sparseIntArray.put(R.layout.layout_novel_book_refresh, 6);
    }

    @Override // defpackage.o02
    public final List a() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.crazymaple.reelshort.baseread.DataBinderMapperImpl());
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
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_novel_0".equals(tag)) {
                            return new j9(view);
                        }
                        zg0.p(y02.m(tag, "The tag for activity_novel is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_novel_read_0".equals(tag)) {
                            return new f14(view);
                        }
                        zg0.p(y02.m(tag, "The tag for fragment_novel_read is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/include_novel_title_bar_0".equals(tag)) {
                            return new sw4(view);
                        }
                        zg0.p(y02.m(tag, "The tag for include_novel_title_bar is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_novel_color_layout_0".equals(tag)) {
                            return new vb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_novel_color_layout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_novel_pre_text_0".equals(tag)) {
                            return new wb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_novel_pre_text is invalid. Received: "));
                        return null;
                    case 6:
                        if (!"layout/layout_novel_book_refresh_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for layout_novel_book_refresh is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM = w7b.m(view, 7, null, ip5.y);
                        ip5 ip5Var = new ip5(null, view, (Group) objArrM[6], (AppCompatImageView) objArrM[4], (AppCompatImageView) objArrM[3], (LottieAnimationView) objArrM[2], (ConstraintLayout) objArrM[0], (RecyclerView) objArrM[1], (AppCompatTextView) objArrM[5]);
                        ip5Var.x = -1L;
                        ip5Var.u.setTag(null);
                        ip5Var.v.setTag(null);
                        view.setTag(R.id.dataBinding, ip5Var);
                        ip5Var.k();
                        return ip5Var;
                }
            }
            my5.h("view must have a tag");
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
        Integer num = (Integer) r02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
