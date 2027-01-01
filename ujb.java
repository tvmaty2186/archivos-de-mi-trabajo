package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog;
import com.newleaf.app.android.victor.common.vote.v2.c;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ujb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VotePreviousWinsRankingDialog b;

    public /* synthetic */ ujb(VotePreviousWinsRankingDialog votePreviousWinsRankingDialog, int i2) {
        this.a = i2;
        this.b = votePreviousWinsRankingDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        final VotePreviousWinsRankingDialog votePreviousWinsRankingDialog = this.b;
        switch (i2) {
            case 0:
                Fragment parentFragment = votePreviousWinsRankingDialog.getParentFragment();
                final Function0 function0 = null;
                if (parentFragment == null) {
                    c81 c81VarA = wq8.a(c.class);
                    Function0<ebb> function1 = new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$activityViewModels$default$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final ebb invoke() {
                            return votePreviousWinsRankingDialog.requireActivity().getViewModelStore();
                        }
                    };
                    Function0<cw1> function2 = new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$activityViewModels$default$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final cw1 invoke() {
                            cw1 cw1Var;
                            Function0 function3 = function0;
                            return (function3 == null || (cw1Var = (cw1) function3.invoke()) == null) ? votePreviousWinsRankingDialog.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
                        }
                    };
                    Function0<bbb> function3 = new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$activityViewModels$default$3
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final bbb invoke() {
                            return votePreviousWinsRankingDialog.requireActivity().getDefaultViewModelProviderFactory();
                        }
                    };
                    ebb ebbVar = (ebb) function1.invoke();
                    bbb bbbVar = (bbb) function3.invoke();
                    cw1 cw1Var = (cw1) function2.invoke();
                    ebbVar.getClass();
                    bbbVar.getClass();
                    cw1Var.getClass();
                    pq pqVar = new pq(ebbVar, bbbVar, cw1Var);
                    String qualifiedName = c81VarA.getQualifiedName();
                    if (qualifiedName != null) {
                        return (c) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
                    }
                    zg0.p("Local and anonymous classes can not be ViewModels");
                    return null;
                }
                final pr9 pr9Var = new pr9(parentFragment, 27);
                final Lazy lazyA = a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$viewModels$default$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final fbb invoke() {
                        return (fbb) pr9Var.invoke();
                    }
                });
                c81 c81VarA2 = wq8.a(c.class);
                Function0<ebb> function4 = new Function0<ebb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$viewModels$default$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ebb invoke() {
                        return ((fbb) lazyA.getValue()).getViewModelStore();
                    }
                };
                Function0<cw1> function5 = new Function0<cw1>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$viewModels$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final cw1 invoke() {
                        cw1 cw1Var2;
                        Function0 function6 = function0;
                        if (function6 != null && (cw1Var2 = (cw1) function6.invoke()) != null) {
                            return cw1Var2;
                        }
                        fbb fbbVar = (fbb) lazyA.getValue();
                        fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                        return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
                    }
                };
                Function0<bbb> function6 = new Function0<bbb>() { // from class: com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog$mParentViewModel_delegate$lambda$0$$inlined$viewModels$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final bbb invoke() {
                        bbb defaultViewModelProviderFactory;
                        fbb fbbVar = (fbb) lazyA.getValue();
                        fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                        return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? votePreviousWinsRankingDialog.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
                    }
                };
                ebb ebbVar2 = (ebb) function4.invoke();
                bbb bbbVar2 = (bbb) function6.invoke();
                cw1 cw1Var2 = (cw1) function5.invoke();
                ebbVar2.getClass();
                bbbVar2.getClass();
                cw1Var2.getClass();
                pq pqVar2 = new pq(ebbVar2, bbbVar2, cw1Var2);
                String qualifiedName2 = c81VarA2.getQualifiedName();
                if (qualifiedName2 != null) {
                    return (c) pqVar2.f(c81VarA2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName2));
                }
                zg0.p("Local and anonymous classes can not be ViewModels");
                return null;
            default:
                votePreviousWinsRankingDialog.dismissAllowingStateLoss();
                return Unit.a;
        }
    }
}
