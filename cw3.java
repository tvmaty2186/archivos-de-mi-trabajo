package defpackage;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cw3 extends ObservableListMultiTypeAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ForYouNewBookFragment f2576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw3(ForYouNewBookFragment forYouNewBookFragment, ObservableArrayList observableArrayList) {
        super(observableArrayList);
        this.f2576i = forYouNewBookFragment;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        ?? arrayList;
        int i2;
        c0Var.getClass();
        super.onViewAttachedToWindow(c0Var);
        if (c0Var instanceof r17) {
            int layoutPosition = ((r17) c0Var).getLayoutPosition();
            ForYouNewBookFragment forYouNewBookFragment = this.f2576i;
            int i3 = CollectionsKt.firstOrNull(((d) forYouNewBookFragment.l()).k) instanceof pf0 ? layoutPosition + 1 : layoutPosition;
            d dVar = (d) forYouNewBookFragment.l();
            LinkedHashMap linkedHashMap = dVar.G;
            rf0 rf0Var = (rf0) CollectionsKt.R(layoutPosition, dVar.k);
            if (rf0Var == null || !(rf0Var instanceof pf0)) {
                return;
            }
            HallBookBean hallBookBean = ((pf0) rf0Var).a;
            String strE = do3.e(layoutPosition, hallBookBean.getBook_id(), SubSlotAdStatusManager.SPLIT_S);
            if (linkedHashMap.containsKey(strE)) {
                return;
            }
            String book_id = hallBookBean.getBook_id();
            boolean have_trailer = hallBookBean.getHave_trailer();
            List<TagBean> tag_list = hallBookBean.getTag_list();
            if (tag_list != null) {
                List<TagBean> list = tag_list;
                arrayList = new ArrayList(dd1.o(list, 10));
                for (TagBean tagBean : list) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
            } else {
                arrayList = EmptyList.INSTANCE;
            }
            int set_remind = hallBookBean.getSet_remind();
            int get_coupon_status = hallBookBean.getGet_coupon_status();
            if (get_coupon_status != 0) {
                i2 = 1;
                if (get_coupon_status == 1 || (get_coupon_status != 2 && get_coupon_status != 3)) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            linkedHashMap.put(strE, new kt8(i3, book_id, have_trailer, arrayList, set_remind, i2));
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        int layoutPosition;
        ForYouNewBookFragment forYouNewBookFragment;
        tf5 tf5VarV;
        c0Var.getClass();
        super.onViewDetachedFromWindow(c0Var);
        if (!(c0Var instanceof r17) || (tf5VarV = ForYouNewBookFragment.v((forYouNewBookFragment = this.f2576i), (layoutPosition = ((r17) c0Var).getLayoutPosition()))) == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = tf5VarV.A;
        FrameLayout frameLayout = tf5VarV.u;
        rf0 rf0Var = (rf0) CollectionsKt.R(layoutPosition, ((d) forYouNewBookFragment.l()).k);
        if (rf0Var != null && (rf0Var instanceof pf0) && ((pf0) rf0Var).a.getHave_trailer()) {
            ImageView imageView = tf5VarV.x;
            imageView.getClass();
            imageView.setVisibility(0);
        }
        ImageView imageView2 = tf5VarV.v;
        imageView2.getClass();
        imageView2.setVisibility(0);
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.d();
        ProgressBar progressBar = tf5VarV.B;
        progressBar.getClass();
        progressBar.setVisibility(8);
        int childCount = frameLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = frameLayout.getChildAt(i2);
            if (childAt instanceof TextureView) {
                ((d) forYouNewBookFragment.l()).q(true);
                frameLayout.removeView(childAt);
                return;
            }
        }
    }
}
