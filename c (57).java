package io.bidmachine.util;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c {
    public final String a;
    public final Lazy b = kotlin.a.b(new Function0<String>() { // from class: io.bidmachine.util.Tag$tag$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.a);
            sb.append(" @");
            c cVar = this.this$0;
            cVar.getClass();
            String hexString = Integer.toHexString(cVar.hashCode());
            hexString.getClass();
            sb.append(hexString);
            return sb.toString();
        }
    });

    public c(String str) {
        this.a = str;
    }

    public final String toString() {
        return (String) this.b.getValue();
    }
}
