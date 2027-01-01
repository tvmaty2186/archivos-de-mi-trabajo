package defpackage;

import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ym3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FilterRankingBookActivity b;

    public /* synthetic */ ym3(FilterRankingBookActivity filterRankingBookActivity, int i2) {
        this.a = i2;
        this.b = filterRankingBookActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        FilterRankingBookActivity filterRankingBookActivity = this.b;
        switch (i2) {
            case 0:
                RankingPageResponse rankingPageResponse = (RankingPageResponse) obj;
                int i3 = FilterRankingBookActivity.G;
                String title = rankingPageResponse.getTitle();
                if (title == null) {
                    title = "";
                }
                ImageView imageView = ((z7) filterRankingBookActivity.C()).r;
                imageView.getClass();
                int i4 = 1;
                if (!imageView.isLaidOut() || imageView.isLayoutRequested()) {
                    imageView.addOnLayoutChangeListener(new an3(filterRankingBookActivity, 1));
                } else {
                    filterRankingBookActivity.K(true);
                }
                List<RankingPageFilterTag> time_filter = rankingPageResponse.getTime_filter();
                if (time_filter == null) {
                    return Unit.a;
                }
                ((z7) filterRankingBookActivity.C()).B.w.setText(title);
                ((z7) filterRankingBookActivity.C()).D.setText(title);
                AppCompatTextView appCompatTextView = ((z7) filterRankingBookActivity.C()).C;
                String copywriting = rankingPageResponse.getCopywriting();
                if (copywriting == null) {
                    copywriting = "";
                }
                appCompatTextView.setText(copywriting);
                XSlidingTabLayout2 xSlidingTabLayout2 = ((z7) filterRankingBookActivity.C()).A;
                xSlidingTabLayout2.getClass();
                xSlidingTabLayout2.setVisibility(time_filter.size() > 1 ? 0 : 8);
                AppCompatTextView appCompatTextView2 = ((z7) filterRankingBookActivity.C()).C;
                int paddingLeft = appCompatTextView2.getPaddingLeft();
                int paddingTop = appCompatTextView2.getPaddingTop();
                int paddingRight = appCompatTextView2.getPaddingRight();
                XSlidingTabLayout2 xSlidingTabLayout3 = ((z7) filterRankingBookActivity.C()).A;
                xSlidingTabLayout3.getClass();
                appCompatTextView2.setPadding(paddingLeft, paddingTop, paddingRight, xSlidingTabLayout3.getVisibility() == 0 ? 0 : goa.e(16.0f));
                LinearLayout linearLayout = ((z7) filterRankingBookActivity.C()).u;
                linearLayout.getClass();
                XSlidingTabLayout2 xSlidingTabLayout4 = ((z7) filterRankingBookActivity.C()).A;
                xSlidingTabLayout4.getClass();
                goa.r(linearLayout, null, Integer.valueOf(xSlidingTabLayout4.getVisibility() == 0 ? goa.e(16.0f) : 0), null, null, 13);
                ViewPager2 viewPager2 = ((z7) filterRankingBookActivity.C()).E;
                viewPager2.getClass();
                XSlidingTabLayout2 xSlidingTabLayout5 = ((z7) filterRankingBookActivity.C()).A;
                xSlidingTabLayout5.getClass();
                goa.r(viewPager2, null, Integer.valueOf(xSlidingTabLayout5.getVisibility() == 0 ? goa.e(8.0f) : 0), null, null, 13);
                XSlidingTabLayout2 xSlidingTabLayout6 = ((z7) filterRankingBookActivity.C()).A;
                ViewPager2 viewPager3 = ((z7) filterRankingBookActivity.C()).E;
                List<RankingPageFilterTag> list = time_filter;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String name = ((RankingPageFilterTag) it.next()).getName();
                    if (name == null) {
                        name = "";
                    }
                    arrayList.add(name);
                }
                xSlidingTabLayout6.g(viewPager3, arrayList, new eb(filterRankingBookActivity, time_filter, i4));
                ((z7) filterRankingBookActivity.C()).A.setOnPageSelectedAction(new ym3(filterRankingBookActivity, i4));
                ((z7) filterRankingBookActivity.C()).A.setOnTabSelectListener(new nl1(time_filter, filterRankingBookActivity));
                if (((b) filterRankingBookActivity.D()).s != -1) {
                    Iterator<T> it2 = list.iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            cd1.n();
                            throw null;
                        }
                        if (((RankingPageFilterTag) next).getType() == ((b) filterRankingBookActivity.D()).s) {
                            XSlidingTabLayout2 xSlidingTabLayout7 = ((z7) filterRankingBookActivity.C()).A;
                            xSlidingTabLayout7.e = i5;
                            xSlidingTabLayout7.f = i5;
                            ViewPager2 viewPager4 = xSlidingTabLayout7.b;
                            if (viewPager4 != null) {
                                viewPager4.d(i5, false);
                            }
                        }
                        i5 = i6;
                    }
                }
                ((z7) filterRankingBookActivity.C()).A.post(new s20(filterRankingBookActivity, ((z7) filterRankingBookActivity.C()).E.getCurrentItem(), 9));
                LinearLayout linearLayout2 = ((z7) filterRankingBookActivity.C()).u;
                linearLayout2.getClass();
                if (!linearLayout2.isLaidOut() || linearLayout2.isLayoutRequested()) {
                    linearLayout2.addOnLayoutChangeListener(new an3(filterRankingBookActivity, 2));
                } else {
                    filterRankingBookActivity.N();
                }
                return Unit.a;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int i7 = FilterRankingBookActivity.G;
                ((z7) filterRankingBookActivity.C()).A.post(new s20(filterRankingBookActivity, iIntValue, 9));
                return Unit.a;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                int i8 = FilterRankingBookActivity.G;
                float fL = iIntValue2 / filterRankingBookActivity.L();
                if (fL < 0.0f) {
                    fL = 0.0f;
                }
                if (fL > 1.0f) {
                    fL = 1.0f;
                }
                filterRankingBookActivity.O(fL);
                return Unit.a;
            default:
                int i9 = FilterRankingBookActivity.G;
                ((v69) obj).getClass();
                if (filterRankingBookActivity.isDestroyed() || filterRankingBookActivity.isFinishing()) {
                    return Unit.a;
                }
                filterRankingBookActivity.M();
                filterRankingBookActivity.N();
                return Unit.a;
        }
    }
}
