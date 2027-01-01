package defpackage;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l86 implements MatchResult {
    public final Matcher a;
    public final CharSequence b;
    public final n1 c;
    public k86 d;

    public l86(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new n1(this, 1);
    }

    @Override // kotlin.text.MatchResult
    public final fo4 a() {
        return new fo4(this);
    }

    @Override // kotlin.text.MatchResult
    public final n1 b() {
        return this.c;
    }

    @Override // kotlin.text.MatchResult
    public final List c() {
        if (this.d == null) {
            this.d = new k86(this);
        }
        k86 k86Var = this.d;
        k86Var.getClass();
        return k86Var;
    }

    @Override // kotlin.text.MatchResult
    public final IntRange d() {
        Matcher matcher = this.a;
        return jg8.j(matcher.start(), matcher.end());
    }

    @Override // kotlin.text.MatchResult
    public final String getValue() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    public final l86 next() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return f6c.f(matcher2, iEnd, charSequence);
    }
}
