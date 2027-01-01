package defpackage;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ir5 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ LibraryFragment a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FragmentActivity d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir5(LibraryFragment libraryFragment, int i2, int i3, FragmentActivity fragmentActivity) {
        super(libraryFragment, 4, R.layout.item_library_book);
        this.a = libraryFragment;
        this.b = i2;
        this.c = i3;
        this.d = fragmentActivity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, LibraryBookBean libraryBookBean) {
        String text;
        String string;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        libraryBookBean.getClass();
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new em0(position, libraryBookBean, 2), 22);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        ua5 ua5Var = (ua5) dataBinding;
        BookMarkView bookMarkView = ua5Var.q;
        ImageView imageView = ua5Var.t;
        ImageView imageView2 = ua5Var.s;
        HallWatchHistoryProgress hallWatchHistoryProgress = ua5Var.v;
        AppCompatTextView appCompatTextView = ua5Var.y;
        LibraryFragment libraryFragment = this.a;
        Pair pair = libraryFragment.j;
        pair.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        ConstraintLayout constraintLayout = ua5Var.r;
        if (constraintLayout.getWidth() != iIntValue || constraintLayout.getHeight() != iIntValue2) {
            c6b.a(constraintLayout, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        f6c.A(ua5Var.u, libraryBookBean.getBook_pic(), numValueOf, numValueOf, null, libraryFragment.j, false, Integer.valueOf(iIntValue), 6064);
        ua5Var.w.getClass();
        libraryBookBean.getBook_title();
        if (libraryBookBean.is_preview() == 1) {
            r34.I(appCompatTextView, 0);
            r34.I(appCompatTextView, 1);
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            if (libraryBookBean.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string2 = libraryFragment.getString(R.string.coming_in_time);
                string2.getClass();
                string = String.format(locale, string2, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean.getOnline_count_down())}, 1));
            } else {
                string = libraryFragment.getString(R.string.coming_soon);
            }
            appCompatTextView.setText(string);
        } else if (libraryBookBean.getLast_view() <= 0) {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(8);
        } else {
            r34.I(appCompatTextView, 0);
            r34.I(appCompatTextView, 1);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            hallWatchHistoryProgress.getClass();
            hallWatchHistoryProgress.setVisibility(0);
            ou2.f(hallWatchHistoryProgress, libraryBookBean.getRead_progress());
            if (libraryBookBean.getDisplay_type() == 2) {
                w34.k(appCompatTextView, new mu2(Math.max((int) Math.ceil(((double) libraryBookBean.getRead_sec()) / 60.0d), 1), Math.max((int) Math.ceil(((double) libraryBookBean.getDuration()) / 60.0d), 1), 1));
            } else {
                w34.k(appCompatTextView, new nu2(libraryBookBean, 1));
            }
        }
        appCompatTextView.getClass();
        CharSequence text2 = appCompatTextView.getText();
        if (text2 != null) {
            text2.toString();
        }
        Object value = ((b) libraryFragment.l()).g.getValue();
        value.getClass();
        if (((Boolean) value).booleanValue()) {
            imageView2.getClass();
            imageView2.setVisibility(0);
        } else {
            imageView.getClass();
            imageView.setVisibility(8);
            imageView2.getClass();
            imageView2.setVisibility(8);
        }
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            bookMarkView.getClass();
            bookMarkView.setVisibility(8);
            int rent_count_down = libraryBookBean.getRent_count_down();
            CountDownTextView countDownTextView = ua5Var.x;
            if (rent_count_down > 0) {
                countDownTextView.setVisibility(0);
                ds5 ds5Var = ua5Var.j;
                ds5Var.getClass();
                countDownTextView.h(ds5Var, libraryBookBean);
            } else {
                countDownTextView.setVisibility(8);
            }
        } else {
            ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        }
        imageView2.getClass();
        imageView.getClass();
        LibraryFragment.x(libraryBookBean, imageView2, imageView);
        goa.n(new hr5(libraryFragment, libraryBookBean, ua5Var, this, holder, this.d, 0), ua5Var.d);
        super.onBindViewHolder(holder, libraryBookBean);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        dataBinding.getClass();
        ua5 ua5Var = (ua5) dataBinding;
        Rect rect = new Rect();
        rl9 rl9Var = this.a.g;
        if (rl9Var != null) {
            rl9Var.f(rect, 0, 0);
        }
        c6b.a(ua5Var.r, Integer.valueOf(this.b), Integer.valueOf(this.c));
        return holderOnCreateViewHolder;
    }
}
