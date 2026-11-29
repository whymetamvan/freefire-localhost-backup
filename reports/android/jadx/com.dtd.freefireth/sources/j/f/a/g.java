package j.f.a;

/* loaded from: classes.dex */
public final class g {
    private final n.c a;

    public g(n.c cVar) {
        this.a = cVar;
    }

    private static int a(int i2, a aVar) {
        return (i2 << 3) | aVar.a;
    }

    static int b(int i2) {
        return d(a(i2, a.VARINT));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static int c(java.lang.String r7) {
        /*
            int r0 = r7.length()
            r1 = 0
            r2 = 0
        L6:
            if (r1 >= r0) goto L46
            char r3 = r7.charAt(r1)
            r4 = 128(0x80, float:1.794E-43)
            if (r3 >= r4) goto L13
        L10:
            int r2 = r2 + 1
            goto L43
        L13:
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 >= r4) goto L1a
            int r2 = r2 + 2
            goto L43
        L1a:
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r3 < r4) goto L41
            r4 = 57343(0xdfff, float:8.0355E-41)
            if (r3 <= r4) goto L25
            goto L41
        L25:
            r5 = 56319(0xdbff, float:7.892E-41)
            if (r3 > r5) goto L10
            int r3 = r1 + 1
            if (r3 >= r0) goto L10
            char r5 = r7.charAt(r3)
            r6 = 56320(0xdc00, float:7.8921E-41)
            if (r5 < r6) goto L10
            char r5 = r7.charAt(r3)
            if (r5 > r4) goto L10
            int r2 = r2 + 4
            r1 = r3
            goto L43
        L41:
            int r2 = r2 + 3
        L43:
            int r1 = r1 + 1
            goto L6
        L46:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j.f.a.g.c(java.lang.String):int");
    }

    static int d(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    static int e(long j2) {
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (((-16384) & j2) == 0) {
            return 2;
        }
        if (((-2097152) & j2) == 0) {
            return 3;
        }
        if (((-268435456) & j2) == 0) {
            return 4;
        }
        if (((-34359738368L) & j2) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j2) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j2) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j2) == 0) {
            return 8;
        }
        return (j2 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public void f(n.e eVar) {
        this.a.G(eVar);
    }

    public void g(int i2) {
        this.a.y(i2);
    }

    public void h(long j2) {
        this.a.t(j2);
    }

    public void i(String str) {
        this.a.R(str);
    }

    public void j(int i2, a aVar) {
        k(a(i2, aVar));
    }

    public void k(int i2) {
        while ((i2 & (-128)) != 0) {
            this.a.A((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.A(i2);
    }

    public void l(long j2) {
        while (true) {
            long j3 = (-128) & j2;
            n.c cVar = this.a;
            if (j3 == 0) {
                cVar.A((int) j2);
                return;
            } else {
                cVar.A((((int) j2) & 127) | 128);
                j2 >>>= 7;
            }
        }
    }
}
