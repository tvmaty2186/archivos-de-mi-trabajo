package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.if, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Cif {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final InterfaceC2012ie A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private int A00(List<C1990iH> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).A00 != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(List<C1990iH> list) {
        while (true) {
            int iA00 = A00(list);
            if (iA00 == -1) {
                return;
            } else {
                A01(list, iA00, iA00 + 1);
            }
        }
    }

    public Cif(InterfaceC2012ie interfaceC2012ie) {
        this.A00 = interfaceC2012ie;
    }

    private void A01(List<C1990iH> list, int i2, int i3) {
        C1990iH c1990iH = list.get(i2);
        C1990iH c1990iH2 = list.get(i3);
        switch (c1990iH2.A00) {
            case 1:
                A02(list, i2, c1990iH, i3, c1990iH2);
                break;
            case 2:
                A03(list, i2, c1990iH, i3, c1990iH2);
                break;
            case 4:
                A04(list, i2, c1990iH, i3, c1990iH2);
                break;
        }
    }

    private void A02(List<C1990iH> list, int i2, C1990iH c1990iH, int i3, C1990iH c1990iH2) {
        int i4 = 0;
        int i5 = c1990iH.A01;
        int offset = c1990iH2.A02;
        if (i5 < offset) {
            i4 = 0 - 1;
        }
        int i6 = c1990iH.A02;
        int offset2 = c1990iH2.A02;
        if (i6 < offset2) {
            i4++;
        }
        int i7 = c1990iH2.A02;
        int offset3 = c1990iH.A02;
        if (i7 <= offset3) {
            int i8 = c1990iH.A02;
            int offset4 = c1990iH2.A01;
            c1990iH.A02 = i8 + offset4;
        }
        int i9 = c1990iH2.A02;
        int offset5 = c1990iH.A01;
        if (i9 <= offset5) {
            int i10 = c1990iH.A01;
            int offset6 = c1990iH2.A01;
            c1990iH.A01 = i10 + offset6;
        }
        int offset7 = c1990iH2.A02;
        c1990iH2.A02 = offset7 + i4;
        list.set(i2, c1990iH2);
        list.set(i3, c1990iH);
    }

    private final void A03(List<C1990iH> list, int i2, C1990iH c1990iH, int i3, C1990iH c1990iH2) {
        boolean z;
        C1990iH c1990iHADb = null;
        boolean z2 = false;
        if (c1990iH.A02 < c1990iH.A01) {
            z = false;
            if (c1990iH2.A02 == c1990iH.A02 && c1990iH2.A01 == c1990iH.A01 - c1990iH.A02) {
                z2 = true;
            }
        } else {
            z = true;
            if (c1990iH2.A02 == c1990iH.A01 + 1 && c1990iH2.A01 == c1990iH.A02 - c1990iH.A01) {
                z2 = true;
            }
        }
        if (c1990iH.A01 < c1990iH2.A02) {
            c1990iH2.A02--;
        } else if (c1990iH.A01 < c1990iH2.A02 + c1990iH2.A01) {
            c1990iH2.A01--;
            c1990iH.A00 = 2;
            c1990iH.A01 = 1;
            int remaining = c1990iH2.A01;
            if (A01[6].length() == 11) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
            strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
            if (remaining == 0) {
                list.remove(i3);
                this.A00.AIj(c1990iH2);
                return;
            }
            return;
        }
        if (c1990iH.A02 <= c1990iH2.A02) {
            c1990iH2.A02++;
        } else if (c1990iH.A02 < c1990iH2.A02 + c1990iH2.A01) {
            int remaining2 = (c1990iH2.A02 + c1990iH2.A01) - c1990iH.A02;
            c1990iHADb = this.A00.ADb(2, c1990iH.A02 + 1, remaining2, null);
            c1990iH2.A01 = c1990iH.A02 - c1990iH2.A02;
        }
        if (z2) {
            list.set(i2, c1990iH2);
            list.remove(i3);
            this.A00.AIj(c1990iH);
            return;
        }
        if (z) {
            if (c1990iHADb != null) {
                if (c1990iH.A02 > c1990iHADb.A02) {
                    c1990iH.A02 -= c1990iHADb.A01;
                }
                if (c1990iH.A01 > c1990iHADb.A02) {
                    c1990iH.A01 -= c1990iHADb.A01;
                }
            }
            if (c1990iH.A02 > c1990iH2.A02) {
                c1990iH.A02 -= c1990iH2.A01;
            }
            if (c1990iH.A01 > c1990iH2.A02) {
                c1990iH.A01 -= c1990iH2.A01;
            }
        } else {
            if (c1990iHADb != null) {
                if (c1990iH.A02 >= c1990iHADb.A02) {
                    c1990iH.A02 -= c1990iHADb.A01;
                }
                if (c1990iH.A01 >= c1990iHADb.A02) {
                    c1990iH.A01 -= c1990iHADb.A01;
                }
            }
            if (c1990iH.A02 >= c1990iH2.A02) {
                c1990iH.A02 -= c1990iH2.A01;
            }
            if (c1990iH.A01 >= c1990iH2.A02) {
                c1990iH.A01 -= c1990iH2.A01;
            }
        }
        list.set(i2, c1990iH2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c1990iH.A02 != c1990iH.A01) {
            list.set(i3, c1990iH);
        } else {
            list.remove(i3);
        }
        if (c1990iHADb != null) {
            list.add(i2, c1990iHADb);
        }
    }

    private final void A04(List<C1990iH> list, int i2, C1990iH c1990iH, int i3, C1990iH c1990iH2) {
        C1990iH c1990iHADb = null;
        C1990iH c1990iHADb2 = null;
        if (c1990iH.A01 < c1990iH2.A02) {
            c1990iH2.A02--;
        } else {
            int remaining = c1990iH.A01;
            if (remaining < c1990iH2.A02 + c1990iH2.A01) {
                c1990iH2.A01--;
                c1990iHADb = this.A00.ADb(4, c1990iH.A02, 1, c1990iH2.A03);
            }
        }
        if (c1990iH.A02 <= c1990iH2.A02) {
            c1990iH2.A02++;
        } else if (c1990iH.A02 < c1990iH2.A02 + c1990iH2.A01) {
            int i4 = (c1990iH2.A02 + c1990iH2.A01) - c1990iH.A02;
            c1990iHADb2 = this.A00.ADb(4, c1990iH.A02 + 1, i4, c1990iH2.A03);
            c1990iH2.A01 -= i4;
        }
        list.set(i3, c1990iH);
        if (c1990iH2.A01 > 0) {
            list.set(i2, c1990iH2);
        } else {
            list.remove(i2);
            this.A00.AIj(c1990iH2);
        }
        if (c1990iHADb != null) {
            list.add(i2, c1990iHADb);
        }
        if (c1990iHADb2 != null) {
            list.add(i2, c1990iHADb2);
        }
    }
}
