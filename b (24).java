package kotlinx.coroutines.channels;

import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import defpackage.fb9;
import defpackage.ki1;
import defpackage.s41;
import defpackage.t41;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class b {
    public static final Object a(fb9 fb9Var, VolumeSettingsChange volumeSettingsChange) {
        Object objF = fb9Var.f(volumeSettingsChange);
        if (objF instanceof s41) {
            return ((t41) ki1.K(EmptyCoroutineContext.INSTANCE, new ChannelsKt__ChannelsKt$trySendBlocking$2(fb9Var, volumeSettingsChange, null))).a;
        }
        return Unit.a;
    }
}
