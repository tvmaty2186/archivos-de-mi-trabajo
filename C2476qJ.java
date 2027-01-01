package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2476qJ extends Writer {
    public static String[] A03 = {"m3VYVt1tyYlWEg8H2HS3pUr0VsrhpbIN", "rEdvzR", "IUQqTrakmjCy7RtoUebGZ8YLkwuKbv7t", "x1ufNW", "e7NtJ1", "AK7iWzpXctzvcUrQA38QQTSmPkrm2HP", "25DCnOqD1cr08G9nl6wTfczykol7NaSA", "0bM1VBntYb2o4FFsMu8yzxmwObMsLmHM"};
    public int A00;
    public char[] A01 = new char[1024];
    public final InterfaceC2475qI A02;

    public C2476qJ(InterfaceC2475qI interfaceC2475qI) {
        this.A02 = interfaceC2475qI;
    }

    private void A00() {
        this.A02.AIL(new String(this.A01, 0, this.A00));
        this.A00 = 0;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        flush();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        if (this.A00 > 0) {
            A00();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // java.io.Writer
    public final void write(char[] cArr, int i2, int i3) throws IOException {
        int i4 = i2;
        while (true) {
            int i5 = i2 + i3;
            String[] strArr = A03;
            String str = strArr[3];
            String str2 = strArr[1];
            int length = str.length();
            int i6 = str2.length();
            if (length != i6) {
                throw new RuntimeException();
            }
            A03[5] = "5m1TKypG4e5yu";
            if (i4 < i5) {
                if (cArr[i4] != '\n') {
                    int i7 = this.A00;
                    int i8 = this.A01.length;
                    if (i7 == i8) {
                        A00();
                    } else {
                        this.A01[this.A00] = cArr[i4];
                        int i9 = this.A00;
                        this.A00 = i9 + 1;
                    }
                } else {
                    A00();
                }
                i4++;
            } else {
                return;
            }
        }
    }
}
