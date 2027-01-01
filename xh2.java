package defpackage;

import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.i0;
import com.facebook.login.o;
import com.facebook.login.widget.DeviceLoginButton;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xh2 extends oz5 {
    public final /* synthetic */ DeviceLoginButton b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh2(DeviceLoginButton deviceLoginButton) {
        super(deviceLoginButton);
        this.b = deviceLoginButton;
    }

    @Override // defpackage.oz5
    public final i0 a() {
        Lazy lazy;
        DeviceLoginButton deviceLoginButton = this.b;
        Set set = st1.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            Lazy lazy2 = o.l;
            if (set.contains(o.class)) {
                lazy = null;
            } else {
                try {
                    lazy = o.l;
                } catch (Throwable th) {
                    st1.a(o.class, th);
                    lazy = null;
                }
            }
            o oVar = (o) lazy.getValue();
            DefaultAudience defaultAudience = deviceLoginButton.getDefaultAudience();
            oVar.getClass();
            defaultAudience.getClass();
            oVar.b = defaultAudience;
            LoginBehavior loginBehavior = LoginBehavior.DEVICE_AUTH;
            loginBehavior.getClass();
            oVar.a = loginBehavior;
            deviceLoginButton.getDeviceRedirectUri();
            st1.a.contains(oVar);
            return oVar;
        } catch (Throwable th2) {
            st1.a(this, th2);
            return null;
        }
    }
}
