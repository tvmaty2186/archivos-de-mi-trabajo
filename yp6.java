package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.imageformat.c;
import com.facebook.imagepipeline.nativecode.NativeJpegTranscoderFactory;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yp6 implements gu4 {
    @Override // defpackage.gu4
    public final fu4 createImageTranscoder(c cVar, boolean z) {
        cVar.getClass();
        fu4 fu4VarCreateImageTranscoder = null;
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Object objNewInstance = NativeJpegTranscoderFactory.class.getConstructor(cls, cls2, cls2).newInstance(Integer.valueOf(VttCssStyle.STYLE_HAS_SHADOW_WIDTH), Boolean.FALSE, Boolean.TRUE);
            objNewInstance.getClass();
            fu4VarCreateImageTranscoder = ((gu4) objNewInstance).createImageTranscoder(cVar, z);
        } catch (ClassNotFoundException e) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e);
        } catch (IllegalAccessException e2) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e2);
        } catch (IllegalArgumentException e3) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e3);
        } catch (InstantiationException e4) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e4);
        } catch (NoSuchMethodException e5) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e5);
        } catch (SecurityException e6) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e6);
        } catch (InvocationTargetException e7) {
            x7c.o("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e7);
        }
        return fu4VarCreateImageTranscoder == null ? new ol9(z) : fu4VarCreateImageTranscoder;
    }
}
