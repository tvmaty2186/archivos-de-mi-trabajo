package com.facebook.ads.redexgen.X;

import com.facebook.ads.redexgen.X.C1185Nq;
import com.facebook.ads.redexgen.X.T1;
import com.facebook.ads.redexgen.X.T2;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class T0<I extends T2, O extends T1, E extends C1185Nq> implements InterfaceC1184Np<I, O, E> {
    public static byte[] A0D;
    public static String[] A0E = {"LiMbrZrxgqvrqbbhcxFecVRDGQl0hH56", "CXrJ7Nl2e7W2f6ed8jTwq1UpPKm31Gts", "W1", "bvJgcWNcgq6CFCJh7KPx29P1dH9QLRq7", "MIZEPeQYvyhWZ9LkvvGzioGy", "pettZvx6n2KjMYwnuigGERh0", "aKaVpTy2g7yxz9M5kZakEXjMZxRMe38K", "UhI0y1JQsaMMJodinZvSJKL8t5OGrxZk"};
    public int A00;
    public int A01;
    public int A02;
    public E A03;
    public I A04;
    public boolean A05;
    public boolean A06;
    public final Thread A08;
    public final I[] A0B;
    public final O[] A0C;
    public final Object A07 = new Object();
    public final ArrayDeque<I> A09 = new ArrayDeque<>();
    public final ArrayDeque<O> A0A = new ArrayDeque<>();

    public static String A0O(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0S() {
        A0D = new byte[]{99, 94, 73, 118, 74, 71, 95, 67, 84, 28, 117, 79, 75, 86, 74, 67, 98, 67, 69, 73, 66, 67, 84};
    }

    public abstract E A0Y(I i2, O o, boolean z);

    public abstract E A0Z(Throwable th);

    public abstract I A0a();

    public abstract O A0c();

    static {
        A0S();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    public T0(I[] iArr, O[] oArr) {
        this.A0B = iArr;
        this.A00 = iArr.length;
        for (int i2 = 0; i2 < this.A00; i2++) {
            ((I[]) this.A0B)[i2] = A0a();
        }
        this.A0C = oArr;
        this.A01 = oArr.length;
        for (int i3 = 0; i3 < this.A01; i3++) {
            ((O[]) this.A0C)[i3] = A0c();
        }
        this.A08 = new C1189Nu(this, A0O(0, 23, 7));
        this.A08.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Np
    /* JADX INFO: renamed from: A0N, reason: merged with bridge method [inline-methods] */
    public final I A6Q() throws C1185Nq {
        I i2;
        I i3;
        synchronized (this.A07) {
            A0Q();
            AbstractC1131Ln.A08(this.A04 == null);
            if (this.A00 == 0) {
                i2 = null;
            } else {
                I[] iArr = this.A0B;
                int i4 = this.A00 - 1;
                this.A00 = i4;
                i2 = iArr[i4];
            }
            this.A04 = i2;
            i3 = this.A04;
        }
        return i3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0P() {
        if (A0W()) {
            this.A07.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends com.facebook.ads.redexgen.X.Nq */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0Q() throws C1185Nq, E {
        E exception = this.A03;
        if (exception == null) {
        } else {
            throw exception;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    public void A0R() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (A0X());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0T(I inputBuffer) {
        inputBuffer.A0A();
        I[] iArr = this.A0B;
        int i2 = this.A00;
        this.A00 = i2 + 1;
        iArr[i2] = inputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0U(O outputBuffer) {
        outputBuffer.A0A();
        O[] oArr = this.A0C;
        int i2 = this.A01;
        this.A01 = i2 + 1;
        oArr[i2] = outputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private boolean A0W() {
        return !this.A09.isEmpty() && this.A01 > 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    private boolean A0X() throws InterruptedException {
        E e;
        synchronized (this.A07) {
            while (!this.A06 && !A0W()) {
                this.A07.wait();
            }
            if (this.A06) {
                return false;
            }
            I iRemoveFirst = this.A09.removeFirst();
            O[] oArr = this.A0C;
            int i2 = this.A01 - 1;
            this.A01 = i2;
            O o = oArr[i2];
            boolean z = this.A05;
            this.A05 = false;
            if (iRemoveFirst.A05()) {
                o.A00(4);
            } else {
                if (iRemoveFirst.A04()) {
                    o.A00(Integer.MIN_VALUE);
                }
                if (iRemoveFirst.A06()) {
                    o.A00(134217728);
                }
                try {
                    e = (E) A0Y(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) A0Z(e2);
                } catch (RuntimeException e3) {
                    e = (E) A0Z(e3);
                }
                if (e != null) {
                    synchronized (this.A07) {
                        this.A03 = e;
                    }
                    return false;
                }
            }
            synchronized (this.A07) {
                if (this.A05) {
                    o.A0B();
                } else if (o.A04()) {
                    this.A02++;
                    o.A0B();
                } else {
                    o.A00 = this.A02;
                    this.A02 = 0;
                    this.A0A.addLast(o);
                }
                A0T(iRemoveFirst);
            }
            return true;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Np
    /* JADX INFO: renamed from: A0b, reason: merged with bridge method [inline-methods] */
    public final O A6S() throws C1185Nq {
        synchronized (this.A07) {
            A0Q();
            if (this.A0A.isEmpty()) {
                return null;
            }
            return this.A0A.removeFirst();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    public final void A0d(int i2) {
        AbstractC1131Ln.A08(this.A00 == this.A0B.length);
        I[] iArr = this.A0B;
        String[] strArr = A0E;
        if (strArr[7].charAt(15) == strArr[3].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[7] = "G5wcfQu8CQyAgdnQ0nJ39YTIdqDVR8Fl";
        strArr2[3] = "yfiizmEB7eKXM6IZdGu4FnKopr0Pba24";
        for (I i3 : iArr) {
            i3.A0C(i2);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Np
    /* JADX INFO: renamed from: A0e, reason: merged with bridge method [inline-methods] */
    public final void AIW(I inputBuffer) throws C1185Nq {
        synchronized (this.A07) {
            A0Q();
            AbstractC1131Ln.A07(inputBuffer == this.A04);
            this.A09.addLast(inputBuffer);
            A0P();
            this.A04 = null;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    public void A0f(O outputBuffer) {
        synchronized (this.A07) {
            A0U(outputBuffer);
            A0P();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Np
    public final void AIp() {
        synchronized (this.A07) {
            this.A06 = true;
            this.A07.notify();
        }
        try {
            this.A08.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.T0 != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.T2, O extends com.facebook.ads.redexgen.X.T1, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Np
    public final void flush() {
        synchronized (this.A07) {
            this.A05 = true;
            this.A02 = 0;
            if (this.A04 != null) {
                A0T(this.A04);
                this.A04 = null;
            }
            while (!this.A09.isEmpty()) {
                A0T(this.A09.removeFirst());
            }
            while (!this.A0A.isEmpty()) {
                this.A0A.removeFirst().A0B();
            }
        }
    }
}
