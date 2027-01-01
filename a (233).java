package androidx.privacysandbox.ads.adservices.topics;

import android.content.Context;
import android.os.Build;
import defpackage.j2b;
import defpackage.ne;
import defpackage.nfa;
import defpackage.oe;
import defpackage.ofa;
import defpackage.pfa;
import defpackage.qfa;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static nfa a(final Context context) {
        context.getClass();
        int i2 = Build.VERSION.SDK_INT;
        oe oeVar = oe.a;
        Object objInvoke = null;
        if ((i2 >= 33 ? oeVar.a() : 0) >= 11) {
            context.getSystemService(ofa.class).getClass();
            j2b.c();
            return null;
        }
        if ((i2 >= 33 ? oeVar.a() : 0) >= 5) {
            context.getSystemService(ofa.class).getClass();
            j2b.c();
            return null;
        }
        if ((i2 >= 33 ? oeVar.a() : 0) == 4) {
            context.getSystemService(ofa.class).getClass();
            j2b.c();
            return null;
        }
        ne neVar = ne.a;
        if (((i2 == 31 || i2 == 32) ? neVar.a() : 0) >= 11) {
            try {
                objInvoke = new Function1<Context, pfa>() { // from class: androidx.privacysandbox.ads.adservices.topics.TopicsManager$Companion$obtain$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final pfa invoke(Context context2) {
                        context2.getClass();
                        context.getClass();
                        throw new RuntimeException("Stub!");
                    }
                }.invoke(context);
            } catch (NoClassDefFoundError unused) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 == 31 || i3 == 32) {
                    neVar.a();
                }
            }
            return (nfa) objInvoke;
        }
        if (((i2 == 31 || i2 == 32) ? neVar.a() : 0) < 9) {
            return null;
        }
        try {
            objInvoke = new Function1<Context, qfa>() { // from class: androidx.privacysandbox.ads.adservices.topics.TopicsManager$Companion$obtain$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final qfa invoke(Context context2) {
                    context2.getClass();
                    context.getClass();
                    throw new RuntimeException("Stub!");
                }
            }.invoke(context);
        } catch (NoClassDefFoundError unused2) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 == 31 || i4 == 32) {
                neVar.a();
            }
        }
        return (nfa) objInvoke;
    }
}
