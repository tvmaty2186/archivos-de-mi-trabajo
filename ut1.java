package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 {
    public final ir a;
    public final jw b;

    public ut1(ir irVar, em3 em3Var) {
        this.a = irVar;
        this.b = new jw(em3Var);
    }

    public final String a(String str) {
        jw jwVar = this.b;
        synchronized (jwVar) {
            if (Objects.equals((String) jwVar.c, str)) {
                return (String) jwVar.d;
            }
            em3 em3Var = (em3) jwVar.b;
            tt1 tt1Var = jw.g;
            File file = new File((File) em3Var.d, str);
            file.mkdirs();
            List listK = em3.k(file.listFiles(tt1Var));
            return listK.isEmpty() ? null : ((File) Collections.min(listK, jw.f3438h)).getName().substring(4);
        }
    }

    public final void b(String str) {
        jw jwVar = this.b;
        synchronized (jwVar) {
            if (!Objects.equals((String) jwVar.c, str)) {
                em3 em3Var = (em3) jwVar.b;
                String str2 = (String) jwVar.d;
                if (str != null && str2 != null) {
                    try {
                        em3Var.f(str, "aqs.".concat(str2)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                jwVar.c = str;
            }
        }
    }
}
