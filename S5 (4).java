package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class S5 implements InterfaceC1300Sn {
    public ByteBuffer[] A00;
    public ByteBuffer[] A01;
    public final MediaCodec A02;

    @MetaExoPlayerCustomization
    public S5(MediaCodec mediaCodec) {
        this.A02 = mediaCodec;
    }

    public final /* synthetic */ void A00(InterfaceC1299Sm interfaceC1299Sm, MediaCodec mediaCodec, long j, long j2) {
        interfaceC1299Sm.AF2(this, j, j2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final void A5h(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i2, Object obj) {
        this.A02.configure(mediaFormat, surface, mediaCrypto, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final int A6R() {
        return this.A02.dequeueInputBuffer(0L);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final int A6T(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.A02.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && N1.A02 < 21) {
                this.A01 = this.A02.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final ByteBuffer A8v(int i2) {
        if (N1.A02 >= 21) {
            return this.A02.getInputBuffer(i2);
        }
        return ((ByteBuffer[]) N1.A0f(this.A00))[i2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final ByteBuffer A9H(int i2) {
        if (N1.A02 >= 21) {
            return this.A02.getOutputBuffer(i2);
        }
        return ((ByteBuffer[]) N1.A0f(this.A01))[i2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final MediaFormat A9I() {
        return this.A02.getOutputFormat();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final Pair<Long, Integer> A9M() {
        return new Pair<>(0L, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final int A9x() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AIV(int i2, int i3, int i4, long j, int i5) {
        this.A02.queueInputBuffer(i2, i3, i4, j, i5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AIX(int i2, int i3, C1183No c1183No, long j, int i4) {
        this.A02.queueSecureInputBuffer(i2, i3, c1183No.A00(), j, i4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AIp() {
        this.A00 = null;
        this.A01 = null;
        this.A02.release();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AIv(int i2, long j) {
        this.A02.releaseOutputBuffer(i2, j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AIw(int i2, boolean z) {
        this.A02.releaseOutputBuffer(i2, z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AKs(final InterfaceC1299Sm interfaceC1299Sm, Handler handler) {
        this.A02.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.facebook.ads.redexgen.X.TO
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.A01.A00(interfaceC1299Sm, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void AKt(Surface surface) {
        this.A02.setOutputSurface(surface);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void ALA(int i2) {
        this.A02.setVideoScalingMode(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    public final void flush() {
        this.A02.flush();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final void reset() {
        this.A02.reset();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final void start() {
        this.A02.start();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1300Sn
    @MetaExoPlayerCustomization
    public final void stop() {
        this.A02.stop();
    }
}
