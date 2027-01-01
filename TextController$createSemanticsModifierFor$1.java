package androidx.compose.foundation.text;

import defpackage.o3;
import defpackage.raa;
import defpackage.sa9;
import defpackage.so;
import defpackage.ta9;
import defpackage.ya9;
import defpackage.za9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lza9;", "", "invoke", "(Lza9;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class TextController$createSemanticsModifierFor$1 extends Lambda implements Function1<za9, Unit> {
    final /* synthetic */ so $text;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextController$createSemanticsModifierFor$1(so soVar, c cVar) {
        super(1);
        this.$text = soVar;
        this.this$0 = cVar;
    }

    public final void invoke(@NotNull za9 za9Var) {
        za9Var.getClass();
        so soVar = this.$text;
        KProperty[] kPropertyArr = ya9.a;
        za9Var.getClass();
        soVar.getClass();
        ta9 ta9Var = (ta9) za9Var;
        ta9Var.e(androidx.compose.ui.semantics.d.q, kotlin.collections.a.b(soVar));
        final c cVar = this.this$0;
        ta9Var.e(sa9.a, new o3(null, new Function1<List<raa>, Boolean>() { // from class: androidx.compose.foundation.text.TextController$createSemanticsModifierFor$1.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull List<raa> list) {
                boolean z;
                list.getClass();
                raa raaVar = cVar.a.c;
                if (raaVar != null) {
                    list.add(raaVar);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((za9) obj);
        return Unit.a;
    }
}
