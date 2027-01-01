package defpackage;

import com.facebook.react.modules.debug.DevSettingsModule;
import java.lang.reflect.Constructor;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o52 implements jv5, kv5, sk1 {
    public final /* synthetic */ int a;

    public /* synthetic */ o52(DevSettingsModule devSettingsModule, String str) {
        this.a = 10;
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3) {
        throw new AssertionError(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public Constructor a() {
        int i2 = this.a;
        Class cls = Integer.TYPE;
        switch (i2) {
            case 3:
                if (Boolean.TRUE.equals(Class.forName("io.bidmachine.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("io.bidmachine.media3.decoder.flac.FlacExtractor").asSubclass(bi3.class).getConstructor(cls);
                }
                return null;
            case 4:
                if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(ci3.class).getConstructor(cls);
                }
                return null;
            case 5:
                return Class.forName("io.bidmachine.media3.decoder.midi.MidiExtractor").asSubclass(bi3.class).getConstructor(null);
            default:
                return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(ci3.class).getConstructor(null);
        }
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        Set setG = trVar.g(xd8.a(f90.class));
        aa4 aa4Var = aa4.c;
        if (aa4Var == null) {
            synchronized (aa4.class) {
                try {
                    aa4Var = aa4.c;
                    if (aa4Var == null) {
                        aa4Var = new aa4(0);
                        aa4.c = aa4Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new gc2(setG, aa4Var);
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((ck) obj).getClass();
                break;
            case 1:
                ((dk) obj).getClass();
                break;
            default:
                ((dk) obj).getClass();
                break;
        }
    }
}
