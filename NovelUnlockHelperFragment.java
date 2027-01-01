package com.crazymaple.reelshort.novel.unlock;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.manager.l;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.gn4;
import defpackage.ha7;
import defpackage.ia7;
import defpackage.va3;
import defpackage.wq8;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/crazymaple/reelshort/novel/unlock/NovelUnlockHelperFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelUnlockHelperFragment extends Fragment {
    public final zab a;
    public BookRechargeDialog b;
    public NovelWatchAdDialog c;
    public final Lazy d = a.b(new ia7(this, 2));

    public NovelUnlockHelperFragment() {
        final Function0 function0 = null;
        this.a = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
    }

    public final void h(boolean z, Function1 function1) {
        l lVar = xxa.a;
        if (!lVar.n) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (j().k() != null) {
            int iY = lVar.y();
            BookChapterEntity bookChapterEntityK = j().k();
            bookChapterEntityK.getClass();
            if (iY >= bookChapterEntityK.getUnlock_coins()) {
                function1.invoke(Boolean.FALSE);
                return;
            }
        }
        FragmentActivity activity = getActivity();
        com.newleaf.app.android.victor.manager.a.a(activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, (xw5) this.d.getValue(), new gn4(null, j(), 1), z, function1, new ha7(this, 3), new ia7(this, 0), new ia7(this, 1));
    }

    public final c j() {
        return (c) this.a.getValue();
    }

    public final void k() {
        Object value = j().v().getValue();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.b(value, bool)) {
            return;
        }
        j().v().postValue(bool);
    }

    public final void l() {
        if (j().w0) {
            return;
        }
        BookChapterEntity bookChapterEntityK = j().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            Object value = j().v().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.b(value, bool)) {
                return;
            }
            j().v().postValue(bool);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return new FrameLayout(layoutInflater.getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        j().u().observe(getViewLifecycleOwner(), new va3(16, new ha7(this, 0)));
        j().l().observe(getViewLifecycleOwner(), new va3(16, new ha7(this, 1)));
        j().r().observe(getViewLifecycleOwner(), new va3(16, new ha7(this, 2)));
    }
}
