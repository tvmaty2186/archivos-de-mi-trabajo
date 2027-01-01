package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wt6 extends SupperMultiViewBinder {
    public final MyListFragment a;
    public final d b;
    public final int c;
    public int d;
    public int e;
    public Pair f;

    public wt6(MyListFragment myListFragment, d dVar) {
        super(myListFragment);
        this.a = myListFragment;
        this.b = dVar;
        this.c = Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE;
        this.f = new Pair(0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001c  */
    public final Pair a() {
        int i2;
        FragmentActivity activity;
        if (z69.c) {
            i2 = 4;
        } else {
            MyListFragment myListFragment = this.a;
            if (myListFragment == null) {
                myListFragment = null;
            }
            if (myListFragment == null || (activity = myListFragment.getActivity()) == null || !u8b.n(activity)) {
                i2 = 3;
            } else {
                i2 = 4;
            }
        }
        int i3 = z69.i();
        if (this.d != i2 || this.e != i3) {
            this.d = i2;
            this.e = i3;
            int iA = (i3 - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (i2 - 1)))) / i2;
            this.f = new Pair(Integer.valueOf(iA), Integer.valueOf((iA * 148) / 111));
        }
        return this.f;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        TextView textView;
        String text;
        String string;
        vt6 vt6Var = (vt6) c0Var;
        rs6 rs6Var = (rs6) obj;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        vt6Var.getClass();
        rs6Var.getClass();
        int position = getPosition(vt6Var);
        LibraryBookBean libraryBookBean = rs6Var.a;
        if (position < pq8.g) {
            d.m(this.b, libraryBookBean);
        }
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Library, 0, null, getMLifecycleOwner(), new lh1(position, libraryBookBean, this, 4), 22);
        Pair pairA = a();
        int iIntValue = ((Number) pairA.component1()).intValue();
        int iIntValue2 = ((Number) pairA.component2()).intValue();
        View view = vt6Var.c;
        BookMarkView bookMarkView = vt6Var.g;
        TextView textView2 = vt6Var.j;
        CountDownTextView countDownTextView = vt6Var.e;
        HallWatchHistoryProgress hallWatchHistoryProgress = vt6Var.f;
        TextView textView3 = vt6Var.k;
        if (iIntValue != view.getWidth() || iIntValue2 != view.getHeight()) {
            c6b.a(view, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        vt6Var.d.setImageResource(R.drawable.icon_poster_default);
        f6c.A(vt6Var.d, libraryBookBean.getBook_pic(), numValueOf, numValueOf, null, new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), false, Integer.valueOf(iIntValue), 6064);
        String book_title = libraryBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView2.setText(book_title);
        libraryBookBean.getBook_title();
        if (libraryBookBean.is_preview() == 1) {
            goa.i(hallWatchHistoryProgress);
            goa.s(textView3);
            if (libraryBookBean.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string2 = textView3.getContext().getString(R.string.coming_in_time);
                string2.getClass();
                string = String.format(locale, string2, Arrays.copyOf(new Object[]{mq5.c0(libraryBookBean.getOnline_count_down())}, 1));
            } else {
                string = textView3.getContext().getString(R.string.coming_soon);
            }
            textView = textView3;
            textView.setText(string);
        } else {
            textView = textView3;
            if (libraryBookBean.getLast_view() <= 0) {
                goa.i(textView);
                goa.i(hallWatchHistoryProgress);
            } else {
                goa.s(textView);
                goa.s(hallWatchHistoryProgress);
                ou2.f(hallWatchHistoryProgress, libraryBookBean.getRead_progress());
                ou2.d(textView, libraryBookBean);
            }
        }
        CharSequence text2 = textView.getText();
        if (text2 != null) {
            text2.toString();
        }
        goa.i(vt6Var.f4418h);
        goa.i(vt6Var.f4419i);
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        if (book_mark == null || (text = book_mark.getText()) == null || text.length() <= 0) {
            goa.i(bookMarkView);
            ds5 mLifecycleOwner = getMLifecycleOwner();
            if (libraryBookBean.getRent_count_down() <= 0 || mLifecycleOwner == null) {
                countDownTextView.setVisibility(8);
            } else {
                countDownTextView.setVisibility(0);
                countDownTextView.h(mLifecycleOwner, libraryBookBean);
            }
        } else {
            countDownTextView.setVisibility(8);
            ou2.b(bookMarkView, libraryBookBean.getBook_mark());
        }
        goa.n(new pe(libraryBookBean, vt6Var, this, vt6Var, 13), vt6Var.itemView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.item_new_library_book_plain_layout, viewGroup, false);
        viewInflate.getClass();
        vt6 vt6Var = new vt6(viewInflate);
        Pair pairA = a();
        int iIntValue = ((Number) pairA.component1()).intValue();
        int iIntValue2 = ((Number) pairA.component2()).intValue();
        c6b.a(vt6Var.c, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        return vt6Var;
    }
}
