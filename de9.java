package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.util.c;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class de9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SeriesSecondaryListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de9(SeriesSecondaryListFragment seriesSecondaryListFragment) {
        super(seriesSecondaryListFragment, 0, R.layout.item_series_secondary_list_book_v2_layout);
        this.a = seriesSecondaryListFragment;
    }

    public final HallBookBean a(QuickMultiTypeViewHolder2.Holder holder) {
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return null;
        }
        Object objR = CollectionsKt.R(bindingAdapterPosition, getAdapter().getItems());
        if (objR instanceof HallBookBean) {
            return (HallBookBean) objR;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        final ee5 ee5Var = (ee5) holder.getDataBinding();
        TextView textView = ee5Var.s;
        ImageView imageView = ee5Var.r;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        TextView textView2 = ee5Var.u;
        Object[] objArr = {Integer.valueOf(hallBookBean.getChapter_count())};
        final SeriesSecondaryListFragment seriesSecondaryListFragment = this.a;
        textView2.setText(seriesSecondaryListFragment.getString(R.string.ep_d, objArr));
        TextView textView3 = ee5Var.t;
        String special_desc = hallBookBean.getSpecial_desc();
        textView3.setText(special_desc != null ? special_desc : "");
        imageView.setImageResource(hallBookBean.getIs_collect() == 1 ? R.drawable.ic_series_secondary_collect_v2 : R.drawable.ic_series_secondary_collect_empty_v2);
        imageView.setContentDescription(seriesSecondaryListFragment.getString(hallBookBean.getIs_collect() == 1 ? R.string.description_un_collect : R.string.description_collect));
        f6c.A(ee5Var.q, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), new Pair(Integer.valueOf(z69.a(96.0f)), Integer.valueOf(z69.a(128.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(96.0f)), 5544);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: be9
            public final /* synthetic */ de9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                qr5 lifecycle;
                switch (i2) {
                    case 0:
                        de9 de9Var = this.b;
                        QuickMultiTypeViewHolder2.Holder holder2 = holder;
                        HallBookBean hallBookBeanA = de9Var.a(holder2);
                        if (hallBookBeanA != null) {
                            int bindingAdapterPosition = holder2.getBindingAdapterPosition();
                            if (bindingAdapterPosition != -1) {
                                String book_id = hallBookBeanA.getBook_id();
                                String str = book_id.length() > 0 ? book_id : null;
                                if (str != null) {
                                    boolean z = hallBookBeanA.getIs_collect() != 1;
                                    SeriesSecondaryListFragment seriesSecondaryListFragment2 = seriesSecondaryListFragment;
                                    String strL = ji1.l("-1", seriesSecondaryListFragment2.v().f4722h, String.valueOf(((b) seriesSecondaryListFragment2.l()).k), 1, "-1", false, 50016, bindingAdapterPosition + 1);
                                    ds5 viewLifecycleOwner = seriesSecondaryListFragment2.getViewLifecycleOwner();
                                    rh1 rh1Var = new rh1();
                                    rh1Var.a = z;
                                    rh1Var.b = str;
                                    rh1Var.d = 0;
                                    rh1Var.e = "main_scene";
                                    rh1Var.f = "genre";
                                    rh1Var.g = hallBookBeanA.getT_book_id();
                                    rh1Var.f4050h = 0;
                                    rh1Var.f4051i = "genre";
                                    rh1Var.j = strL;
                                    rh1Var.k = hallBookBeanA.getReport();
                                    rh1Var.l = new ce9(seriesSecondaryListFragment2, str, z, de9Var, holder2, ee5Var, 0);
                                    Lazy lazy = c.a;
                                    yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                                    if (viewLifecycleOwner != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
                                        lifecycle.a(new m2b(yt9VarC, 1));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        de9 de9Var2 = this.b;
                        QuickMultiTypeViewHolder2.Holder holder3 = holder;
                        HallBookBean hallBookBeanA2 = de9Var2.a(holder3);
                        if (hallBookBeanA2 != null) {
                            int bindingAdapterPosition2 = holder3.getBindingAdapterPosition();
                            if (bindingAdapterPosition2 != -1) {
                                String book_id2 = hallBookBeanA2.getBook_id();
                                String str2 = book_id2.length() > 0 ? book_id2 : null;
                                if (str2 != null) {
                                    SeriesSecondaryListFragment seriesSecondaryListFragment3 = seriesSecondaryListFragment;
                                    String strL2 = ji1.l("-1", seriesSecondaryListFragment3.v().f4722h, String.valueOf(((b) seriesSecondaryListFragment3.l()).k), 1, "-1", false, 50016, bindingAdapterPosition2 + 1);
                                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                    String t_book_id = hallBookBeanA2.getT_book_id();
                                    boolean z2 = hallBookBeanA2.getBook_type() == 2;
                                    BookMarkInfo book_mark = hallBookBeanA2.getBook_mark();
                                    String str3 = str2;
                                    com.newleaf.app.android.victor.report.kissreport.c.j(cVar, "genre", str3, "discover", null, 50016, 0, t_book_id, null, strL2, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBeanA2.getReport(), null, null, 0, 0, null, 127144);
                                    if (hallBookBeanA2.is_preview() != 1 || hallBookBeanA2.getHave_trailer()) {
                                        Context context = ee5Var.d.getContext();
                                        context.getClass();
                                        a.f(context, str3, hallBookBeanA2.getBook_type(), "", null, "genre", false, 50016, strL2, hallBookBeanA2.getStart_play(), null, null, hallBookBeanA2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                                    } else {
                                        Context context2 = seriesSecondaryListFragment3.getContext();
                                        if (context2 != null) {
                                            w childFragmentManager = seriesSecondaryListFragment3.getChildFragmentManager();
                                            childFragmentManager.getClass();
                                            qr5 lifecycle2 = seriesSecondaryListFragment3.getLifecycle();
                                            lifecycle2.getClass();
                                            com.newleaf.app.android.victor.hall.discover.dialog.b.a(context2, childFragmentManager, lifecycle2, "genre", str3, 50016, strL2, hallBookBeanA2.getReport(), null, null, 768);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, imageView);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: be9
            public final /* synthetic */ de9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                qr5 lifecycle;
                switch (i3) {
                    case 0:
                        de9 de9Var = this.b;
                        QuickMultiTypeViewHolder2.Holder holder2 = holder;
                        HallBookBean hallBookBeanA = de9Var.a(holder2);
                        if (hallBookBeanA != null) {
                            int bindingAdapterPosition = holder2.getBindingAdapterPosition();
                            if (bindingAdapterPosition != -1) {
                                String book_id = hallBookBeanA.getBook_id();
                                String str = book_id.length() > 0 ? book_id : null;
                                if (str != null) {
                                    boolean z = hallBookBeanA.getIs_collect() != 1;
                                    SeriesSecondaryListFragment seriesSecondaryListFragment2 = seriesSecondaryListFragment;
                                    String strL = ji1.l("-1", seriesSecondaryListFragment2.v().f4722h, String.valueOf(((b) seriesSecondaryListFragment2.l()).k), 1, "-1", false, 50016, bindingAdapterPosition + 1);
                                    ds5 viewLifecycleOwner = seriesSecondaryListFragment2.getViewLifecycleOwner();
                                    rh1 rh1Var = new rh1();
                                    rh1Var.a = z;
                                    rh1Var.b = str;
                                    rh1Var.d = 0;
                                    rh1Var.e = "main_scene";
                                    rh1Var.f = "genre";
                                    rh1Var.g = hallBookBeanA.getT_book_id();
                                    rh1Var.f4050h = 0;
                                    rh1Var.f4051i = "genre";
                                    rh1Var.j = strL;
                                    rh1Var.k = hallBookBeanA.getReport();
                                    rh1Var.l = new ce9(seriesSecondaryListFragment2, str, z, de9Var, holder2, ee5Var, 0);
                                    Lazy lazy = c.a;
                                    yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                                    if (viewLifecycleOwner != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
                                        lifecycle.a(new m2b(yt9VarC, 1));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        de9 de9Var2 = this.b;
                        QuickMultiTypeViewHolder2.Holder holder3 = holder;
                        HallBookBean hallBookBeanA2 = de9Var2.a(holder3);
                        if (hallBookBeanA2 != null) {
                            int bindingAdapterPosition2 = holder3.getBindingAdapterPosition();
                            if (bindingAdapterPosition2 != -1) {
                                String book_id2 = hallBookBeanA2.getBook_id();
                                String str2 = book_id2.length() > 0 ? book_id2 : null;
                                if (str2 != null) {
                                    SeriesSecondaryListFragment seriesSecondaryListFragment3 = seriesSecondaryListFragment;
                                    String strL2 = ji1.l("-1", seriesSecondaryListFragment3.v().f4722h, String.valueOf(((b) seriesSecondaryListFragment3.l()).k), 1, "-1", false, 50016, bindingAdapterPosition2 + 1);
                                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                    String t_book_id = hallBookBeanA2.getT_book_id();
                                    boolean z2 = hallBookBeanA2.getBook_type() == 2;
                                    BookMarkInfo book_mark = hallBookBeanA2.getBook_mark();
                                    String str3 = str2;
                                    com.newleaf.app.android.victor.report.kissreport.c.j(cVar, "genre", str3, "discover", null, 50016, 0, t_book_id, null, strL2, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBeanA2.getReport(), null, null, 0, 0, null, 127144);
                                    if (hallBookBeanA2.is_preview() != 1 || hallBookBeanA2.getHave_trailer()) {
                                        Context context = ee5Var.d.getContext();
                                        context.getClass();
                                        a.f(context, str3, hallBookBeanA2.getBook_type(), "", null, "genre", false, 50016, strL2, hallBookBeanA2.getStart_play(), null, null, hallBookBeanA2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                                    } else {
                                        Context context2 = seriesSecondaryListFragment3.getContext();
                                        if (context2 != null) {
                                            w childFragmentManager = seriesSecondaryListFragment3.getChildFragmentManager();
                                            childFragmentManager.getClass();
                                            qr5 lifecycle2 = seriesSecondaryListFragment3.getLifecycle();
                                            lifecycle2.getClass();
                                            com.newleaf.app.android.victor.hall.discover.dialog.b.a(context2, childFragmentManager, lifecycle2, "genre", str3, 50016, strL2, hallBookBeanA2.getReport(), null, null, 768);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, ee5Var.d);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Genre, 0, null, seriesSecondaryListFragment.getViewLifecycleOwner(), new lh1(position, hallBookBean, seriesSecondaryListFragment, 15), 22);
    }
}
