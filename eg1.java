package defpackage;

import android.animation.ValueAnimator;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.ComicLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.view.refresh.ComicFootRefreshView;
import com.crazymaple.reelshort.comic.view.refresh.ComicHeadRefreshView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class eg1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicReadFragment b;

    public /* synthetic */ eg1(ComicReadFragment comicReadFragment, int i2) {
        this.a = i2;
        this.b = comicReadFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        er8 refreshKernel;
        er8 refreshKernel2;
        int i2 = this.a;
        int i3 = 2;
        int i4 = 3;
        int i5 = 1;
        ComicReadFragment comicReadFragment = this.b;
        switch (i2) {
            case 0:
                tg1 tg1Var = (tg1) obj;
                if (tg1Var.a) {
                    comicReadFragment.x().scrollToPositionWithOffset(tg1Var.b, tg1Var.c);
                }
                break;
            case 1:
                if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
                    ((fz3) comicReadFragment.k()).q.post(new fg1(comicReadFragment, 4));
                }
                break;
            case 2:
                String str = (String) obj;
                ComicHeadRefreshView comicHeadRefreshView = comicReadFragment.f801i;
                if (comicHeadRefreshView != null) {
                    if (str == null || str.length() == 0) {
                        ((fz3) comicReadFragment.k()).r.B = false;
                    } else {
                        ((fz3) comicReadFragment.k()).r.B = true;
                        q adapter = comicHeadRefreshView.getBinding().v.getAdapter();
                        zf1 zf1Var = adapter instanceof zf1 ? (zf1) adapter : null;
                        if (zf1Var != null) {
                            List list = (List) comicReadFragment.z().V.get(str);
                            if (list == null) {
                                list = EmptyList.INSTANCE;
                            }
                            int iH = cd1.h(list);
                            int i6 = iH >= 0 ? iH : 0;
                            v layoutManager = comicHeadRefreshView.getBinding().v.getLayoutManager();
                            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                            if (list.isEmpty()) {
                                comicHeadRefreshView.l();
                                ((fz3) comicReadFragment.k()).r.q0 = 0.6f;
                            } else {
                                comicHeadRefreshView.k();
                                ((fz3) comicReadFragment.k()).r.q0 = 0.1f;
                            }
                            zf1Var.b(list, new u11(linearLayoutManager, i6, comicReadFragment, 1));
                        }
                    }
                }
                break;
            case 3:
                String str2 = (String) obj;
                ComicFootRefreshView comicFootRefreshView = comicReadFragment.j;
                if (comicFootRefreshView != null) {
                    if (str2 == null || str2.length() == 0) {
                        comicFootRefreshView.isEmptyView = true;
                        ho5 ho5Var = comicFootRefreshView.binding;
                        LottieAnimationView lottieAnimationView = ho5Var.t;
                        lottieAnimationView.getClass();
                        lottieAnimationView.setVisibility(8);
                        ho5Var.t.h();
                        Group group = ho5Var.q;
                        group.getClass();
                        group.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams = comicFootRefreshView.getLayoutParams();
                        if (layoutParams != null) {
                            int i7 = layoutParams.height;
                            int i8 = comicFootRefreshView.loadingHeight;
                            if (i7 != i8) {
                                layoutParams.height = i8;
                                comicFootRefreshView.setLayoutParams(layoutParams);
                                er8 er8Var = comicFootRefreshView.refreshKernel;
                                if (er8Var != null) {
                                    ((si5) er8Var).E(comicFootRefreshView);
                                }
                            }
                        }
                    } else {
                        q adapter2 = comicFootRefreshView.getBinding().v.getAdapter();
                        zf1 zf1Var2 = adapter2 instanceof zf1 ? (zf1) adapter2 : null;
                        if (zf1Var2 != null) {
                            List list2 = (List) comicReadFragment.z().V.get(str2);
                            if (list2 == null) {
                                list2 = EmptyList.INSTANCE;
                            }
                            if (list2.isEmpty()) {
                                comicFootRefreshView.l();
                                ((fz3) comicReadFragment.k()).r.r0 = 0.6f;
                            } else {
                                comicFootRefreshView.k();
                                ((fz3) comicReadFragment.k()).r.r0 = 0.1f;
                            }
                            zf1Var2.b(list2, new fg1(comicReadFragment, i5));
                        }
                    }
                }
                break;
            case 4:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                if (bookChapterEntity != null && bookChapterEntity.isReadEnable() && !Intrinsics.b(comicReadFragment.z().b0, bookChapterEntity.getChapter_id())) {
                    comicReadFragment.z().e0(bookChapterEntity, "play_start", 0);
                    comicReadFragment.z().d0();
                    LruCache lruCache = d11.a;
                    d11.d(bookChapterEntity.getBook_id()).F(bookChapterEntity.getChapter_id());
                }
                comicReadFragment.w();
                break;
            case 5:
                ((fz3) comicReadFragment.k()).q.post(new fg1(comicReadFragment, i3));
                break;
            case 6:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                ComicHeadRefreshView comicHeadRefreshView2 = comicReadFragment.f801i;
                if (comicHeadRefreshView2 != null && (refreshKernel = comicHeadRefreshView2.getRefreshKernel()) != null) {
                    ValueAnimator valueAnimatorT = ((si5) refreshKernel).t(z69.f());
                    if (valueAnimatorT != null) {
                        valueAnimatorT.addListener(new oo(3, function0));
                    }
                }
                break;
            case 7:
                Function0 function1 = (Function0) obj;
                function1.getClass();
                ComicFootRefreshView comicFootRefreshView2 = comicReadFragment.j;
                if (comicFootRefreshView2 != null && (refreshKernel2 = comicFootRefreshView2.getRefreshKernel()) != null) {
                    ValueAnimator valueAnimatorT2 = ((si5) refreshKernel2).t(-comicFootRefreshView2.getFullHeight());
                    if (valueAnimatorT2 != null) {
                        valueAnimatorT2.addListener(new oo(2, function1));
                    }
                }
                break;
            case 8:
                ((v69) obj).getClass();
                try {
                    ComicLayoutManager comicLayoutManagerX = comicReadFragment.x();
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                    int iFindFirstVisibleItemPosition = comicLayoutManagerX.findFirstVisibleItemPosition();
                    ref$IntRef.element = iFindFirstVisibleItemPosition;
                    View viewFindViewByPosition = comicLayoutManagerX.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (viewFindViewByPosition != null) {
                        ref$IntRef2.element = viewFindViewByPosition.getTop();
                    }
                    q adapter3 = ((fz3) comicReadFragment.k()).q.getAdapter();
                    ((fz3) comicReadFragment.k()).q.getRecycledViewPool().a();
                    ((fz3) comicReadFragment.k()).q.setAdapter(null);
                    ((fz3) comicReadFragment.k()).q.setAdapter(adapter3);
                    if (ref$IntRef.element >= 0) {
                        ((fz3) comicReadFragment.k()).q.post(new be(comicLayoutManagerX, 13, ref$IntRef, ref$IntRef2));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                comicReadFragment.y().b((List) obj, new fg1(comicReadFragment, i4));
                break;
        }
        return Unit.a;
    }
}
