package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.bean.BookDetailActorBean;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.WaitFreeEntity;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.bh7;
import defpackage.cj2;
import defpackage.ds5;
import defpackage.ep0;
import defpackage.f0;
import defpackage.goa;
import defpackage.hp0;
import defpackage.ji1;
import defpackage.jp0;
import defpackage.ki1;
import defpackage.qd0;
import defpackage.qy9;
import defpackage.rl9;
import defpackage.rv;
import defpackage.v23;
import defpackage.vk;
import defpackage.x94;
import defpackage.xxa;
import defpackage.yo0;
import defpackage.yz0;
import defpackage.z6;
import defpackage.z69;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/dialog/BookDetailDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lcj2;", "Ljp0;", "<init>", "()V", "com/newleaf/app/android/victor/hall/discover/dialog/b", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookDetailDialog extends BottomSheetVMDialogFragment<cj2, jp0> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2012i;
    public Function0 l;
    public String g = "";
    public String j = "";
    public String k = "main_scene";
    public final vk m = new vk(this, 2);

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 4;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((cj2) o()).D.getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.l;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_book_detail_new;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(ModuleConfig.BOOK_INFO) : null;
        PlayletEntity playletEntity = serializable instanceof PlayletEntity ? (PlayletEntity) serializable : null;
        Bundle arguments2 = getArguments();
        this.g = arguments2 != null ? arguments2.getString("page_name") : null;
        Bundle arguments3 = getArguments();
        this.f2011h = arguments3 != null ? arguments3.getInt("shelf_id", 0) : 0;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("play_trace_id")) == null) {
            string = "";
        }
        this.f2012i = string;
        Bundle arguments5 = getArguments();
        this.j = arguments5 != null ? arguments5.getString("report_info", "") : null;
        Bundle arguments6 = getArguments();
        String str = "main_scene";
        if (arguments6 != null && (string2 = arguments6.getString("_scene_name", "main_scene")) != null) {
            str = string2;
        }
        this.k = str;
        if (TextUtils.isEmpty(this.f2012i)) {
            this.f2012i = ji1.j(1, this.f2011h, 1);
        }
        if (playletEntity != null) {
            ((jp0) p()).g.setValue(playletEntity);
            String str2 = this.k;
            String str3 = this.g;
            String str4 = str3 == null ? "" : str3;
            String book_id = playletEntity.getBook_id();
            String t_book_id = playletEntity.getT_book_id();
            int i2 = this.f2011h;
            WaitFreeEntity waitFree = playletEntity.getWaitFree();
            jp0.j("show", str2, str4, book_id, i2, waitFree != null ? waitFree.getStatus() : 0, t_book_id, playletEntity.is_preview() == 1 ? 2 : 1);
            z(playletEntity);
            y(playletEntity);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        int iH;
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        try {
            iH = requireActivity().getWindow().getDecorView().findViewById(android.R.id.content).getMeasuredHeight();
        } catch (Exception unused) {
            iH = z69.h();
        }
        int iA = iH - (z69.a(46.0f) + z69.b);
        dVar.f(((cj2) o()).q);
        dVar.k(((cj2) o()).x.getId()).e.b0 = iA;
        dVar.b(((cj2) o()).q);
        l();
        rv.Y(this, new ep0(this, 1));
        ((cj2) o()).D.getViewTreeObserver().addOnGlobalLayoutListener(this.m);
        ((cj2) o()).E.getViewTreeObserver().addOnGlobalLayoutListener(new z6(this, 4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return jp0.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
        ((jp0) p()).g.observe(this, new f0(9, new ep0(this, 0)));
    }

    public final void y(final PlayletEntity playletEntity) {
        goa.n(new qd0(this, 7), ((cj2) o()).v);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: fp0
            public final /* synthetic */ BookDetailDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                BookDetailDialog bookDetailDialog = this.b;
                PlayletEntity playletEntity2 = playletEntity;
                switch (i3) {
                    case 0:
                        String str = playletEntity2.is_preview() == 1 ? "watch_trailer_click" : "play_click";
                        String str2 = bookDetailDialog.k;
                        String str3 = bookDetailDialog.g;
                        String str4 = str3 == null ? "" : str3;
                        String book_id = playletEntity2.getBook_id();
                        String t_book_id = playletEntity2.getT_book_id();
                        int i4 = bookDetailDialog.f2011h;
                        WaitFreeEntity waitFree = playletEntity2.getWaitFree();
                        jp0.j(str, str2, str4, book_id, i4, waitFree != null ? waitFree.getStatus() : 0, t_book_id, playletEntity2.is_preview() == 1 ? 2 : 1);
                        Context contextRequireContext = bookDetailDialog.requireContext();
                        contextRequireContext.getClass();
                        String book_id2 = playletEntity2.getBook_id();
                        int book_type = playletEntity2.getBook_type();
                        String str5 = bookDetailDialog.g;
                        a.f(contextRequireContext, book_id2, book_type, null, null, str5 == null ? "" : str5, false, bookDetailDialog.f2011h, bookDetailDialog.f2012i, null, null, null, bookDetailDialog.j, false, 0, 0, null, null, null, null, null, false, true, 268418396);
                        bookDetailDialog.dismiss();
                        break;
                    case 1:
                        BookDetailDialog bookDetailDialog2 = this.b;
                        String str6 = bookDetailDialog2.k;
                        String str7 = bookDetailDialog2.g;
                        String str8 = str7 == null ? "" : str7;
                        String book_id3 = playletEntity2.getBook_id();
                        String t_book_id2 = playletEntity2.getT_book_id();
                        int i5 = bookDetailDialog2.f2011h;
                        WaitFreeEntity waitFree2 = playletEntity2.getWaitFree();
                        jp0.j("my_list_click", str6, str8, book_id3, i5, waitFree2 != null ? waitFree2.getStatus() : 0, t_book_id2, playletEntity2.is_preview() == 1 ? 2 : 1);
                        int i6 = playletEntity2.is_collect() == 0 ? 1 : 0;
                        ((cj2) bookDetailDialog2.o()).s.setImageResource(i6 == 0 ? R.drawable.icon_item_video_collect_none : R.drawable.icon_item_video_collect);
                        playletEntity2.set_collect(i6);
                        boolean z = i6;
                        CollectBookEntity collectBookEntityConvertCollectDataBase = playletEntity2.convertCollectDataBase(false);
                        String str9 = bookDetailDialog2.k;
                        String str10 = bookDetailDialog2.g;
                        if (str10 == null) {
                            str10 = "";
                        }
                        net.a.b(collectBookEntityConvertCollectDataBase, z, "", 0, str9, str10, bookDetailDialog2, (((cj2) bookDetailDialog2.o()).d.getMeasuredHeight() / 2) + (z69.h() - ((cj2) bookDetailDialog2.o()).d.getMeasuredHeight()), 0, playletEntity2.is_preview() == 1 ? "comming_soon" : "", null, bookDetailDialog2.j, 2816);
                        break;
                    default:
                        w childFragmentManager = bookDetailDialog.getChildFragmentManager();
                        childFragmentManager.getClass();
                        String share_text = playletEntity2.getShare_text();
                        String str11 = share_text == null ? "" : share_text;
                        String book_share_url = playletEntity2.getBook_share_url();
                        com.newleaf.app.android.victor.share.ui.a.c(childFragmentManager, str11, book_share_url == null ? "" : book_share_url, null, true, new hb(12, bookDetailDialog, playletEntity2));
                        break;
                }
                return Unit.a;
            }
        }, ((cj2) o()).z);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: fp0
            public final /* synthetic */ BookDetailDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                BookDetailDialog bookDetailDialog = this.b;
                PlayletEntity playletEntity2 = playletEntity;
                switch (i4) {
                    case 0:
                        String str = playletEntity2.is_preview() == 1 ? "watch_trailer_click" : "play_click";
                        String str2 = bookDetailDialog.k;
                        String str3 = bookDetailDialog.g;
                        String str4 = str3 == null ? "" : str3;
                        String book_id = playletEntity2.getBook_id();
                        String t_book_id = playletEntity2.getT_book_id();
                        int i5 = bookDetailDialog.f2011h;
                        WaitFreeEntity waitFree = playletEntity2.getWaitFree();
                        jp0.j(str, str2, str4, book_id, i5, waitFree != null ? waitFree.getStatus() : 0, t_book_id, playletEntity2.is_preview() == 1 ? 2 : 1);
                        Context contextRequireContext = bookDetailDialog.requireContext();
                        contextRequireContext.getClass();
                        String book_id2 = playletEntity2.getBook_id();
                        int book_type = playletEntity2.getBook_type();
                        String str5 = bookDetailDialog.g;
                        a.f(contextRequireContext, book_id2, book_type, null, null, str5 == null ? "" : str5, false, bookDetailDialog.f2011h, bookDetailDialog.f2012i, null, null, null, bookDetailDialog.j, false, 0, 0, null, null, null, null, null, false, true, 268418396);
                        bookDetailDialog.dismiss();
                        break;
                    case 1:
                        BookDetailDialog bookDetailDialog2 = this.b;
                        String str6 = bookDetailDialog2.k;
                        String str7 = bookDetailDialog2.g;
                        String str8 = str7 == null ? "" : str7;
                        String book_id3 = playletEntity2.getBook_id();
                        String t_book_id2 = playletEntity2.getT_book_id();
                        int i6 = bookDetailDialog2.f2011h;
                        WaitFreeEntity waitFree2 = playletEntity2.getWaitFree();
                        jp0.j("my_list_click", str6, str8, book_id3, i6, waitFree2 != null ? waitFree2.getStatus() : 0, t_book_id2, playletEntity2.is_preview() == 1 ? 2 : 1);
                        int i7 = playletEntity2.is_collect() == 0 ? 1 : 0;
                        ((cj2) bookDetailDialog2.o()).s.setImageResource(i7 == 0 ? R.drawable.icon_item_video_collect_none : R.drawable.icon_item_video_collect);
                        playletEntity2.set_collect(i7);
                        boolean z = i7;
                        CollectBookEntity collectBookEntityConvertCollectDataBase = playletEntity2.convertCollectDataBase(false);
                        String str9 = bookDetailDialog2.k;
                        String str10 = bookDetailDialog2.g;
                        if (str10 == null) {
                            str10 = "";
                        }
                        net.a.b(collectBookEntityConvertCollectDataBase, z, "", 0, str9, str10, bookDetailDialog2, (((cj2) bookDetailDialog2.o()).d.getMeasuredHeight() / 2) + (z69.h() - ((cj2) bookDetailDialog2.o()).d.getMeasuredHeight()), 0, playletEntity2.is_preview() == 1 ? "comming_soon" : "", null, bookDetailDialog2.j, 2816);
                        break;
                    default:
                        w childFragmentManager = bookDetailDialog.getChildFragmentManager();
                        childFragmentManager.getClass();
                        String share_text = playletEntity2.getShare_text();
                        String str11 = share_text == null ? "" : share_text;
                        String book_share_url = playletEntity2.getBook_share_url();
                        com.newleaf.app.android.victor.share.ui.a.c(childFragmentManager, str11, book_share_url == null ? "" : book_share_url, null, true, new hb(12, bookDetailDialog, playletEntity2));
                        break;
                }
                return Unit.a;
            }
        }, ((cj2) o()).y);
        final int i4 = 2;
        goa.n(new Function0(this) { // from class: fp0
            public final /* synthetic */ BookDetailDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                BookDetailDialog bookDetailDialog = this.b;
                PlayletEntity playletEntity2 = playletEntity;
                switch (i5) {
                    case 0:
                        String str = playletEntity2.is_preview() == 1 ? "watch_trailer_click" : "play_click";
                        String str2 = bookDetailDialog.k;
                        String str3 = bookDetailDialog.g;
                        String str4 = str3 == null ? "" : str3;
                        String book_id = playletEntity2.getBook_id();
                        String t_book_id = playletEntity2.getT_book_id();
                        int i6 = bookDetailDialog.f2011h;
                        WaitFreeEntity waitFree = playletEntity2.getWaitFree();
                        jp0.j(str, str2, str4, book_id, i6, waitFree != null ? waitFree.getStatus() : 0, t_book_id, playletEntity2.is_preview() == 1 ? 2 : 1);
                        Context contextRequireContext = bookDetailDialog.requireContext();
                        contextRequireContext.getClass();
                        String book_id2 = playletEntity2.getBook_id();
                        int book_type = playletEntity2.getBook_type();
                        String str5 = bookDetailDialog.g;
                        a.f(contextRequireContext, book_id2, book_type, null, null, str5 == null ? "" : str5, false, bookDetailDialog.f2011h, bookDetailDialog.f2012i, null, null, null, bookDetailDialog.j, false, 0, 0, null, null, null, null, null, false, true, 268418396);
                        bookDetailDialog.dismiss();
                        break;
                    case 1:
                        BookDetailDialog bookDetailDialog2 = this.b;
                        String str6 = bookDetailDialog2.k;
                        String str7 = bookDetailDialog2.g;
                        String str8 = str7 == null ? "" : str7;
                        String book_id3 = playletEntity2.getBook_id();
                        String t_book_id2 = playletEntity2.getT_book_id();
                        int i7 = bookDetailDialog2.f2011h;
                        WaitFreeEntity waitFree2 = playletEntity2.getWaitFree();
                        jp0.j("my_list_click", str6, str8, book_id3, i7, waitFree2 != null ? waitFree2.getStatus() : 0, t_book_id2, playletEntity2.is_preview() == 1 ? 2 : 1);
                        int i8 = playletEntity2.is_collect() == 0 ? 1 : 0;
                        ((cj2) bookDetailDialog2.o()).s.setImageResource(i8 == 0 ? R.drawable.icon_item_video_collect_none : R.drawable.icon_item_video_collect);
                        playletEntity2.set_collect(i8);
                        boolean z = i8;
                        CollectBookEntity collectBookEntityConvertCollectDataBase = playletEntity2.convertCollectDataBase(false);
                        String str9 = bookDetailDialog2.k;
                        String str10 = bookDetailDialog2.g;
                        if (str10 == null) {
                            str10 = "";
                        }
                        net.a.b(collectBookEntityConvertCollectDataBase, z, "", 0, str9, str10, bookDetailDialog2, (((cj2) bookDetailDialog2.o()).d.getMeasuredHeight() / 2) + (z69.h() - ((cj2) bookDetailDialog2.o()).d.getMeasuredHeight()), 0, playletEntity2.is_preview() == 1 ? "comming_soon" : "", null, bookDetailDialog2.j, 2816);
                        break;
                    default:
                        w childFragmentManager = bookDetailDialog.getChildFragmentManager();
                        childFragmentManager.getClass();
                        String share_text = playletEntity2.getShare_text();
                        String str11 = share_text == null ? "" : share_text;
                        String book_share_url = playletEntity2.getBook_share_url();
                        com.newleaf.app.android.victor.share.ui.a.c(childFragmentManager, str11, book_share_url == null ? "" : book_share_url, null, true, new hb(12, bookDetailDialog, playletEntity2));
                        break;
                }
                return Unit.a;
            }
        }, ((cj2) o()).B);
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.hall.discover.dialog.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5;
                BookDetailDialog bookDetailDialog = this.a;
                if (bookDetailDialog.getActivity() == null) {
                    return Unit.a;
                }
                String str = bookDetailDialog.g;
                if (str == null) {
                    str = "";
                }
                switch (str) {
                    case "sub_cancel":
                        i5 = 8;
                        break;
                    case "earn_rewards":
                        i5 = 10;
                        break;
                    case "my_vip":
                        i5 = 7;
                        break;
                    case "store":
                        i5 = 9;
                        break;
                    default:
                        i5 = 3;
                        break;
                }
                com.newleaf.app.android.victor.notice.c cVar = new com.newleaf.app.android.victor.notice.c(i5);
                ds5 viewLifecycleOwner = bookDetailDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new BookDetailDialog$initClick$5$1(cVar, playletEntity, bookDetailDialog, null), 3);
                return Unit.a;
            }
        }, ((cj2) o()).C);
    }

    public final void z(PlayletEntity playletEntity) {
        String str;
        String str2;
        Set set = x94.a;
        String book_pic = playletEntity.getBook_pic();
        Lazy lazy = qy9.a;
        String str3 = "";
        String str4 = book_pic == null ? "" : book_pic;
        RoundImageView roundImageView = ((cj2) o()).t;
        roundImageView.getClass();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        x94.g(str4, roundImageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(z69.a(90.0f)), Integer.valueOf(z69.a(120.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(90.0f)), null, null, 6, null), 4048);
        ((cj2) o()).w.setVisibility(playletEntity.getDiscountOff() > 0 ? 0 : 8);
        ((cj2) o()).G.getClass();
        playletEntity.getBook_title();
        ((cj2) o()).G.setText(playletEntity.getBook_title());
        ((cj2) o()).J.setContentText(playletEntity.getSpecial_desc());
        ((cj2) o()).J.getClass();
        playletEntity.getSpecial_desc();
        ((cj2) o()).s.setImageResource(playletEntity.is_collect() == 0 ? R.drawable.icon_item_video_collect_none : R.drawable.icon_item_video_collect);
        List<String> theme = playletEntity.getTheme();
        if (theme != null && !theme.isEmpty()) {
            TextView textView = ((cj2) o()).N;
            List<String> theme2 = playletEntity.getTheme();
            if (theme2 != null && (str2 = (String) CollectionsKt.firstOrNull(theme2)) != null) {
                str3 = str2;
            }
            textView.setText(str3);
            ((cj2) o()).N.getClass();
            List<String> theme3 = playletEntity.getTheme();
            if (theme3 != null) {
            }
        }
        List<String> grade_tag = playletEntity.getGrade_tag();
        if (grade_tag == null || grade_tag.isEmpty()) {
            ((cj2) o()).M.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = ((cj2) o()).N.getLayoutParams();
            layoutParams.getClass();
            ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart(0);
        } else {
            ((cj2) o()).M.setVisibility(0);
            ((cj2) o()).M.setText(playletEntity.getGrade_tag().get(0));
            ViewGroup.LayoutParams layoutParams2 = ((cj2) o()).N.getLayoutParams();
            layoutParams2.getClass();
            ((ConstraintLayout.LayoutParams) layoutParams2).setMarginStart(z69.a(3.0f));
        }
        if (playletEntity.is_preview() == 1) {
            LinearLayout linearLayout = ((cj2) o()).C;
            linearLayout.getClass();
            linearLayout.setVisibility(0);
            ((cj2) o()).K.setText(requireContext().getText(R.string.book_detail_watch_trailer));
            TextView textView2 = ((cj2) o()).H;
            textView2.getClass();
            textView2.setVisibility(8);
            TextView textView3 = ((cj2) o()).I;
            textView3.getClass();
            textView3.setVisibility(8);
            ConstraintLayout constraintLayout = ((cj2) o()).r;
            constraintLayout.getClass();
            constraintLayout.setVisibility(0);
            if (playletEntity.getSet_remind() == 1) {
                ((cj2) o()).u.setImageResource(R.drawable.icon_already_reminder);
                ((cj2) o()).L.setText(requireContext().getString(R.string.notice_reserved));
            }
            if (xxa.a.T()) {
                String online_at_text = playletEntity.getOnline_at_text();
                if (online_at_text == null || online_at_text.length() == 0) {
                    ((cj2) o()).O.setText(getString(R.string.coming_soon));
                } else {
                    TextView textView4 = ((cj2) o()).O;
                    textView4.getClass();
                    v23 v23Var = new v23();
                    String string = getString(R.string.book_detail_coming_soon);
                    string.getClass();
                    v23Var.a(string, null);
                    v23Var.a("  ".concat(online_at_text), new yo0(4));
                    Unit unit = Unit.a;
                    textView4.setText(v23Var.a);
                }
            } else if (playletEntity.getOnline_at() > 0) {
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                String strR = bh7.r(contextRequireContext, "MMMdHm", playletEntity.getOnline_at() * 1000);
                if (ji1.x()) {
                    strR = yz0.h("\u202a", strR, "\u202c");
                }
                TextView textView5 = ((cj2) o()).O;
                textView5.getClass();
                v23 v23Var2 = new v23();
                String string2 = getString(R.string.book_detail_coming_soon);
                string2.getClass();
                v23Var2.a(string2, null);
                v23Var2.a("  ".concat(strR), new yo0(2));
                Unit unit2 = Unit.a;
                textView5.setText(v23Var2.a);
            } else {
                ((cj2) o()).O.setText(getString(R.string.coming_soon));
            }
            if (!playletEntity.getHave_trailer()) {
                LinearLayout linearLayout2 = ((cj2) o()).z;
                linearLayout2.getClass();
                linearLayout2.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout3 = ((cj2) o()).C;
            linearLayout3.getClass();
            linearLayout3.setVisibility(8);
            ((cj2) o()).K.setText(requireContext().getString(R.string.play));
            if (playletEntity.getChapter_count() > 0) {
                if (playletEntity.getUpdate_status() == 1) {
                    Locale locale = Locale.ENGLISH;
                    String string3 = getString(R.string.book_detail_chapter_num);
                    string3.getClass();
                    str = String.format(locale, string3, Arrays.copyOf(new Object[]{Integer.valueOf(playletEntity.getChapter_count())}, 1));
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    String string4 = getString(R.string.book_detail_chapter_num_update);
                    string4.getClass();
                    str = String.format(locale2, string4, Arrays.copyOf(new Object[]{Integer.valueOf(playletEntity.getChapter_count())}, 1));
                }
                ((cj2) o()).I.setText(str);
                TextView textView6 = ((cj2) o()).I;
                textView6.getClass();
                textView6.setVisibility(0);
            } else {
                TextView textView7 = ((cj2) o()).I;
                textView7.getClass();
                textView7.setVisibility(8);
            }
            TextView textView8 = ((cj2) o()).H;
            textView8.getClass();
            v23 v23Var3 = new v23();
            if (playletEntity.getUpdate_status() == 1) {
                String string5 = getString(R.string.completed);
                string5.getClass();
                v23Var3.a(string5, null);
            } else {
                String string6 = getString(R.string.ongoing);
                string6.getClass();
                v23Var3.a(string6, new yo0(3));
            }
            Unit unit3 = Unit.a;
            textView8.setText(v23Var3.a);
        }
        ((cj2) o()).D.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((cj2) o()).D.addItemDecoration(new rl9(0, 0, z69.a(5.0f), 0));
        RecyclerView recyclerView = ((cj2) o()).D;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((jp0) p()).f3415h);
        observableListMultiTypeAdapter.register(BookDetailActorBean.class, (ItemViewDelegate) new hp0(getViewLifecycleOwner(), 4, R.layout.item_book_detail_actor_layout));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        List<BookDetailActorBean> actors = playletEntity.getActors();
        if (actors != null && !actors.isEmpty()) {
            TextView textView9 = ((cj2) o()).F;
            textView9.getClass();
            textView9.setVisibility(0);
            RecyclerView recyclerView2 = ((cj2) o()).D;
            recyclerView2.getClass();
            recyclerView2.setVisibility(0);
            ((jp0) p()).f3415h.setNewData(playletEntity.getActors());
        }
        KoreanRating korean_rating = playletEntity.getKorean_rating();
        if (korean_rating != null) {
            ((cj2) o()).P.r(korean_rating, true);
            KoLevelTagView koLevelTagView = ((cj2) o()).P;
            koLevelTagView.getClass();
            koLevelTagView.setVisibility(0);
        }
    }
}
