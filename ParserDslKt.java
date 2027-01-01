package io.ktor.http.parsing;

import defpackage.cd1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ParserDslKt {
    public static final OrGrammar a(Grammar grammar, Grammar grammar2) {
        return new OrGrammar(cd1.i(grammar, grammar2));
    }

    public static final SequenceGrammar b(Grammar grammar, Grammar grammar2) {
        return new SequenceGrammar(cd1.i(grammar, grammar2));
    }
}
