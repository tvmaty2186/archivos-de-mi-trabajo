package com.newleaf.app.android.victor.player.dialog.beforeComplete;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.TagRecommendBean;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.aj0;
import defpackage.be;
import defpackage.bj0;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.f0;
import defpackage.g9b;
import defpackage.goa;
import defpackage.h9b;
import defpackage.hb;
import defpackage.jr0;
import defpackage.lg;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.nl2;
import defpackage.qj1;
import defpackage.rv;
import defpackage.tv7;
import defpackage.uv7;
import defpackage.vi0;
import defpackage.wv7;
import defpackage.x94;
import defpackage.xi0;
import defpackage.yi0;
import defpackage.z69;
import defpackage.zi0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/beforeComplete/BeforeCompleteRecommendDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lnl2;", "Lqj1;", "<init>", "()V", "yi0", "zi0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeforeCompleteRecommendDialog extends BottomSheetVMDialogFragment<nl2, qj1> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public uv7 f2201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public tv7 f2202i;
    public wv7 j;
    public ValueAnimator g = ValueAnimator.ofInt(0, 3000);
    public int k = 30007;
    public int l = 3;

    public static void y(View view, boolean z) {
        if (view instanceof ViewGroup) {
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).setNestedScrollingEnabled(z);
                return;
            }
            h9b h9bVar = new h9b((ViewGroup) view);
            while (h9bVar.hasNext()) {
                y((View) h9bVar.next(), z);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int n() {
        return (this.e == null || ((qj1) p()).g != 1) ? 4 : 3;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.N(5);
        }
        tv7 tv7Var = this.f2202i;
        if (tv7Var != null) {
            tv7Var.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        this.l = bottomSheetBehavior != null ? bottomSheetBehavior.L : 3;
        super.onPause();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        BottomSheetBehavior bottomSheetBehavior;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        int i2 = this.l;
        if ((i2 == 3 || i2 == 4) && (bottomSheetBehavior = this.d) != null) {
            bottomSheetBehavior.N(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int q() {
        return ((qj1) p()).g == 1 ? super.q() : (int) (z69.h() * 0.4f);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_play_before_recommend;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((qj1) p()).g = arguments.getInt("dialogType", 1);
            ((qj1) p()).f3973i = (RecommendBook) arguments.getSerializable("book");
            ((qj1) p()).j = (EpisodeEntity) arguments.getSerializable("episodeEntity");
            qj1 qj1Var = (qj1) p();
            String string = arguments.getString("playTraceId");
            if (string == null) {
                string = "";
            }
            qj1Var.k = string;
        }
        RecommendBook recommendBook = ((qj1) p()).f3973i;
        List<TagRecommendBean> tag_list = recommendBook != null ? recommendBook.getTag_list() : null;
        if (tag_list == null || tag_list.isEmpty()) {
            ((qj1) p()).g = 1;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        Object next;
        ArrayList arrayList;
        l();
        final int i2 = 0;
        rv.Y(this, new vi0(this, 0));
        RecommendBook recommendBook = ((qj1) p()).f3973i;
        final int i3 = 1;
        int i4 = 8;
        if (recommendBook != null) {
            ((nl2) o()).y.setText(recommendBook.getBook_title());
            if (recommendBook.getScore() > 0) {
                ((nl2) o()).z.setText(mq5.R(recommendBook.getScore()));
            } else {
                TextView textView = ((nl2) o()).z;
                textView.getClass();
                textView.setVisibility(8);
            }
            Set set = x94.a;
            String book_pic = recommendBook.getBook_pic();
            RoundImageView roundImageView = ((nl2) o()).r;
            roundImageView.getClass();
            x94.g(book_pic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(148.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(111.0f)), null, null, 6, null), 4056);
            List<String> tag = recommendBook.getTag();
            Context context = getContext();
            if (context != null) {
                ExpandableFlowLayout expandableFlowLayout = ((nl2) o()).v;
                expandableFlowLayout.getClass();
                expandableFlowLayout.setVisibility((tag == null || !(tag.isEmpty() ^ true)) ? 8 : 0);
                ((nl2) o()).v.post(new be(this, i4, tag, context));
            }
        }
        RelativeLayout relativeLayout = ((nl2) o()).t;
        relativeLayout.getClass();
        jr0.L(new Function0(this) { // from class: wi0
            public final /* synthetic */ BeforeCompleteRecommendDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = this.b;
                switch (i5) {
                    case 0:
                        RecommendBook recommendBook2 = ((qj1) beforeCompleteRecommendDialog.p()).f3973i;
                        if (recommendBook2 != null) {
                            beforeCompleteRecommendDialog.z("play_click", null);
                            wv7 wv7Var = beforeCompleteRecommendDialog.j;
                            if (wv7Var != null) {
                                wv7Var.invoke(recommendBook2, ji1.j(1, beforeCompleteRecommendDialog.k, 1), Integer.valueOf(beforeCompleteRecommendDialog.k));
                            }
                        }
                        beforeCompleteRecommendDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        beforeCompleteRecommendDialog.z("close", null);
                        beforeCompleteRecommendDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, relativeLayout);
        if (((qj1) p()).g == 2) {
            ((nl2) o()).d.getLayoutParams().height = (int) (z69.h() * 0.8f);
            BottomSheetBehavior bottomSheetBehavior = this.d;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.M((int) (z69.h() * 0.4f));
            }
            View view = ((nl2) o()).x;
            view.getClass();
            view.setVisibility(0);
            ImageView imageView = ((nl2) o()).q;
            imageView.getClass();
            imageView.setVisibility(8);
            RecommendBook recommendBook2 = ((qj1) p()).f3973i;
            List<TagRecommendBean> tag_list = recommendBook2 != null ? recommendBook2.getTag_list() : null;
            if (tag_list != null) {
                List<TagRecommendBean> list = tag_list;
                arrayList = new ArrayList(dd1.o(list, 10));
                int i5 = 0;
                for (Object obj : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        cd1.n();
                        throw null;
                    }
                    TagRecommendBean tagRecommendBean = (TagRecommendBean) obj;
                    String tagId = tagRecommendBean.getTagId();
                    String tagName = tagRecommendBean.getTagName();
                    boolean z = i5 == 0;
                    tagId.getClass();
                    zi0 zi0Var = new zi0();
                    zi0Var.a = tagId;
                    zi0Var.b = tagName;
                    zi0Var.c = z;
                    arrayList.add(zi0Var);
                    i5 = i6;
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                ConstraintLayout constraintLayout = ((nl2) o()).w;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
            } else {
                ((nl2) o()).u.setRightFadingEdge(false);
                ((nl2) o()).u.setData(arrayList);
                ((nl2) o()).u.setSelectAction(new hb(5, this, arrayList));
                ((nl2) o()).C.setOffscreenPageLimit(2);
                ((nl2) o()).C.setUserInputEnabled(false);
                ((nl2) o()).C.setAdapter(new yi0(this, arrayList));
                ((nl2) o()).C.setCurrentItem(0);
            }
            ((nl2) o()).d.requestLayout();
            this.k = 30007;
        } else {
            BottomSheetBehavior bottomSheetBehavior2 = this.d;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.K = false;
            }
            ImageView imageView2 = ((nl2) o()).q;
            imageView2.getClass();
            imageView2.setVisibility(0);
            View view2 = ((nl2) o()).x;
            view2.getClass();
            view2.setVisibility(8);
            ConstraintLayout constraintLayout2 = ((nl2) o()).w;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(8);
            this.k = 30008;
        }
        ((nl2) o()).s.setMax(3000);
        this.g.addUpdateListener(new lg(this, 2));
        this.g.setDuration(3000L);
        this.g.start();
        BottomSheetBehavior bottomSheetBehavior3 = this.d;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.w(new aj0(this, i2));
        }
        goa.n(new Function0(this) { // from class: wi0
            public final /* synthetic */ BeforeCompleteRecommendDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i3;
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = this.b;
                switch (i7) {
                    case 0:
                        RecommendBook recommendBook3 = ((qj1) beforeCompleteRecommendDialog.p()).f3973i;
                        if (recommendBook3 != null) {
                            beforeCompleteRecommendDialog.z("play_click", null);
                            wv7 wv7Var = beforeCompleteRecommendDialog.j;
                            if (wv7Var != null) {
                                wv7Var.invoke(recommendBook3, ji1.j(1, beforeCompleteRecommendDialog.k, 1), Integer.valueOf(beforeCompleteRecommendDialog.k));
                            }
                        }
                        beforeCompleteRecommendDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        beforeCompleteRecommendDialog.z("close", null);
                        beforeCompleteRecommendDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, ((nl2) o()).q);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new xi0(this, i2));
        }
        ViewPager2 viewPager2 = ((nl2) o()).C;
        viewPager2.getClass();
        Iterator it = new g9b(viewPager2).iterator();
        do {
            h9b h9bVar = (h9b) it;
            if (!h9bVar.hasNext()) {
                next = null;
                break;
            }
            next = h9bVar.next();
        } while (!(((View) next) instanceof RecyclerView));
        View view3 = (View) next;
        if (view3 != null) {
            RecyclerView recyclerView = (RecyclerView) view3;
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setOverScrollMode(2);
        }
        viewPager2.b(new bj0(this, i2));
        z("show", null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return qj1.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
        ((qj1) p()).f3972h.observe(getViewLifecycleOwner(), new f0(3, new vi0(this, 1)));
    }

    public final void z(String str, String str2) {
        String book_id;
        EpisodeEntity episodeEntity = ((qj1) p()).j;
        if (episodeEntity != null) {
            c cVar = lt8.a;
            RecommendBook recommendBook = ((qj1) p()).f3973i;
            if (recommendBook == null || (book_id = recommendBook.getBook_id()) == null) {
                book_id = "";
            }
            String str3 = book_id;
            String book_id2 = episodeEntity.getBook_id();
            String chapter_id = episodeEntity.getChapter_id();
            int serial_number = episodeEntity.getSerial_number();
            int i2 = ((qj1) p()).g == 1 ? 5 : 4;
            String str4 = ((qj1) p()).k;
            RecommendBook recommendBook2 = ((qj1) p()).f3973i;
            c.X0(cVar, str, str3, book_id2, chapter_id, serial_number, i2, 1, null, null, null, str4, recommendBook2 != null ? recommendBook2.getReport() : null, str2, 896);
        }
    }
}
