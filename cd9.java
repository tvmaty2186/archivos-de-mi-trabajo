package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.notice.a;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import defpackage.ds5;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lb0;
import defpackage.qy9;
import defpackage.te6;
import defpackage.xxa;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cd9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SeriesBookFragment a;
    public final /* synthetic */ Pair b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd9(SeriesBookFragment seriesBookFragment, Pair pair, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 0, R.layout.item_series_book);
        this.a = seriesBookFragment;
        this.b = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, final BookDetailSeriesItem bookDetailSeriesItem) {
        int i2;
        ImageView imageView;
        PvPage pvPage;
        holder.getClass();
        bookDetailSeriesItem.getClass();
        int position = getPosition(holder);
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        final HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        final String strB0 = te6.B0(bookDetailSeriesItem);
        final int iF0 = te6.F0(bookDetailSeriesItem);
        String t_book_id = book_info != null ? book_info.getT_book_id() : null;
        String strE0 = te6.E0(bookDetailSeriesItem);
        HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
        String book_title = book_info2 != null ? book_info2.getBook_title() : null;
        Lazy lazy = qy9.a;
        if (book_title == null) {
            book_title = "";
        }
        final String strC0 = te6.C0(bookDetailSeriesItem);
        final SeriesBookFragment seriesBookFragment = this.a;
        if (seriesBookFragment.y()) {
            i2 = 50010;
        } else {
            i2 = seriesBookFragment.z() ? ((c) seriesBookFragment.l()).k : 50009;
        }
        final int i3 = i2;
        final String strL = ji1.l(String.valueOf(((c) seriesBookFragment.l()).m), "-1", "-1", -1, "-1", true, i3, position + 1);
        final ce5 ce5Var = (ce5) holder.getDataBinding();
        RoundImageView roundImageView = ce5Var.r;
        ImageView imageView2 = ce5Var.s;
        TextView textView = ce5Var.u;
        TextView textView2 = ce5Var.v;
        String book_pic = book_info != null ? book_info.getBook_pic() : null;
        boolean z = false;
        boolean z2 = iF0 == 3;
        Pair pair = this.b;
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, pair, z2, (Integer) pair.getFirst(), 5552);
        textView2.setText(strE0);
        textView.setText(book_title);
        TextView textView3 = ce5Var.w;
        textView3.getClass();
        te6.P(textView3, bookDetailSeriesItem);
        imageView2.getClass();
        if (te6.l0(bookDetailSeriesItem)) {
            Lazy lazy2 = a.d;
            a aVarS = ofa.s();
            String strB1 = te6.B0(bookDetailSeriesItem);
            if (strB1 == null) {
                strB1 = "";
            }
            NoticeSubscribeEntity noticeSubscribeEntityC = aVarS.c(strB1);
            Lazy lazy3 = bia.b;
            bia biaVarU = bh7.u();
            boolean z3 = noticeSubscribeEntityC != null && noticeSubscribeEntityC.getRemindStatus() == 1;
            int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
            biaVarU.getClass();
            int iD = bia.d(couponStatus, z3);
            if (5 <= iD && iD < 9) {
                z = true;
            }
            imageView = imageView2;
            imageView.setImageResource(z ? R.drawable.ic_series_book_calendar_done : R.drawable.ic_series_book_calendar_add);
            imageView.setContentDescription(z ? ji1.o(R.string.notice_reserved) : ji1.o(R.string.remind_me));
        } else {
            imageView = imageView2;
            lb0.X(imageView, bookDetailSeriesItem.is_collect() == 1);
            imageView.setContentDescription(bookDetailSeriesItem.is_collect() == 1 ? ji1.o(R.string.description_un_collect) : ji1.o(R.string.description_collect));
        }
        View view = ce5Var.x;
        view.getClass();
        SLoadingIndicatorView2 sLoadingIndicatorView2 = ce5Var.t;
        sLoadingIndicatorView2.getClass();
        te6.O(view, sLoadingIndicatorView2, ((c) seriesBookFragment.l()).q, strB0);
        final String str = t_book_id;
        goa.n(new Function0() { // from class: vc9
            /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
            /* JADX WARN: Code duplicated, block: B:51:0x00f9 A[Catch: Exception -> 0x00fd, TRY_LEAVE, TryCatch #0 {Exception -> 0x00fd, blocks: (B:49:0x00ef, B:51:0x00f9), top: B:73:0x00ef }] */
            /* JADX WARN: Code duplicated, block: B:60:0x0110 A[Catch: Exception -> 0x0113, TryCatch #1 {Exception -> 0x0113, blocks: (B:58:0x0108, B:60:0x0110, B:65:0x0118), top: B:75:0x0108 }] */
            /* JADX WARN: Code duplicated, block: B:63:0x0115  */
            /* JADX WARN: Code duplicated, block: B:65:0x0118 A[Catch: Exception -> 0x0113, TRY_LEAVE, TryCatch #1 {Exception -> 0x0113, blocks: (B:58:0x0108, B:60:0x0110, B:65:0x0118), top: B:75:0x0108 }] */
            /* JADX WARN: Code duplicated, block: B:70:0x0128  */
            /* JADX WARN: Code duplicated, block: B:75:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SeriesBookFragment seriesBookFragment2;
                int i4;
                int iF1;
                Fragment parentFragment;
                SeriesBookDialog seriesBookDialog;
                SeriesBookFragment seriesBookFragment3;
                FragmentActivity activity;
                Activity activityC;
                String str2 = strB0;
                if (str2 == null) {
                    return Unit.a;
                }
                SeriesBookFragment seriesBookFragment4 = seriesBookFragment;
                boolean zY = seriesBookFragment4.y();
                String str3 = strL;
                if (zY) {
                    seriesBookFragment4.A("story_click", str2);
                    seriesBookFragment2 = seriesBookFragment4;
                } else {
                    if (seriesBookFragment4.z()) {
                        seriesBookFragment4.B("book_click", str2);
                    }
                    seriesBookFragment2 = seriesBookFragment4;
                    com.newleaf.app.android.victor.report.kissreport.c.j(lt8.a, seriesBookFragment4.x(), str2, seriesBookFragment4.l, null, i3, 0, str, null, str3, iF0 == 2, 0, strC0, null, null, 0, 0, null, 127112);
                }
                BookDetailSeriesItem bookDetailSeriesItem2 = bookDetailSeriesItem;
                String strB2 = te6.B0(bookDetailSeriesItem2);
                if (strB2 != null && !strB2.equals(((c) seriesBookFragment2.l()).q)) {
                    if (seriesBookFragment2.y()) {
                        i4 = 50010;
                    } else {
                        i4 = seriesBookFragment2.z() ? ((c) seriesBookFragment2.l()).k : 50009;
                    }
                    int i5 = i4;
                    String strC1 = te6.C0(bookDetailSeriesItem2);
                    if (te6.l0(bookDetailSeriesItem2)) {
                        HallBookBean book_info3 = bookDetailSeriesItem2.getBook_info();
                        if (book_info3 != null ? book_info3.getHave_trailer() : true) {
                            iF1 = te6.F0(bookDetailSeriesItem2);
                            if (iF1 != 3) {
                                activityC = os6.a.c("PlayingDetailActivity");
                                if (activityC != null) {
                                    activityC.finish();
                                }
                            }
                            if (seriesBookFragment2.z()) {
                                parentFragment = seriesBookFragment2.getParentFragment();
                                if (parentFragment instanceof SeriesBookDialog) {
                                    seriesBookDialog = (SeriesBookDialog) parentFragment;
                                } else {
                                    seriesBookDialog = null;
                                }
                                if (seriesBookDialog != null) {
                                    seriesBookDialog.dismissAllowingStateLoss();
                                }
                            }
                            seriesBookFragment3 = seriesBookFragment2;
                            activity = seriesBookFragment3.getActivity();
                            if (activity != null) {
                                com.newleaf.app.android.victor.common.a.f(activity, strB2, iF1, "", null, seriesBookFragment3.x(), false, i5, str3, te6.D0(bookDetailSeriesItem2), null, null, strC1, false, 0, 0, null, null, null, null, null, false, false, 536852568);
                            }
                        } else {
                            Context context = seriesBookFragment2.getContext();
                            if (context != null) {
                                w childFragmentManager = seriesBookFragment2.getChildFragmentManager();
                                childFragmentManager.getClass();
                                b.a(context, childFragmentManager, seriesBookFragment2.getViewLifecycleOwner().getLifecycle(), seriesBookFragment2.x(), strB2, i5, str3, strC1, seriesBookFragment2.y() ? "chap_play_scene" : "main_scene", null, 512);
                            }
                        }
                    } else {
                        iF1 = te6.F0(bookDetailSeriesItem2);
                        if (iF1 != 3 && iF1 != 4) {
                            try {
                                activityC = os6.a.c("PlayingDetailActivity");
                                if (activityC != null) {
                                    activityC.finish();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        if (seriesBookFragment2.z()) {
                            try {
                                parentFragment = seriesBookFragment2.getParentFragment();
                                if (parentFragment instanceof SeriesBookDialog) {
                                    seriesBookDialog = (SeriesBookDialog) parentFragment;
                                } else {
                                    seriesBookDialog = null;
                                }
                                if (seriesBookDialog != null) {
                                    seriesBookDialog.dismissAllowingStateLoss();
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        seriesBookFragment3 = seriesBookFragment2;
                        activity = seriesBookFragment3.getActivity();
                        if (activity != null) {
                            com.newleaf.app.android.victor.common.a.f(activity, strB2, iF1, "", null, seriesBookFragment3.x(), false, i5, str3, te6.D0(bookDetailSeriesItem2), null, null, strC1, false, 0, 0, null, null, null, null, null, false, false, 536852568);
                        }
                    }
                }
                return Unit.a;
            }
        }, ce5Var.d);
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.hall.series.b
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v0 */
            /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r10v2 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ImageView imageView3 = ce5Var.s;
                BookDetailSeriesItem bookDetailSeriesItem2 = bookDetailSeriesItem;
                boolean zL0 = te6.l0(bookDetailSeriesItem2);
                SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                if (zL0) {
                    String strB2 = te6.B0(bookDetailSeriesItem2);
                    if (strB2 != null) {
                        com.newleaf.app.android.victor.notice.c cVar = new com.newleaf.app.android.victor.notice.c(4);
                        ds5 viewLifecycleOwner = seriesBookFragment2.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new SeriesBookFragment$handleTrailerSubscribeClick$1(cVar, strB2, bookDetailSeriesItem2, seriesBookFragment2, null), 3);
                    }
                    return Unit.a;
                }
                if (strB0 == null) {
                    return Unit.a;
                }
                ?? r10 = bookDetailSeriesItem2.is_collect() != 1 ? 1 : 0;
                imageView3.setContentDescription(r10 != 0 ? ji1.o(R.string.description_un_collect) : ji1.o(R.string.description_collect));
                bookDetailSeriesItem2.set_collect(r10);
                if (r10 != 0) {
                    imageView3.getClass();
                    lb0.p(imageView3);
                } else {
                    imageView3.getClass();
                    lb0.r(imageView3);
                }
                HallBookBean book_info3 = bookDetailSeriesItem2.getBook_info();
                String strB3 = te6.B0(bookDetailSeriesItem2);
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                Lazy lazy4 = qy9.a;
                collectBookEntity.setKey(companion.getKey(strB3 == null ? "" : strB3));
                collectBookEntity.setBookId(strB3);
                collectBookEntity.setBookType(te6.F0(bookDetailSeriesItem2));
                collectBookEntity.setTBookId(book_info3 != null ? book_info3.getT_book_id() : null);
                collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                collectBookEntity.setBookTitle(te6.E0(bookDetailSeriesItem2));
                collectBookEntity.setBookPic(book_info3 != null ? book_info3.getBook_pic() : null);
                collectBookEntity.setReadProgress(0);
                collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                collectBookEntity.setIsSyncNetwork(false);
                String str2 = seriesBookFragment2.y() ? seriesBookFragment2.m : "";
                int i4 = seriesBookFragment2.y() ? seriesBookFragment2.n : -1;
                String str3 = seriesBookFragment2.y() ? "chap_play_scene" : "main_scene";
                String strX = seriesBookFragment2.x();
                FragmentActivity fragmentActivityRequireActivity = seriesBookFragment2.requireActivity();
                HallBookBean hallBookBean = book_info;
                net.a.b(collectBookEntity, r10, str2, i4, str3, strX, fragmentActivityRequireActivity, 0, hallBookBean != null ? hallBookBean.getVideo_type() : 0, ((c) seriesBookFragment2.l()).s == 1 ? "story_season_list" : "story_season_half_screen", strL, strC0, 640);
                return Unit.a;
            }
        }, imageView);
        seriesBookFragment.A("show", null);
        ExecutorService executorService = od8.a;
        if (seriesBookFragment.y()) {
            pvPage = PvPage.CatalogStorySeason;
        } else {
            pvPage = seriesBookFragment.z() ? PvPage.Discover : PvPage.StorySeasonPage;
        }
        od8.a(seriesBookFragment.z() ? ((c) seriesBookFragment.l()).m : -1, seriesBookFragment.getViewLifecycleOwner(), pvPage, seriesBookFragment.z() ? ((c) seriesBookFragment.l()).n : "-1", new xt2(position, strB0, i3, seriesBookFragment, strC0), !seriesBookFragment.z());
    }
}
