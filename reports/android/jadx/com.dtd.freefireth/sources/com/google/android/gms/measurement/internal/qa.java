package com.google.android.gms.measurement.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes.dex */
abstract class qa {
    final String a;
    final int b;
    Boolean c;
    Boolean d;
    Long e;
    Long f;

    qa(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    private static Boolean d(String str, com.google.android.gms.internal.measurement.s3 s3Var, boolean z, String str2, List<String> list, String str3, r3 r3Var) {
        boolean zStartsWith;
        if (s3Var == com.google.android.gms.internal.measurement.s3.IN_LIST) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && s3Var != com.google.android.gms.internal.measurement.s3.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        com.google.android.gms.internal.measurement.m3 m3Var = com.google.android.gms.internal.measurement.m3.UNKNOWN_COMPARISON_TYPE;
        switch (s3Var.ordinal()) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (r3Var != null) {
                        r3Var.r().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                zStartsWith = str.startsWith(str2);
                break;
            case 3:
                zStartsWith = str.endsWith(str2);
                break;
            case 4:
                zStartsWith = str.contains(str2);
                break;
            case 5:
                zStartsWith = str.equals(str2);
                break;
            case 6:
                if (list != null) {
                    zStartsWith = list.contains(str);
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        return Boolean.valueOf(zStartsWith);
    }

    static Boolean e(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.t3 t3Var, r3 r3Var) {
        List<String> list;
        com.google.android.gms.common.internal.q.k(t3Var);
        if (str == null || !t3Var.x() || t3Var.y() == com.google.android.gms.internal.measurement.s3.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        com.google.android.gms.internal.measurement.s3 s3VarY = t3Var.y();
        com.google.android.gms.internal.measurement.s3 s3Var = com.google.android.gms.internal.measurement.s3.IN_LIST;
        if (s3VarY == s3Var) {
            if (t3Var.E() == 0) {
                return null;
            }
        } else if (!t3Var.z()) {
            return null;
        }
        com.google.android.gms.internal.measurement.s3 s3VarY2 = t3Var.y();
        boolean zC = t3Var.C();
        String strA = (zC || s3VarY2 == com.google.android.gms.internal.measurement.s3.REGEXP || s3VarY2 == s3Var) ? t3Var.A() : t3Var.A().toUpperCase(Locale.ENGLISH);
        if (t3Var.E() == 0) {
            list = null;
        } else {
            List<String> listD = t3Var.D();
            if (!zC) {
                ArrayList arrayList = new ArrayList(listD.size());
                Iterator<String> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                listD = Collections.unmodifiableList(arrayList);
            }
            list = listD;
        }
        return d(str, s3VarY2, zC, strA, list, s3VarY2 == com.google.android.gms.internal.measurement.s3.REGEXP ? strA : null, r3Var);
    }

    static Boolean g(long j2, com.google.android.gms.internal.measurement.n3 n3Var) {
        try {
            return j(new BigDecimal(j2), n3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(double d, com.google.android.gms.internal.measurement.n3 n3Var) {
        try {
            return j(new BigDecimal(d), n3Var, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.n3 n3Var) {
        if (!x9.C(str)) {
            return null;
        }
        try {
            return j(new BigDecimal(str), n3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Boolean j(java.math.BigDecimal r8, com.google.android.gms.internal.measurement.n3 r9, double r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.qa.j(java.math.BigDecimal, com.google.android.gms.internal.measurement.n3, double):java.lang.Boolean");
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
