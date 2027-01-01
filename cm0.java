package defpackage;

import com.newleaf.app.android.victor.base.mvvm.a;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cm0 extends a {
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f458h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f459i = e94.d(0, 0, null, 7);

    public final void j(int i2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_scene_name", "main_scene");
        linkedHashMapP.put("_page_name", "bind_email");
        linkedHashMapP.put("_action", str);
        linkedHashMapP.put("email_info", str2);
        if (i2 != -1) {
            linkedHashMapP.put("verify_result", Integer.valueOf(i2));
        }
        if (str3.length() > 0) {
            linkedHashMapP.put("verify_failed_reason", str3);
        }
        lt8.a.I("m_custom_event", "bind_email_page_cilck_v2", linkedHashMapP);
    }
}
