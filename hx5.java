package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.os.ParcelFileDescriptor;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.common.internal.ImmutableMap;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hx5 extends sv9 {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ d88 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ og0 f2968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2969i;
    public final /* synthetic */ a88 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx5(jd0 jd0Var, d88 d88Var, og0 og0Var, uba ubaVar) {
        super(jd0Var, d88Var, og0Var, "BackgroundThreadHandoffProducer");
        this.f2969i = jd0Var;
        this.g = d88Var;
        this.f2968h = og0Var;
        this.j = ubaVar;
    }

    @Override // defpackage.sv9
    public final void c(Object obj) {
        switch (this.f) {
            case 0:
                o83.b((o83) obj);
                break;
            case 1:
                u62.p((u62) obj);
                break;
        }
    }

    @Override // defpackage.sv9
    public Map d(Object obj) {
        switch (this.f) {
            case 1:
                return ImmutableMap.of("createdThumbnail", String.valueOf(((u62) obj) != null));
            default:
                return super.d(obj);
        }
    }

    @Override // defpackage.sv9
    public final Object e() throws Throwable {
        String strA;
        Bitmap bitmapCreateVideoThumbnail;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap frameAtTime;
        int i2 = this.f;
        int i3 = 1;
        Object obj = this.f2969i;
        a88 a88Var = this.j;
        og0 og0Var = this.f2968h;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        switch (i2) {
            case 0:
                ix5 ix5Var = (ix5) a88Var;
                o83 o83VarD = ix5Var.d((ut4) obj);
                d88 d88Var = this.g;
                if (o83VarD == null) {
                    d88Var.d(og0Var, ix5Var.e(), false);
                    og0Var.j("local", "fetch");
                    return null;
                }
                o83VarD.r();
                d88Var.d(og0Var, ix5Var.e(), true);
                og0Var.j("local", "fetch");
                o83VarD.s();
                og0Var.h(o83VarD.j, "image_color_space");
                return o83VarD;
            case 1:
                ContentResolver contentResolver = ((nx5) a88Var).c;
                ut4 ut4Var = (ut4) obj;
                try {
                    strA = qwa.a(contentResolver, ut4Var.b);
                    break;
                } catch (IllegalArgumentException unused) {
                    strA = null;
                }
                if (strA != null) {
                    dw8 dw8Var = ut4Var.f4322h;
                    int i4 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    if ((dw8Var != null ? dw8Var.a : 2048) <= 96) {
                        if (dw8Var != null) {
                            i4 = dw8Var.b;
                        }
                        if (i4 <= 96) {
                            i3 = 3;
                        }
                    }
                    bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, i3);
                } else {
                    bitmapCreateVideoThumbnail = null;
                }
                if (bitmapCreateVideoThumbnail == null) {
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(ut4Var.b, "r");
                        parcelFileDescriptorOpenFileDescriptor.getClass();
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                            try {
                                mediaMetadataRetriever.release();
                                break;
                            } catch (IOException unused2) {
                            }
                        } catch (FileNotFoundException unused3) {
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                    break;
                                } catch (IOException unused4) {
                                }
                            }
                            frameAtTime = null;
                        } catch (Throwable th) {
                            th = th;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                    break;
                                } catch (IOException unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException unused6) {
                        mediaMetadataRetriever = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    bitmapCreateVideoThumbnail = frameAtTime;
                }
                if (bitmapCreateVideoThumbnail == null) {
                    return null;
                }
                if (ib9.f == null) {
                    ib9.f = new ib9(16);
                }
                ib9 ib9Var = ib9.f;
                qv4 qv4Var = qv4.d;
                int i5 = v62.f4357i;
                v62 v62Var = new v62(bitmapCreateVideoThumbnail, ib9Var, qv4Var);
                og0Var.h("thumbnail", "image_format");
                v62Var.a(og0Var.f);
                return u62.Y(v62Var);
            default:
                return null;
        }
    }

    @Override // defpackage.sv9
    public void g(Exception exc) {
        switch (this.f) {
            case 1:
                super.g(exc);
                d88 d88Var = this.g;
                og0 og0Var = this.f2968h;
                d88Var.d(og0Var, "VideoThumbnailProducer", false);
                og0Var.j("local", "video");
                break;
            default:
                super.g(exc);
                break;
        }
    }

    @Override // defpackage.sv9
    public void h(Object obj) {
        int i2 = this.f;
        og0 og0Var = this.f2968h;
        d88 d88Var = this.g;
        switch (i2) {
            case 1:
                u62 u62Var = (u62) obj;
                super.h(u62Var);
                d88Var.d(og0Var, "VideoThumbnailProducer", u62Var != null);
                og0Var.j("local", "video");
                break;
            case 2:
                d88Var.c(og0Var, "BackgroundThreadHandoffProducer", null);
                ((uba) this.j).b.b((jd0) this.f2969i, og0Var);
                break;
            default:
                super.h(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx5(ix5 ix5Var, jd0 jd0Var, d88 d88Var, og0 og0Var, String str, ut4 ut4Var, d88 d88Var2, og0 og0Var2) {
        super(jd0Var, d88Var, og0Var, str);
        this.j = ix5Var;
        this.f2969i = ut4Var;
        this.g = d88Var2;
        this.f2968h = og0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx5(nx5 nx5Var, jd0 jd0Var, d88 d88Var, og0 og0Var, d88 d88Var2, og0 og0Var2, ut4 ut4Var) {
        super(jd0Var, d88Var, og0Var, "VideoThumbnailProducer");
        this.j = nx5Var;
        this.g = d88Var2;
        this.f2968h = og0Var2;
        this.f2969i = ut4Var;
    }

    private final void i(Object obj) {
    }
}
