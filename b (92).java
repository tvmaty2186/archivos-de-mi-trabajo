package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.preferences.core.c;
import defpackage.aa4;
import defpackage.km8;
import defpackage.ws1;
import defpackage.xz8;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements km8 {
    public final String a;
    public final aa4 b;
    public final Function1 c;
    public final ws1 d;
    public final Object e;
    public volatile androidx.datastore.preferences.core.b f;

    public b(String str, aa4 aa4Var, Function1 function1, ws1 ws1Var) {
        str.getClass();
        this.a = str;
        this.b = aa4Var;
        this.c = function1;
        this.d = ws1Var;
        this.e = new Object();
    }

    @Override // defpackage.km8
    public final Object h(Object obj, KProperty kProperty) {
        androidx.datastore.preferences.core.b bVar;
        Context context = (Context) obj;
        context.getClass();
        kProperty.getClass();
        androidx.datastore.preferences.core.b bVar2 = this.f;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    final Context applicationContext = context.getApplicationContext();
                    aa4 aa4Var = this.b;
                    Function1 function1 = this.c;
                    applicationContext.getClass();
                    this.f = c.a(aa4Var, (List) function1.invoke(applicationContext), this.d, new Function0<File>() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final File invoke() {
                            Context context2 = applicationContext;
                            context2.getClass();
                            String str = this.a;
                            context2.getClass();
                            str.getClass();
                            return xz8.x(context2, str.concat(".preferences_pb"));
                        }
                    });
                }
                bVar = this.f;
                bVar.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
