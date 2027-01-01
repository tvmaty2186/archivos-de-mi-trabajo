package defpackage;

import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class vpb {
    public abstract void onClosed(upb upbVar, int i2, String str);

    public void onClosing(upb upbVar, int i2, String str) {
        upbVar.getClass();
        str.getClass();
    }

    public abstract void onFailure(upb upbVar, Throwable th, fx8 fx8Var);

    public void onMessage(@NotNull upb upbVar, @NotNull String str) {
        upbVar.getClass();
        str.getClass();
    }

    public abstract void onOpen(upb upbVar, fx8 fx8Var);

    public void onMessage(upb upbVar, ByteString byteString) {
        upbVar.getClass();
        byteString.getClass();
    }
}
