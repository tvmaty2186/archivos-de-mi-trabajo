package io.ktor.http;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/StringLexer;", "", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringLexer {
    public final String a;
    public int b;

    public StringLexer(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean a(Function1 function1) {
        function1.getClass();
        boolean zC = c(function1);
        if (zC) {
            this.b++;
        }
        return zC;
    }

    public final void b(Function1 function1) {
        function1.getClass();
        if (c(function1)) {
            while (c(function1)) {
                this.b++;
            }
        }
    }

    public final boolean c(Function1 function1) {
        function1.getClass();
        int i2 = this.b;
        String str = this.a;
        return i2 < str.length() && ((Boolean) function1.invoke(Character.valueOf(str.charAt(this.b)))).booleanValue();
    }
}
