package androidx.compose.ui.text.style;

import defpackage.o9a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    long a();

    default a b(a aVar) {
        aVar.getClass();
        return !aVar.equals(o9a.a) ? aVar : (a) new Function0<a>() { // from class: androidx.compose.ui.text.style.TextDrawStyle$merge$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a invoke() {
                return this.this$0;
            }
        }.invoke();
    }
}
