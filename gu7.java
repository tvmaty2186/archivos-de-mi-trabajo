package defpackage;

import io.bidmachine.media3.common.VideoFrameProcessingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gu7 {
    public final fu7 a;

    public gu7(fu7 fu7Var) {
        this.a = fu7Var;
    }

    public final void a() throws VideoFrameProcessingException {
        try {
            ((gu7) Class.forName("io.bidmachine.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(fu7.class).newInstance(this.a)).a();
        } catch (Exception e) {
            throw VideoFrameProcessingException.from(e);
        }
    }
}
