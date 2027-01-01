package defpackage;

import com.crazymaple.apm.transport.c;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cq implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ gq b;
    public final /* synthetic */ VictorApplication c;

    public /* synthetic */ cq(gq gqVar, VictorApplication victorApplication) {
        this.b = gqVar;
        this.c = victorApplication;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VictorApplication victorApplication = this.c;
        gq gqVar = this.b;
        switch (i2) {
            case 0:
                File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
                StringBuilder sb = new StringBuilder("apm-stability/");
                byte[] bytes = gqVar.a.a.getBytes(Charsets.UTF_8);
                bytes.getClass();
                sb.append(UUID.nameUUIDFromBytes(bytes));
                sb.append("/reports");
                return new c(new File(noBackupFilesDir, sb.toString()), new File(gqVar.c, "events"), 14);
            default:
                return new rr(gqVar.a, (victorApplication.getApplicationInfo().flags & 2) != 0);
        }
    }

    public /* synthetic */ cq(VictorApplication victorApplication, gq gqVar) {
        this.c = victorApplication;
        this.b = gqVar;
    }
}
