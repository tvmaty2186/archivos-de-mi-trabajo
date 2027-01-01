package io.ktor.http.parsing.regex;

import defpackage.cd1;
import defpackage.hr8;
import defpackage.ij6;
import defpackage.o52;
import io.ktor.http.parsing.AnyOfGrammar;
import io.ktor.http.parsing.AtLeastOne;
import io.ktor.http.parsing.ComplexGrammar;
import io.ktor.http.parsing.Grammar;
import io.ktor.http.parsing.ManyGrammar;
import io.ktor.http.parsing.MaybeGrammar;
import io.ktor.http.parsing.NamedGrammar;
import io.ktor.http.parsing.OrGrammar;
import io.ktor.http.parsing.RangeGrammar;
import io.ktor.http.parsing.RawGrammar;
import io.ktor.http.parsing.SimpleGrammar;
import io.ktor.http.parsing.StringGrammar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RegexParserGeneratorKt {
    public static final RegexParser a(OrGrammar orGrammar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new RegexParser(new Regex(c(orGrammar, linkedHashMap, 0, 6).a), linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final GrammarRegex b(Grammar grammar, LinkedHashMap linkedHashMap, int i2, boolean z) {
        char c;
        int i3 = 0;
        if (grammar instanceof StringGrammar) {
            hr8 hr8Var = Regex.Companion;
            String str = ((StringGrammar) grammar).a;
            hr8Var.getClass();
            str.getClass();
            String strQuote = Pattern.quote(str);
            strQuote.getClass();
            return new GrammarRegex(strQuote, 0, 6);
        }
        if (grammar instanceof RawGrammar) {
            return new GrammarRegex(((RawGrammar) grammar).a, 0, 6);
        }
        if (grammar instanceof NamedGrammar) {
            GrammarRegex grammarRegexC = c(null, linkedHashMap, i2 + 1, 4);
            if (!linkedHashMap.containsKey(null)) {
                linkedHashMap.put(null, new ArrayList());
            }
            Integer numValueOf = Integer.valueOf(i2);
            Object obj = linkedHashMap.get(null);
            obj.getClass();
            ((Collection) obj).add(numValueOf);
            return new GrammarRegex(grammarRegexC.a, grammarRegexC.b, true);
        }
        if (grammar instanceof ComplexGrammar) {
            StringBuilder sb = new StringBuilder();
            int i4 = z ? i2 + 1 : i2;
            for (Object obj2 : ((ComplexGrammar) grammar).a()) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                GrammarRegex grammarRegexB = b((Grammar) obj2, linkedHashMap, i4, true);
                if (i3 != 0 && (grammar instanceof OrGrammar)) {
                    sb.append("|");
                }
                sb.append(grammarRegexB.a);
                i4 += grammarRegexB.b;
                i3 = i5;
            }
            int i6 = i4 - i2;
            if (z) {
                i6--;
            }
            return new GrammarRegex(sb.toString(), i6, z);
        }
        if (grammar instanceof SimpleGrammar) {
            if (grammar instanceof MaybeGrammar) {
                c = '?';
            } else if (grammar instanceof ManyGrammar) {
                c = '*';
            } else {
                if (!(grammar instanceof AtLeastOne)) {
                    o52.g(grammar, "Unsupported simple grammar element: ");
                    return null;
                }
                c = '+';
            }
            GrammarRegex grammarRegexB2 = b(((SimpleGrammar) grammar).getA(), linkedHashMap, i2, true);
            return new GrammarRegex(ij6.i(c, grammarRegexB2.a, new StringBuilder()), grammarRegexB2.b, 4);
        }
        if (grammar instanceof AnyOfGrammar) {
            Regex.Companion.getClass();
            throw null;
        }
        if (!(grammar instanceof RangeGrammar)) {
            o52.g(grammar, "Unsupported grammar element: ");
            return null;
        }
        StringBuilder sb2 = new StringBuilder("[");
        RangeGrammar rangeGrammar = (RangeGrammar) grammar;
        sb2.append(rangeGrammar.a);
        sb2.append('-');
        sb2.append(rangeGrammar.b);
        sb2.append(']');
        return new GrammarRegex(sb2.toString(), 0, 6);
    }

    public static /* synthetic */ GrammarRegex c(OrGrammar orGrammar, LinkedHashMap linkedHashMap, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return b(orGrammar, linkedHashMap, i2, false);
    }
}
