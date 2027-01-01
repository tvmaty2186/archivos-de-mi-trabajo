package defpackage;

import android.animation.ValueAnimator;
import android.util.LruCache;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import com.crazymaple.reelshort.novel.utils.NovelViewType;
import com.crazymaple.reelshort.novel.widget.refresh.NovelFootRefreshView;
import com.crazymaple.reelshort.novel.widget.refresh.NovelHeadRefreshView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aa7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelReadFragment b;

    public /* synthetic */ aa7(NovelReadFragment novelReadFragment, int i2) {
        this.a = i2;
        this.b = novelReadFragment;
    }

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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        er8 refreshKernel;
        er8 refreshKernel2;
        int i2 = this.a;
        int i3 = 5;
        int i4 = 4;
        boolean z = true;
        NovelReadFragment novelReadFragment = this.b;
        switch (i2) {
            case 0:
                List list = novelReadFragment.x().f4656i.f;
                list.getClass();
                tf0 tf0Var = (tf0) CollectionsKt.R(novelReadFragment.w().findFirstVisibleItemPosition(), list);
                novelReadFragment.y().g0(tf0Var != null ? tf0Var.a : 0);
                break;
            case 1:
                String str = (String) obj;
                NovelHeadRefreshView novelHeadRefreshView = novelReadFragment.j;
                if (novelHeadRefreshView != null) {
                    if (str == null || str.length() == 0) {
                        ((f14) novelReadFragment.k()).r.B = false;
                    } else {
                        ((f14) novelReadFragment.k()).r.B = true;
                        q adapter = novelHeadRefreshView.getBinding().v.getAdapter();
                        y97 y97Var = adapter instanceof y97 ? (y97) adapter : null;
                        if (y97Var != null) {
                            List list2 = (List) novelReadFragment.y().V.get(str);
                            if (list2 == null) {
                                list2 = EmptyList.INSTANCE;
                            }
                            int iH = cd1.h(list2);
                            if (iH < 0) {
                                iH = 0;
                            }
                            v layoutManager = novelHeadRefreshView.getBinding().v.getLayoutManager();
                            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                            if (list2.isEmpty()) {
                                novelHeadRefreshView.m();
                                ((f14) novelReadFragment.k()).r.q0 = 0.6f;
                                novelHeadRefreshView.setShowTopFront(false);
                            } else {
                                novelHeadRefreshView.k();
                                ((f14) novelReadFragment.k()).r.q0 = 0.1f;
                                novelHeadRefreshView.setShowTopFront(((tf0) list2.get(0)).f() == NovelViewType.UNLOCK_PANEL);
                            }
                            y97Var.b(list2, new u11(linearLayoutManager, iH, novelReadFragment, 13));
                        }
                    }
                }
                break;
            case 2:
                String str2 = (String) obj;
                NovelFootRefreshView novelFootRefreshView = novelReadFragment.k;
                if (novelFootRefreshView != null) {
                    if (str2 == null || str2.length() == 0) {
                        novelFootRefreshView.isEmptyView = true;
                        hp5 hp5Var = novelFootRefreshView.binding;
                        LottieAnimationView lottieAnimationView = hp5Var.t;
                        lottieAnimationView.getClass();
                        lottieAnimationView.setVisibility(8);
                        hp5Var.t.h();
                        Group group = hp5Var.q;
                        group.getClass();
                        group.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams = novelFootRefreshView.getLayoutParams();
                        if (layoutParams != null) {
                            int i5 = layoutParams.height;
                            int i6 = novelFootRefreshView.loadingHeight;
                            if (i5 != i6) {
                                layoutParams.height = i6;
                                novelFootRefreshView.setLayoutParams(layoutParams);
                                er8 er8Var = novelFootRefreshView.refreshKernel;
                                if (er8Var != null) {
                                    ((si5) er8Var).E(novelFootRefreshView);
                                }
                            }
                        }
                    } else {
                        q adapter2 = novelFootRefreshView.getBinding().v.getAdapter();
                        y97 y97Var2 = adapter2 instanceof y97 ? (y97) adapter2 : null;
                        if (y97Var2 != null) {
                            List list3 = (List) novelReadFragment.y().V.get(str2);
                            if (list3 == null) {
                                list3 = EmptyList.INSTANCE;
                            }
                            if (list3.isEmpty()) {
                                novelFootRefreshView.m();
                                ((f14) novelReadFragment.k()).r.r0 = 0.6f;
                                novelFootRefreshView.setShowTopFront(false);
                            } else {
                                novelFootRefreshView.k();
                                ((f14) novelReadFragment.k()).r.r0 = 0.1f;
                                novelFootRefreshView.setShowTopFront(((tf0) list3.get(0)).f() == NovelViewType.UNLOCK_PANEL);
                            }
                            y97Var2.b(list3, new ca7(novelReadFragment, i3));
                        }
                    }
                }
                break;
            case 3:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                if (bookChapterEntity != null && bookChapterEntity.isReadEnable() && !Intrinsics.b(novelReadFragment.y().d0, bookChapterEntity.getChapter_id())) {
                    novelReadFragment.y().j0(bookChapterEntity, "play_start", 0);
                    novelReadFragment.y().f0();
                    LruCache lruCache = d11.a;
                    d11.e(bookChapterEntity.getBook_id()).D(bookChapterEntity.getChapter_id());
                }
                break;
            case 4:
                ((f14) novelReadFragment.k()).q.post(new ca7(novelReadFragment, z ? 1 : 0));
                break;
            case 5:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                NovelHeadRefreshView novelHeadRefreshView2 = novelReadFragment.j;
                if (novelHeadRefreshView2 != null && (refreshKernel = novelHeadRefreshView2.getRefreshKernel()) != null) {
                    ValueAnimator valueAnimatorT = ((si5) refreshKernel).t(novelHeadRefreshView2.getFullHeight());
                    if (valueAnimatorT != null) {
                        valueAnimatorT.addListener(new oo(5, function0));
                    }
                }
                break;
            case 6:
                Function0 function1 = (Function0) obj;
                function1.getClass();
                NovelFootRefreshView novelFootRefreshView2 = novelReadFragment.k;
                if (novelFootRefreshView2 != null && (refreshKernel2 = novelFootRefreshView2.getRefreshKernel()) != null) {
                    ValueAnimator valueAnimatorT2 = ((si5) refreshKernel2).t(-novelFootRefreshView2.getFullHeight());
                    if (valueAnimatorT2 != null) {
                        valueAnimatorT2.addListener(new oo(4, function1));
                    }
                }
                break;
            case 7:
                novelReadFragment.x().b((List) obj, new ca7(novelReadFragment, 2));
                break;
            case 8:
                tg1 tg1Var = (tg1) obj;
                if (tg1Var.a) {
                    novelReadFragment.w().scrollToPositionWithOffset(tg1Var.b, tg1Var.c);
                }
                break;
            case 9:
                if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
                    ((f14) novelReadFragment.k()).q.post(new ca7(novelReadFragment, 3));
                }
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                int iIntValue = num.intValue();
                NovelHeadRefreshView novelHeadRefreshView3 = novelReadFragment.j;
                if (iIntValue == 0) {
                    if (novelHeadRefreshView3 != null) {
                        novelHeadRefreshView3.setDart(true);
                    }
                    NovelFootRefreshView novelFootRefreshView3 = novelReadFragment.k;
                    if (novelFootRefreshView3 != null) {
                        novelFootRefreshView3.setDart(true);
                    }
                } else {
                    if (novelHeadRefreshView3 != null) {
                        novelHeadRefreshView3.setDart(false);
                    }
                    NovelFootRefreshView novelFootRefreshView4 = novelReadFragment.k;
                    if (novelFootRefreshView4 != null) {
                        novelFootRefreshView4.setDart(false);
                    }
                }
                ((f14) novelReadFragment.k()).q.post(new ca7(novelReadFragment, i4));
                break;
        }
        return Unit.a;
    }
}
