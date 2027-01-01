package defpackage;

import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class uqa implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcSelectSeriesFragment b;

    public /* synthetic */ uqa(UgcSelectSeriesFragment ugcSelectSeriesFragment, int i2) {
        this.a = i2;
        this.b = ugcSelectSeriesFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        UgcSelectSeriesFragment ugcSelectSeriesFragment = this.b;
        switch (i2) {
            case 0:
                ((m24) ugcSelectSeriesFragment.k()).r.t(ugcSelectSeriesFragment.w().l);
                break;
            case 1:
                UgcDraftBook ugcDraftBook = (UgcDraftBook) obj;
                ugcDraftBook.getClass();
                ugcSelectSeriesFragment.w().q(ugcDraftBook);
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                ViewPager2 viewPager2 = ((m24) ugcSelectSeriesFragment.k()).w;
                if (viewPager2.getPaddingBottom() != iIntValue) {
                    viewPager2.setPadding(viewPager2.getPaddingLeft(), viewPager2.getPaddingTop(), viewPager2.getPaddingRight(), iIntValue);
                }
                break;
        }
        return Unit.a;
    }
}
