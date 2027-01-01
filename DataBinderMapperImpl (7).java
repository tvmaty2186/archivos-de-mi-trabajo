package com.crazymaple.reelshort.comic;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import defpackage.d7;
import defpackage.fz3;
import defpackage.io5;
import defpackage.j75;
import defpackage.ko5;
import defpackage.mo5;
import defpackage.my5;
import defpackage.o02;
import defpackage.ow4;
import defpackage.q02;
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
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_comic, 1);
        sparseIntArray.put(R.layout.fragment_comic_read, 2);
        sparseIntArray.put(R.layout.include_comic_title_bar, 3);
        sparseIntArray.put(R.layout.item_comic_pre_image, 4);
        sparseIntArray.put(R.layout.layout_comic_book_refresh, 5);
        sparseIntArray.put(R.layout.layout_comic_item_load_fail_view, 6);
        sparseIntArray.put(R.layout.layout_comic_item_load_fail_view_small, 7);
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
                        if ("layout/activity_comic_0".equals(tag)) {
                            return new d7(view);
                        }
                        zg0.p(y02.m(tag, "The tag for activity_comic is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_comic_read_0".equals(tag)) {
                            return new fz3(view);
                        }
                        zg0.p(y02.m(tag, "The tag for fragment_comic_read is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/include_comic_title_bar_0".equals(tag)) {
                            return new ow4(view);
                        }
                        zg0.p(y02.m(tag, "The tag for include_comic_title_bar is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_comic_pre_image_0".equals(tag)) {
                            return new j75(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_comic_pre_image is invalid. Received: "));
                        return null;
                    case 5:
                        if (!"layout/layout_comic_book_refresh_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for layout_comic_book_refresh is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM = w7b.m(view, 7, null, io5.y);
                        io5 io5Var = new io5(null, view, (Group) objArrM[6], (AppCompatImageView) objArrM[4], (AppCompatImageView) objArrM[3], (LottieAnimationView) objArrM[1], (ConstraintLayout) objArrM[0], (RecyclerView) objArrM[2], (AppCompatTextView) objArrM[5]);
                        io5Var.x = -1L;
                        io5Var.u.setTag(null);
                        view.setTag(R.id.dataBinding, io5Var);
                        io5Var.k();
                        return io5Var;
                    case 6:
                        if (!"layout/layout_comic_item_load_fail_view_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for layout_comic_item_load_fail_view is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM2 = w7b.m(view, 4, null, ko5.u);
                        ko5 ko5Var = new ko5(null, view, (AppCompatTextView) objArrM2[2], (LinearLayout) objArrM2[1], (LottieAnimationView) objArrM2[3]);
                        ko5Var.t = -1L;
                        ((ConstraintLayout) objArrM2[0]).setTag(null);
                        view.setTag(R.id.dataBinding, ko5Var);
                        ko5Var.k();
                        return ko5Var;
                    case 7:
                        if (!"layout/layout_comic_item_load_fail_view_small_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for layout_comic_item_load_fail_view_small is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM3 = w7b.m(view, 3, null, mo5.t);
                        mo5 mo5Var = new mo5(null, view, (LinearLayout) objArrM3[1], (LottieAnimationView) objArrM3[2]);
                        mo5Var.s = -1L;
                        ((ConstraintLayout) objArrM3[0]).setTag(null);
                        view.setTag(R.id.dataBinding, mo5Var);
                        mo5Var.k();
                        return mo5Var;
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
        Integer num = (Integer) q02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
