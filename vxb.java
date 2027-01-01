package defpackage;

import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.EventType;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class vxb implements u6c {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public vxb(vyb vybVar) {
        this.a = 0;
        this.d = vybVar;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicInteger(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h49
    public final void p() {
        boolean zP;
        Long lValueOf;
        iqb iqbVar;
        float fM;
        iqb iqbVar2;
        iqb iqbVar3;
        iqb iqbVar4;
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                vyb vybVar = (vyb) obj;
                if (((AtomicBoolean) this.b).get()) {
                    try {
                        zP = vybVar.p();
                    } catch (Exception unused) {
                        zP = false;
                    }
                    Long lValueOf2 = null;
                    if (zP) {
                        AtomicInteger atomicInteger = (AtomicInteger) obj2;
                        try {
                            lValueOf = Long.valueOf(vybVar.c());
                        } catch (Exception unused2) {
                            lValueOf = null;
                        }
                        AtomicBoolean atomicBoolean = vybVar.f;
                        if (lValueOf != null) {
                            long jLongValue = lValueOf.longValue();
                            long j = vybVar.k;
                            if (j > 0) {
                                float f = (jLongValue * 100.0f) / j;
                                int i3 = atomicInteger.get();
                                if (f > (i3 * 25.0f) - 1.0f) {
                                    if (i3 == 0) {
                                        if (!atomicBoolean.get() && (iqbVar = vybVar.f4429h) != null) {
                                            uyb uybVar = (uyb) iqbVar.b;
                                            VideoMeasurer videoMeasurer = uybVar.x;
                                            if (videoMeasurer != null) {
                                                float f2 = vybVar.k;
                                                try {
                                                    fM = vybVar.m();
                                                } catch (Exception unused3) {
                                                    fM = 0.0f;
                                                }
                                                videoMeasurer.onMediaStarted(f2, fM);
                                            }
                                            uybVar.a.b(EventType.OnStart, null, null);
                                        }
                                        break;
                                    } else if (i3 != 1) {
                                        if (i3 != 2) {
                                            if (i3 != 3) {
                                                if (i3 == 4) {
                                                    vybVar.b();
                                                }
                                            } else if (!atomicBoolean.get() && (iqbVar4 = vybVar.f4429h) != null) {
                                                uyb uybVar2 = (uyb) iqbVar4.b;
                                                VideoMeasurer videoMeasurer2 = uybVar2.x;
                                                if (videoMeasurer2 != null) {
                                                    videoMeasurer2.onMediaThirdQuartile();
                                                }
                                                uybVar2.a.b(EventType.OnThirdQuartile, null, null);
                                            }
                                        } else if (!atomicBoolean.get() && (iqbVar3 = vybVar.f4429h) != null) {
                                            uyb uybVar3 = (uyb) iqbVar3.b;
                                            VideoMeasurer videoMeasurer3 = uybVar3.x;
                                            if (videoMeasurer3 != null) {
                                                videoMeasurer3.onMediaMidpoint();
                                            }
                                            uybVar3.a.b(EventType.OnMidpoint, null, null);
                                        }
                                    } else if (!atomicBoolean.get() && (iqbVar2 = vybVar.f4429h) != null) {
                                        uyb uybVar4 = (uyb) iqbVar2.b;
                                        VideoMeasurer videoMeasurer4 = uybVar4.x;
                                        if (videoMeasurer4 != null) {
                                            videoMeasurer4.onMediaFirstQuartile();
                                        }
                                        uybVar4.a.b(EventType.OnFirstQuartile, null, null);
                                    }
                                    atomicInteger.incrementAndGet();
                                }
                            }
                        }
                    }
                    try {
                        lValueOf2 = Long.valueOf(vybVar.c());
                        break;
                    } catch (Exception unused4) {
                    }
                    vybVar.l(lValueOf2);
                    gra.a.getClass();
                    try {
                        if (this instanceof qz0) {
                            ((qz0) this).a(false);
                        }
                        break;
                    } catch (Throwable unused5) {
                    }
                    foa.a.postDelayed(this, 16L);
                    break;
                }
                break;
            case 1:
                ((v0c) obj2).e((z81) obj);
                break;
            default:
                ((ji3) obj2).a((String) obj);
                break;
        }
    }

    public /* synthetic */ vxb(Object obj, ws1 ws1Var, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = ws1Var;
    }
}
