package defpackage;

import android.text.SpannableStringBuilder;
import com.newleaf.app.android.victor.view.ExpandTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class kg3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExpandTextView b;

    public /* synthetic */ kg3(ExpandTextView expandTextView, int i2) {
        this.a = i2;
        this.b = expandTextView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        ExpandTextView expandTextView = this.b;
        switch (i2) {
            case 0:
                int i3 = 1;
                if (expandTextView.f2356h) {
                    boolean z = expandTextView.o;
                    SpannableStringBuilder spannableStringBuilder = expandTextView.l;
                    if (z) {
                        SpannableStringBuilder spannableStringBuilderK = expandTextView.k(expandTextView.k, String.valueOf(spannableStringBuilder), false);
                        if (spannableStringBuilderK != null) {
                            lg3 lg3Var = new lg3(expandTextView.getPaint().getColor(), new kg3(expandTextView, i3), false);
                            expandTextView.u = lg3Var;
                            spannableStringBuilderK.setSpan(lg3Var, 0, spannableStringBuilderK.length() - 1, 33);
                        }
                        expandTextView.setText(spannableStringBuilderK);
                    } else {
                        expandTextView.setText(spannableStringBuilder);
                    }
                    Function0 function0 = expandTextView.r;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                expandTextView.f2356h = !expandTextView.f2356h;
                Function1 function1 = expandTextView.s;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                break;
            default:
                expandTextView.f2356h = expandTextView.f2357i;
                expandTextView.setText(expandTextView.k(expandTextView.j, String.valueOf(expandTextView.l), expandTextView.p));
                Function1 function2 = expandTextView.s;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE);
                }
                break;
        }
        return Unit.a;
    }
}
