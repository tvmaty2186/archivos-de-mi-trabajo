package defpackage;

import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import com.newleaf.app.android.victor.util.g;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ekb {
    public static final ekb a = new ekb();
    public static final LinkedHashSet b = new LinkedHashSet();

    public static boolean b(VoteRetentionType voteRetentionType, String str) {
        Object objH;
        if (b.contains(js1.i(d(voteRetentionType), "_", str))) {
            return true;
        }
        try {
            px8 px8Var = Result.Companion;
            g gVar = g.a;
            objH = Result.m806constructorimpl(Boolean.valueOf(g.F().e(d(voteRetentionType)).equals(str)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        return ((Boolean) objH).booleanValue();
    }

    public static String d(VoteRetentionType voteRetentionType) {
        String strA = xxa.a.A();
        String strName = voteRetentionType.name();
        Locale locale = Locale.US;
        return do3.j("vote_retention_shown_date_", strA, "_", yz0.j(locale, strName, locale));
    }

    public final synchronized dkb a() {
        String str;
        str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        str.getClass();
        return new dkb(b(VoteRetentionType.REMAINING_VOTES, str), b(VoteRetentionType.VOTE_TASKS, str));
    }

    public final synchronized void c(VoteRetentionType voteRetentionType) {
        voteRetentionType.getClass();
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        str.getClass();
        b.add(d(voteRetentionType) + "_" + str);
        try {
            px8 px8Var = Result.Companion;
            g gVar = g.a;
            g.F().j(d(voteRetentionType), str);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            Result.m806constructorimpl(new Result.Failure(th));
        }
    }
}
