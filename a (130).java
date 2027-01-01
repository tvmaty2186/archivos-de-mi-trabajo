package io.bidmachine.nativead;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import defpackage.az5;
import defpackage.eb0;
import defpackage.hu8;
import defpackage.hv6;
import defpackage.mw6;
import defpackage.pz;
import defpackage.rya;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ImageData;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.MediaAssetType;
import io.bidmachine.internal.g;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public final Object a;
    public final hv6 b;
    public final AdProcessCallback c;
    public final mw6 d;
    public final b e;
    public final Lazy f;
    public final CopyOnWriteArrayList g;

    public a(final Context context, Object obj, hv6 hv6Var, AdProcessCallback adProcessCallback, mw6 mw6Var, b bVar) {
        context.getClass();
        obj.getClass();
        hv6Var.getClass();
        adProcessCallback.getClass();
        this.a = obj;
        this.b = hv6Var;
        this.c = adProcessCallback;
        this.d = mw6Var;
        this.e = bVar;
        this.f = kotlin.a.b(new Function0() { // from class: io.bidmachine.nativead.AssetLoader$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final hu8 invoke() {
                AtomicBoolean atomicBoolean = io.bidmachine.rendering.a.a;
                return io.bidmachine.rendering.a.a(g.a(context));
            }
        });
        this.g = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(a aVar, Context context, Uri uri) {
        String path;
        Bitmap frameAtTime;
        FileOutputStream fileOutputStream;
        File file;
        ImageDataImpl imageDataImpl;
        ImageDataImpl imageDataImpl2 = aVar.d.f;
        FileOutputStream fileOutputStream2 = null;
        Uri uriFromFile = null;
        String remoteUrl = imageDataImpl2 != null ? imageDataImpl2.getRemoteUrl() : null;
        if (uri == null || (path = uri.getPath()) == null) {
            return;
        }
        if ((remoteUrl == null || remoteUrl.length() == 0) && new File(path).exists()) {
            Handler handler = rya.a;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata == null || (frameAtTime = mediaMetadataRetriever.getFrameAtTime(Long.parseLong(strExtractMetadata), 2)) == null) {
                file = null;
            } else {
                try {
                    try {
                        try {
                            File file2 = new File(context.getCacheDir(), "native_video_thumb");
                            if (!file2.exists() && !file2.mkdirs()) {
                                file2 = null;
                            }
                            file = new File(file2, rya.e(uri.toString()));
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                frameAtTime.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                rya.d(fileOutputStream);
                                rya.a(fileOutputStream);
                            } catch (Exception e) {
                                e = e;
                                try {
                                    az5.i(e);
                                    rya.d(fileOutputStream);
                                    rya.a(fileOutputStream);
                                    file = null;
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream2 = fileOutputStream;
                                    fileOutputStream = fileOutputStream2;
                                    rya.d(fileOutputStream);
                                    rya.a(fileOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                rya.d(fileOutputStream);
                                rya.a(fileOutputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream = null;
                            az5.i(e);
                            rya.d(fileOutputStream);
                            rya.a(fileOutputStream);
                            file = null;
                            b bVar = aVar.e;
                            if (file != null) {
                                uriFromFile = Uri.fromFile(file);
                                uriFromFile.getClass();
                            }
                            imageDataImpl = bVar.l;
                            if (imageDataImpl != null) {
                                imageDataImpl.setLocalUri(uriFromFile);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                    rya.d(fileOutputStream);
                    rya.a(fileOutputStream);
                    throw th;
                }
            }
            b bVar2 = aVar.e;
            if (file != null) {
                uriFromFile = Uri.fromFile(file);
                uriFromFile.getClass();
            }
            imageDataImpl = bVar2.l;
            if (imageDataImpl != null) {
                imageDataImpl.setLocalUri(uriFromFile);
            }
        }
    }

    public final void b() {
        if (this.g.isEmpty()) {
            synchronized (this) {
                try {
                    if (!this.b.b || d()) {
                        this.c.processLoadSuccess();
                    } else {
                        this.c.processLoadFail(eb0.c("Native assets are invalid"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(ImageData imageData, Function1 function1) {
        String remoteUrl;
        if (imageData == null || imageData.getImage() != null || (remoteUrl = imageData.getRemoteUrl()) == null || remoteUrl.length() == 0) {
            return;
        }
        this.g.add(new io.bidmachine.nativead.tasks.a(this.a, (hu8) this.f.getValue(), new pz(function1, this), remoteUrl));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0028 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0030 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0034 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:25:0x003c A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0040 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0046 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x004f A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001a, B:13:0x001e, B:18:0x0028, B:20:0x0030, B:22:0x0034, B:25:0x003c, B:27:0x0040, B:29:0x0046, B:31:0x004f), top: B:39:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x0057 A[RETURN] */
    public final boolean d() {
        boolean z;
        ImageDataImpl imageDataImpl;
        Uri localUri;
        ImageDataImpl imageDataImpl2;
        hv6 hv6Var = this.b;
        try {
            boolean zA = hv6Var.a(MediaAssetType.Icon);
            b bVar = this.e;
            if (zA) {
                ImageDataImpl imageDataImpl3 = bVar.k;
                if ((imageDataImpl3 != null ? imageDataImpl3.getLocalUri() : null) == null) {
                    ImageDataImpl imageDataImpl4 = bVar.k;
                    if ((imageDataImpl4 != null ? imageDataImpl4.getImage() : null) != null) {
                        if (hv6Var.a(MediaAssetType.Image)) {
                            imageDataImpl = bVar.l;
                            if (imageDataImpl != null) {
                                localUri = imageDataImpl.getLocalUri();
                            } else {
                                localUri = null;
                            }
                            if (localUri != null) {
                                if (hv6Var.a(MediaAssetType.Video)) {
                                    z = this.d.j;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    return true;
                                }
                            } else {
                                imageDataImpl2 = bVar.l;
                                if ((imageDataImpl2 != null ? imageDataImpl2.getImage() : null) != null) {
                                    if (hv6Var.a(MediaAssetType.Video)) {
                                        z = this.d.j;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return true;
                                    }
                                }
                            }
                        } else {
                            if (hv6Var.a(MediaAssetType.Video)) {
                                z = this.d.j;
                            } else {
                                z = true;
                            }
                            if (z) {
                                return true;
                            }
                        }
                    }
                } else if (hv6Var.a(MediaAssetType.Image)) {
                    if (hv6Var.a(MediaAssetType.Video)) {
                        z = this.d.j;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return true;
                    }
                } else {
                    imageDataImpl = bVar.l;
                    if (imageDataImpl != null) {
                        localUri = imageDataImpl.getLocalUri();
                    } else {
                        localUri = null;
                    }
                    if (localUri != null) {
                        if (hv6Var.a(MediaAssetType.Video)) {
                            z = this.d.j;
                        } else {
                            z = true;
                        }
                        if (z) {
                            return true;
                        }
                    } else {
                        imageDataImpl2 = bVar.l;
                        if ((imageDataImpl2 != null ? imageDataImpl2.getImage() : null) != null) {
                            if (hv6Var.a(MediaAssetType.Video)) {
                                z = this.d.j;
                            } else {
                                z = true;
                            }
                            if (z) {
                                return true;
                            }
                        }
                    }
                }
            } else if (hv6Var.a(MediaAssetType.Image)) {
                if (hv6Var.a(MediaAssetType.Video)) {
                    z = this.d.j;
                } else {
                    z = true;
                }
                if (z) {
                    return true;
                }
            } else {
                imageDataImpl = bVar.l;
                if (imageDataImpl != null) {
                    localUri = imageDataImpl.getLocalUri();
                } else {
                    localUri = null;
                }
                if (localUri != null) {
                    if (hv6Var.a(MediaAssetType.Video)) {
                        z = this.d.j;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return true;
                    }
                } else {
                    imageDataImpl2 = bVar.l;
                    if ((imageDataImpl2 != null ? imageDataImpl2.getImage() : null) != null) {
                        if (hv6Var.a(MediaAssetType.Video)) {
                            z = this.d.j;
                        } else {
                            z = true;
                        }
                        if (z) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception e) {
            az5.i(e);
            return false;
        }
    }
}
