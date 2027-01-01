package com.maplehouse.common;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import defpackage.bm2;
import defpackage.cm2;
import defpackage.dl2;
import defpackage.hj2;
import defpackage.hl2;
import defpackage.ij2;
import defpackage.jl2;
import defpackage.kl2;
import defpackage.mi1;
import defpackage.my5;
import defpackage.n75;
import defpackage.ni1;
import defpackage.o02;
import defpackage.oj2;
import defpackage.t02;
import defpackage.uj2;
import defpackage.uw4;
import defpackage.w7b;
import defpackage.xh1;
import defpackage.y02;
import defpackage.yl2;
import defpackage.zg0;
import defpackage.zl2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class DataBinderMapperImpl extends o02 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(14);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.common_dialog_new_layout, 1);
        sparseIntArray.put(R.layout.common_view_back, 2);
        sparseIntArray.put(R.layout.common_view_load_fail_error, 3);
        sparseIntArray.put(R.layout.dialog_choose_pay_method_layout, 4);
        sparseIntArray.put(R.layout.dialog_common_view_loading, 5);
        sparseIntArray.put(R.layout.dialog_custom_share, 6);
        sparseIntArray.put(R.layout.dialog_pay_item_layout, 7);
        sparseIntArray.put(R.layout.dialog_pay_retention_layout, 8);
        sparseIntArray.put(R.layout.dialog_payment_protection_layout, 9);
        sparseIntArray.put(R.layout.dialog_recharge_confirm_layout, 10);
        sparseIntArray.put(R.layout.dialog_recharge_method_v2_item_layout, 11);
        sparseIntArray.put(R.layout.dialog_recharge_method_v2_layout, 12);
        sparseIntArray.put(R.layout.include_title_bar, 13);
        sparseIntArray.put(R.layout.item_custom_share_layout, 14);
    }

    @Override // defpackage.o02
    public final List a() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.liulishuo.okdownload.DataBinderMapperImpl());
        arrayList.add(new com.permissionx.guolindev.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // defpackage.o02
    public final w7b b(int i2, View view) {
        int i3 = a.get(i2);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            my5.h("view must have a tag");
            return null;
        }
        switch (i3) {
            case 1:
                if ("layout/common_dialog_new_layout_0".equals(tag)) {
                    return new xh1(view);
                }
                zg0.p(y02.m(tag, "The tag for common_dialog_new_layout is invalid. Received: "));
                return null;
            case 2:
                if ("layout/common_view_back_0".equals(tag)) {
                    return new mi1(view);
                }
                zg0.p(y02.m(tag, "The tag for common_view_back is invalid. Received: "));
                return null;
            case 3:
                if ("layout/common_view_load_fail_error_0".equals(tag)) {
                    return new ni1(view);
                }
                zg0.p(y02.m(tag, "The tag for common_view_load_fail_error is invalid. Received: "));
                return null;
            case 4:
                if ("layout-land/dialog_choose_pay_method_layout_0".equals(tag)) {
                    Object[] objArrM = w7b.m(view, 18, null, ij2.L);
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[7];
                    ImageView imageView = (ImageView) objArrM[2];
                    ij2 ij2Var = new ij2(null, view, constraintLayout, constraintLayout2, null, imageView, (ImageView) objArrM[8], (FrameLayout) objArrM[0], (RecyclerView) objArrM[16], null, (TextView) objArrM[5], (TextView) objArrM[15], null, (TextView) objArrM[6], (TextView) objArrM[1], (TextView) objArrM[17], (AppCompatTextView) objArrM[14], (ObliqueLineTextView) objArrM[11], (TextView) objArrM[10], (TextView) objArrM[9], (View) objArrM[13], (View) objArrM[12]);
                    ij2Var.K = -1L;
                    ij2Var.v.setTag(null);
                    view.setTag(R.id.dataBinding, ij2Var);
                    ij2Var.k();
                    return ij2Var;
                }
                if (!"layout/dialog_choose_pay_method_layout_0".equals(tag)) {
                    zg0.p(y02.m(tag, "The tag for dialog_choose_pay_method_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 23, null, hj2.L);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM2[3];
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM2[11];
                ImageView imageView2 = (ImageView) objArrM2[8];
                ImageView imageView3 = (ImageView) objArrM2[2];
                ImageView imageView4 = (ImageView) objArrM2[12];
                hj2 hj2Var = new hj2(null, view, constraintLayout3, constraintLayout4, imageView2, imageView3, imageView4, null, (RecyclerView) objArrM2[21], (TextView) objArrM2[9], (TextView) objArrM2[6], (TextView) objArrM2[20], (TextView) objArrM2[7], (TextView) objArrM2[10], (TextView) objArrM2[1], (TextView) objArrM2[22], (AppCompatTextView) objArrM2[18], (ObliqueLineTextView) objArrM2[15], (TextView) objArrM2[14], (TextView) objArrM2[13], (View) objArrM2[17], (View) objArrM2[16]);
                hj2Var.K = -1L;
                ((ConstraintLayout) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, hj2Var);
                hj2Var.k();
                return hj2Var;
            case 5:
                if ("layout/dialog_common_view_loading_0".equals(tag)) {
                    return new oj2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_common_view_loading is invalid. Received: "));
                return null;
            case 6:
                if ("layout/dialog_custom_share_0".equals(tag)) {
                    return new uj2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_custom_share is invalid. Received: "));
                return null;
            case 7:
                if ("layout/dialog_pay_item_layout_0".equals(tag)) {
                    return new dl2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_pay_item_layout is invalid. Received: "));
                return null;
            case 8:
                if ("layout/dialog_pay_retention_layout_0".equals(tag)) {
                    return new hl2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_pay_retention_layout is invalid. Received: "));
                return null;
            case 9:
                if ("layout-land/dialog_payment_protection_layout_0".equals(tag)) {
                    Object[] objArrM3 = w7b.m(view, 3, null, kl2.u);
                    kl2 kl2Var = new kl2(null, view, (LinearLayout) objArrM3[1], (FrameLayout) objArrM3[0], (FrameLayout) objArrM3[2]);
                    kl2Var.t = -1L;
                    kl2Var.r.setTag(null);
                    view.setTag(R.id.dataBinding, kl2Var);
                    kl2Var.k();
                    return kl2Var;
                }
                if (!"layout/dialog_payment_protection_layout_0".equals(tag)) {
                    zg0.p(y02.m(tag, "The tag for dialog_payment_protection_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 2, null, jl2.u);
                jl2 jl2Var = new jl2(null, view, null, null, (FrameLayout) objArrM4[1]);
                jl2Var.t = -1L;
                ((LinearLayout) objArrM4[0]).setTag(null);
                view.setTag(R.id.dataBinding, jl2Var);
                jl2Var.k();
                return jl2Var;
            case 10:
                if ("layout/dialog_recharge_confirm_layout_0".equals(tag)) {
                    return new yl2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_recharge_confirm_layout is invalid. Received: "));
                return null;
            case 11:
                if ("layout/dialog_recharge_method_v2_item_layout_0".equals(tag)) {
                    return new zl2(view);
                }
                zg0.p(y02.m(tag, "The tag for dialog_recharge_method_v2_item_layout is invalid. Received: "));
                return null;
            case 12:
                if ("layout-land/dialog_recharge_method_v2_layout_0".equals(tag)) {
                    Object[] objArrM5 = w7b.m(view, 31, null, cm2.R);
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrM5[6];
                    ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrM5[14];
                    ImageView imageView5 = (ImageView) objArrM5[11];
                    ImageView imageView6 = (ImageView) objArrM5[3];
                    ImageView imageView7 = (ImageView) objArrM5[30];
                    ImageView imageView8 = (ImageView) objArrM5[16];
                    cm2 cm2Var = new cm2(null, view, constraintLayout5, constraintLayout6, imageView5, imageView6, imageView7, imageView8, (ConstraintLayout) objArrM5[27], (LinearLayout) objArrM5[2], (NestedScrollView) objArrM5[5], (View) objArrM5[1], (FrameLayout) objArrM5[0], (MaxHeightRecyclerView) objArrM5[24], (TextView) objArrM5[12], (TextView) objArrM5[9], (TextView) objArrM5[29], (TextView) objArrM5[23], (TextView) objArrM5[10], (TextView) objArrM5[13], (TextView) objArrM5[4], (TextView) objArrM5[25], (AppCompatTextView) objArrM5[21], (ObliqueLineTextView) objArrM5[19], (TextView) objArrM5[18], (TextView) objArrM5[17], (View) objArrM5[20], null);
                    cm2Var.Q = -1L;
                    cm2Var.A.setTag(null);
                    view.setTag(R.id.dataBinding, cm2Var);
                    cm2Var.k();
                    return cm2Var;
                }
                if (!"layout/dialog_recharge_method_v2_layout_0".equals(tag)) {
                    zg0.p(y02.m(tag, "The tag for dialog_recharge_method_v2_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM6 = w7b.m(view, 30, null, bm2.R);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrM6[5];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrM6[13];
                ImageView imageView9 = (ImageView) objArrM6[10];
                ImageView imageView10 = (ImageView) objArrM6[1];
                ImageView imageView11 = (ImageView) objArrM6[29];
                ImageView imageView12 = (ImageView) objArrM6[15];
                bm2 bm2Var = new bm2(null, view, constraintLayout7, constraintLayout8, imageView9, imageView10, imageView11, imageView12, (ConstraintLayout) objArrM6[26], (LinearLayout) objArrM6[2], (NestedScrollView) objArrM6[4], (View) objArrM6[0], null, (MaxHeightRecyclerView) objArrM6[23], (TextView) objArrM6[11], (TextView) objArrM6[8], (TextView) objArrM6[28], (TextView) objArrM6[22], (TextView) objArrM6[9], (TextView) objArrM6[12], (TextView) objArrM6[3], (TextView) objArrM6[24], (AppCompatTextView) objArrM6[20], (ObliqueLineTextView) objArrM6[18], (TextView) objArrM6[17], (TextView) objArrM6[16], (View) objArrM6[19], (View) objArrM6[25]);
                bm2Var.Q = -1L;
                bm2Var.z.setTag(null);
                view.setTag(R.id.dataBinding, bm2Var);
                bm2Var.k();
                return bm2Var;
            case 13:
                if ("layout/include_title_bar_0".equals(tag)) {
                    return new uw4(view);
                }
                zg0.p(y02.m(tag, "The tag for include_title_bar is invalid. Received: "));
                return null;
            case 14:
                if ("layout/item_custom_share_layout_0".equals(tag)) {
                    return new n75(view);
                }
                zg0.p(y02.m(tag, "The tag for item_custom_share_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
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
        Integer num = (Integer) t02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
