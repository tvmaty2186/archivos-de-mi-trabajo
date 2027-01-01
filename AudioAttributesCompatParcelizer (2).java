package androidx.media;

import defpackage.c2b;
import defpackage.e2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(c2b c2bVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        e2b e2bVarH = audioAttributesCompat.a;
        if (c2bVar.e(1)) {
            e2bVarH = c2bVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) e2bVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, c2b c2bVar) {
        c2bVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        c2bVar.i(1);
        c2bVar.l(audioAttributesImpl);
    }
}
