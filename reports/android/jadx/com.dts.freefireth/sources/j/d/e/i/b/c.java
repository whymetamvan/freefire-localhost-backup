package j.d.e.i.b;

/* loaded from: classes.dex */
public final class c {
    private static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(j.d.e.j.a aVar, int i2, int i3) {
        int[] iArr = new int[i3];
        int iK = aVar.k() / i2;
        for (int i4 = 0; i4 < iK; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 |= aVar.i((i4 * i2) + i6) ? 1 << ((i2 - i6) - 1) : 0;
            }
            iArr[i4] = i5;
        }
        return iArr;
    }

    private static void b(j.d.e.j.b bVar, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 += 2) {
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                int i7 = i2 + i4;
                if (i6 <= i7) {
                    bVar.k(i6, i5);
                    bVar.k(i6, i7);
                    bVar.k(i5, i6);
                    bVar.k(i7, i6);
                    i6++;
                }
            }
        }
        int i8 = i2 - i3;
        bVar.k(i8, i8);
        int i9 = i8 + 1;
        bVar.k(i9, i8);
        bVar.k(i8, i9);
        int i10 = i2 + i3;
        bVar.k(i10, i8);
        bVar.k(i10, i9);
        bVar.k(i10, i10 - 1);
    }

    private static void c(j.d.e.j.b bVar, boolean z, int i2, j.d.e.j.a aVar) {
        int i3 = i2 / 2;
        int i4 = 0;
        if (z) {
            while (i4 < 7) {
                int i5 = (i3 - 3) + i4;
                if (aVar.i(i4)) {
                    bVar.k(i5, i3 - 5);
                }
                if (aVar.i(i4 + 7)) {
                    bVar.k(i3 + 5, i5);
                }
                if (aVar.i(20 - i4)) {
                    bVar.k(i5, i3 + 5);
                }
                if (aVar.i(27 - i4)) {
                    bVar.k(i3 - 5, i5);
                }
                i4++;
            }
            return;
        }
        while (i4 < 10) {
            int i6 = (i3 - 5) + i4 + (i4 / 5);
            if (aVar.i(i4)) {
                bVar.k(i6, i3 - 7);
            }
            if (aVar.i(i4 + 10)) {
                bVar.k(i3 + 7, i6);
            }
            if (aVar.i(29 - i4)) {
                bVar.k(i6, i3 + 7);
            }
            if (aVar.i(39 - i4)) {
                bVar.k(i3 - 7, i6);
            }
            i4++;
        }
    }

    public static a d(byte[] bArr, int i2, int i3) {
        j.d.e.j.a aVarH;
        int i4;
        boolean z;
        int iAbs;
        int i5;
        int i6;
        j.d.e.j.a aVarA = new d(bArr).a();
        int iK = ((aVarA.k() * i2) / 100) + 11;
        int iK2 = aVarA.k() + iK;
        int i7 = 0;
        int i8 = 1;
        if (i3 == 0) {
            j.d.e.j.a aVarH2 = null;
            int i9 = 0;
            int i10 = 0;
            while (i9 <= 32) {
                boolean z2 = i9 <= 3;
                int i11 = z2 ? i9 + 1 : i9;
                int i12 = i(i11, z2);
                if (iK2 <= i12) {
                    if (aVarH2 == null || i10 != a[i11]) {
                        int i13 = a[i11];
                        i10 = i13;
                        aVarH2 = h(aVarA, i13);
                    }
                    int i14 = i12 - (i12 % i10);
                    if ((!z2 || aVarH2.k() <= (i10 << 6)) && aVarH2.k() + iK <= i14) {
                        aVarH = aVarH2;
                        i4 = i10;
                        z = z2;
                        iAbs = i11;
                        i5 = i12;
                    }
                }
                i9++;
                i7 = 0;
                i8 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        z = i3 < 0;
        iAbs = Math.abs(i3);
        if (iAbs > (z ? 4 : 32)) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i3)));
        }
        i5 = i(iAbs, z);
        i4 = a[iAbs];
        int i15 = i5 - (i5 % i4);
        aVarH = h(aVarA, i4);
        if (aVarH.k() + iK > i15) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z && aVarH.k() > (i4 << 6)) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        j.d.e.j.a aVarE = e(aVarH, i5, i4);
        int iK3 = aVarH.k() / i4;
        j.d.e.j.a aVarF = f(z, iAbs, iK3);
        int i16 = (z ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i16];
        int i17 = 2;
        if (z) {
            for (int i18 = 0; i18 < i16; i18++) {
                iArr[i18] = i18;
            }
            i6 = i16;
        } else {
            int i19 = i16 / 2;
            i6 = i16 + 1 + (((i19 - 1) / 15) * 2);
            int i20 = i6 / 2;
            for (int i21 = 0; i21 < i19; i21++) {
                iArr[(i19 - i21) - i8] = (i20 - r14) - 1;
                iArr[i19 + i21] = (i21 / 15) + i21 + i20 + i8;
            }
        }
        j.d.e.j.b bVar = new j.d.e.j.b(i6);
        int i22 = 0;
        int i23 = 0;
        while (i22 < iAbs) {
            int i24 = ((iAbs - i22) << i17) + (z ? 9 : 12);
            int i25 = 0;
            while (i25 < i24) {
                int i26 = i25 << 1;
                while (i7 < i17) {
                    if (aVarE.i(i23 + i26 + i7)) {
                        int i27 = i22 << 1;
                        bVar.k(iArr[i27 + i7], iArr[i27 + i25]);
                    }
                    if (aVarE.i((i24 << 1) + i23 + i26 + i7)) {
                        int i28 = i22 << 1;
                        bVar.k(iArr[i28 + i25], iArr[((i16 - 1) - i28) - i7]);
                    }
                    if (aVarE.i((i24 << 2) + i23 + i26 + i7)) {
                        int i29 = (i16 - 1) - (i22 << 1);
                        bVar.k(iArr[i29 - i7], iArr[i29 - i25]);
                    }
                    if (aVarE.i((i24 * 6) + i23 + i26 + i7)) {
                        int i30 = i22 << 1;
                        bVar.k(iArr[((i16 - 1) - i30) - i25], iArr[i30 + i7]);
                    }
                    i7++;
                    i17 = 2;
                }
                i25++;
                i7 = 0;
                i17 = 2;
            }
            i23 += i24 << 3;
            i22++;
            i7 = 0;
            i17 = 2;
        }
        c(bVar, z, i6, aVarF);
        int i31 = i6 / 2;
        if (z) {
            b(bVar, i31, 5);
        } else {
            b(bVar, i31, 7);
            int i32 = 0;
            int i33 = 0;
            while (i33 < (i16 / 2) - 1) {
                for (int i34 = i31 & 1; i34 < i6; i34 += 2) {
                    int i35 = i31 - i32;
                    bVar.k(i35, i34);
                    int i36 = i31 + i32;
                    bVar.k(i36, i34);
                    bVar.k(i34, i35);
                    bVar.k(i34, i36);
                }
                i33 += 15;
                i32 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z);
        aVar.f(i6);
        aVar.d(iAbs);
        aVar.b(iK3);
        aVar.e(bVar);
        return aVar;
    }

    private static j.d.e.j.a e(j.d.e.j.a aVar, int i2, int i3) {
        int iK = aVar.k() / i3;
        j.d.e.j.d.c cVar = new j.d.e.j.d.c(g(i3));
        int i4 = i2 / i3;
        int[] iArrA = a(aVar, i3, i4);
        cVar.b(iArrA, i4 - iK);
        j.d.e.j.a aVar2 = new j.d.e.j.a();
        aVar2.e(0, i2 % i3);
        for (int i5 : iArrA) {
            aVar2.e(i5, i3);
        }
        return aVar2;
    }

    static j.d.e.j.a f(boolean z, int i2, int i3) {
        int i4;
        j.d.e.j.a aVar = new j.d.e.j.a();
        int i5 = i2 - 1;
        if (z) {
            aVar.e(i5, 2);
            aVar.e(i3 - 1, 6);
            i4 = 28;
        } else {
            aVar.e(i5, 5);
            aVar.e(i3 - 1, 11);
            i4 = 40;
        }
        return e(aVar, i4, 4);
    }

    private static j.d.e.j.d.a g(int i2) {
        if (i2 == 4) {
            return j.d.e.j.d.a.f2119j;
        }
        if (i2 == 6) {
            return j.d.e.j.d.a.f2118i;
        }
        if (i2 == 8) {
            return j.d.e.j.d.a.f2121l;
        }
        if (i2 == 10) {
            return j.d.e.j.d.a.f2117h;
        }
        if (i2 == 12) {
            return j.d.e.j.d.a.f2116g;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i2)));
    }

    static j.d.e.j.a h(j.d.e.j.a aVar, int i2) {
        j.d.e.j.a aVar2 = new j.d.e.j.a();
        int iK = aVar.k();
        int i3 = (1 << i2) - 2;
        int i4 = 0;
        while (i4 < iK) {
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = i4 + i6;
                if (i7 >= iK || aVar.i(i7)) {
                    i5 |= 1 << ((i2 - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                aVar2.e(i8, i2);
                i4--;
            } else if (i8 == 0) {
                i8 = i5 | 1;
                aVar2.e(i8, i2);
                i4--;
            } else {
                aVar2.e(i5, i2);
            }
            i4 += i2;
        }
        return aVar2;
    }

    private static int i(int i2, boolean z) {
        return ((z ? 88 : 112) + (i2 << 4)) * i2;
    }
}
