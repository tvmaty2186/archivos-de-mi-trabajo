package androidx.datastore.preferences;

import android.content.Context;
import defpackage.aa4;
import defpackage.abc;
import defpackage.ow2;
import defpackage.p12;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static b a(String str, aa4 aa4Var, int i2) {
        if ((i2 & 2) != 0) {
            aa4Var = null;
        }
        PreferenceDataStoreDelegateKt$preferencesDataStore$1 preferenceDataStoreDelegateKt$preferencesDataStore$1 = new Function1<Context, List<? extends p12>>() { // from class: androidx.datastore.preferences.PreferenceDataStoreDelegateKt$preferencesDataStore$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<p12> invoke(@NotNull Context context) {
                context.getClass();
                return EmptyList.INSTANCE;
            }
        };
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(u82.b.plus(rv.b()));
        str.getClass();
        preferenceDataStoreDelegateKt$preferencesDataStore$1.getClass();
        return new b(str, aa4Var, preferenceDataStoreDelegateKt$preferencesDataStore$1, uq1VarB);
    }
}
