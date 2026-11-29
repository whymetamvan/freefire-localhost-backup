package l.d0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p extends o {
    public static String h(char[] cArr) {
        l.y.c.i.e(cArr, "<this>");
        return new String(cArr);
    }

    public static String i(char[] cArr, int i2, int i3) {
        l.y.c.i.e(cArr, "<this>");
        l.t.b.a.a(i2, i3, cArr.length);
        return new String(cArr, i2, i3 - i2);
    }

    public static final boolean j(String str, String str2, boolean z) {
        l.y.c.i.e(str, "<this>");
        l.y.c.i.e(str2, "suffix");
        return !z ? str.endsWith(str2) : n(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean k(String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return j(str, str2, z);
    }

    public static boolean l(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m(java.lang.CharSequence r4) {
        /*
            java.lang.String r0 = "<this>"
            l.y.c.i.e(r4, r0)
            int r0 = r4.length()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3e
            l.a0.f r0 = l.d0.q.G(r4)
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L20
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L20
        L1e:
            r4 = 1
            goto L3c
        L20:
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L1e
            r3 = r0
            l.t.z r3 = (l.t.z) r3
            int r3 = r3.a()
            char r3 = r4.charAt(r3)
            boolean r3 = l.d0.b.c(r3)
            if (r3 != 0) goto L24
            r4 = 0
        L3c:
            if (r4 == 0) goto L3f
        L3e:
            r1 = 1
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l.d0.p.m(java.lang.CharSequence):boolean");
    }

    public static final boolean n(String str, int i2, String str2, int i3, int i4, boolean z) {
        l.y.c.i.e(str, "<this>");
        l.y.c.i.e(str2, "other");
        return !z ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z, i2, str2, i3, i4);
    }

    public static String p(CharSequence charSequence, int i2) {
        l.y.c.i.e(charSequence, "<this>");
        int i3 = 1;
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i2 + '.').toString());
        }
        if (i2 == 0) {
            return "";
        }
        if (i2 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                cArr[i4] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i2);
        if (1 <= i2) {
            while (true) {
                sb.append(charSequence);
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        String string = sb.toString();
        l.y.c.i.d(string, "{\n                    va…tring()\n                }");
        return string;
    }

    public static final String q(String str, char c, char c2, boolean z) {
        String string;
        String str2;
        l.y.c.i.e(str, "<this>");
        if (z) {
            StringBuilder sb = new StringBuilder(str.length());
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (c.e(cCharAt, c, z)) {
                    cCharAt = c2;
                }
                sb.append(cCharAt);
            }
            string = sb.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        } else {
            string = str.replace(c, c2);
            str2 = "this as java.lang.String…replace(oldChar, newChar)";
        }
        l.y.c.i.d(string, str2);
        return string;
    }

    public static final String r(String str, String str2, String str3, boolean z) {
        l.y.c.i.e(str, "<this>");
        l.y.c.i.e(str2, "oldValue");
        l.y.c.i.e(str3, "newValue");
        int i2 = 0;
        int iJ = q.J(str, str2, 0, z);
        if (iJ < 0) {
            return str;
        }
        int length = str2.length();
        int iB = l.a0.i.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i2, iJ);
            sb.append(str3);
            i2 = iJ + length;
            if (iJ >= str.length()) {
                break;
            }
            iJ = q.J(str, str2, iJ + iB, z);
        } while (iJ > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        l.y.c.i.d(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String s(String str, char c, char c2, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return q(str, c, c2, z);
    }

    public static /* synthetic */ String t(String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return r(str, str2, str3, z);
    }

    public static boolean u(String str, String str2, int i2, boolean z) {
        l.y.c.i.e(str, "<this>");
        l.y.c.i.e(str2, "prefix");
        return !z ? str.startsWith(str2, i2) : n(str, i2, str2, 0, str2.length(), z);
    }

    public static boolean v(String str, String str2, boolean z) {
        l.y.c.i.e(str, "<this>");
        l.y.c.i.e(str2, "prefix");
        return !z ? str.startsWith(str2) : n(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean w(String str, String str2, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return u(str, str2, i2, z);
    }

    public static /* synthetic */ boolean x(String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return v(str, str2, z);
    }
}
