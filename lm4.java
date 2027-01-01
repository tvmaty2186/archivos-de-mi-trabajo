package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.uimanager.ViewGroupManager;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.internal.SafeCollector;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lm4 implements Function2 {
    public final /* synthetic */ int a;

    public /* synthetic */ lm4(HttpRequestRetryConfig httpRequestRetryConfig) {
        this.a = 1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((HttpRetryModifyRequestContext) obj).getClass();
                ((HttpRequestBuilder) obj2).getClass();
                return Unit.a;
            case 1:
                int iIntValue = ((Integer) obj2).intValue();
                ((HttpRetryDelayContext) obj).getClass();
                return Long.valueOf(Random.Default.nextLong(1000L) + Math.min((long) (Math.pow(2.0d, iIntValue - 1) * 1000.0d), ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS));
            case 2:
                return Integer.valueOf(Long.signum(((vh5) obj).b - ((vh5) obj2).b));
            case 3:
                ThreadGroup threadGroup = (ThreadGroup) obj;
                Thread[] threadArr = (Thread[]) obj2;
                threadGroup.getClass();
                threadArr.getClass();
                return Integer.valueOf(threadGroup.enumerate(threadArr, true));
            case 4:
                View view = (View) obj;
                ktb ktbVar = (ktb) obj2;
                view.getClass();
                ktbVar.getClass();
                wy4 wy4VarF = ktbVar.a.f(135);
                wy4VarF.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                ((FrameLayout.LayoutParams) layoutParams).setMargins(wy4VarF.a, wy4VarF.b, wy4VarF.c, wy4VarF.d);
                return ktb.b;
            case 5:
                return NativePermissionModule.requestPermission$lambda$0((String) obj, (Function1) obj2);
            case 6:
                return NativePermissionModule.queryPermissions$lambda$0((String) obj, (Function1) obj2);
            case 7:
                ((Long) obj).longValue();
                ((Long) obj2).longValue();
                return Unit.a;
            case 8:
                return Integer.valueOf(SafeCollector.collectContextSize$lambda$0(((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            case 9:
                KClass kClass = (KClass) obj;
                List list = (List) obj2;
                kClass.getClass();
                list.getClass();
                ArrayList arrayListJ = f94.J(oc9.a, list, true);
                arrayListJ.getClass();
                return f94.C(kClass, arrayListJ, new la4(list, 1));
            case 10:
                KClass kClass2 = (KClass) obj;
                List list2 = (List) obj2;
                kClass2.getClass();
                list2.getClass();
                ArrayList arrayListJ2 = f94.J(oc9.a, list2, true);
                arrayListJ2.getClass();
                KSerializer kSerializerC = f94.C(kClass2, arrayListJ2, new la4(list2, 2));
                if (kSerializerC != null) {
                    return mq5.E(kSerializerC);
                }
                return null;
            case 11:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                int i2 = TestDialogActivity.O;
                return Unit.a;
            case 12:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                int i3 = TestDialogActivity.O;
                return Unit.a;
            case 13:
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                if (!(element instanceof sba)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue2 = num != null ? num.intValue() : 1;
                return iIntValue2 == 0 ? element : Integer.valueOf(iIntValue2 + 1);
            case 14:
                sba sbaVar = (sba) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (sbaVar != null) {
                    return sbaVar;
                }
                if (element2 instanceof sba) {
                    return (sba) element2;
                }
                return null;
            case 15:
                cca ccaVar = (cca) obj;
                CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                if (element3 instanceof sba) {
                    sba sbaVar2 = (sba) element3;
                    CoroutineContext coroutineContext = ccaVar.a;
                    Object objB = ((wba) sbaVar2).b();
                    Object[] objArr = ccaVar.b;
                    int i4 = ccaVar.d;
                    objArr[i4] = objB;
                    sba[] sbaVarArr = ccaVar.c;
                    ccaVar.d = i4 + 1;
                    sbaVarArr[i4] = sbaVar2;
                }
                return ccaVar;
            case 16:
                ((Integer) obj2).intValue();
                ((SeriesCombineBookInfo) obj).getClass();
                return Unit.a;
            default:
                View view2 = (View) obj2;
                ViewGroupManager.Companion.getClass();
                Integer numA = i9b.a((View) obj);
                int iIntValue3 = numA != null ? numA.intValue() : 0;
                Integer numA2 = i9b.a(view2);
                return Integer.valueOf(iIntValue3 - (numA2 != null ? numA2.intValue() : 0));
        }
    }

    public /* synthetic */ lm4(int i2) {
        this.a = i2;
    }
}
