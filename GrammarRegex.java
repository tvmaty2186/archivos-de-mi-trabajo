package io.ktor.http.parsing.regex;

import defpackage.ij6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/parsing/regex/GrammarRegex;", "", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class GrammarRegex {
    public final String a;
    public final int b;

    public GrammarRegex(String str, int i2, boolean z) {
        str.getClass();
        this.a = z ? ij6.h(')', "(", str) : str;
        this.b = z ? i2 + 1 : i2;
    }

    public /* synthetic */ GrammarRegex(String str, int i2, int i3) {
        this(str, (i3 & 2) != 0 ? 0 : i2, false);
    }
}
