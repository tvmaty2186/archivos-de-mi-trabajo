package androidx.media;

import defpackage.c2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(c2b c2bVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = c2bVar.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = c2bVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = c2bVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = c2bVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, c2b c2bVar) {
        c2bVar.getClass();
        c2bVar.j(audioAttributesImplBase.a, 1);
        c2bVar.j(audioAttributesImplBase.b, 2);
        c2bVar.j(audioAttributesImplBase.c, 3);
        c2bVar.j(audioAttributesImplBase.d, 4);
    }
}
