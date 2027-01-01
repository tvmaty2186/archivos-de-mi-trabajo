package defpackage;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zpa extends md0 {
    public final int e;
    public final byte[] f;
    public final DatagramPacket g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f4754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f4755i;
    public MulticastSocket j;
    public InetAddress k;
    public boolean l;
    public int m;

    public zpa() {
        super(true);
        this.e = 8000;
        byte[] bArr = new byte[2000];
        this.f = bArr;
        this.g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.c22
    public final long b(f22 f22Var) throws UdpDataSource$UdpDataSourceException {
        Uri uri = f22Var.a;
        this.f4754h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f4754h.getPort();
        e();
        try {
            this.k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                this.f4755i = this.j;
            } else {
                this.f4755i = new DatagramSocket(inetSocketAddress);
            }
            this.f4755i.setSoTimeout(this.e);
            this.l = true;
            f(f22Var);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSource$UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSource$UdpDataSourceException(e2, 2006);
        }
    }

    @Override // defpackage.c22
    public final void close() {
        this.f4754h = null;
        MulticastSocket multicastSocket = this.j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.j = null;
        }
        DatagramSocket datagramSocket = this.f4755i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f4755i = null;
        }
        this.k = null;
        this.m = 0;
        if (this.l) {
            this.l = false;
            d();
        }
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        return this.f4754h;
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) throws UdpDataSource$UdpDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.m;
        DatagramPacket datagramPacket = this.g;
        if (i4 == 0) {
            try {
                DatagramSocket datagramSocket = this.f4755i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.m = length;
                c(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSource$UdpDataSourceException(e, 2002);
            } catch (IOException e2) {
                throw new UdpDataSource$UdpDataSourceException(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i5 = this.m;
        int iMin = Math.min(i5, i3);
        System.arraycopy(this.f, length2 - i5, bArr, i2, iMin);
        this.m -= iMin;
        return iMin;
    }
}
