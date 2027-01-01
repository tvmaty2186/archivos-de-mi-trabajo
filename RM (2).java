package com.facebook.ads.redexgen.X;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RM {
    public static String[] A0M = {"AsOQHQyPwaOkGB0tHV3DxhddAi8JF3fa", "wn1RdRCWX0uZAFqoX4WMx1dmxjtrW8UK", "UhlBbcyqt8s2tw9sZFeDx3", "CtSzZ5BSuSB4t8c0maUBfXqe0fi1fVnW", "QiMQju9A8GOt9Rvph2vF5Qjs7K4rDFDM", "q8Ff7XK0VCuOlmafXMBGs1qyJ0FPUycz", "w1T3jQ1hC68tYJwirQ3qGfFMsKaa8LMd", "3dmI4Q1C3axFDdKpJJPSnIqtcddzXWU2"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    public RM(int i2, int i3, float f, float f2, int i4) {
        this.A0H = i2;
        this.A0G = i3;
        this.A0F = f;
        this.A0D = f2;
        this.A0E = i2 / i4;
        this.A0K = i2 / 400;
        this.A0I = i2 / 65;
        this.A0J = this.A0I * 2;
        this.A0L = new short[this.A0J];
        this.A0A = new short[this.A0J * i3];
        this.A0B = new short[this.A0J * i3];
        this.A0C = new short[this.A0J * i3];
    }

    private int A00(int i2) {
        int iMin = Math.min(this.A0J, this.A09);
        A0D(this.A0A, i2, iMin);
        int frameCount = this.A09;
        this.A09 = frameCount - iMin;
        return iMin;
    }

    private int A01(short[] sArr, int i2) {
        int skip;
        int retPeriod;
        int maxP = this.A0H > 4000 ? this.A0H / 4000 : 1;
        if (this.A0G == 1 && maxP == 1) {
            skip = A04(sArr, i2, this.A0K, this.A0I);
        } else {
            A0E(sArr, i2, maxP);
            short[] sArr2 = this.A0L;
            int i3 = this.A0K / maxP;
            int i4 = this.A0I / maxP;
            if (A0M[2].length() != 22) {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[5] = "INXLClnPP4M6OK2Itq8yZMkYfP8R6IzN";
            strArr[6] = "o5zDPpHh7SEUdXaB8CYCtTJxAd9UWR3b";
            skip = A04(sArr2, 0, i3, i4);
            if (maxP != 1) {
                int skip2 = skip * maxP;
                int i5 = skip2 - (maxP * 4);
                int maxP2 = (maxP * 4) + skip2;
                if (i5 < this.A0K) {
                    i5 = this.A0K;
                }
                if (maxP2 > this.A0I) {
                    maxP2 = this.A0I;
                }
                if (this.A0G == 1) {
                    skip = A04(sArr, i2, i5, maxP2);
                } else {
                    A0E(sArr, i2, 1);
                    short[] sArr3 = this.A0L;
                    String[] strArr2 = A0M;
                    if (strArr2[5].charAt(13) != strArr2[6].charAt(13)) {
                        String[] strArr3 = A0M;
                        strArr3[1] = "2PPfl4gsW6s2boZuku44zkWlkI9rtCDb";
                        strArr3[4] = "S3up9flYQJeBpTuEywLxcThkdn4ruowA";
                        skip = A04(sArr3, 0, i5, maxP2);
                    } else {
                        skip = A04(sArr3, 0, i5, maxP2);
                    }
                }
            }
        }
        int i6 = this.A02;
        String[] strArr4 = A0M;
        String str = strArr4[5];
        String str2 = strArr4[6];
        int iCharAt = str.charAt(13);
        int period = str2.charAt(13);
        if (iCharAt == period) {
            throw new RuntimeException();
        }
        String[] strArr5 = A0M;
        strArr5[1] = "pRdF0XFoVgt2LLbrGWyHpjCDNAIrrS7K";
        strArr5[4] = "bSZbGRGyCJLrEEPsQKDVeFxYy82r1Kvw";
        int period2 = this.A01;
        if (A0F(i6, period2)) {
            retPeriod = this.A08;
        } else {
            retPeriod = skip;
        }
        int period3 = this.A02;
        this.A07 = period3;
        this.A08 = skip;
        return retPeriod;
    }

    private int A02(short[] sArr, int i2, float f, int i3) {
        int i4;
        if (f < 0.5f) {
            i4 = (int) ((i3 * f) / (1.0f - f));
        } else {
            i4 = i3;
            int newFrameCount = (int) ((i3 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            this.A09 = newFrameCount;
        }
        int newFrameCount2 = i3 + i4;
        this.A0B = A0G(this.A0B, this.A05, newFrameCount2);
        int i5 = this.A0G * i2;
        short[] sArr2 = this.A0B;
        int i6 = this.A05;
        int newFrameCount3 = this.A0G;
        int i7 = i6 * newFrameCount3;
        int newFrameCount4 = this.A0G;
        System.arraycopy(sArr, i5, sArr2, i7, newFrameCount4 * i3);
        A0C(i4, this.A0G, this.A0B, this.A05 + i3, sArr, i2 + i3, sArr, i2);
        int newFrameCount5 = this.A05;
        this.A05 = newFrameCount5 + i3 + i4;
        return i4;
    }

    private int A03(short[] sArr, int i2, float f, int i3) {
        int newFrameCount;
        if (f >= 2.0f) {
            newFrameCount = (int) (i3 / (f - 1.0f));
        } else {
            this.A09 = (int) ((i3 * (2.0f - f)) / (f - 1.0f));
            newFrameCount = i3;
        }
        short[] sArr2 = this.A0B;
        int newFrameCount2 = this.A05;
        this.A0B = A0G(sArr2, newFrameCount2, newFrameCount);
        A0C(newFrameCount, this.A0G, this.A0B, this.A05, sArr, i2, sArr, i2 + i3);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + newFrameCount;
        return newFrameCount;
    }

    private int A04(short[] sArr, int i2, int i3, int i4) {
        int i5 = 0;
        int i6 = 255;
        int period = 1;
        int maxDiff = 0;
        int bestPeriod = this.A0G;
        int i7 = i2 * bestPeriod;
        while (i3 <= i4) {
            int i8 = 0;
            for (int minDiff = 0; minDiff < i3; minDiff++) {
                int bestPeriod2 = i7 + minDiff;
                short s = sArr[bestPeriod2];
                int bestPeriod3 = i7 + i3;
                int worstPeriod = s - sArr[bestPeriod3 + minDiff];
                int bestPeriod4 = Math.abs(worstPeriod);
                i8 += bestPeriod4;
            }
            int diff = i8 * i5;
            String[] strArr = A0M;
            String str = strArr[1];
            String str2 = strArr[4];
            int worstPeriod2 = str.charAt(27);
            int bestPeriod5 = str2.charAt(27);
            if (worstPeriod2 != bestPeriod5) {
                throw new RuntimeException();
            }
            A0M[3] = "4JfhlNduFCIpqdCXeyGleX4OcuqVOx5J";
            int bestPeriod6 = period * i3;
            if (diff < bestPeriod6) {
                period = i8;
                i5 = i3;
            }
            int worstPeriod3 = i8 * i6;
            int bestPeriod7 = maxDiff * i3;
            if (worstPeriod3 > bestPeriod7) {
                maxDiff = i8;
                i6 = i3;
            }
            i3++;
        }
        this.A02 = period / i5;
        this.A01 = maxDiff / i6;
        return i5;
    }

    private short A05(short[] sArr, int i2, int i3, int i4) {
        short s = sArr[i2];
        short s2 = sArr[this.A0G + i2];
        int leftPosition = this.A03 * i3;
        int i5 = this.A04 * i4;
        int position = (this.A04 + 1) * i4;
        int i6 = position - leftPosition;
        int position2 = position - i5;
        short left = (short) (((i6 * s) + ((position2 - i6) * s2)) / position2);
        return left;
    }

    private void A06() {
        int i2 = this.A05;
        float f = this.A0F / this.A0D;
        float f2 = this.A0E * this.A0D;
        if (f > 1.00001d || f < 0.99999d) {
            A07(f);
        } else {
            A0D(this.A0A, 0, this.A00);
            this.A00 = 0;
        }
        if (f2 != 1.0f) {
            A08(f2, i2);
        }
    }

    private void A07(float f) {
        int frameCount;
        if (this.A00 < this.A0J) {
            return;
        }
        int i2 = this.A00;
        int i3 = 0;
        do {
            int frameCount2 = this.A09;
            if (frameCount2 > 0) {
                int frameCount3 = A00(i3);
                i3 += frameCount3;
            } else {
                int iA01 = A01(this.A0A, i3);
                if (f > 1.0d) {
                    int frameCount4 = A03(this.A0A, i3, f, iA01);
                    i3 += frameCount4 + iA01;
                } else {
                    int frameCount5 = A02(this.A0A, i3, f, iA01);
                    i3 += frameCount5;
                }
            }
            frameCount = this.A0J;
        } while (frameCount + i3 <= i2);
        A0B(i3);
    }

    private void A08(float f, int i2) {
        if (this.A05 == i2) {
            return;
        }
        float f2 = this.A0H / f;
        if (A0M[2].length() != 22) {
            throw new RuntimeException();
        }
        A0M[2] = "UqqkNkLs9COBsOho0ObELq";
        int i3 = (int) f2;
        int i4 = this.A0H;
        while (true) {
            if (i3 <= 16384 && i4 <= 16384) {
                break;
            }
            i3 /= 2;
            i4 /= 2;
        }
        A09(i2);
        int i5 = 0;
        while (true) {
            int newSampleRate = this.A06;
            if (i5 < newSampleRate - 1) {
                while (true) {
                    int oldSampleRate = this.A04;
                    int oldSampleRate2 = (oldSampleRate + 1) * i3;
                    int newSampleRate2 = this.A03;
                    if (oldSampleRate2 <= newSampleRate2 * i4) {
                        break;
                    }
                    short[] sArr = this.A0B;
                    int newSampleRate3 = this.A05;
                    this.A0B = A0G(sArr, newSampleRate3, 1);
                    for (int i6 = 0; i6 < newSampleRate; i6++) {
                        short[] sArr2 = this.A0B;
                        int i7 = this.A05;
                        int newSampleRate4 = this.A0G;
                        int i8 = (i7 * newSampleRate4) + i6;
                        short[] sArr3 = this.A0C;
                        int newSampleRate5 = this.A0G;
                        sArr2[i8] = A05(sArr3, (newSampleRate5 * i5) + i6, i4, i3);
                    }
                    int newSampleRate6 = this.A03;
                    this.A03 = newSampleRate6 + 1;
                    int newSampleRate7 = this.A05;
                    this.A05 = newSampleRate7 + 1;
                }
                int newSampleRate8 = this.A04;
                this.A04 = newSampleRate8 + 1;
                int newSampleRate9 = this.A04;
                if (newSampleRate9 == i4) {
                    this.A04 = 0;
                    int newSampleRate10 = this.A03;
                    AbstractC1131Ln.A08(newSampleRate10 == i3);
                    String[] strArr = A0M;
                    String str = strArr[1];
                    String str2 = strArr[4];
                    int oldSampleRate3 = str.charAt(27);
                    int newSampleRate11 = str2.charAt(27);
                    if (oldSampleRate3 != newSampleRate11) {
                        A0M[3] = "gB7A014mzjBv1poy77XOkeUK2nyMBQu5";
                        this.A03 = 0;
                    } else {
                        String[] strArr2 = A0M;
                        strArr2[5] = "JeVgu8rjAd0OF8OVXMf3KJykNXdfJjPG";
                        strArr2[6] = "thT5nYm22sNq73C1o8CLYl4UHSvFZBs6";
                        this.A03 = 0;
                    }
                }
                i5++;
            } else {
                int newSampleRate12 = this.A06;
                A0A(newSampleRate12 - 1);
                return;
            }
        }
    }

    private void A09(int i2) {
        int i3 = this.A05 - i2;
        short[] sArr = this.A0C;
        int frameCount = this.A06;
        this.A0C = A0G(sArr, frameCount, i3);
        short[] sArr2 = this.A0B;
        int i4 = this.A0G * i2;
        short[] sArr3 = this.A0C;
        int i5 = this.A06;
        int frameCount2 = this.A0G;
        int i6 = i5 * frameCount2;
        int frameCount3 = this.A0G;
        System.arraycopy(sArr2, i4, sArr3, i6, frameCount3 * i3);
        this.A05 = i2;
        int frameCount4 = this.A06;
        this.A06 = frameCount4 + i3;
    }

    private void A0A(int i2) {
        if (i2 == 0) {
            return;
        }
        System.arraycopy(this.A0C, this.A0G * i2, this.A0C, 0, (this.A06 - i2) * this.A0G);
        this.A06 -= i2;
    }

    private void A0B(int i2) {
        int i3 = this.A00 - i2;
        System.arraycopy(this.A0A, this.A0G * i2, this.A0A, 0, this.A0G * i3);
        this.A00 = i3;
    }

    public static void A0C(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int d = 0; d < i3; d++) {
            int i7 = (i4 * i3) + d;
            int i8 = (i6 * i3) + d;
            int i9 = (i5 * i3) + d;
            for (int u = 0; u < i2; u++) {
                short s = sArr2[i9];
                int i10 = i2 - u;
                String[] strArr = A0M;
                String str = strArr[5];
                String str2 = strArr[6];
                int o = str.charAt(13);
                int i11 = str2.charAt(13);
                if (o == i11) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0M;
                strArr2[1] = "mlyh9fclpAA3xQGQNQNugm7A1eorXIoU";
                strArr2[4] = "UIasnW6PCxNtbKnkiDP3Xk5iIAJr60Sz";
                int t = s * i10;
                int i12 = sArr3[i8] * u;
                sArr[i7] = (short) ((t + i12) / i2);
                i7 += i3;
                i9 += i3;
                i8 += i3;
            }
        }
    }

    private void A0D(short[] sArr, int i2, int i3) {
        this.A0B = A0G(this.A0B, this.A05, i3);
        System.arraycopy(sArr, this.A0G * i2, this.A0B, this.A05 * this.A0G, this.A0G * i3);
        this.A05 += i3;
    }

    private void A0E(short[] sArr, int i2, int i3) {
        int i4 = this.A0J / i3;
        int j = this.A0G * i3;
        int frameCount = this.A0G;
        int i5 = i2 * frameCount;
        for (int value = 0; value < i4; value++) {
            int i6 = 0;
            for (int samplesPerValue = 0; samplesPerValue < j; samplesPerValue++) {
                int frameCount2 = value * j;
                i6 += sArr[frameCount2 + i5 + samplesPerValue];
            }
            this.A0L[value] = (short) (i6 / j);
        }
    }

    private boolean A0F(int i2, int i3) {
        if (i2 == 0 || this.A08 == 0) {
            return false;
        }
        int i4 = i2 * 3;
        if (A0M[2].length() != 22) {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[1] = "3IzBgwzZAspesLCV3jjb7Dosm9irr8sO";
        strArr[4] = "b2WAxAr1tqExmwQ89kWoo3VIQSYrQQMT";
        if (i3 > i4 || i2 * 2 <= this.A07 * 3) {
            return false;
        }
        return true;
    }

    private short[] A0G(short[] sArr, int i2, int i3) {
        int length = sArr.length / this.A0G;
        if (i2 + i3 <= length) {
            return sArr;
        }
        int i4 = length * 3;
        String[] strArr = A0M;
        String str = strArr[1];
        String str2 = strArr[4];
        int iCharAt = str.charAt(27);
        int currentCapacityFrames = str2.charAt(27);
        if (iCharAt != currentCapacityFrames) {
            throw new RuntimeException();
        }
        A0M[2] = "8QrvwtFNh8hPD4XoRidnoD";
        int newCapacityFrames = (i4 / 2) + i3;
        int currentCapacityFrames2 = this.A0G;
        return Arrays.copyOf(sArr, currentCapacityFrames2 * newCapacityFrames);
    }

    public final int A0H() {
        return this.A05 * this.A0G * 2;
    }

    public final int A0I() {
        return this.A00 * this.A0G * 2;
    }

    public final void A0J() {
        this.A00 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0K() {
        int i2 = this.A00;
        float f = this.A0F / this.A0D;
        float r = this.A0E * this.A0D;
        int i3 = this.A05;
        float s = i2;
        int remainingFrameCount = this.A06;
        int i4 = i3 + ((int) ((((s / f) + remainingFrameCount) / r) + 0.5f));
        short[] sArr = this.A0A;
        int i5 = this.A00;
        int remainingFrameCount2 = this.A0J;
        this.A0A = A0G(sArr, i5, (remainingFrameCount2 * 2) + i2);
        int expectedOutputFrames = 0;
        while (true) {
            int remainingFrameCount3 = this.A0J;
            int i6 = remainingFrameCount3 * 2;
            int remainingFrameCount4 = this.A0G;
            if (expectedOutputFrames >= i6 * remainingFrameCount4) {
                break;
            }
            short[] sArr2 = this.A0A;
            int remainingFrameCount5 = this.A0G;
            sArr2[(remainingFrameCount5 * i2) + expectedOutputFrames] = 0;
            expectedOutputFrames++;
        }
        int i7 = this.A00;
        int remainingFrameCount6 = this.A0J;
        this.A00 = i7 + (remainingFrameCount6 * 2);
        A06();
        int remainingFrameCount7 = this.A05;
        if (remainingFrameCount7 > i4) {
            this.A05 = i4;
        }
        this.A00 = 0;
        this.A09 = 0;
        this.A06 = 0;
    }

    public final void A0L(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.A0G, this.A05);
        short[] sArr = this.A0B;
        int framesToRead = this.A0G;
        shortBuffer.put(sArr, 0, framesToRead * iMin);
        int framesToRead2 = this.A05;
        this.A05 = framesToRead2 - iMin;
        short[] sArr2 = this.A0B;
        int i2 = this.A0G * iMin;
        short[] sArr3 = this.A0B;
        int i3 = this.A05;
        int framesToRead3 = this.A0G;
        System.arraycopy(sArr2, i2, sArr3, 0, i3 * framesToRead3);
    }

    public final void A0M(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining() / this.A0G;
        int framesToWrite = this.A0G;
        int i2 = framesToWrite * iRemaining * 2;
        short[] sArr = this.A0A;
        int framesToWrite2 = this.A00;
        this.A0A = A0G(sArr, framesToWrite2, iRemaining);
        short[] sArr2 = this.A0A;
        int bytesToWrite = this.A00;
        int framesToWrite3 = this.A0G;
        int bytesToWrite2 = bytesToWrite * framesToWrite3;
        int framesToWrite4 = i2 / 2;
        shortBuffer.get(sArr2, bytesToWrite2, framesToWrite4);
        int framesToWrite5 = this.A00;
        this.A00 = framesToWrite5 + iRemaining;
        A06();
    }
}
