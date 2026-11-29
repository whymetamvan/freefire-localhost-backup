package m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: j, reason: collision with root package name */
    public static final a f2303j = new a(null);

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f2304k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f2305l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f2306m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: n, reason: collision with root package name */
    private static final Pattern f2307n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    private final String a;
    private final String b;
    private final long c;
    private final String d;
    private final String e;
    private final boolean f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2308g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f2309h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f2310i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(l.y.c.f fVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final int a(java.lang.String r6, int r7, int r8, boolean r9) {
            /*
                r5 = this;
            L0:
                if (r7 >= r8) goto L49
                int r0 = r7 + 1
                char r1 = r6.charAt(r7)
                r2 = 32
                r3 = 1
                r4 = 0
                if (r1 >= r2) goto L12
                r2 = 9
                if (r1 != r2) goto L41
            L12:
                r2 = 127(0x7f, float:1.78E-43)
                if (r1 >= r2) goto L41
                r2 = 57
                if (r1 > r2) goto L20
                r2 = 48
                if (r2 > r1) goto L20
                r2 = 1
                goto L21
            L20:
                r2 = 0
            L21:
                if (r2 != 0) goto L41
                r2 = 122(0x7a, float:1.71E-43)
                if (r1 > r2) goto L2d
                r2 = 97
                if (r2 > r1) goto L2d
                r2 = 1
                goto L2e
            L2d:
                r2 = 0
            L2e:
                if (r2 != 0) goto L41
                r2 = 90
                if (r1 > r2) goto L3a
                r2 = 65
                if (r2 > r1) goto L3a
                r2 = 1
                goto L3b
            L3a:
                r2 = 0
            L3b:
                if (r2 != 0) goto L41
                r2 = 58
                if (r1 != r2) goto L42
            L41:
                r4 = 1
            L42:
                r1 = r9 ^ 1
                if (r4 != r1) goto L47
                return r7
            L47:
                r7 = r0
                goto L0
            L49:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: m.m.a.a(java.lang.String, int, int, boolean):int");
        }

        private final boolean b(String str, String str2) {
            if (l.y.c.i.a(str, str2)) {
                return true;
            }
            return l.d0.p.k(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !m.h0.d.g(str);
        }

        private final String f(String str) {
            if (!(!l.d0.p.k(str, ".", false, 2, null))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String strE = m.h0.c.e(l.d0.q.b0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i2, int i3) throws NumberFormatException {
            int iA = a(str, i2, i3, false);
            Matcher matcher = m.f2307n.matcher(str);
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int iN = -1;
            int i7 = -1;
            int i8 = -1;
            while (iA < i3) {
                int iA2 = a(str, iA + 1, i3, true);
                matcher.region(iA, iA2);
                if (i5 == -1 && matcher.usePattern(m.f2307n).matches()) {
                    String strGroup = matcher.group(1);
                    l.y.c.i.d(strGroup, "matcher.group(1)");
                    i5 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    l.y.c.i.d(strGroup2, "matcher.group(2)");
                    i7 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    l.y.c.i.d(strGroup3, "matcher.group(3)");
                    i8 = Integer.parseInt(strGroup3);
                } else if (i6 == -1 && matcher.usePattern(m.f2306m).matches()) {
                    String strGroup4 = matcher.group(1);
                    l.y.c.i.d(strGroup4, "matcher.group(1)");
                    i6 = Integer.parseInt(strGroup4);
                } else if (iN == -1 && matcher.usePattern(m.f2305l).matches()) {
                    String strGroup5 = matcher.group(1);
                    l.y.c.i.d(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    l.y.c.i.d(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    l.y.c.i.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.f2305l.pattern();
                    l.y.c.i.d(strPattern, "MONTH_PATTERN.pattern()");
                    iN = l.d0.q.N(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i4 == -1 && matcher.usePattern(m.f2304k).matches()) {
                    String strGroup6 = matcher.group(1);
                    l.y.c.i.d(strGroup6, "matcher.group(1)");
                    i4 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i3, false);
            }
            if (70 <= i4 && i4 < 100) {
                i4 += 1900;
            }
            if (i4 >= 0 && i4 < 70) {
                i4 += 2000;
            }
            if (!(i4 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(iN != -1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(1 <= i6 && i6 < 32)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i5 >= 0 && i5 < 24)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i7 >= 0 && i7 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i8 >= 0 && i8 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(m.h0.d.e);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i4);
            gregorianCalendar.set(2, iN - 1);
            gregorianCalendar.set(5, i6);
            gregorianCalendar.set(11, i5);
            gregorianCalendar.set(12, i7);
            gregorianCalendar.set(13, i8);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) throws NumberFormatException {
            try {
                long j2 = Long.parseLong(str);
                if (j2 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j2;
            } catch (NumberFormatException e) {
                if (new l.d0.f("-?\\d+").a(str)) {
                    return l.d0.p.x(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e;
            }
        }

        public final m c(v vVar, String str) {
            l.y.c.i.e(vVar, "url");
            l.y.c.i.e(str, "setCookie");
            return d(System.currentTimeMillis(), vVar, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x00dc A[PHI: r1
          0x00dc: PHI (r1v23 long) = (r1v8 long), (r1v11 long) binds: [B:45:0x00da, B:56:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final m.m d(long r26, m.v r28, java.lang.String r29) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 369
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: m.m.a.d(long, m.v, java.lang.String):m.m");
        }

        public final List<m> e(v vVar, u uVar) {
            l.y.c.i.e(vVar, "url");
            l.y.c.i.e(uVar, "headers");
            List<String> listJ = uVar.j("Set-Cookie");
            int size = listJ.size();
            ArrayList arrayList = null;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                m mVarC = c(vVar, listJ.get(i2));
                if (mVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarC);
                }
                i2 = i3;
            }
            if (arrayList == null) {
                return l.t.m.g();
            }
            List<m> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            l.y.c.i.d(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }
    }

    private m(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.f2308g = z2;
        this.f2309h = z3;
        this.f2310i = z4;
    }

    public /* synthetic */ m(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, l.y.c.f fVar) {
        this(str, str2, j2, str3, str4, z, z2, z3, z4);
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (l.y.c.i.a(mVar.a, this.a) && l.y.c.i.a(mVar.b, this.b) && mVar.c == this.c && l.y.c.i.a(mVar.d, this.d) && l.y.c.i.a(mVar.e, this.e) && mVar.f == this.f && mVar.f2308g == this.f2308g && mVar.f2309h == this.f2309h && mVar.f2310i == this.f2310i) {
                return true;
            }
        }
        return false;
    }

    public final long f() {
        return this.c;
    }

    public final boolean g() {
        return this.f2310i;
    }

    public final boolean h() {
        return this.f2308g;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + defpackage.b.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + defpackage.a.a(this.f)) * 31) + defpackage.a.a(this.f2308g)) * 31) + defpackage.a.a(this.f2309h)) * 31) + defpackage.a.a(this.f2310i);
    }

    public final String i() {
        return this.a;
    }

    public final String j() {
        return this.e;
    }

    public final boolean k() {
        return this.f2309h;
    }

    public final boolean l() {
        return this.f;
    }

    public final String m(boolean z) {
        String strB;
        StringBuilder sb = new StringBuilder();
        sb.append(i());
        sb.append('=');
        sb.append(n());
        if (k()) {
            if (f() == Long.MIN_VALUE) {
                strB = "; max-age=0";
            } else {
                sb.append("; expires=");
                strB = m.h0.i.c.b(new Date(f()));
            }
            sb.append(strB);
        }
        if (!g()) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(e());
        }
        sb.append("; path=");
        sb.append(j());
        if (l()) {
            sb.append("; secure");
        }
        if (h()) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        l.y.c.i.d(string, "toString()");
        return string;
    }

    public final String n() {
        return this.b;
    }

    public String toString() {
        return m(false);
    }
}
