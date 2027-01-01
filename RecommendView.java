package com.newleaf.app.android.victor.player.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.view.RecommendView;
import defpackage.goa;
import defpackage.hj7;
import defpackage.lg;
import defpackage.nw7;
import defpackage.po8;
import defpackage.qf1;
import defpackage.qo8;
import defpackage.u44;
import defpackage.u58;
import defpackage.wy7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010:\u001a\n \u000e*\u0004\u0018\u000103038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010>\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER<\u0010P\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020I\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/RecommendView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "getCurBook", "()Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "Lwy7;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Lwy7;", "mBinding", "b", "I", "getCurPosition", "()I", "setCurPosition", "(I)V", "curPosition", "Lcom/newleaf/app/android/victor/base/multitype/ObservableListMultiTypeAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/newleaf/app/android/victor/base/multitype/ObservableListMultiTypeAdapter;", "getAdapter", "()Lcom/newleaf/app/android/victor/base/multitype/ObservableListMultiTypeAdapter;", "setAdapter", "(Lcom/newleaf/app/android/victor/base/multitype/ObservableListMultiTypeAdapter;)V", "adapter", "Lhj7;", "e", "Lhj7;", "getPageHelper", "()Lhj7;", "setPageHelper", "(Lhj7;)V", "pageHelper", "Landroidx/recyclerview/widget/LinearLayoutManager;", "f", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "layoutManager", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "getAnimator", "()Landroid/animation/ValueAnimator;", "setAnimator", "(Landroid/animation/ValueAnimator;)V", "animator", "h", "getAnimatedValue", "setAnimatedValue", "animatedValue", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "i", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "getCurEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "setCurEpisodeEntity", "(Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;)V", "curEpisodeEntity", "Lkotlin/Function3;", "", "", "j", "Lu44;", "getPlayClickListener", "()Lu44;", "setPlayClickListener", "(Lu44;)V", "playClickListener", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecommendView extends FrameLayout {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int curPosition;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ObservableListMultiTypeAdapter adapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public hj7 pageHelper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public LinearLayoutManager layoutManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ValueAnimator animator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int animatedValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public BaseEpisodeEntity curEpisodeEntity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public u44 playClickListener;
    public String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    public RecommendView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 6));
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.pageHelper = new hj7();
        final int i3 = 0;
        this.layoutManager = new LinearLayoutManager(context, 0, false);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 3000);
        this.animator = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new lg(this, 15));
        ValueAnimator valueAnimator = this.animator;
        valueAnimator.getClass();
        valueAnimator.addListener(new qf1(this, 6));
        this.animator.setDuration(3000L);
        final wy7 mBinding = getMBinding();
        goa.n(new Function0(this) { // from class: oo8
            public final /* synthetic */ RecommendView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                wy7 wy7Var = mBinding;
                RecommendView recommendView = this.b;
                switch (i4) {
                    case 0:
                        int i5 = recommendView.curPosition;
                        if (i5 > 0) {
                            RecyclerView recyclerView = wy7Var.t;
                            int i6 = i5 - 1;
                            recommendView.curPosition = i6;
                            recyclerView.smoothScrollToPosition(i6);
                        }
                        if (recommendView.curPosition == 0) {
                            wy7Var.q.setVisibility(8);
                        }
                        if (recommendView.curPosition < recommendView.c.size() - 1) {
                            wy7Var.r.setVisibility(0);
                        }
                        break;
                    default:
                        int i7 = recommendView.curPosition;
                        ArrayList arrayList2 = recommendView.c;
                        if (i7 < arrayList2.size() - 1) {
                            RecyclerView recyclerView2 = wy7Var.t;
                            int i8 = recommendView.curPosition + 1;
                            recommendView.curPosition = i8;
                            recyclerView2.smoothScrollToPosition(i8);
                        }
                        if (recommendView.curPosition == arrayList2.size() - 1) {
                            wy7Var.r.setVisibility(8);
                        }
                        if (recommendView.curPosition > 0) {
                            wy7Var.q.setVisibility(0);
                        }
                        break;
                }
                return Unit.a;
            }
        }, mBinding.q);
        final int i4 = 1;
        goa.n(new Function0(this) { // from class: oo8
            public final /* synthetic */ RecommendView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                wy7 wy7Var = mBinding;
                RecommendView recommendView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = recommendView.curPosition;
                        if (i6 > 0) {
                            RecyclerView recyclerView = wy7Var.t;
                            int i7 = i6 - 1;
                            recommendView.curPosition = i7;
                            recyclerView.smoothScrollToPosition(i7);
                        }
                        if (recommendView.curPosition == 0) {
                            wy7Var.q.setVisibility(8);
                        }
                        if (recommendView.curPosition < recommendView.c.size() - 1) {
                            wy7Var.r.setVisibility(0);
                        }
                        break;
                    default:
                        int i8 = recommendView.curPosition;
                        ArrayList arrayList2 = recommendView.c;
                        if (i8 < arrayList2.size() - 1) {
                            RecyclerView recyclerView2 = wy7Var.t;
                            int i9 = recommendView.curPosition + 1;
                            recommendView.curPosition = i9;
                            recyclerView2.smoothScrollToPosition(i9);
                        }
                        if (recommendView.curPosition == arrayList2.size() - 1) {
                            wy7Var.r.setVisibility(8);
                        }
                        if (recommendView.curPosition > 0) {
                            wy7Var.q.setVisibility(0);
                        }
                        break;
                }
                return Unit.a;
            }
        }, mBinding.r);
        goa.n(new u58(this, 9), mBinding.s);
        RecyclerView recyclerView = mBinding.t;
        recyclerView.setLayoutManager(this.layoutManager);
        this.pageHelper.attachToRecyclerView(recyclerView);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
        observableListMultiTypeAdapter.register(RecommendBook.class, (ItemViewDelegate) new po8(context, this));
        this.adapter = observableListMultiTypeAdapter;
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.addOnScrollListener(new qo8(this, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wy7 getMBinding() {
        return (wy7) this.mBinding.getValue();
    }

    public final void b(List list, EpisodeEntity episodeEntity, String str) {
        this.curEpisodeEntity = episodeEntity;
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(list);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.adapter;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
        getMBinding().q.setVisibility(8);
        if (arrayList.size() == 1) {
            getMBinding().r.setVisibility(8);
        }
        this.curPosition = 0;
        this.k = str;
        this.animator.start();
    }

    public final void c(boolean z) {
        if (z) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.adapter;
            if (observableListMultiTypeAdapter != null) {
                observableListMultiTypeAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        v layoutManager = getMBinding().t.getLayoutManager();
        layoutManager.getClass();
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        v layoutManager2 = getMBinding().t.getLayoutManager();
        layoutManager2.getClass();
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.adapter;
        if (iFindLastVisibleItemPosition > iFindFirstVisibleItemPosition) {
            if (observableListMultiTypeAdapter2 != null) {
                observableListMultiTypeAdapter2.notifyItemRangeChanged(iFindFirstVisibleItemPosition, (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1, 1);
            }
        } else if (observableListMultiTypeAdapter2 != null) {
            observableListMultiTypeAdapter2.notifyItemChanged(iFindFirstVisibleItemPosition, 1);
        }
    }

    @Nullable
    public final ObservableListMultiTypeAdapter getAdapter() {
        return this.adapter;
    }

    public final int getAnimatedValue() {
        return this.animatedValue;
    }

    public final ValueAnimator getAnimator() {
        return this.animator;
    }

    @NotNull
    public final RecommendBook getCurBook() {
        return (RecommendBook) this.c.get(this.curPosition);
    }

    @Nullable
    public final BaseEpisodeEntity getCurEpisodeEntity() {
        return this.curEpisodeEntity;
    }

    public final int getCurPosition() {
        return this.curPosition;
    }

    @NotNull
    public final LinearLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    @NotNull
    public final hj7 getPageHelper() {
        return this.pageHelper;
    }

    @Nullable
    public final u44 getPlayClickListener() {
        return this.playClickListener;
    }

    public final void setAdapter(@Nullable ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        this.adapter = observableListMultiTypeAdapter;
    }

    public final void setAnimatedValue(int i2) {
        this.animatedValue = i2;
    }

    public final void setAnimator(ValueAnimator valueAnimator) {
        this.animator = valueAnimator;
    }

    public final void setCurEpisodeEntity(@Nullable BaseEpisodeEntity baseEpisodeEntity) {
        this.curEpisodeEntity = baseEpisodeEntity;
    }

    public final void setCurPosition(int i2) {
        this.curPosition = i2;
    }

    public final void setLayoutManager(@NotNull LinearLayoutManager linearLayoutManager) {
        linearLayoutManager.getClass();
        this.layoutManager = linearLayoutManager;
    }

    public final void setPageHelper(@NotNull hj7 hj7Var) {
        hj7Var.getClass();
        this.pageHelper = hj7Var;
    }

    public final void setPlayClickListener(@Nullable u44 u44Var) {
        this.playClickListener = u44Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RecommendView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
