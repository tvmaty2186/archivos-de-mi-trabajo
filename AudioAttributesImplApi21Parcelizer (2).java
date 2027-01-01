package androidx.media;

import android.media.AudioAttributes;
import defpackage.c2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(c2b c2bVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) c2bVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = c2bVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, c2b c2bVar) {
        c2bVar.getClass();
        c2bVar.k(audioAttributesImplApi21.a, 1);
        c2bVar.j(audioAttributesImplApi21.b, 2);
    }
}
