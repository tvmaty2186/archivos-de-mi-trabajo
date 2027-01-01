package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;

/* JADX INFO: loaded from: classes8.dex */
public class aa {
    private static volatile DisplayManager.DisplayListener a = null;
    private static volatile boolean b = false;
    private static String c = null;
    private static String d = null;
    private static String e = null;
    private static volatile boolean f = false;
    private static volatile boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static DisplayManager f2436h;

    public static class a implements DisplayManager.DisplayListener {
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i2) {
            aa.b(i2, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i2) {
            aa.b(i2, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i2) {
            aa.b(i2, 2);
        }
    }

    public static boolean a(Context context) {
        Display[] displays;
        if (b && (c != null || d != null || e != null)) {
            return true;
        }
        if (b && f) {
            return g;
        }
        if (context == null) {
            return false;
        }
        if (f2436h == null) {
            f2436h = (DisplayManager) context.getSystemService("display");
        }
        DisplayManager displayManager = f2436h;
        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
            for (Display display : displays) {
                if (display != null && display.getDisplayId() != 0) {
                    g = true;
                    break;
                }
            }
        }
        f = true;
        return g;
    }

    public static void b(Context context) {
        Handler handlerB;
        if (b) {
            return;
        }
        if (a == null) {
            a = new a();
        }
        if (f2436h == null) {
            f2436h = (DisplayManager) context.getSystemService("display");
        }
        if (f2436h == null || (handlerB = ar.b()) == null) {
            return;
        }
        try {
            f2436h.registerDisplayListener(a, handlerB);
            b = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i2, int i3) {
        if (i2 == 0) {
            return;
        }
        try {
            String strA = a(i2);
            if (i3 == 1) {
                if (strA.equals(c)) {
                    return;
                }
                c = strA;
            } else if (i3 == 2) {
                if (strA.equals(d)) {
                    return;
                }
                d = strA;
            } else {
                if (i3 != 3 || strA.equals(e)) {
                    return;
                }
                e = strA;
            }
        } catch (Throwable unused) {
        }
    }

    private static String a(Display display) {
        String name = display.getName();
        boolean z = false;
        Object objA = au.a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object objA2 = au.a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object objA3 = au.a(null, display.getClass(), "TYPE_VIRTUAL", null);
        if (objA != null && objA3 != null && ((Integer) objA).intValue() == ((Integer) objA3).intValue()) {
            z = true;
        }
        return String.format("%s#%s#%b", objA2, name, Boolean.valueOf(z));
    }

    private static String a(int i2) {
        Display display = f2436h.getDisplay(i2);
        return display != null ? a(display) : "pd";
    }
}
