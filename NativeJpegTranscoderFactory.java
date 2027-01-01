package com.facebook.imagepipeline.nativecode;

import com.facebook.imageformat.b;
import com.facebook.imageformat.c;
import defpackage.fu4;
import defpackage.gu4;
import defpackage.hw6;
import defpackage.qx2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class NativeJpegTranscoderFactory implements gu4 {
    public final int a;
    public final boolean b;
    public final boolean c;

    @qx2
    public NativeJpegTranscoderFactory(int i2, boolean z, boolean z2) {
        this.a = i2;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.gu4
    @qx2
    public fu4 createImageTranscoder(c cVar, boolean z) {
        if (cVar != b.a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.a = z;
        nativeJpegTranscoder.b = this.a;
        nativeJpegTranscoder.c = this.b;
        if (this.c) {
            hw6.a0();
        }
        return nativeJpegTranscoder;
    }
}
