package j.d.e.k.b;

/* loaded from: classes.dex */
class c implements g {
    c() {
    }

    private int b(h hVar, StringBuilder sb, StringBuilder sb2, int i2) {
        int length = sb.length();
        sb.delete(length - i2, length);
        hVar.f--;
        int iC = c(hVar.c(), sb2);
        hVar.k();
        return iC;
    }

    private static String d(CharSequence charSequence, int i2) {
        int iCharAt = (charSequence.charAt(i2) * 1600) + (charSequence.charAt(i2 + 1) * '(') + charSequence.charAt(i2 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    static void g(h hVar, StringBuilder sb) {
        hVar.s(d(sb, 0));
        sb.delete(0, 3);
    }

    @Override // j.d.e.k.b.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char c = hVar.c();
            hVar.f++;
            int iC = c(c, sb);
            int iA = hVar.a() + ((sb.length() / 3) << 1);
            hVar.q(iA);
            int iA2 = hVar.g().a() - iA;
            if (!hVar.i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (iA2 < 2 || iA2 > 2)) {
                    iC = b(hVar, sb, sb2, iC);
                }
                while (sb.length() % 3 == 1) {
                    if (iC <= 3 && iA2 != 1) {
                        iC = b(hVar, sb, sb2, iC);
                    } else if (iC <= 3) {
                        break;
                    } else {
                        iC = b(hVar, sb, sb2, iC);
                    }
                }
            } else if (sb.length() % 3 == 0 && j.n(hVar.d(), hVar.f, e()) != e()) {
                hVar.o(0);
                break;
            }
        }
        f(hVar, sb);
    }

    int c(char c, StringBuilder sb) {
        int i2;
        int i3;
        char c2;
        if (c == ' ') {
            c2 = 3;
        } else {
            if (c >= '0' && c <= '9') {
                i3 = (c - '0') + 4;
            } else {
                if (c < 'A' || c > 'Z') {
                    if (c < ' ') {
                        sb.append((char) 0);
                    } else {
                        char c3 = '!';
                        if (c < '!' || c > '/') {
                            if (c >= ':' && c <= '@') {
                                sb.append((char) 1);
                                i2 = (c - ':') + 15;
                            } else if (c < '[' || c > '_') {
                                c3 = '`';
                                if (c < '`' || c > 127) {
                                    sb.append("\u0001\u001e");
                                    return c((char) (c - 128), sb) + 2;
                                }
                                sb.append((char) 2);
                            } else {
                                sb.append((char) 1);
                                i2 = (c - '[') + 22;
                            }
                            c = (char) i2;
                        } else {
                            sb.append((char) 1);
                        }
                        i2 = c - c3;
                        c = (char) i2;
                    }
                    sb.append(c);
                    return 2;
                }
                i3 = (c - 'A') + 14;
            }
            c2 = (char) i3;
        }
        sb.append(c2);
        return 1;
    }

    public int e() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(j.d.e.k.b.h r8, java.lang.StringBuilder r9) {
        /*
            r7 = this;
            int r0 = r9.length()
            r1 = 3
            int r0 = r0 / r1
            r2 = 1
            int r0 = r0 << r2
            int r3 = r9.length()
            int r3 = r3 % r1
            int r4 = r8.a()
            int r4 = r4 + r0
            r8.q(r4)
            j.d.e.k.b.k r0 = r8.g()
            int r0 = r0.a()
            int r0 = r0 - r4
            r4 = 0
            r5 = 254(0xfe, float:3.56E-43)
            r6 = 2
            if (r3 != r6) goto L3b
            r9.append(r4)
        L27:
            int r0 = r9.length()
            if (r0 < r1) goto L31
            g(r8, r9)
            goto L27
        L31:
            boolean r9 = r8.i()
            if (r9 == 0) goto L6d
        L37:
            r8.r(r5)
            goto L6d
        L3b:
            if (r0 != r2) goto L58
            if (r3 != r2) goto L58
        L3f:
            int r0 = r9.length()
            if (r0 < r1) goto L49
            g(r8, r9)
            goto L3f
        L49:
            boolean r9 = r8.i()
            if (r9 == 0) goto L52
            r8.r(r5)
        L52:
            int r9 = r8.f
            int r9 = r9 - r2
            r8.f = r9
            goto L6d
        L58:
            if (r3 != 0) goto L71
        L5a:
            int r2 = r9.length()
            if (r2 < r1) goto L64
            g(r8, r9)
            goto L5a
        L64:
            if (r0 > 0) goto L37
            boolean r9 = r8.i()
            if (r9 == 0) goto L6d
            goto L37
        L6d:
            r8.o(r4)
            return
        L71:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Unexpected case. Please report!"
            r8.<init>(r9)
            goto L7a
        L79:
            throw r8
        L7a:
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.e.k.b.c.f(j.d.e.k.b.h, java.lang.StringBuilder):void");
    }
}
