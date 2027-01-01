package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kv7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerFragment b;

    public /* synthetic */ kv7(PlayerContainerFragment playerContainerFragment, int i2) {
        this.a = i2;
        this.b = playerContainerFragment;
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
        int i2 = this.a;
        PlayerContainerFragment playerContainerFragment = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                playerContainerFragment.T(str, true);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                zy5 zy5Var = zy5.a;
                zy5Var.f("PlayInteract", "updateCanStatisticsWatchTask, result===>" + bool);
                if (bool.booleanValue()) {
                    Lazy lazy = q.a;
                    zy5Var.f("PlayInteract", "interact initWatchTaskFloat, has task==>" + q.g());
                    if (q.g()) {
                        WatchTaskFloatContainer watchTaskFloatContainer = ((r25) playerContainerFragment.k()).x;
                        Context context = playerContainerFragment.getContext();
                        context.getClass();
                        a aVarJ = playerContainerFragment.J();
                        slb slbVar = new slb();
                        slbVar.c = aVarJ;
                        watchTaskFloatContainer.q((AppCompatActivity) context, slbVar);
                    }
                }
                break;
            case 2:
                List list = (List) obj;
                b35 b35Var = playerContainerFragment.g;
                if (b35Var != null) {
                    b35Var.f4656i.b(list, null);
                }
                break;
            case 3:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 101) {
                    if (playerContainerFragment.Q()) {
                        Context context2 = playerContainerFragment.getContext();
                        xw5 xw5Var = context2 != null ? new xw5(context2) : null;
                        playerContainerFragment.z = xw5Var;
                        if (xw5Var != null) {
                            xw5Var.show();
                        }
                    } else {
                        c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(playerContainerFragment.j);
                        if (c0VarFindViewHolderForLayoutPosition != null && !playerContainerFragment.P()) {
                            ((y25) c0VarFindViewHolderForLayoutPosition).c.C.k();
                        }
                    }
                } else if (num != null && num.intValue() == 0) {
                    xw5 xw5Var2 = playerContainerFragment.z;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    playerContainerFragment.z = null;
                    c0 c0VarFindViewHolderForLayoutPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(playerContainerFragment.j);
                    if (c0VarFindViewHolderForLayoutPosition2 != null && !playerContainerFragment.P()) {
                        ((y25) c0VarFindViewHolderForLayoutPosition2).c.C.f();
                    }
                }
                break;
            case 4:
                playerContainerFragment.J().I = ((Integer) obj).intValue();
                break;
            case 5:
                ((Boolean) obj).getClass();
                InteractPlayletEntity interactPlayletEntity = playerContainerFragment.J().r;
                playerContainerFragment.o0(interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null, true);
                break;
            default:
                ((Boolean) obj).getClass();
                PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                break;
        }
        return Unit.a;
    }
}
