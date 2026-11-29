package j.d.d.b0;

import j.d.d.z.f;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a implements Closeable {
    private final Reader a;
    private boolean b = false;
    private final char[] c = new char[1024];
    private int d = 0;
    private int e = 0;
    private int f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f2030g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f2031h = 0;

    /* renamed from: i, reason: collision with root package name */
    private long f2032i;

    /* renamed from: j, reason: collision with root package name */
    private int f2033j;

    /* renamed from: k, reason: collision with root package name */
    private String f2034k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f2035l;

    /* renamed from: m, reason: collision with root package name */
    private int f2036m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f2037n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f2038o;

    /* renamed from: j.d.d.b0.a$a, reason: collision with other inner class name */
    class C0237a extends f {
        C0237a() {
        }

        @Override // j.d.d.z.f
        public void a(a aVar) throws IOException {
            int i2;
            if (aVar instanceof j.d.d.z.n.f) {
                ((j.d.d.z.n.f) aVar).D0();
                return;
            }
            int iL = aVar.f2031h;
            if (iL == 0) {
                iL = aVar.l();
            }
            if (iL == 13) {
                i2 = 9;
            } else if (iL == 12) {
                i2 = 8;
            } else {
                if (iL != 14) {
                    throw new IllegalStateException("Expected a name but was " + aVar.n0() + aVar.c0());
                }
                i2 = 10;
            }
            aVar.f2031h = i2;
        }
    }

    static {
        f.a = new C0237a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f2035l = iArr;
        this.f2036m = 0;
        this.f2036m = 0 + 1;
        iArr[0] = 6;
        this.f2037n = new String[32];
        this.f2038o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.a = reader;
    }

    private boolean O(int i2) throws IOException {
        int i3;
        int i4;
        char[] cArr = this.c;
        int i5 = this.f2030g;
        int i6 = this.d;
        this.f2030g = i5 - i6;
        int i7 = this.e;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.e = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.a;
            int i9 = this.e;
            int i10 = reader.read(cArr, i9, cArr.length - i9);
            if (i10 == -1) {
                return false;
            }
            i3 = this.e + i10;
            this.e = i3;
            if (this.f == 0 && (i4 = this.f2030g) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.d++;
                this.f2030g = i4 + 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    private String T(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i2 = 0;
        while (true) {
            int i3 = this.f2036m;
            if (i2 >= i3) {
                return sb.toString();
            }
            int i4 = this.f2035l[i2];
            if (i4 == 1 || i4 == 2) {
                int i5 = this.f2038o[i2];
                if (z && i5 > 0 && i2 == i3 - 1) {
                    i5--;
                }
                sb.append('[');
                sb.append(i5);
                sb.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append('.');
                String[] strArr = this.f2037n;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
            i2++;
        }
    }

    private boolean b0(char c) throws d {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        f();
        return false;
    }

    private void f() throws d {
        if (this.b) {
            return;
        }
        y0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r1 != '/') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r7.d = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r4 != r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        r7.d = r4 - 1;
        r2 = O(2);
        r7.d++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r2 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        f();
        r2 = r7.d;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        if (r3 == '*') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r3 == '/') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r7.d = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        r7.d = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (u0("*\/") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        y0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
    
        r7.d = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
    
        if (r1 != '#') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int i0(boolean r8) throws java.io.IOException {
        /*
            r7 = this;
            char[] r0 = r7.c
        L2:
            int r1 = r7.d
        L4:
            int r2 = r7.e
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r7.d = r1
            boolean r1 = r7.O(r3)
            if (r1 != 0) goto L30
            if (r8 != 0) goto L15
            r8 = -1
            return r8
        L15:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r7.c0()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L30:
            int r1 = r7.d
            int r2 = r7.e
        L34:
            int r4 = r1 + 1
            char r1 = r0[r1]
            r5 = 10
            if (r1 != r5) goto L44
            int r1 = r7.f
            int r1 = r1 + r3
            r7.f = r1
            r7.f2030g = r4
            goto La3
        L44:
            r5 = 32
            if (r1 == r5) goto La3
            r5 = 13
            if (r1 == r5) goto La3
            r5 = 9
            if (r1 != r5) goto L51
            goto La3
        L51:
            r5 = 47
            if (r1 != r5) goto L98
            r7.d = r4
            r6 = 2
            if (r4 != r2) goto L6a
            int r4 = r4 + (-1)
            r7.d = r4
            boolean r2 = r7.O(r6)
            int r4 = r7.d
            int r4 = r4 + r3
            r7.d = r4
            if (r2 != 0) goto L6a
            return r1
        L6a:
            r7.f()
            int r2 = r7.d
            char r3 = r0[r2]
            r4 = 42
            if (r3 == r4) goto L80
            if (r3 == r5) goto L78
            return r1
        L78:
            int r2 = r2 + 1
            r7.d = r2
        L7c:
            r7.v0()
            goto L2
        L80:
            int r2 = r2 + 1
            r7.d = r2
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r7.u0(r1)
            if (r1 == 0) goto L91
            int r1 = r7.d
            int r1 = r1 + r6
            goto L4
        L91:
            java.lang.String r8 = "Unterminated comment"
            r7.y0(r8)
            r8 = 0
            throw r8
        L98:
            r2 = 35
            r7.d = r4
            if (r1 != r2) goto La2
            r7.f()
            goto L7c
        La2:
            return r1
        La3:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.d.b0.a.i0(boolean):int");
    }

    private void j() throws IOException {
        i0(true);
        int i2 = this.d - 1;
        this.d = i2;
        if (i2 + 5 <= this.e || O(5)) {
            int i3 = this.d;
            char[] cArr = this.c;
            if (cArr[i3] == ')' && cArr[i3 + 1] == ']' && cArr[i3 + 2] == '}' && cArr[i3 + 3] == '\'' && cArr[i3 + 4] == '\n') {
                this.d = i3 + 5;
            }
        }
    }

    private String k0(char c) throws d {
        char[] cArr = this.c;
        StringBuilder sb = null;
        while (true) {
            int i2 = this.d;
            int i3 = this.e;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        this.d = i4;
                        int i5 = (i4 - i2) - 1;
                        if (sb == null) {
                            return new String(cArr, i2, i5);
                        }
                        sb.append(cArr, i2, i5);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        this.d = i4;
                        int i6 = (i4 - i2) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i6 + 1) * 2, 16));
                        }
                        sb.append(cArr, i2, i6);
                        sb.append(r0());
                    } else {
                        if (c2 == '\n') {
                            this.f++;
                            this.f2030g = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i2 - i2) * 2, 16));
                    }
                    sb.append(cArr, i2, i2 - i2);
                    this.d = i2;
                    if (!O(1)) {
                        y0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        f();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m0() throws j.d.d.b0.d {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.d
            int r4 = r3 + r2
            int r5 = r6.e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.f()
            goto L5c
        L4e:
            char[] r3 = r6.c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.O(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r0 = r2
            goto L7e
        L5e:
            if (r1 != 0) goto L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r1.<init>(r3)
        L6b:
            char[] r3 = r6.c
            int r4 = r6.d
            r1.append(r3, r4, r2)
            int r3 = r6.d
            int r3 = r3 + r2
            r6.d = r3
            r2 = 1
            boolean r2 = r6.O(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r1 != 0) goto L8a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.c
            int r3 = r6.d
            r1.<init>(r2, r3, r0)
            goto L95
        L8a:
            char[] r2 = r6.c
            int r3 = r6.d
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L95:
            int r2 = r6.d
            int r2 = r2 + r0
            r6.d = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.d.b0.a.m0():java.lang.String");
    }

    private int o0() {
        int i2;
        String str;
        String str2;
        char c = this.c[this.d];
        if (c == 't' || c == 'T') {
            i2 = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c == 'f' || c == 'F') {
            i2 = 6;
            str = "false";
            str2 = "FALSE";
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            i2 = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i3 = 1; i3 < length; i3++) {
            if (this.d + i3 >= this.e && !O(i3 + 1)) {
                return 0;
            }
            char c2 = this.c[this.d + i3];
            if (c2 != str.charAt(i3) && c2 != str2.charAt(i3)) {
                return 0;
            }
        }
        if ((this.d + length < this.e || O(length + 1)) && b0(this.c[this.d + length])) {
            return 0;
        }
        this.d += length;
        this.f2031h = i2;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        if (b0(r14) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0099, code lost:
    
        if (r9 != 2) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009b, code lost:
    
        if (r10 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a1, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a3, code lost:
    
        if (r13 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
    
        if (r11 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        if (r13 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ad, code lost:
    
        if (r13 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b0, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b1, code lost:
    
        r18.f2032i = r11;
        r18.d += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ba, code lost:
    
        r18.f2031h = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00bd, code lost:
    
        if (r9 == 2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c0, code lost:
    
        if (r9 == 4) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c3, code lost:
    
        if (r9 != 7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c6, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c8, code lost:
    
        r18.f2033j = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00cd, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int p0() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.d.b0.a.p0():int");
    }

    private void q0(int i2) {
        int i3 = this.f2036m;
        int[] iArr = this.f2035l;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.f2035l = Arrays.copyOf(iArr, i4);
            this.f2038o = Arrays.copyOf(this.f2038o, i4);
            this.f2037n = (String[]) Arrays.copyOf(this.f2037n, i4);
        }
        int[] iArr2 = this.f2035l;
        int i5 = this.f2036m;
        this.f2036m = i5 + 1;
        iArr2[i5] = i2;
    }

    private char r0() throws d {
        int i2;
        int i3;
        if (this.d == this.e && !O(1)) {
            y0("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.c;
        int i4 = this.d;
        int i5 = i4 + 1;
        this.d = i5;
        char c = cArr[i4];
        if (c == '\n') {
            this.f++;
            this.f2030g = i5;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c != 'u') {
                y0("Invalid escape sequence");
                throw null;
            }
            if (i5 + 4 > this.e && !O(4)) {
                y0("Unterminated escape sequence");
                throw null;
            }
            char c2 = 0;
            int i6 = this.d;
            int i7 = i6 + 4;
            while (i6 < i7) {
                char c3 = this.c[i6];
                char c4 = (char) (c2 << 4);
                if (c3 < '0' || c3 > '9') {
                    if (c3 >= 'a' && c3 <= 'f') {
                        i2 = c3 - 'a';
                    } else {
                        if (c3 < 'A' || c3 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.c, this.d, 4));
                        }
                        i2 = c3 - 'A';
                    }
                    i3 = i2 + 10;
                } else {
                    i3 = c3 - '0';
                }
                c2 = (char) (c4 + i3);
                i6++;
            }
            this.d += 4;
            return c2;
        }
        return c;
    }

    private void t0(char c) throws d {
        char[] cArr = this.c;
        while (true) {
            int i2 = this.d;
            int i3 = this.e;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        this.d = i4;
                        return;
                    }
                    if (c2 == '\\') {
                        this.d = i4;
                        r0();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.f++;
                            this.f2030g = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    this.d = i2;
                    if (!O(1)) {
                        y0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    private boolean u0(String str) {
        int length = str.length();
        while (true) {
            if (this.d + length > this.e && !O(length)) {
                return false;
            }
            char[] cArr = this.c;
            int i2 = this.d;
            if (cArr[i2] != '\n') {
                for (int i3 = 0; i3 < length; i3++) {
                    if (this.c[this.d + i3] != str.charAt(i3)) {
                        break;
                    }
                }
                return true;
            }
            this.f++;
            this.f2030g = i2 + 1;
            this.d++;
        }
    }

    private void v0() {
        char c;
        do {
            if (this.d >= this.e && !O(1)) {
                return;
            }
            char[] cArr = this.c;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            c = cArr[i2];
            if (c == '\n') {
                this.f++;
                this.f2030g = i3;
                return;
            }
        } while (c != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        f();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void w0() throws j.d.d.b0.d {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.d
            int r2 = r1 + r0
            int r3 = r4.e
            if (r2 >= r3) goto L51
            char[] r2 = r4.c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.f()
        L4b:
            int r1 = r4.d
            int r1 = r1 + r0
            r4.d = r1
            return
        L51:
            int r1 = r1 + r0
            r4.d = r1
            r0 = 1
            boolean r0 = r4.O(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.d.b0.a.w0():void");
    }

    private IOException y0(String str) throws d {
        throw new d(str + c0());
    }

    public void F() throws IOException {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + n0() + c0());
        }
        int i2 = this.f2036m - 1;
        this.f2036m = i2;
        this.f2037n[i2] = null;
        int[] iArr = this.f2038o;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f2031h = 0;
    }

    public String Q() {
        return T(false);
    }

    public String Y() {
        return T(true);
    }

    public boolean Z() throws IOException {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        return (iL == 2 || iL == 4 || iL == 17) ? false : true;
    }

    public final boolean a0() {
        return this.b;
    }

    public void b() {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 3) {
            q0(1);
            this.f2038o[this.f2036m - 1] = 0;
            this.f2031h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + n0() + c0());
        }
    }

    public void c() throws IOException {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 1) {
            q0(3);
            this.f2031h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + n0() + c0());
        }
    }

    String c0() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.f2030g) + 1) + " path " + Q();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2031h = 0;
        this.f2035l[0] = 8;
        this.f2036m = 1;
        this.a.close();
    }

    public boolean d0() throws IOException {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 5) {
            this.f2031h = 0;
            int[] iArr = this.f2038o;
            int i2 = this.f2036m - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iL == 6) {
            this.f2031h = 0;
            int[] iArr2 = this.f2038o;
            int i3 = this.f2036m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + n0() + c0());
    }

    public double e0() throws IOException, NumberFormatException {
        String strK0;
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            this.f2031h = 0;
            int[] iArr = this.f2038o;
            int i2 = this.f2036m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f2032i;
        }
        if (iL == 16) {
            this.f2034k = new String(this.c, this.d, this.f2033j);
            this.d += this.f2033j;
        } else {
            if (iL == 8 || iL == 9) {
                strK0 = k0(iL == 8 ? '\'' : '\"');
            } else if (iL == 10) {
                strK0 = m0();
            } else if (iL != 11) {
                throw new IllegalStateException("Expected a double but was " + n0() + c0());
            }
            this.f2034k = strK0;
        }
        this.f2031h = 11;
        double d = Double.parseDouble(this.f2034k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new d("JSON forbids NaN and infinities: " + d + c0());
        }
        this.f2034k = null;
        this.f2031h = 0;
        int[] iArr2 = this.f2038o;
        int i3 = this.f2036m - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d;
    }

    public int f0() throws IOException, NumberFormatException {
        String strK0;
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            long j2 = this.f2032i;
            int i2 = (int) j2;
            if (j2 == i2) {
                this.f2031h = 0;
                int[] iArr = this.f2038o;
                int i3 = this.f2036m - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f2032i + c0());
        }
        if (iL == 16) {
            this.f2034k = new String(this.c, this.d, this.f2033j);
            this.d += this.f2033j;
        } else {
            if (iL != 8 && iL != 9 && iL != 10) {
                throw new IllegalStateException("Expected an int but was " + n0() + c0());
            }
            if (iL == 10) {
                strK0 = m0();
            } else {
                strK0 = k0(iL == 8 ? '\'' : '\"');
            }
            this.f2034k = strK0;
            try {
                int i4 = Integer.parseInt(this.f2034k);
                this.f2031h = 0;
                int[] iArr2 = this.f2038o;
                int i5 = this.f2036m - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.f2031h = 11;
        double d = Double.parseDouble(this.f2034k);
        int i6 = (int) d;
        if (i6 != d) {
            throw new NumberFormatException("Expected an int but was " + this.f2034k + c0());
        }
        this.f2034k = null;
        this.f2031h = 0;
        int[] iArr3 = this.f2038o;
        int i7 = this.f2036m - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    public long g0() throws IOException, NumberFormatException {
        String strK0;
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            this.f2031h = 0;
            int[] iArr = this.f2038o;
            int i2 = this.f2036m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f2032i;
        }
        if (iL == 16) {
            this.f2034k = new String(this.c, this.d, this.f2033j);
            this.d += this.f2033j;
        } else {
            if (iL != 8 && iL != 9 && iL != 10) {
                throw new IllegalStateException("Expected a long but was " + n0() + c0());
            }
            if (iL == 10) {
                strK0 = m0();
            } else {
                strK0 = k0(iL == 8 ? '\'' : '\"');
            }
            this.f2034k = strK0;
            try {
                long j2 = Long.parseLong(this.f2034k);
                this.f2031h = 0;
                int[] iArr2 = this.f2038o;
                int i3 = this.f2036m - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j2;
            } catch (NumberFormatException unused) {
            }
        }
        this.f2031h = 11;
        double d = Double.parseDouble(this.f2034k);
        long j3 = (long) d;
        if (j3 != d) {
            throw new NumberFormatException("Expected a long but was " + this.f2034k + c0());
        }
        this.f2034k = null;
        this.f2031h = 0;
        int[] iArr3 = this.f2038o;
        int i4 = this.f2036m - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j3;
    }

    public String h0() throws IOException {
        char c;
        String strK0;
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 14) {
            strK0 = m0();
        } else {
            if (iL == 12) {
                c = '\'';
            } else {
                if (iL != 13) {
                    throw new IllegalStateException("Expected a name but was " + n0() + c0());
                }
                c = '\"';
            }
            strK0 = k0(c);
        }
        this.f2031h = 0;
        this.f2037n[this.f2036m - 1] = strK0;
        return strK0;
    }

    public void j0() {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 7) {
            this.f2031h = 0;
            int[] iArr = this.f2038o;
            int i2 = this.f2036m - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + n0() + c0());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int l() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.d.b0.a.l():int");
    }

    public String l0() throws IOException {
        String str;
        char c;
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 10) {
            str = m0();
        } else {
            if (iL == 8) {
                c = '\'';
            } else if (iL == 9) {
                c = '\"';
            } else if (iL == 11) {
                str = this.f2034k;
                this.f2034k = null;
            } else if (iL == 15) {
                str = Long.toString(this.f2032i);
            } else {
                if (iL != 16) {
                    throw new IllegalStateException("Expected a string but was " + n0() + c0());
                }
                str = new String(this.c, this.d, this.f2033j);
                this.d += this.f2033j;
            }
            str = k0(c);
        }
        this.f2031h = 0;
        int[] iArr = this.f2038o;
        int i2 = this.f2036m - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public b n0() throws IOException {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        switch (iL) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void s0(boolean z) {
        this.b = z;
    }

    public String toString() {
        return getClass().getSimpleName() + c0();
    }

    public void u() {
        int iL = this.f2031h;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + n0() + c0());
        }
        int i2 = this.f2036m - 1;
        this.f2036m = i2;
        int[] iArr = this.f2038o;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f2031h = 0;
    }

    public void x0() throws IOException {
        char c;
        int i2 = 0;
        do {
            int iL = this.f2031h;
            if (iL == 0) {
                iL = l();
            }
            if (iL == 3) {
                q0(1);
            } else if (iL == 1) {
                q0(3);
            } else {
                if (iL == 4 || iL == 2) {
                    this.f2036m--;
                    i2--;
                } else if (iL == 14 || iL == 10) {
                    w0();
                } else {
                    if (iL == 8 || iL == 12) {
                        c = '\'';
                    } else if (iL == 9 || iL == 13) {
                        c = '\"';
                    } else if (iL == 16) {
                        this.d += this.f2033j;
                    }
                    t0(c);
                }
                this.f2031h = 0;
            }
            i2++;
            this.f2031h = 0;
        } while (i2 != 0);
        int[] iArr = this.f2038o;
        int i3 = this.f2036m;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f2037n[i3 - 1] = "null";
    }
}
