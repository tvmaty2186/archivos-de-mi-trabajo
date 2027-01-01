package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class na9 {
    public final /* synthetic */ int a;
    public final List b;
    public final dha[] c;

    public na9(List list, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = list;
                this.c = new dha[list.size()];
                break;
            default:
                this.b = list;
                this.c = new dha[list.size()];
                break;
        }
    }

    public void a(long j, hl7 hl7Var) {
        if (hl7Var.a() < 9) {
            return;
        }
        int iD = hl7Var.d();
        int iD2 = hl7Var.d();
        int iQ = hl7Var.q();
        if (iD == 434 && iD2 == 1195456820 && iQ == 3) {
            e94.p(j, hl7Var, this.c);
        }
    }

    public final void b(gi3 gi3Var, fla flaVar) {
        int i2 = this.a;
        List list = this.b;
        dha[] dhaVarArr = this.c;
        switch (i2) {
            case 0:
                for (int i3 = 0; i3 < dhaVarArr.length; i3++) {
                    flaVar.d();
                    flaVar.e();
                    dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 3);
                    ox3 ox3Var = (ox3) list.get(i3);
                    String str = ox3Var.l;
                    jna.c("Invalid closed caption mime type provided: " + str, MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str));
                    String str2 = ox3Var.a;
                    if (str2 == null) {
                        flaVar.e();
                        str2 = (String) flaVar.f;
                    }
                    nx3 nx3Var = new nx3();
                    nx3Var.a = str2;
                    nx3Var.k = str;
                    nx3Var.d = ox3Var.d;
                    nx3Var.c = ox3Var.c;
                    nx3Var.C = ox3Var.D;
                    nx3Var.m = ox3Var.n;
                    dhaVarMo564track.b(new ox3(nx3Var));
                    dhaVarArr[i3] = dhaVarMo564track;
                }
                break;
            default:
                for (int i4 = 0; i4 < dhaVarArr.length; i4++) {
                    flaVar.d();
                    flaVar.e();
                    dha dhaVarMo564track2 = gi3Var.mo564track(flaVar.e, 3);
                    ox3 ox3Var2 = (ox3) list.get(i4);
                    String str3 = ox3Var2.l;
                    jna.c("Invalid closed caption mime type provided: " + str3, MimeTypes.APPLICATION_CEA608.equals(str3) || MimeTypes.APPLICATION_CEA708.equals(str3));
                    nx3 nx3Var2 = new nx3();
                    flaVar.e();
                    nx3Var2.a = (String) flaVar.f;
                    nx3Var2.k = str3;
                    nx3Var2.d = ox3Var2.d;
                    nx3Var2.c = ox3Var2.c;
                    nx3Var2.C = ox3Var2.D;
                    nx3Var2.m = ox3Var2.n;
                    dhaVarMo564track2.b(new ox3(nx3Var2));
                    dhaVarArr[i4] = dhaVarMo564track2;
                }
                break;
        }
    }
}
