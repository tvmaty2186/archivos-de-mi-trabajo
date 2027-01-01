package com.newleaf.app.android.victor.hall;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import defpackage.cd1;
import defpackage.h46;
import defpackage.j2b;
import defpackage.k8;
import defpackage.m55;
import defpackage.n46;
import defpackage.nk2;
import defpackage.ub1;
import defpackage.vg1;
import defpackage.ws1;
import defpackage.xr2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1", f = "MainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef $lottieResource1$inlined;
    final /* synthetic */ Ref$ObjectRef $lottieResource2$inlined;
    final /* synthetic */ TabType $type$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, MainFragment mainFragment, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, TabType tabType) {
        super(2, continuation);
        this.this$0 = mainFragment;
        this.$lottieResource1$inlined = ref$ObjectRef;
        this.$lottieResource2$inlined = ref$ObjectRef2;
        this.$type$inlined = tabType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 mainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 = new MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$lottieResource1$inlined, this.$lottieResource2$inlined, this.$type$inlined);
        mainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return mainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        h46 h46Var = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        MainFragment mainFragment = this.this$0;
        if (!mainFragment.z) {
            mainFragment.z = true;
            MainBottomTabView mainBottomTabView = ((k8) mainFragment.k()).x;
            mainBottomTabView.getClass();
            if (!mainBottomTabView.isLaidOut() || mainBottomTabView.isLayoutRequested()) {
                mainBottomTabView.addOnLayoutChangeListener(new n46(ws1Var, this.$lottieResource1$inlined, this.$lottieResource2$inlined, this.this$0, this.$type$inlined));
            } else {
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                ArrayList arrayList = this.this$0.g;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        cd1.n();
                        throw null;
                    }
                    h46 h46Var2 = (h46) obj2;
                    if (h46Var2.a == TabType.REWARDS) {
                        ref$IntRef.element = i2;
                        h46Var = h46Var2;
                        break;
                    }
                    i2 = i4;
                }
                if (ref$IntRef.element != -1 && h46Var != null) {
                    RewardGuideDialog rewardGuideDialog = new RewardGuideDialog();
                    String str = (String) this.$lottieResource1$inlined.element;
                    if (str == null) {
                        str = "";
                    }
                    rewardGuideDialog.f1953i = str;
                    String str2 = (String) this.$lottieResource2$inlined.element;
                    rewardGuideDialog.j = str2 != null ? str2 : "";
                    com.google.android.material.tabs.b bVarH = ((k8) this.this$0.k()).x.h(ref$IntRef.element);
                    if (bVarH != null && (view = bVarH.f) != null) {
                        view.getGlobalVisibleRect(rewardGuideDialog.k);
                        rewardGuideDialog.o = new vg1(view, 2);
                        TextView textView = (TextView) view.findViewById(R.id.tv_tab);
                        if (textView != null) {
                            textView.getGlobalVisibleRect(rewardGuideDialog.m);
                            CharSequence text = textView.getText();
                            text.getClass();
                            rewardGuideDialog.n = text;
                        }
                        ImageView imageView = (ImageView) view.findViewById(R.id.iv_tab);
                        if (imageView != null) {
                            imageView.getGlobalVisibleRect(rewardGuideDialog.l);
                            MainFragment mainFragment2 = this.this$0;
                            rewardGuideDialog.p = new xr2(mainFragment2, 14);
                            rewardGuideDialog.q = new ub1(ws1Var, 2, mainFragment2, ref$IntRef);
                        }
                        HashMap map = nk2.a;
                        nk2.a(this.$type$inlined).b(rewardGuideDialog);
                    }
                }
            }
        }
        return Unit.a;
    }
}
