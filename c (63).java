package androidx.datastore.preferences.core;

import androidx.datastore.core.h;
import defpackage.aa4;
import defpackage.fi4;
import defpackage.h22;
import defpackage.qh1;
import defpackage.vm3;
import defpackage.ws1;
import java.io.File;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static b a(aa4 aa4Var, List list, ws1 ws1Var, final Function0 function0) {
        list.getClass();
        return new b(new b(androidx.datastore.core.b.a(new h(fi4.f2773h, new Function0<File>() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() {
                File file = (File) function0.invoke();
                if (!vm3.l(file).equals("preferences_pb")) {
                    qh1.f("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            }
        }), aa4Var, list, ws1Var)));
    }

    public static final Object b(h22 h22Var, Function2 function2, Continuation continuation) {
        return h22Var.a(new PreferencesKt$edit$2(function2, null), continuation);
    }
}
