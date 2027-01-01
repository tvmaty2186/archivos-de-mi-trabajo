package defpackage;

import androidx.lifecycle.b;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.database.CountDownEntity;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.MainFragment$observe$lambda$1$0$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.view.CountDownTextView;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dt1 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dt1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r8v14, types: [T, yt9] */
    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        bt1 bt1Var2;
        int i2 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                CountDownEntity countDownEntity = (CountDownEntity) obj3;
                CountDownTextView countDownTextView = (CountDownTextView) obj2;
                ((Integer) obj).getClass();
                int i3 = CountDownTextView.j;
                if (countDownEntity.getRent_count_down() != 0) {
                    Locale locale = Locale.ENGLISH;
                    String strO = ji1.o(R.string.rent_limit_time);
                    strO.getClass();
                    countDownTextView.setText(String.format(locale, strO, Arrays.copyOf(new Object[]{mq5.a0(countDownEntity.getRent_count_down())}, 1)));
                    countDownEntity.setRent_count_down(countDownEntity.getRent_count_down() - 1);
                } else {
                    if (countDownTextView.countDownTask != null) {
                        ab6 ab6Var = ct1.a;
                        if (ab6Var.B().containsKey(1000)) {
                            bt1Var = (bt1) js1.g(1000, ab6Var.B());
                        } else {
                            bt1Var = new bt1(1000);
                            ab6Var.B().put(1000, bt1Var);
                        }
                        jc7 jc7Var = countDownTextView.countDownTask;
                        jc7Var.getClass();
                        bt1Var.d(jc7Var);
                    }
                    countDownTextView.countDownTask = null;
                    countDownTextView.setVisibility(8);
                    Function0 function0 = countDownTextView.downOverAction;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                break;
            case 1:
                MainFragment mainFragment = (MainFragment) obj3;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                LinkedHashSet linkedHashSet = MainFragment.L;
                TabType tabTypeF = mainFragment.F();
                if (tabTypeF != null && !nk2.a(tabTypeF).i(wq8.a(RewardGuideDialog.class))) {
                    try {
                        xh5 xh5Var = (xh5) ref$ObjectRef.element;
                        if (xh5Var != null) {
                            xh5Var.h(null);
                        }
                        ref$ObjectRef.element = ki1.C(b.a(mainFragment), null, null, new MainFragment$observe$lambda$1$0$0$$inlined$withOnResumed$1(mainFragment, null, mainFragment, tabTypeF), 3);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
            default:
                VoteCountDownText voteCountDownText = (VoteCountDownText) obj3;
                String str = (String) obj2;
                ((Integer) obj).getClass();
                long j = voteCountDownText.f1933i;
                if (j >= 0) {
                    voteCountDownText.setText(VoteCountDownText.h(j, str));
                    voteCountDownText.f1933i--;
                } else {
                    if (voteCountDownText.f1932h != null) {
                        ab6 ab6Var2 = ct1.a;
                        if (ab6Var2.B().containsKey(1000)) {
                            bt1Var2 = (bt1) js1.g(1000, ab6Var2.B());
                        } else {
                            bt1Var2 = new bt1(1000);
                            ab6Var2.B().put(1000, bt1Var2);
                        }
                        dt1 dt1Var = voteCountDownText.f1932h;
                        dt1Var.getClass();
                        bt1Var2.d(dt1Var);
                    }
                    voteCountDownText.f1932h = null;
                    Function0 function1 = voteCountDownText.downOverAction;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
                break;
        }
    }
}
