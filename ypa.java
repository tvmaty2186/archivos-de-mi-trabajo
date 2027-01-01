package defpackage;

import android.net.Uri;
import io.bidmachine.media3.datasource.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ypa extends ld0 {
    public final int e;
    public final byte[] f;
    public final DatagramPacket g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f4649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f4650i;
    public MulticastSocket j;
    public InetAddress k;
    public boolean l;
    public int m;

    public ypa() {
        super(true);
        this.e = 8000;
        byte[] bArr = new byte[2000];
        this.f = bArr;
        this.g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.b22
    public final void close() {
        this.f4649h = null;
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
        DatagramSocket datagramSocket = this.f4650i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f4650i = null;
        }
        this.k = null;
        this.m = 0;
        if (this.l) {
            this.l = false;
            c();
        }
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        return this.f4649h;
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) throws UdpDataSource$UdpDataSourceException {
        Uri uri = e22Var.a;
        this.f4649h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f4649h.getPort();
        e();
        try {
            this.k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                this.f4650i = this.j;
            } else {
                this.f4650i = new DatagramSocket(inetSocketAddress);
            }
            this.f4650i.setSoTimeout(this.e);
            this.l = true;
            f(e22Var);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSource$UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSource$UdpDataSourceException(e2, 2006);
        }
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) throws UdpDataSource$UdpDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.m;
        DatagramPacket datagramPacket = this.g;
        if (i4 == 0) {
            try {
                DatagramSocket datagramSocket = this.f4650i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.m = length;
                b(length);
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
