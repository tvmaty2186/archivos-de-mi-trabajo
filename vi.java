package defpackage;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.cicada.player.utils.FrameInfo;
import com.newleaf.app.android.victor.util.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vi implements IPlayer.OnRenderFrameCallback {
    public final /* synthetic */ wi a;

    public vi(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnRenderFrameCallback
    public final boolean onRenderFrame(FrameInfo frameInfo) {
        if (frameInfo == null || frameInfo.frameType != 1) {
            return false;
        }
        if (!Intrinsics.b(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            String strGlGetString = GLES20.glGetString(7936);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            String strGlGetString2 = GLES20.glGetString(7937);
            if (strGlGetString2 == null) {
                strGlGetString2 = "";
            }
            String strGlGetString3 = GLES20.glGetString(7938);
            String str = strGlGetString3 != null ? strGlGetString3 : "";
            g gVar = g.a;
            StringBuilder sbO = dv9.o("vendor=", strGlGetString, ", renderer=", strGlGetString2, ", version=");
            sbO.append(str);
            String string = sbO.toString();
            g.e = string;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.j("player_gpu_info", string);
            Boolean bool = pq8.a;
            pq8.f = Boolean.TRUE;
        }
        AliPlayer aliPlayer = this.a.G;
        if (aliPlayer == null) {
            return false;
        }
        aliPlayer.setOnRenderFrameCallback(null);
        return false;
    }
}
