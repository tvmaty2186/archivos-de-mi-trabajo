package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsItem;
import com.newleaf.app.android.victor.search.SearchActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p60 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p60(boolean z, SearchActivity searchActivity, i89 i89Var) {
        this.a = 2;
        this.b = z;
        this.d = searchActivity;
        this.c = i89Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        boolean z = this.b;
        switch (i2) {
            case 0:
                boolean z2 = !z;
                ((o60) obj2).b = z2 ? 1 : 0;
                ((e65) ((QuickMultiTypeViewHolder2.Holder) obj).getDataBinding()).q.setCheckedNotAnim(z2);
                break;
            case 1:
                boolean z3 = !z;
                ((PrivacySettingsItem) obj2).setPrivacy_switch(z3 ? 1 : 0);
                ((dd5) ((QuickMultiTypeViewHolder2.Holder) obj).getDataBinding()).q.setCheckedNotAnim(z3);
                break;
            default:
                SearchActivity searchActivity = (SearchActivity) obj2;
                i89 i89Var = (i89) obj;
                int i3 = SearchActivity.J;
                if (z) {
                    searchActivity.N(i89Var);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ p60(Object obj, boolean z, QuickMultiTypeViewHolder2.Holder holder, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = z;
        this.c = holder;
    }
}
