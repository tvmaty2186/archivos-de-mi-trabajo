package defpackage;

import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fr1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContinueWatchCardView b;

    public /* synthetic */ fr1(ContinueWatchCardView continueWatchCardView, int i2) {
        this.a = i2;
        this.b = continueWatchCardView;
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
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ContinueWatchCardView continueWatchCardView = this.b;
        switch (i2) {
            case 0:
                boolean z = ContinueWatchCardView.C;
                continueWatchCardView.t(continueWatchCardView);
                break;
            default:
                continueWatchCardView.setVisibility(8);
                break;
        }
    }
}
