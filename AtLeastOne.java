package io.ktor.http.parsing;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/parsing/AtLeastOne;", "Lio/ktor/http/parsing/Grammar;", "Lio/ktor/http/parsing/SimpleGrammar;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtLeastOne extends Grammar implements SimpleGrammar {
    public final Grammar a;

    public AtLeastOne(Grammar grammar) {
        super(0);
        this.a = grammar;
    }

    @Override // io.ktor.http.parsing.SimpleGrammar
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Grammar getA() {
        return this.a;
    }
}
