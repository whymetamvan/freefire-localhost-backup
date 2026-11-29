package com.google.android.gms.internal.measurement;

import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class ga<T> implements oa<T> {

    /* renamed from: o, reason: collision with root package name */
    private static final int[] f1051o = new int[0];
    private static final Unsafe p = nb.v();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final da e;
    private final boolean f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f1052g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f1053h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1054i;

    /* renamed from: j, reason: collision with root package name */
    private final int f1055j;

    /* renamed from: k, reason: collision with root package name */
    private final q9 f1056k;

    /* renamed from: l, reason: collision with root package name */
    private final db<?, ?> f1057l;

    /* renamed from: m, reason: collision with root package name */
    private final m8<?> f1058m;

    /* renamed from: n, reason: collision with root package name */
    private final y9 f1059n;

    /* JADX WARN: Multi-variable type inference failed */
    private ga(int[] iArr, int[] iArr2, Object[] objArr, int i2, int i3, da daVar, boolean z, boolean z2, int[] iArr3, int i4, int i5, ia iaVar, q9 q9Var, db<?, ?> dbVar, m8<?> m8Var, y9 y9Var) {
        this.a = iArr;
        this.b = iArr2;
        this.c = objArr;
        this.d = i2;
        this.f1052g = daVar;
        boolean z3 = false;
        if (dbVar != 0 && dbVar.a(i3)) {
            z3 = true;
        }
        this.f = z3;
        this.f1053h = z2;
        this.f1054i = iArr3;
        this.f1055j = i4;
        this.f1056k = iaVar;
        this.f1057l = q9Var;
        this.f1058m = dbVar;
        this.e = i3;
        this.f1059n = m8Var;
    }

    private final <K, V> void A(h8 h8Var, int i2, Object obj, int i3) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void B(int i2, Object obj, h8 h8Var) {
        if (obj instanceof String) {
            h8Var.x(i2, (String) obj);
        } else {
            h8Var.y(i2, (z7) obj);
        }
    }

    static eb C(Object obj) {
        z8 z8Var = (z8) obj;
        eb ebVar = z8Var.zzc;
        if (ebVar != eb.a()) {
            return ebVar;
        }
        eb ebVarB = eb.b();
        z8Var.zzc = ebVarB;
        return ebVarB;
    }

    static <T> ga<T> E(Class<T> cls, aa aaVar, ia iaVar, q9 q9Var, db<?, ?> dbVar, m8<?> m8Var, y9 y9Var) {
        if (aaVar instanceof na) {
            return F((na) aaVar, iaVar, q9Var, dbVar, m8Var, y9Var);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0378  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.android.gms.internal.measurement.ga<T> F(com.google.android.gms.internal.measurement.na r34, com.google.android.gms.internal.measurement.ia r35, com.google.android.gms.internal.measurement.q9 r36, com.google.android.gms.internal.measurement.db<?, ?> r37, com.google.android.gms.internal.measurement.m8<?> r38, com.google.android.gms.internal.measurement.y9 r39) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.F(com.google.android.gms.internal.measurement.na, com.google.android.gms.internal.measurement.ia, com.google.android.gms.internal.measurement.q9, com.google.android.gms.internal.measurement.db, com.google.android.gms.internal.measurement.m8, com.google.android.gms.internal.measurement.y9):com.google.android.gms.internal.measurement.ga");
    }

    private static Field G(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void H(T t, T t2, int i2) {
        long jI = i(i2) & 1048575;
        if (s(t2, i2)) {
            Object objS = nb.s(t, jI);
            Object objS2 = nb.s(t2, jI);
            if (objS != null && objS2 != null) {
                objS2 = g9.i(objS, objS2);
            } else if (objS2 == null) {
                return;
            }
            nb.t(t, jI, objS2);
            t(t, i2);
        }
    }

    private final void I(T t, T t2, int i2) {
        int i3 = i(i2);
        int i4 = this.a[i2];
        long j2 = i3 & 1048575;
        if (u(t2, i4, i2)) {
            Object objS = u(t, i4, i2) ? nb.s(t, j2) : null;
            Object objS2 = nb.s(t2, j2);
            if (objS != null && objS2 != null) {
                objS2 = g9.i(objS, objS2);
            } else if (objS2 == null) {
                return;
            }
            nb.t(t, j2, objS2);
            v(t, i4, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0302, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.measurement.z7) != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0305, code lost:
    
        r8 = com.google.android.gms.internal.measurement.g8.A(r8 << 3);
        r7 = com.google.android.gms.internal.measurement.g8.C((java.lang.String) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.measurement.z7) != false) goto L156;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int J(T r15) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.J(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x030e, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.z7) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0311, code lost:
    
        r5 = com.google.android.gms.internal.measurement.g8.A(r6 << 3);
        r4 = com.google.android.gms.internal.measurement.g8.C((java.lang.String) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.z7) != false) goto L155;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int K(T r12) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.K(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0254, code lost:
    
        if (r29.b != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0256, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0258, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0259, code lost:
    
        r12.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x025c, code lost:
    
        if (r4 >= r19) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x025e, code lost:
    
        r6 = com.google.android.gms.internal.measurement.p7.a(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0264, code lost:
    
        if (r20 == r29.a) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0267, code lost:
    
        r4 = com.google.android.gms.internal.measurement.p7.c(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x026f, code lost:
    
        if (r29.b == 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0272, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0132, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.z7.q(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0259, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0122, code lost:
    
        if (r4 == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0124, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.z7.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012a, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.z7.q(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
    
        if (r1 >= r19) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0134, code lost:
    
        r4 = com.google.android.gms.internal.measurement.p7.a(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013a, code lost:
    
        if (r20 == r29.a) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        r1 = com.google.android.gms.internal.measurement.p7.a(r17, r4, r29);
        r4 = r29.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0143, code lost:
    
        if (r4 < 0) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0147, code lost:
    
        if (r4 > (r17.length - r1)) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0149, code lost:
    
        if (r4 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0150, code lost:
    
        throw com.google.android.gms.internal.measurement.i9.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0155, code lost:
    
        throw com.google.android.gms.internal.measurement.i9.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0156, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01b4 -> B:94:0x0193). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x01f8 -> B:112:0x01cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x026f -> B:151:0x0256). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0149 -> B:63:0x0124). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int L(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.measurement.o7 r29) throws com.google.android.gms.internal.measurement.i9 {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.L(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.o7):int");
    }

    private final <K, V> int M(T t, byte[] bArr, int i2, int i3, int i4, long j2, o7 o7Var) {
        Unsafe unsafe = p;
        Object objP = P(i4);
        Object object = unsafe.getObject(t, j2);
        if (!((x9) object).h()) {
            x9<K, V> x9VarE = x9.a().e();
            y9.b(x9VarE, object);
            unsafe.putObject(t, j2, x9VarE);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int N(T t, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, o7 o7Var) throws i9 {
        int iC;
        long jB;
        int iA;
        Object objValueOf;
        int iA2;
        Object objI;
        Unsafe unsafe = p;
        long j3 = this.a[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 == 1) {
                    unsafe.putObject(t, j2, Double.valueOf(Double.longBitsToDouble(p7.e(bArr, i2))));
                    unsafe.putInt(t, j3, i5);
                    return i2 + 8;
                }
                return i2;
            case 52:
                if (i6 == 5) {
                    unsafe.putObject(t, j2, Float.valueOf(Float.intBitsToFloat(p7.d(bArr, i2))));
                    unsafe.putInt(t, j3, i5);
                    return i2 + 4;
                }
                return i2;
            case 53:
            case 54:
                if (i6 == 0) {
                    iC = p7.c(bArr, i2, o7Var);
                    jB = o7Var.b;
                    objValueOf = Long.valueOf(jB);
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 55:
            case 62:
                if (i6 == 0) {
                    iC = p7.a(bArr, i2, o7Var);
                    iA = o7Var.a;
                    objValueOf = Integer.valueOf(iA);
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 56:
            case 65:
                if (i6 == 1) {
                    unsafe.putObject(t, j2, Long.valueOf(p7.e(bArr, i2)));
                    unsafe.putInt(t, j3, i5);
                    return i2 + 8;
                }
                return i2;
            case 57:
            case 64:
                if (i6 == 5) {
                    unsafe.putObject(t, j2, Integer.valueOf(p7.d(bArr, i2)));
                    unsafe.putInt(t, j3, i5);
                    return i2 + 4;
                }
                return i2;
            case 58:
                if (i6 == 0) {
                    iC = p7.c(bArr, i2, o7Var);
                    objValueOf = Boolean.valueOf(o7Var.b != 0);
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 59:
                if (i6 == 2) {
                    iA2 = p7.a(bArr, i2, o7Var);
                    int i10 = o7Var.a;
                    if (i10 == 0) {
                        objI = "";
                        unsafe.putObject(t, j2, objI);
                        unsafe.putInt(t, j3, i5);
                        return iA2;
                    }
                    if ((i7 & 536870912) != 0 && !sb.b(bArr, iA2, iA2 + i10)) {
                        throw i9.f();
                    }
                    unsafe.putObject(t, j2, new String(bArr, iA2, i10, g9.a));
                    iA2 += i10;
                    unsafe.putInt(t, j3, i5);
                    return iA2;
                }
                return i2;
            case 60:
                if (i6 == 2) {
                    iA2 = p7.i(O(i9), bArr, i2, i3, o7Var);
                    Object object = unsafe.getInt(t, j3) == i5 ? unsafe.getObject(t, j2) : null;
                    objI = o7Var.c;
                    if (object != null) {
                        objI = g9.i(object, objI);
                    }
                    unsafe.putObject(t, j2, objI);
                    unsafe.putInt(t, j3, i5);
                    return iA2;
                }
                return i2;
            case 61:
                if (i6 == 2) {
                    iC = p7.h(bArr, i2, o7Var);
                    objValueOf = o7Var.c;
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 63:
                if (i6 == 0) {
                    int iA3 = p7.a(bArr, i2, o7Var);
                    int i11 = o7Var.a;
                    c9 c9VarQ = Q(i9);
                    if (c9VarQ == null || c9VarQ.a(i11)) {
                        unsafe.putObject(t, j2, Integer.valueOf(i11));
                        unsafe.putInt(t, j3, i5);
                    } else {
                        C(t).h(i4, Long.valueOf(i11));
                    }
                    return iA3;
                }
                return i2;
            case 66:
                if (i6 == 0) {
                    iC = p7.a(bArr, i2, o7Var);
                    iA = c8.a(o7Var.a);
                    objValueOf = Integer.valueOf(iA);
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 67:
                if (i6 == 0) {
                    iC = p7.c(bArr, i2, o7Var);
                    jB = c8.b(o7Var.b);
                    objValueOf = Long.valueOf(jB);
                    unsafe.putObject(t, j2, objValueOf);
                    unsafe.putInt(t, j3, i5);
                    return iC;
                }
                return i2;
            case 68:
                if (i6 == 3) {
                    iA2 = p7.j(O(i9), bArr, i2, i3, (i4 & (-8)) | 4, o7Var);
                    Object object2 = unsafe.getInt(t, j3) == i5 ? unsafe.getObject(t, j2) : null;
                    objI = o7Var.c;
                    if (object2 != null) {
                        objI = g9.i(object2, objI);
                    }
                    unsafe.putObject(t, j2, objI);
                    unsafe.putInt(t, j3, i5);
                    return iA2;
                }
                return i2;
            default:
                return i2;
        }
    }

    private final oa O(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        oa oaVar = (oa) this.b[i4];
        if (oaVar != null) {
            return oaVar;
        }
        oa<T> oaVarB = la.a().b((Class) this.b[i4 + 1]);
        this.b[i4] = oaVarB;
        return oaVarB;
    }

    private final Object P(int i2) {
        int i3 = i2 / 3;
        return this.b[i3 + i3];
    }

    private final c9 Q(int i2) {
        int i3 = i2 / 3;
        return (c9) this.b[i3 + i3 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x028e, code lost:
    
        if (r0 != r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0290, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r19;
        r1 = r20;
        r6 = r24;
        r7 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02a4, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02f6, code lost:
    
        if (r0 != r15) goto L106;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0093. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int R(T r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.measurement.o7 r35) throws com.google.android.gms.internal.measurement.i9 {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.R(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.o7):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean S(Object obj, int i2, oa oaVar) {
        return oaVar.a(nb.s(obj, i2 & 1048575));
    }

    private final int i(int i2) {
        return this.a[i2 + 1];
    }

    private final int j(int i2) {
        return this.a[i2 + 2];
    }

    private static int k(int i2) {
        return (i2 >>> 20) & Utils.MAX_STRENGTH_VALUE;
    }

    private static <T> double l(T t, long j2) {
        return ((Double) nb.s(t, j2)).doubleValue();
    }

    private static <T> float m(T t, long j2) {
        return ((Float) nb.s(t, j2)).floatValue();
    }

    private static <T> int n(T t, long j2) {
        return ((Integer) nb.s(t, j2)).intValue();
    }

    private static <T> long o(T t, long j2) {
        return ((Long) nb.s(t, j2)).longValue();
    }

    private static <T> boolean p(T t, long j2) {
        return ((Boolean) nb.s(t, j2)).booleanValue();
    }

    private final boolean q(T t, T t2, int i2) {
        return s(t, i2) == s(t2, i2);
    }

    private final boolean r(T t, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? s(t, i2) : (i4 & i5) != 0;
    }

    private final boolean s(T t, int i2) {
        int iJ = j(i2);
        long j2 = iJ & 1048575;
        if (j2 != 1048575) {
            return (nb.i(t, j2) & (1 << (iJ >>> 20))) != 0;
        }
        int i3 = i(i2);
        long j3 = i3 & 1048575;
        switch (k(i3)) {
            case 0:
                return nb.q(t, j3) != 0.0d;
            case 1:
                return nb.o(t, j3) != 0.0f;
            case 2:
                return nb.k(t, j3) != 0;
            case 3:
                return nb.k(t, j3) != 0;
            case 4:
                return nb.i(t, j3) != 0;
            case 5:
                return nb.k(t, j3) != 0;
            case 6:
                return nb.i(t, j3) != 0;
            case 7:
                return nb.m(t, j3);
            case 8:
                Object objS = nb.s(t, j3);
                if (objS instanceof String) {
                    return !((String) objS).isEmpty();
                }
                if (objS instanceof z7) {
                    return !z7.b.equals(objS);
                }
                throw new IllegalArgumentException();
            case 9:
                return nb.s(t, j3) != null;
            case 10:
                return !z7.b.equals(nb.s(t, j3));
            case 11:
                return nb.i(t, j3) != 0;
            case 12:
                return nb.i(t, j3) != 0;
            case 13:
                return nb.i(t, j3) != 0;
            case 14:
                return nb.k(t, j3) != 0;
            case 15:
                return nb.i(t, j3) != 0;
            case 16:
                return nb.k(t, j3) != 0;
            case 17:
                return nb.s(t, j3) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void t(T t, int i2) {
        int iJ = j(i2);
        long j2 = 1048575 & iJ;
        if (j2 == 1048575) {
            return;
        }
        nb.j(t, j2, (1 << (iJ >>> 20)) | nb.i(t, j2));
    }

    private final boolean u(T t, int i2, int i3) {
        return nb.i(t, (long) (j(i3) & 1048575)) == i2;
    }

    private final void v(T t, int i2, int i3) {
        nb.j(t, j(i3) & 1048575, i2);
    }

    private final int w(int i2) {
        if (i2 < this.c || i2 > this.d) {
            return -1;
        }
        return y(i2, 0);
    }

    private final int x(int i2, int i3) {
        if (i2 < this.c || i2 > this.d) {
            return -1;
        }
        return y(i2, i3);
    }

    private final int y(int i2, int i3) {
        int length = (this.a.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.a[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private final void z(T t, h8 h8Var) {
        int i2;
        if (this.f) {
            this.f1058m.b(t);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = p;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < length) {
            int i7 = i(i4);
            int i8 = this.a[i4];
            int iK = k(i7);
            if (iK <= 17) {
                int i9 = this.a[i4 + 2];
                int i10 = i9 & i3;
                if (i10 != i6) {
                    i5 = unsafe.getInt(t, i10);
                    i6 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = i7 & i3;
            switch (iK) {
                case 0:
                    if ((i5 & i2) != 0) {
                        h8Var.q(i8, nb.q(t, j2));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 1:
                    if ((i5 & i2) != 0) {
                        h8Var.p(i8, nb.o(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 2:
                    if ((i5 & i2) != 0) {
                        h8Var.n(i8, unsafe.getLong(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 3:
                    if ((i5 & i2) != 0) {
                        h8Var.s(i8, unsafe.getLong(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 4:
                    if ((i5 & i2) != 0) {
                        h8Var.t(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 5:
                    if ((i5 & i2) != 0) {
                        h8Var.u(i8, unsafe.getLong(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 6:
                    if ((i5 & i2) != 0) {
                        h8Var.v(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 7:
                    if ((i5 & i2) != 0) {
                        h8Var.w(i8, nb.m(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 8:
                    if ((i5 & i2) != 0) {
                        B(i8, unsafe.getObject(t, j2), h8Var);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 9:
                    if ((i5 & i2) != 0) {
                        h8Var.C(i8, unsafe.getObject(t, j2), O(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 10:
                    if ((i5 & i2) != 0) {
                        h8Var.y(i8, (z7) unsafe.getObject(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 11:
                    if ((i5 & i2) != 0) {
                        h8Var.z(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 12:
                    if ((i5 & i2) != 0) {
                        h8Var.r(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 13:
                    if ((i5 & i2) != 0) {
                        h8Var.m(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 14:
                    if ((i5 & i2) != 0) {
                        h8Var.o(i8, unsafe.getLong(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 15:
                    if ((i5 & i2) != 0) {
                        h8Var.A(i8, unsafe.getInt(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 16:
                    if ((i5 & i2) != 0) {
                        h8Var.B(i8, unsafe.getLong(t, j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 17:
                    if ((i5 & i2) != 0) {
                        h8Var.D(i8, unsafe.getObject(t, j2), O(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 18:
                    qa.j(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 19:
                    qa.k(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 20:
                    qa.l(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 21:
                    qa.m(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 22:
                    qa.q(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 23:
                    qa.o(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 24:
                    qa.t(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 25:
                    qa.w(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 26:
                    qa.x(this.a[i4], (List) unsafe.getObject(t, j2), h8Var);
                    break;
                case 27:
                    qa.z(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, O(i4));
                    break;
                case 28:
                    qa.y(this.a[i4], (List) unsafe.getObject(t, j2), h8Var);
                    break;
                case 29:
                    qa.r(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 30:
                    qa.v(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 31:
                    qa.u(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 32:
                    qa.p(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 33:
                    qa.s(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 34:
                    qa.n(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, false);
                    break;
                case 35:
                    qa.j(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 36:
                    qa.k(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 37:
                    qa.l(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 38:
                    qa.m(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 39:
                    qa.q(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 40:
                    qa.o(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 41:
                    qa.t(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 42:
                    qa.w(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 43:
                    qa.r(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 44:
                    qa.v(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 45:
                    qa.u(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 46:
                    qa.p(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 47:
                    qa.s(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 48:
                    qa.n(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, true);
                    break;
                case 49:
                    qa.B(this.a[i4], (List) unsafe.getObject(t, j2), h8Var, O(i4));
                    break;
                case 50:
                    A(h8Var, i8, unsafe.getObject(t, j2), i4);
                    break;
                case 51:
                    if (u(t, i8, i4)) {
                        h8Var.q(i8, l(t, j2));
                        break;
                    }
                    break;
                case 52:
                    if (u(t, i8, i4)) {
                        h8Var.p(i8, m(t, j2));
                        break;
                    }
                    break;
                case 53:
                    if (u(t, i8, i4)) {
                        h8Var.n(i8, o(t, j2));
                        break;
                    }
                    break;
                case 54:
                    if (u(t, i8, i4)) {
                        h8Var.s(i8, o(t, j2));
                        break;
                    }
                    break;
                case 55:
                    if (u(t, i8, i4)) {
                        h8Var.t(i8, n(t, j2));
                        break;
                    }
                    break;
                case 56:
                    if (u(t, i8, i4)) {
                        h8Var.u(i8, o(t, j2));
                        break;
                    }
                    break;
                case 57:
                    if (u(t, i8, i4)) {
                        h8Var.v(i8, n(t, j2));
                        break;
                    }
                    break;
                case 58:
                    if (u(t, i8, i4)) {
                        h8Var.w(i8, p(t, j2));
                        break;
                    }
                    break;
                case 59:
                    if (u(t, i8, i4)) {
                        B(i8, unsafe.getObject(t, j2), h8Var);
                        break;
                    }
                    break;
                case 60:
                    if (u(t, i8, i4)) {
                        h8Var.C(i8, unsafe.getObject(t, j2), O(i4));
                        break;
                    }
                    break;
                case 61:
                    if (u(t, i8, i4)) {
                        h8Var.y(i8, (z7) unsafe.getObject(t, j2));
                        break;
                    }
                    break;
                case 62:
                    if (u(t, i8, i4)) {
                        h8Var.z(i8, n(t, j2));
                        break;
                    }
                    break;
                case 63:
                    if (u(t, i8, i4)) {
                        h8Var.r(i8, n(t, j2));
                        break;
                    }
                    break;
                case 64:
                    if (u(t, i8, i4)) {
                        h8Var.m(i8, n(t, j2));
                        break;
                    }
                    break;
                case 65:
                    if (u(t, i8, i4)) {
                        h8Var.o(i8, o(t, j2));
                        break;
                    }
                    break;
                case 66:
                    if (u(t, i8, i4)) {
                        h8Var.A(i8, n(t, j2));
                        break;
                    }
                    break;
                case 67:
                    if (u(t, i8, i4)) {
                        h8Var.B(i8, o(t, j2));
                        break;
                    }
                    break;
                case 68:
                    if (u(t, i8, i4)) {
                        h8Var.D(i8, unsafe.getObject(t, j2), O(i4));
                        break;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        db<?, ?> dbVar = this.f1057l;
        dbVar.i(dbVar.d(t), h8Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x03dc, code lost:
    
        if (r6 == 1048575) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03de, code lost:
    
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03e4, code lost:
    
        r3 = r9.f1054i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03e8, code lost:
    
        if (r3 >= r9.f1055j) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03ea, code lost:
    
        r4 = r9.f1053h[r3];
        r5 = r9.a[r4];
        r5 = com.google.android.gms.internal.measurement.nb.s(r12, r9.i(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03fc, code lost:
    
        if (r5 != null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0403, code lost:
    
        if (r9.Q(r4) != null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0405, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0408, code lost:
    
        r5 = (com.google.android.gms.internal.measurement.x9) r5;
        r0 = (com.google.android.gms.internal.measurement.w9) r9.P(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0410, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0413, code lost:
    
        if (r7 != 0) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0415, code lost:
    
        if (r0 != r32) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x041c, code lost:
    
        throw com.google.android.gms.internal.measurement.i9.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x041d, code lost:
    
        if (r0 > r32) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x041f, code lost:
    
        if (r1 != r7) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0421, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0427, code lost:
    
        throw com.google.android.gms.internal.measurement.i9.e();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int D(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.o7 r34) throws com.google.android.gms.internal.measurement.i9 {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.D(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.o7):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    @Override // com.google.android.gms.internal.measurement.oa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(T r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.a(java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final int b(T t) {
        return this.f1052g ? K(t) : J(t);
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final void c(T t) {
        int i2;
        int i3 = this.f1054i;
        while (true) {
            i2 = this.f1055j;
            if (i3 >= i2) {
                break;
            }
            long jI = i(this.f1053h[i3]) & 1048575;
            Object objS = nb.s(t, jI);
            if (objS != null) {
                ((x9) objS).g();
                nb.t(t, jI, objS);
            }
            i3++;
        }
        int length = this.f1053h.length;
        while (i2 < length) {
            this.f1056k.a(t, this.f1053h[i2]);
            i2++;
        }
        this.f1057l.e(t);
        if (this.f) {
            this.f1058m.c(t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03e4  */
    @Override // com.google.android.gms.internal.measurement.oa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(T r10, com.google.android.gms.internal.measurement.h8 r11) {
        /*
            Method dump skipped, instructions count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.d(java.lang.Object, com.google.android.gms.internal.measurement.h8):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // com.google.android.gms.internal.measurement.oa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(T r7, T r8) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.e(java.lang.Object, java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final void f(T t, byte[] bArr, int i2, int i3, o7 o7Var) throws i9 {
        if (this.f1052g) {
            R(t, bArr, i2, i3, o7Var);
        } else {
            D(t, bArr, i2, i3, 0, o7Var);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc A[PHI: r3
      0x00dc: PHI (r3v13 java.lang.Object) = (r3v10 java.lang.Object), (r3v14 java.lang.Object) binds: [B:66:0x00da, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.oa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(T r9) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ga.g(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final boolean h(T t, T t2) {
        int length = this.a.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int i3 = i(i2);
            long j2 = i3 & 1048575;
            switch (k(i3)) {
                case 0:
                    if (!q(t, t2, i2) || Double.doubleToLongBits(nb.q(t, j2)) != Double.doubleToLongBits(nb.q(t2, j2))) {
                        return false;
                    }
                    break;
                case 1:
                    if (!q(t, t2, i2) || Float.floatToIntBits(nb.o(t, j2)) != Float.floatToIntBits(nb.o(t2, j2))) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (!q(t, t2, i2) || nb.k(t, j2) != nb.k(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 3:
                    if (!q(t, t2, i2) || nb.k(t, j2) != nb.k(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 4:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 5:
                    if (!q(t, t2, i2) || nb.k(t, j2) != nb.k(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 6:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 7:
                    if (!q(t, t2, i2) || nb.m(t, j2) != nb.m(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 8:
                    if (!q(t, t2, i2) || !qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                case 9:
                    if (!q(t, t2, i2) || !qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                    break;
                case 10:
                    if (!q(t, t2, i2) || !qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                    break;
                case 11:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                case 12:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                case 13:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                    break;
                case 14:
                    if (!q(t, t2, i2) || nb.k(t, j2) != nb.k(t2, j2)) {
                        return false;
                    }
                    break;
                case 15:
                    if (!q(t, t2, i2) || nb.i(t, j2) != nb.i(t2, j2)) {
                        return false;
                    }
                    break;
                case 16:
                    if (!q(t, t2, i2) || nb.k(t, j2) != nb.k(t2, j2)) {
                        return false;
                    }
                    break;
                case 17:
                    if (!q(t, t2, i2) || !qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    if (!qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j3 = j(i2) & 1048575;
                    if (nb.i(t, j3) != nb.i(t2, j3) || !qa.d(nb.s(t, j2), nb.s(t2, j2))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        if (!this.f1057l.d(t).equals(this.f1057l.d(t2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.f1058m.b(t);
        this.f1058m.b(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final T zza() {
        return (T) ((z8) this.e).w(4, null, null);
    }
}
