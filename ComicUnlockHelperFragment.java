package com.crazymaple.reelshort.comic.unlock;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment;
import com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fb;
import defpackage.wq8;
import defpackage.zab;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/crazymaple/reelshort/comic/unlock/ComicUnlockHelperFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicUnlockHelperFragment extends Fragment {
    public final zab a;
    public BookRechargeDialog b;

    public ComicUnlockHelperFragment() {
        final Function0 function0 = null;
        this.a = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment$special$$inlined$activityViewModels$default$2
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

    public final c h() {
        return (c) this.a.getValue();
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
        final int i2 = 0;
        h().u().observe(getViewLifecycleOwner(), new fb(15, new Function1(this) { // from class: ug1
            public final /* synthetic */ ComicUnlockHelperFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                ComicUnlockHelperFragment comicUnlockHelperFragment = this.b;
                switch (i3) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.getClass();
                        if (bool.booleanValue()) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        } else {
                            BookRechargeDialog bookRechargeDialog = comicUnlockHelperFragment.b;
                            if (bookRechargeDialog != null) {
                                bookRechargeDialog.dismissAllowingStateLoss();
                            }
                        }
                        break;
                    case 1:
                        BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                        bookChapterEntity.getClass();
                        if (comicUnlockHelperFragment.h().Z(bookChapterEntity)) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        }
                        break;
                    default:
                        comicUnlockHelperFragment.h().u().setValue(Boolean.FALSE);
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        h().l().observe(getViewLifecycleOwner(), new fb(15, new Function1(this) { // from class: ug1
            public final /* synthetic */ ComicUnlockHelperFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                ComicUnlockHelperFragment comicUnlockHelperFragment = this.b;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.getClass();
                        if (bool.booleanValue()) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        } else {
                            BookRechargeDialog bookRechargeDialog = comicUnlockHelperFragment.b;
                            if (bookRechargeDialog != null) {
                                bookRechargeDialog.dismissAllowingStateLoss();
                            }
                        }
                        break;
                    case 1:
                        BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                        bookChapterEntity.getClass();
                        if (comicUnlockHelperFragment.h().Z(bookChapterEntity)) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        }
                        break;
                    default:
                        comicUnlockHelperFragment.h().u().setValue(Boolean.FALSE);
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        h().r().observe(getViewLifecycleOwner(), new fb(15, new Function1(this) { // from class: ug1
            public final /* synthetic */ ComicUnlockHelperFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                ComicUnlockHelperFragment comicUnlockHelperFragment = this.b;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.getClass();
                        if (bool.booleanValue()) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        } else {
                            BookRechargeDialog bookRechargeDialog = comicUnlockHelperFragment.b;
                            if (bookRechargeDialog != null) {
                                bookRechargeDialog.dismissAllowingStateLoss();
                            }
                        }
                        break;
                    case 1:
                        BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                        bookChapterEntity.getClass();
                        if (comicUnlockHelperFragment.h().Z(bookChapterEntity)) {
                            ki1.C(b.a(comicUnlockHelperFragment), null, null, new ComicUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(comicUnlockHelperFragment, null, comicUnlockHelperFragment), 3);
                        }
                        break;
                    default:
                        comicUnlockHelperFragment.h().u().setValue(Boolean.FALSE);
                        break;
                }
                return Unit.a;
            }
        }));
    }
}
