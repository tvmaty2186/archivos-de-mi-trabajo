package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.newleaf.app.android.victor.splash.SplashLogoFrameImageView;
import java.util.ArrayDeque;
import java.util.Random;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q88 implements Choreographer.FrameCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q88(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = 0;
        this.b = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                (Build.VERSION.SDK_INT >= 28 ? jp.c(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new zd((Context) obj, 3), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 1:
                fh8 fh8Var = (fh8) obj;
                synchronized (fh8Var.b) {
                    try {
                        fh8Var.d = false;
                        int length = fh8Var.b.length;
                        for (int i3 = 0; i3 < length; i3++) {
                            ArrayDeque arrayDeque = fh8Var.b[i3];
                            int size = arrayDeque.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                                if (frameCallback != null) {
                                    frameCallback.doFrame(j);
                                    fh8Var.c--;
                                } else {
                                    xi3.f("ReactNative", "Tried to execute non-existent frame callback");
                                }
                            }
                        }
                        fh8Var.a();
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                SplashLogoFrameImageView.c((SplashLogoFrameImageView) obj);
                return;
        }
    }

    public /* synthetic */ q88(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
