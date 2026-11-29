package m;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: k, reason: collision with root package name */
    public static final b f2312k = new b(null);

    /* renamed from: l, reason: collision with root package name */
    private static final char[] f2313l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final int e;
    private final List<String> f;

    /* renamed from: g, reason: collision with root package name */
    private final List<String> f2314g;

    /* renamed from: h, reason: collision with root package name */
    private final String f2315h;

    /* renamed from: i, reason: collision with root package name */
    private final String f2316i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f2317j;

    public static final class a {

        /* renamed from: i, reason: collision with root package name */
        public static final C0278a f2318i = new C0278a(null);
        private String a;
        private String d;
        private final List<String> f;

        /* renamed from: g, reason: collision with root package name */
        private List<String> f2319g;

        /* renamed from: h, reason: collision with root package name */
        private String f2320h;
        private String b = "";
        private String c = "";
        private int e = -1;

        /* renamed from: m.v$a$a, reason: collision with other inner class name */
        public static final class C0278a {
            private C0278a() {
            }

            public /* synthetic */ C0278a(l.y.c.f fVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i2, int i3) throws NumberFormatException {
                try {
                    int i4 = Integer.parseInt(b.b(v.f2312k, str, i2, i3, "", false, false, false, false, null, 248, null));
                    boolean z = false;
                    if (1 <= i4 && i4 < 65536) {
                        z = true;
                    }
                    if (z) {
                        return i4;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i2, int i3) {
                while (i2 < i3) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '[') {
                        do {
                            i2++;
                            if (i2 < i3) {
                            }
                        } while (str.charAt(i2) != ']');
                    } else if (cCharAt == ':') {
                        return i2;
                    }
                    i2++;
                }
                return i3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i2, int i3) {
                if (i3 - i2 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i2);
                if ((l.y.c.i.g(cCharAt, 97) < 0 || l.y.c.i.g(cCharAt, 122) > 0) && (l.y.c.i.g(cCharAt, 65) < 0 || l.y.c.i.g(cCharAt, 90) > 0)) {
                    return -1;
                }
                int i4 = i2 + 1;
                while (i4 < i3) {
                    int i5 = i4 + 1;
                    char cCharAt2 = str.charAt(i4);
                    if (!(((((('a' <= cCharAt2 && cCharAt2 < '{') || ('A' <= cCharAt2 && cCharAt2 < '[')) || ('0' <= cCharAt2 && cCharAt2 < ':')) || cCharAt2 == '+') || cCharAt2 == '-') || cCharAt2 == '.')) {
                        if (cCharAt2 == ':') {
                            return i4;
                        }
                        return -1;
                    }
                    i4 = i5;
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i2, int i3) {
                int i4 = 0;
                while (i2 < i3) {
                    int i5 = i2 + 1;
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i4++;
                    i2 = i5;
                }
                return i4;
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        private final int d() {
            int i2 = this.e;
            if (i2 != -1) {
                return i2;
            }
            b bVar = v.f2312k;
            String str = this.a;
            l.y.c.i.c(str);
            return bVar.c(str);
        }

        private final boolean o(String str) {
            return l.y.c.i.a(str, ".") || l.d0.p.l(str, "%2e", true);
        }

        private final boolean p(String str) {
            return l.y.c.i.a(str, "..") || l.d0.p.l(str, "%2e.", true) || l.d0.p.l(str, ".%2e", true) || l.d0.p.l(str, "%2e%2e", true);
        }

        private final void s() {
            List<String> list = this.f;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f.isEmpty())) {
                this.f.add("");
            } else {
                List<String> list2 = this.f;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void u(String str, int i2, int i3, boolean z, boolean z2) {
            String strB = b.b(v.f2312k, str, i2, i3, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (o(strB)) {
                return;
            }
            if (p(strB)) {
                s();
                return;
            }
            List<String> list = this.f;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f;
                list2.set(list2.size() - 1, strB);
            } else {
                this.f.add(strB);
            }
            if (z) {
                this.f.add("");
            }
        }

        private final void x(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f.clear();
                this.f.add("");
                i2++;
            } else {
                List<String> list = this.f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i4 = i2;
                while (i4 < i3) {
                    i2 = m.h0.d.n(str, "/\\", i4, i3);
                    boolean z = i2 < i3;
                    u(str, i4, i2, z, true);
                    if (z) {
                        i4 = i2 + 1;
                    }
                }
                return;
            }
        }

        public final void A(String str) {
            l.y.c.i.e(str, "<set-?>");
            this.c = str;
        }

        public final void B(List<String> list) {
            this.f2319g = list;
        }

        public final void C(String str) {
            l.y.c.i.e(str, "<set-?>");
            this.b = str;
        }

        public final void D(String str) {
            this.d = str;
        }

        public final void E(int i2) {
            this.e = i2;
        }

        public final void F(String str) {
            this.a = str;
        }

        public final a G(String str) {
            l.y.c.i.e(str, "username");
            C(b.b(v.f2312k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final a a(String str, String str2) {
            l.y.c.i.e(str, "encodedName");
            if (i() == null) {
                B(new ArrayList());
            }
            List<String> listI = i();
            l.y.c.i.c(listI);
            b bVar = v.f2312k;
            listI.add(b.b(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> listI2 = i();
            l.y.c.i.c(listI2);
            listI2.add(str2 == null ? null : b.b(bVar, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            return this;
        }

        public final a b(String str, String str2) {
            l.y.c.i.e(str, "name");
            if (i() == null) {
                B(new ArrayList());
            }
            List<String> listI = i();
            l.y.c.i.c(listI);
            b bVar = v.f2312k;
            listI.add(b.b(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> listI2 = i();
            l.y.c.i.c(listI2);
            listI2.add(str2 == null ? null : b.b(bVar, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            return this;
        }

        public final v c() {
            ArrayList arrayList;
            String str = this.a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = v.f2312k;
            String strG = b.g(bVar, this.b, 0, 0, false, 7, null);
            String strG2 = b.g(bVar, this.c, 0, 0, false, 7, null);
            String str2 = this.d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iD = d();
            List<String> list = this.f;
            ArrayList arrayList2 = new ArrayList(l.t.n.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.g(v.f2312k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f2319g;
            if (list2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(l.t.n.o(list2, 10));
                for (String str3 : list2) {
                    arrayList.add(str3 == null ? null : b.g(v.f2312k, str3, 0, 0, true, 3, null));
                }
            }
            String str4 = this.f2320h;
            return new v(str, strG, strG2, str2, iD, arrayList2, arrayList, str4 == null ? null : b.g(v.f2312k, str4, 0, 0, false, 7, null), toString());
        }

        public final a e(String str) {
            List<String> listI = null;
            if (str != null) {
                b bVar = v.f2312k;
                String strB = b.b(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (strB != null) {
                    listI = bVar.i(strB);
                }
            }
            B(listI);
            return this;
        }

        public final String f() {
            return this.f2320h;
        }

        public final String g() {
            return this.c;
        }

        public final List<String> h() {
            return this.f;
        }

        public final List<String> i() {
            return this.f2319g;
        }

        public final String j() {
            return this.b;
        }

        public final String k() {
            return this.d;
        }

        public final int l() {
            return this.e;
        }

        public final String m() {
            return this.a;
        }

        public final a n(String str) {
            l.y.c.i.e(str, "host");
            String strE = m.h0.c.e(b.g(v.f2312k, str, 0, 0, false, 7, null));
            if (strE == null) {
                throw new IllegalArgumentException(l.y.c.i.k("unexpected host: ", str));
            }
            D(strE);
            return this;
        }

        public final a q(v vVar, String str) throws NumberFormatException {
            int iN;
            int i2;
            int i3;
            String str2;
            int i4;
            String str3;
            int i5;
            boolean z;
            String strK = str;
            l.y.c.i.e(strK, "input");
            int iX = m.h0.d.x(strK, 0, 0, 3, null);
            int iZ = m.h0.d.z(strK, iX, 0, 2, null);
            C0278a c0278a = f2318i;
            int iG = c0278a.g(strK, iX, iZ);
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            char c = 65535;
            if (iG != -1) {
                if (l.d0.p.u(strK, "https:", iX, true)) {
                    this.a = "https";
                    iX += 6;
                } else {
                    if (!l.d0.p.u(strK, "http:", iX, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = strK.substring(0, iG);
                        l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.a = "http";
                    iX += 5;
                }
            } else {
                if (vVar == null) {
                    if (str.length() > 6) {
                        strK = l.y.c.i.k(l.d0.s.v0(strK, 6), "...");
                    }
                    throw new IllegalArgumentException(l.y.c.i.k("Expected URL scheme 'http' or 'https' but no scheme was found for ", strK));
                }
                this.a = vVar.u();
            }
            int iH = c0278a.h(strK, iX, iZ);
            char c2 = '?';
            char c3 = '#';
            if (iH >= 2 || vVar == null || !l.y.c.i.a(vVar.u(), this.a)) {
                int i6 = iX + iH;
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    iN = m.h0.d.n(strK, "@/\\?#", i6, iZ);
                    char cCharAt = iN != iZ ? strK.charAt(iN) : (char) 65535;
                    if (cCharAt == c || cCharAt == c3 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c2) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z2) {
                            i4 = iZ;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.c);
                            sb2.append("%40");
                            str3 = str4;
                            i5 = iN;
                            sb2.append(b.b(v.f2312k, str, i6, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.c = sb2.toString();
                        } else {
                            int iM = m.h0.d.m(strK, ':', i6, iN);
                            b bVar = v.f2312k;
                            i4 = iZ;
                            String str5 = str4;
                            String strB = b.b(bVar, str, i6, iM, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z3) {
                                strB = this.b + "%40" + strB;
                            }
                            this.b = strB;
                            if (iM != iN) {
                                this.c = b.b(bVar, str, iM + 1, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z = true;
                            } else {
                                z = z2;
                            }
                            z2 = z;
                            str3 = str5;
                            z3 = true;
                            i5 = iN;
                        }
                        i6 = i5 + 1;
                        str4 = str3;
                        iZ = i4;
                        c3 = '#';
                        c2 = '?';
                        c = 65535;
                    }
                }
                String str6 = str4;
                i2 = iZ;
                C0278a c0278a2 = f2318i;
                int iF = c0278a2.f(strK, i6, iN);
                int i7 = iF + 1;
                if (i7 < iN) {
                    i3 = i6;
                    this.d = m.h0.c.e(b.g(v.f2312k, str, i6, iF, false, 4, null));
                    int iE = c0278a2.e(strK, i7, iN);
                    this.e = iE;
                    if (!(iE != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = strK.substring(i7, iN);
                        l.y.c.i.d(strSubstring2, str6);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i3 = i6;
                    str2 = str6;
                    b bVar2 = v.f2312k;
                    this.d = m.h0.c.e(b.g(bVar2, str, i3, iF, false, 4, null));
                    String str7 = this.a;
                    l.y.c.i.c(str7);
                    this.e = bVar2.c(str7);
                }
                if (!(this.d != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = strK.substring(i3, iF);
                    l.y.c.i.d(strSubstring3, str2);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iX = iN;
            } else {
                this.b = vVar.g();
                this.c = vVar.c();
                this.d = vVar.i();
                this.e = vVar.n();
                this.f.clear();
                this.f.addAll(vVar.e());
                if (iX == iZ || strK.charAt(iX) == '#') {
                    e(vVar.f());
                }
                i2 = iZ;
            }
            int i8 = i2;
            int iN2 = m.h0.d.n(strK, "?#", iX, i8);
            x(strK, iX, iN2);
            if (iN2 < i8 && strK.charAt(iN2) == '?') {
                int iM2 = m.h0.d.m(strK, '#', iN2, i8);
                b bVar3 = v.f2312k;
                this.f2319g = bVar3.i(b.b(bVar3, str, iN2 + 1, iM2, " \"'<>#", true, false, true, false, null, 208, null));
                iN2 = iM2;
            }
            if (iN2 < i8 && strK.charAt(iN2) == '#') {
                this.f2320h = b.b(v.f2312k, str, iN2 + 1, i8, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a r(String str) {
            l.y.c.i.e(str, "password");
            A(b.b(v.f2312k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final a t(int i2) {
            boolean z = false;
            if (1 <= i2 && i2 < 65536) {
                z = true;
            }
            if (!z) {
                throw new IllegalArgumentException(l.y.c.i.k("unexpected port: ", Integer.valueOf(i2)).toString());
            }
            E(i2);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.m()
                if (r1 == 0) goto L15
                java.lang.String r1 = r6.m()
                r0.append(r1)
                java.lang.String r1 = "://"
                goto L17
            L15:
                java.lang.String r1 = "//"
            L17:
                r0.append(r1)
                java.lang.String r1 = r6.j()
                int r1 = r1.length()
                r2 = 1
                r3 = 0
                if (r1 <= 0) goto L28
                r1 = 1
                goto L29
            L28:
                r1 = 0
            L29:
                r4 = 58
                if (r1 != 0) goto L3c
                java.lang.String r1 = r6.g()
                int r1 = r1.length()
                if (r1 <= 0) goto L39
                r1 = 1
                goto L3a
            L39:
                r1 = 0
            L3a:
                if (r1 == 0) goto L60
            L3c:
                java.lang.String r1 = r6.j()
                r0.append(r1)
                java.lang.String r1 = r6.g()
                int r1 = r1.length()
                if (r1 <= 0) goto L4e
                goto L4f
            L4e:
                r2 = 0
            L4f:
                if (r2 == 0) goto L5b
                r0.append(r4)
                java.lang.String r1 = r6.g()
                r0.append(r1)
            L5b:
                r1 = 64
                r0.append(r1)
            L60:
                java.lang.String r1 = r6.k()
                if (r1 == 0) goto L8e
                java.lang.String r1 = r6.k()
                l.y.c.i.c(r1)
                r2 = 2
                r5 = 0
                boolean r1 = l.d0.g.B(r1, r4, r3, r2, r5)
                if (r1 == 0) goto L87
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.k()
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L8e
            L87:
                java.lang.String r1 = r6.k()
                r0.append(r1)
            L8e:
                int r1 = r6.l()
                r2 = -1
                if (r1 != r2) goto L9b
                java.lang.String r1 = r6.m()
                if (r1 == 0) goto Lba
            L9b:
                int r1 = r6.d()
                java.lang.String r2 = r6.m()
                if (r2 == 0) goto Lb4
                m.v$b r2 = m.v.f2312k
                java.lang.String r3 = r6.m()
                l.y.c.i.c(r3)
                int r2 = r2.c(r3)
                if (r1 == r2) goto Lba
            Lb4:
                r0.append(r4)
                r0.append(r1)
            Lba:
                m.v$b r1 = m.v.f2312k
                java.util.List r2 = r6.h()
                r1.h(r2, r0)
                java.util.List r2 = r6.i()
                if (r2 == 0) goto Ld8
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r6.i()
                l.y.c.i.c(r2)
                r1.j(r2, r0)
            Ld8:
                java.lang.String r1 = r6.f()
                if (r1 == 0) goto Lea
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f()
                r0.append(r1)
            Lea:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                l.y.c.i.d(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: m.v.a.toString():java.lang.String");
        }

        public final a v(String str) {
            List<String> listI = null;
            if (str != null) {
                b bVar = v.f2312k;
                String strB = b.b(bVar, str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null);
                if (strB != null) {
                    listI = bVar.i(strB);
                }
            }
            B(listI);
            return this;
        }

        public final a w() {
            String strK = k();
            D(strK == null ? null : new l.d0.f("[\"<>^`{|}]").b(strK, ""));
            int size = h().size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                h().set(i3, b.b(v.f2312k, h().get(i3), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> listI = i();
            if (listI != null) {
                int size2 = listI.size();
                while (i2 < size2) {
                    int i4 = i2 + 1;
                    String str = listI.get(i2);
                    listI.set(i2, str == null ? null : b.b(v.f2312k, str, 0, 0, "\\^`{|}", true, true, true, false, null, j.d.a.e.a.a.i.g.STATUS_WAITING_FOR_NETWORK, null));
                    i2 = i4;
                }
            }
            String strF = f();
            z(strF != null ? b.b(v.f2312k, strF, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null);
            return this;
        }

        public final a y(String str) {
            l.y.c.i.e(str, "scheme");
            String str2 = "http";
            if (!l.d0.p.l(str, "http", true)) {
                str2 = "https";
                if (!l.d0.p.l(str, "https", true)) {
                    throw new IllegalArgumentException(l.y.c.i.k("unexpected scheme: ", str));
                }
            }
            F(str2);
            return this;
        }

        public final void z(String str) {
            this.f2320h = str;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(l.y.c.f fVar) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i4, Object obj) {
            return bVar.a(str, (i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? str.length() : i3, str2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2, (i4 & 32) != 0 ? false : z3, (i4 & 64) != 0 ? false : z4, (i4 & 128) != 0 ? null : charset);
        }

        private final boolean e(String str, int i2, int i3) {
            int i4 = i2 + 2;
            return i4 < i3 && str.charAt(i2) == '%' && m.h0.d.G(str.charAt(i2 + 1)) != -1 && m.h0.d.G(str.charAt(i4)) != -1;
        }

        public static /* synthetic */ String g(b bVar, String str, int i2, int i3, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = 0;
            }
            if ((i4 & 2) != 0) {
                i3 = str.length();
            }
            if ((i4 & 4) != 0) {
                z = false;
            }
            return bVar.f(str, i2, i3, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0090 A[LOOP:1: B:49:0x008a->B:51:0x0090, LOOP_END] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void k(n.b r15, java.lang.String r16, int r17, int r18, java.lang.String r19, boolean r20, boolean r21, boolean r22, boolean r23, java.nio.charset.Charset r24) {
            /*
                r14 = this;
                r0 = r15
                r1 = r16
                r2 = r18
                r3 = r24
                r4 = 0
                r5 = r17
                r6 = r4
            Lb:
                if (r5 >= r2) goto Lb9
                int r7 = r1.codePointAt(r5)
                if (r20 == 0) goto L28
                r8 = 9
                if (r7 == r8) goto L23
                r8 = 10
                if (r7 == r8) goto L23
                r8 = 12
                if (r7 == r8) goto L23
                r8 = 13
                if (r7 != r8) goto L28
            L23:
                r8 = r14
                r12 = r19
                goto Lb2
            L28:
                r8 = 43
                if (r7 != r8) goto L39
                if (r22 == 0) goto L39
                if (r20 == 0) goto L33
                java.lang.String r8 = "+"
                goto L35
            L33:
                java.lang.String r8 = "%2B"
            L35:
                r15.I0(r8)
                goto L23
            L39:
                r8 = 32
                r9 = 37
                if (r7 < r8) goto L69
                r8 = 127(0x7f, float:1.78E-43)
                if (r7 == r8) goto L69
                r8 = 128(0x80, float:1.794E-43)
                if (r7 < r8) goto L49
                if (r23 == 0) goto L69
            L49:
                char r8 = (char) r7
                r10 = 0
                r11 = 2
                r12 = r19
                boolean r8 = l.d0.g.B(r12, r8, r10, r11, r4)
                if (r8 != 0) goto L67
                if (r7 != r9) goto L62
                if (r20 == 0) goto L67
                if (r21 == 0) goto L62
                r8 = r14
                boolean r10 = r14.e(r1, r5, r2)
                if (r10 != 0) goto L63
                goto L6c
            L62:
                r8 = r14
            L63:
                r15.K0(r7)
                goto Lb2
            L67:
                r8 = r14
                goto L6c
            L69:
                r8 = r14
                r12 = r19
            L6c:
                if (r6 != 0) goto L73
                n.b r6 = new n.b
                r6.<init>()
            L73:
                if (r3 == 0) goto L87
                java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
                boolean r10 = l.y.c.i.a(r3, r10)
                if (r10 == 0) goto L7e
                goto L87
            L7e:
                int r10 = java.lang.Character.charCount(r7)
                int r10 = r10 + r5
                r6.H0(r1, r5, r10, r3)
                goto L8a
            L87:
                r6.K0(r7)
            L8a:
                boolean r10 = r6.z()
                if (r10 != 0) goto Lb2
                byte r10 = r6.readByte()
                r10 = r10 & 255(0xff, float:3.57E-43)
                r15.z0(r9)
                char[] r11 = m.v.a()
                int r13 = r10 >> 4
                r13 = r13 & 15
                char r11 = r11[r13]
                r15.z0(r11)
                char[] r11 = m.v.a()
                r10 = r10 & 15
                char r10 = r11[r10]
                r15.z0(r10)
                goto L8a
            Lb2:
                int r7 = java.lang.Character.charCount(r7)
                int r5 = r5 + r7
                goto Lb
            Lb9:
                r8 = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: m.v.b.k(n.b, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):void");
        }

        private final void l(n.b bVar, String str, int i2, int i3, boolean z) {
            int i4;
            while (i2 < i3) {
                int iCodePointAt = str.codePointAt(i2);
                if (iCodePointAt == 37 && (i4 = i2 + 2) < i3) {
                    int iG = m.h0.d.G(str.charAt(i2 + 1));
                    int iG2 = m.h0.d.G(str.charAt(i4));
                    if (iG == -1 || iG2 == -1) {
                        bVar.K0(iCodePointAt);
                        i2 += Character.charCount(iCodePointAt);
                    } else {
                        bVar.z0((iG << 4) + iG2);
                        i2 = Character.charCount(iCodePointAt) + i4;
                    }
                } else if (iCodePointAt == 43 && z) {
                    bVar.z0(32);
                    i2++;
                } else {
                    bVar.K0(iCodePointAt);
                    i2 += Character.charCount(iCodePointAt);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String a(java.lang.String r14, int r15, int r16, java.lang.String r17, boolean r18, boolean r19, boolean r20, boolean r21, java.nio.charset.Charset r22) {
            /*
                r13 = this;
                r2 = r14
                r4 = r16
                r5 = r17
                java.lang.String r0 = "<this>"
                l.y.c.i.e(r14, r0)
                java.lang.String r0 = "encodeSet"
                l.y.c.i.e(r5, r0)
                r3 = r15
            L10:
                if (r3 >= r4) goto L6f
                int r0 = r14.codePointAt(r3)
                r1 = 32
                if (r0 < r1) goto L4c
                r1 = 127(0x7f, float:1.78E-43)
                if (r0 == r1) goto L4c
                r1 = 128(0x80, float:1.794E-43)
                if (r0 < r1) goto L24
                if (r21 == 0) goto L4c
            L24:
                char r1 = (char) r0
                r6 = 0
                r7 = 2
                r8 = 0
                boolean r1 = l.d0.g.B(r5, r1, r6, r7, r8)
                if (r1 != 0) goto L4c
                r1 = 37
                if (r0 != r1) goto L3e
                if (r18 == 0) goto L4c
                if (r19 == 0) goto L3e
                r11 = r13
                boolean r1 = r13.e(r14, r3, r4)
                if (r1 == 0) goto L4d
                goto L3f
            L3e:
                r11 = r13
            L3f:
                r1 = 43
                if (r0 != r1) goto L46
                if (r20 == 0) goto L46
                goto L4d
            L46:
                int r0 = java.lang.Character.charCount(r0)
                int r3 = r3 + r0
                goto L10
            L4c:
                r11 = r13
            L4d:
                n.b r12 = new n.b
                r12.<init>()
                r0 = r15
                r12.J0(r14, r15, r3)
                r0 = r13
                r1 = r12
                r2 = r14
                r4 = r16
                r5 = r17
                r6 = r18
                r7 = r19
                r8 = r20
                r9 = r21
                r10 = r22
                r0.k(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                java.lang.String r0 = r12.o0()
                return r0
            L6f:
                r11 = r13
                r0 = r15
                java.lang.String r0 = r14.substring(r15, r16)
                java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
                l.y.c.i.d(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: m.v.b.a(java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):java.lang.String");
        }

        public final int c(String str) {
            l.y.c.i.e(str, "scheme");
            if (l.y.c.i.a(str, "http")) {
                return 80;
            }
            return l.y.c.i.a(str, "https") ? 443 : -1;
        }

        public final v d(String str) throws NumberFormatException {
            l.y.c.i.e(str, "<this>");
            a aVar = new a();
            aVar.q(null, str);
            return aVar.c();
        }

        public final String f(String str, int i2, int i3, boolean z) {
            l.y.c.i.e(str, "<this>");
            int i4 = i2;
            while (i4 < i3) {
                int i5 = i4 + 1;
                char cCharAt = str.charAt(i4);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    n.b bVar = new n.b();
                    bVar.J0(str, i2, i4);
                    l(bVar, str, i4, i3, z);
                    return bVar.o0();
                }
                i4 = i5;
            }
            String strSubstring = str.substring(i2, i3);
            l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void h(List<String> list, StringBuilder sb) {
            l.y.c.i.e(list, "<this>");
            l.y.c.i.e(sb, "out");
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append('/');
                sb.append(list.get(i2));
            }
        }

        public final List<String> i(String str) {
            String strSubstring;
            l.y.c.i.e(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 <= str.length()) {
                int iM = l.d0.q.M(str, '&', i2, false, 4, null);
                if (iM == -1) {
                    iM = str.length();
                }
                int i3 = iM;
                int iM2 = l.d0.q.M(str, '=', i2, false, 4, null);
                if (iM2 == -1 || iM2 > i3) {
                    String strSubstring2 = str.substring(i2, i3);
                    l.y.c.i.d(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    strSubstring = null;
                } else {
                    String strSubstring3 = str.substring(i2, iM2);
                    l.y.c.i.d(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                    strSubstring = str.substring(iM2 + 1, i3);
                    l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(strSubstring);
                i2 = i3 + 1;
            }
            return arrayList;
        }

        public final void j(List<String> list, StringBuilder sb) {
            l.y.c.i.e(list, "<this>");
            l.y.c.i.e(sb, "out");
            l.a0.d dVarH = l.a0.i.h(l.a0.i.i(0, list.size()), 2);
            int iB = dVarH.b();
            int iC = dVarH.c();
            int iD = dVarH.d();
            if ((iD <= 0 || iB > iC) && (iD >= 0 || iC > iB)) {
                return;
            }
            while (true) {
                int i2 = iB + iD;
                String str = list.get(iB);
                String str2 = list.get(iB + 1);
                if (iB > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (iB == iC) {
                    return;
                } else {
                    iB = i2;
                }
            }
        }
    }

    public v(String str, String str2, String str3, String str4, int i2, List<String> list, List<String> list2, String str5, String str6) {
        l.y.c.i.e(str, "scheme");
        l.y.c.i.e(str2, "username");
        l.y.c.i.e(str3, "password");
        l.y.c.i.e(str4, "host");
        l.y.c.i.e(list, "pathSegments");
        l.y.c.i.e(str6, "url");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i2;
        this.f = list;
        this.f2314g = list2;
        this.f2315h = str5;
        this.f2316i = str6;
        this.f2317j = l.y.c.i.a(str, "https");
    }

    public static final v h(String str) {
        return f2312k.d(str);
    }

    public final String b() {
        if (this.f2315h == null) {
            return null;
        }
        String strSubstring = this.f2316i.substring(l.d0.q.M(this.f2316i, '#', 0, false, 6, null) + 1);
        l.y.c.i.d(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.c.length() == 0) {
            return "";
        }
        String strSubstring = this.f2316i.substring(l.d0.q.M(this.f2316i, ':', this.a.length() + 3, false, 4, null) + 1, l.d0.q.M(this.f2316i, '@', 0, false, 6, null));
        l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iM = l.d0.q.M(this.f2316i, '/', this.a.length() + 3, false, 4, null);
        String str = this.f2316i;
        String strSubstring = this.f2316i.substring(iM, m.h0.d.n(str, "?#", iM, str.length()));
        l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List<String> e() {
        int iM = l.d0.q.M(this.f2316i, '/', this.a.length() + 3, false, 4, null);
        String str = this.f2316i;
        int iN = m.h0.d.n(str, "?#", iM, str.length());
        ArrayList arrayList = new ArrayList();
        while (iM < iN) {
            int i2 = iM + 1;
            int iM2 = m.h0.d.m(this.f2316i, '/', i2, iN);
            String strSubstring = this.f2316i.substring(i2, iM2);
            l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iM = iM2;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v) && l.y.c.i.a(((v) obj).f2316i, this.f2316i);
    }

    public final String f() {
        if (this.f2314g == null) {
            return null;
        }
        int iM = l.d0.q.M(this.f2316i, '?', 0, false, 6, null) + 1;
        String str = this.f2316i;
        String strSubstring = this.f2316i.substring(iM, m.h0.d.m(str, '#', iM, str.length()));
        l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.f2316i;
        String strSubstring = this.f2316i.substring(length, m.h0.d.n(str, ":@", length, str.length()));
        l.y.c.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public int hashCode() {
        return this.f2316i.hashCode();
    }

    public final String i() {
        return this.d;
    }

    public final boolean j() {
        return this.f2317j;
    }

    public final a k() {
        a aVar = new a();
        aVar.F(this.a);
        aVar.C(g());
        aVar.A(c());
        aVar.D(this.d);
        aVar.E(this.e != f2312k.c(this.a) ? this.e : -1);
        aVar.h().clear();
        aVar.h().addAll(e());
        aVar.e(f());
        aVar.z(b());
        return aVar;
    }

    public final a l(String str) {
        l.y.c.i.e(str, "link");
        try {
            a aVar = new a();
            aVar.q(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List<String> m() {
        return this.f;
    }

    public final int n() {
        return this.e;
    }

    public final String o() {
        if (this.f2314g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f2312k.j(this.f2314g, sb);
        return sb.toString();
    }

    public final String p(int i2) {
        List<String> list = this.f2314g;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(i2 * 2);
        l.y.c.i.c(str);
        return str;
    }

    public final String q(int i2) {
        List<String> list = this.f2314g;
        if (list != null) {
            return list.get((i2 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int r() {
        List<String> list = this.f2314g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public final String s() {
        a aVarL = l("/...");
        l.y.c.i.c(aVarL);
        aVarL.G("");
        aVarL.r("");
        return aVarL.c().toString();
    }

    public final v t(String str) {
        l.y.c.i.e(str, "link");
        a aVarL = l(str);
        if (aVarL == null) {
            return null;
        }
        return aVarL.c();
    }

    public String toString() {
        return this.f2316i;
    }

    public final String u() {
        return this.a;
    }

    public final URI v() {
        a aVarK = k();
        aVarK.w();
        String string = aVarK.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new l.d0.f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").b(string, ""));
                l.y.c.i.d(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final URL w() {
        try {
            return new URL(this.f2316i);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
