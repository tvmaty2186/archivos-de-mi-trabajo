package defpackage;

import android.media.MediaPlayer;
import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import com.newleaf.app.android.victor.splash.a;
import io.ktor.http.HeadersBuilder;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ur9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ur9(Object obj, Serializable serializable, Serializable serializable2, Serializable serializable3, Object obj2, Object obj3, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = serializable;
        this.d = serializable2;
        this.e = serializable3;
        this.f = obj2;
        this.g = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Serializable serializable = this.e;
        Serializable serializable2 = this.d;
        Serializable serializable3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                SplashScreenManage$SplashAdAction splashScreenManage$SplashAdAction = (SplashScreenManage$SplashAdAction) obj;
                splashScreenManage$SplashAdAction.getClass();
                a.j((ds5) obj2, (MediaPlayer) obj3, (Ref$BooleanRef) serializable3, (Ref$BooleanRef) serializable2, (Ref$ObjectRef) serializable);
                ((t97) obj4).invoke(splashScreenManage$SplashAdAction);
                break;
            default:
                String str = (String) obj4;
                String str2 = (String) serializable3;
                String str3 = (String) serializable2;
                String str4 = (String) serializable;
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                headersBuilder.getClass();
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    sb.append("AppBundle/" + str + ';');
                }
                if (str2 != null) {
                    sb.append("AppVersion/" + str2 + ';');
                }
                if (str3 != null) {
                    sb.append("AppKey/" + str3 + ';');
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                if (str4 != null) {
                    sb2.append("SdkVersion/" + str4 + ';');
                }
                if (str5 != null) {
                    sb2.append("Mediator/" + str5 + ';');
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("OS/Android;");
                if (str6 != null) {
                    sb3.append("osv/" + str6 + ';');
                }
                String string3 = sb3.toString();
                headersBuilder.d("X-Moloco-App-Info", string);
                headersBuilder.d("X-Moloco-Device-Info", string3);
                headersBuilder.d("X-Moloco-SDK-Info", string2);
                break;
        }
        return Unit.a;
    }
}
