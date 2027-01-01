package com.pgl.ssdk;

import com.pgl.ssdk.a1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
public class a2<T extends a1> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private a2(int i2) {
        this.a = i2;
    }

    public T a() {
        return this.b.poll();
    }

    public static a2 a(int i2) {
        return new a2(i2);
    }
}
