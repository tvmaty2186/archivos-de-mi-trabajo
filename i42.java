package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i42 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2990i;
    public int j;
    public int k;
    public long l;
    public int m;

    public /* synthetic */ i42(int i2) {
        this.a = i2;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                int i2 = this.b;
                int i3 = this.c;
                int i4 = this.d;
                int i5 = this.e;
                int i6 = this.f;
                int i7 = this.g;
                int i8 = this.f2989h;
                int i9 = this.f2990i;
                int i10 = this.j;
                int i11 = this.k;
                long j = this.l;
                int i12 = this.m;
                int i13 = jya.a;
                Locale locale = Locale.US;
                StringBuilder sbM = jl5.m(i2, i3, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
                dv9.r(i4, i5, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbM);
                dv9.r(i6, i7, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbM);
                dv9.r(i8, i9, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbM);
                dv9.r(i10, i11, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbM);
                yz0.r(sbM, j, "\n videoFrameProcessingOffsetCount=", i12);
                sbM.append("\n}");
                return sbM.toString();
            default:
                int i14 = this.b;
                int i15 = this.c;
                int i16 = this.d;
                int i17 = this.e;
                int i18 = this.f;
                int i19 = this.g;
                int i20 = this.f2989h;
                int i21 = this.f2990i;
                int i22 = this.j;
                int i23 = this.k;
                long j2 = this.l;
                int i24 = this.m;
                int i25 = iya.a;
                Locale locale2 = Locale.US;
                StringBuilder sbM2 = jl5.m(i14, i15, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
                dv9.r(i16, i17, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbM2);
                dv9.r(i18, i19, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbM2);
                dv9.r(i20, i21, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbM2);
                dv9.r(i22, i23, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbM2);
                yz0.r(sbM2, j2, "\n videoFrameProcessingOffsetCount=", i24);
                sbM2.append("\n}");
                return sbM2.toString();
        }
    }
}
