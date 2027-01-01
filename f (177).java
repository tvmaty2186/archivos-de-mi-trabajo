package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    private static volatile AtomicInteger b = new AtomicInteger(1);
    private ThreadPoolExecutor a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("SocketThreadPool");
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d {
        private static f a = new f(null);
    }

    private f() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static f b() {
        return d.a;
    }

    public void a(String str, int i2, String str2, boolean z, com.mbridge.msdk.foundation.same.net.b bVar, boolean z2) {
        if (z2) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("data", "p=" + URLEncoder.encode(v0.b(jSONObject.optString("data"), "ebmclXzZOhtU2sRlZxGL8A"), C.UTF8_NAME));
                str2 = jSONObject.toString();
            } catch (Exception e) {
                q0.b("SocketManager", "send error", e);
            }
        }
        this.a.execute(new b(new c(str, i2, str2, z, bVar)));
    }

    public /* synthetic */ f(a aVar) {
        this();
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i2 = gZIPInputStream.read(bArr2, 0, 1024);
            if (i2 > 0) {
                byteArrayOutputStream.write(bArr2, 0, i2);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c {
        private ByteBuffer a;
        private String b;
        private boolean c;
        private com.mbridge.msdk.foundation.same.net.b d;
        private OutputStream e;
        private int f;
        private Socket g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f1361h;

        public c(String str, int i2, String str2, boolean z, com.mbridge.msdk.foundation.same.net.b bVar) {
            this.b = str;
            this.f = i2;
            this.f1361h = str2;
            this.c = z;
            this.d = bVar;
        }

        public void a() {
            int length;
            try {
                Socket socket = new Socket(this.b, this.f);
                this.g = socket;
                socket.setSoTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                boolean z = this.b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().j) || this.b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().l);
                q0.b("SocketManager", "Socket connect : " + this.b + " : " + this.f + " isAnalytics : " + z);
                this.e = this.g.getOutputStream();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                this.a = byteBufferWrap;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                byteBufferWrap.order(byteOrder);
                this.a.put((byte) 2);
                boolean zIsEmpty = TextUtils.isEmpty(this.f1361h);
                ByteBuffer byteBuffer = this.a;
                if (zIsEmpty) {
                    byteBuffer.put((byte) 1);
                } else {
                    byteBuffer.put(this.c ? (byte) 3 : (byte) 2);
                }
                this.a.putShort((short) f.b.getAndIncrement());
                if (TextUtils.isEmpty(this.f1361h)) {
                    this.a.putInt(0);
                    this.e.write(this.a.array());
                    length = 0;
                } else {
                    byte[] bArrA = this.c ? f.this.a(this.f1361h) : this.f1361h.getBytes();
                    length = bArrA.length;
                    this.a.putInt(length);
                    this.e.write(this.a.array());
                    this.e.write(bArrA);
                }
                this.e.flush();
                q0.a("SocketManager", "Socket Request : header : " + Arrays.toString(this.a.array()) + " length : " + length);
                InputStream inputStream = this.g.getInputStream();
                byte[] bArr = new byte[8];
                inputStream.read(bArr, 0, 8);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                this.a = byteBufferWrap2;
                byteBufferWrap2.order(byteOrder);
                int i2 = this.a.getInt(4);
                byte b = bArr[1];
                boolean z2 = b == 3;
                boolean z3 = b == 2;
                q0.b("SocketManager", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i2 + " isGzip : " + z2);
                byte[] bArr2 = new byte[i2];
                new DataInputStream(this.g.getInputStream()).readFully(bArr2);
                if (!z2 && i2 > 2 && ((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                    z2 = true;
                }
                com.mbridge.msdk.foundation.same.net.b bVar = this.d;
                if (bVar == null) {
                    Socket socket2 = this.g;
                    if (socket2 != null) {
                        try {
                            socket2.close();
                            this.a = null;
                            this.e.close();
                            return;
                        } catch (IOException e) {
                            q0.b("SocketManager", e.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (z3 && i2 == 0) {
                    bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(204, null, null)));
                    Socket socket3 = this.g;
                    if (socket3 != null) {
                        try {
                            socket3.close();
                            this.a = null;
                            this.e.close();
                            return;
                        } catch (IOException e2) {
                            q0.b("SocketManager", e2.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (i2 < 1) {
                    a("The response data less than 1");
                    Socket socket4 = this.g;
                    if (socket4 != null) {
                        try {
                            socket4.close();
                            this.a = null;
                            this.e.close();
                            return;
                        } catch (IOException e3) {
                            q0.b("SocketManager", e3.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (z) {
                    if (bArr2[0] == 1) {
                        bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                    } else {
                        a("The server returns fail");
                    }
                    Socket socket5 = this.g;
                    if (socket5 != null) {
                        try {
                            socket5.close();
                            this.a = null;
                            this.e.close();
                            return;
                        } catch (IOException e4) {
                            q0.b("SocketManager", e4.getMessage());
                            return;
                        }
                    }
                    return;
                }
                try {
                    String strA = z2 ? f.this.a(bArr2) : new String(bArr2);
                    JSONObject jSONObject = !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null;
                    q0.b("SocketManager", "Socket Response length : " + i2 + " " + strA.length());
                    this.d.onSuccess(e.a(jSONObject, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                } catch (Throwable th) {
                    String message = th.getMessage();
                    q0.b("SocketManager", th.getMessage());
                    if (TextUtils.isEmpty(message)) {
                        message = "The JSON data is illegal";
                    }
                    a(message);
                }
                inputStream.close();
                Socket socket6 = this.g;
                if (socket6 != null) {
                    try {
                        socket6.close();
                        this.a = null;
                        this.e.close();
                    } catch (IOException e5) {
                        q0.b("SocketManager", e5.getMessage());
                    }
                }
            } catch (Throwable th2) {
                try {
                    String message2 = th2.getMessage();
                    q0.a("SocketManager", "Socket exception: " + message2);
                    a(message2);
                } finally {
                    Socket socket7 = this.g;
                    if (socket7 != null) {
                        try {
                            socket7.close();
                            this.a = null;
                            this.e.close();
                        } catch (IOException e6) {
                            q0.b("SocketManager", e6.getMessage());
                        }
                    }
                }
            }
        }

        private void a(String str) {
            if (this.d != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.d.onError(new com.mbridge.msdk.foundation.same.net.exception.a(13, new com.mbridge.msdk.foundation.same.net.toolbox.a(404, str.getBytes(), null)));
            }
        }
    }
}
