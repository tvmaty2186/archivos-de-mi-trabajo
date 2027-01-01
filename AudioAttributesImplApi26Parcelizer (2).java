package androidx.media;

import android.media.AudioAttributes;
import defpackage.c2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(c2b c2bVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) c2bVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = c2bVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, c2b c2bVar) {
        c2bVar.getClass();
        c2bVar.k(audioAttributesImplApi26.a, 1);
        c2bVar.j(audioAttributesImplApi26.b, 2);
    }
}
