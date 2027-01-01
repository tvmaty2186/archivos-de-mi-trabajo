package kotlin.text;

import defpackage.fo4;
import defpackage.l86;
import defpackage.n1;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/text/MatchResult;", "", "fo4", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MatchResult {
    fo4 a();

    n1 b();

    List c();

    IntRange d();

    String getValue();

    l86 next();
}
