package defpackage;

import com.newleaf.app.android.victor.base.mvvm.a;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k63 extends a {
    public final mr6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3459i;
    public final String j;
    public final String k;
    public final String l;
    public final b0 m;

    public k63(@NotNull e59 e59Var) {
        e59Var.getClass();
        this.g = new mr6();
        String str = (String) e59Var.a("email");
        this.f3458h = str == null ? "" : str;
        String str2 = (String) e59Var.a("fromPage");
        this.f3459i = str2 == null ? "" : str2;
        String str3 = (String) e59Var.a("scene");
        this.j = str3 == null ? "" : str3;
        String str4 = (String) e59Var.a("userScene");
        this.k = str4 == null ? "" : str4;
        String str5 = (String) e59Var.a("pageName");
        this.l = str5 != null ? str5 : "";
        this.m = e94.d(0, 0, null, 7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    public final void j(String str) {
        String str2;
        String str3 = this.f3459i;
        boolean zB = Intrinsics.b(str3, "from_register");
        String str4 = this.f3458h;
        String str5 = this.l;
        if (zB || Intrinsics.b(str3, "from_forget_password")) {
            LinkedHashMap linkedHashMapP = dv9.p(str5, str4, "_scene_name", "main_scene");
            linkedHashMapP.put("_page_name", str5);
            linkedHashMapP.put("_action", str);
            linkedHashMapP.put("sub_page", "email_verify");
            linkedHashMapP.put("email", str4);
            lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP);
            return;
        }
        String str6 = this.j;
        switch (str6.hashCode()) {
            case -934326481:
                if (!str6.equals("reward")) {
                    str2 = "";
                } else {
                    str2 = "bind_email_task";
                }
                break;
            case -854390902:
                if (!str6.equals("bind_dialog")) {
                    str2 = "";
                } else {
                    str2 = "bind_email_reward_new";
                }
                break;
            case 3169028:
                if (!str6.equals("gems")) {
                    str2 = "";
                } else {
                    str2 = "bind_email_task";
                }
                break;
            case 1985941072:
                str2 = "setting";
                if (!str6.equals("setting")) {
                    str2 = "";
                }
                break;
            default:
                str2 = "";
                break;
        }
        LinkedHashMap linkedHashMapP2 = dv9.p(str5, str4, "_scene_name", "main_scene");
        linkedHashMapP2.put("_page_name", str5);
        linkedHashMapP2.put("_action", str);
        linkedHashMapP2.put("sub_page", "email_verify");
        linkedHashMapP2.put("email", str4);
        linkedHashMapP2.put("entry", str2);
        lt8.a.I("m_custom_event", "email_bind_page_click", linkedHashMapP2);
    }
}
