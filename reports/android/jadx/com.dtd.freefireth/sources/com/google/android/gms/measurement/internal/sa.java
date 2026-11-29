package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
final class sa extends m9 {
    private String d;
    private Set<Integer> e;
    private Map<Integer, na> f;

    /* renamed from: g, reason: collision with root package name */
    private Long f1286g;

    /* renamed from: h, reason: collision with root package name */
    private Long f1287h;

    sa(v9 v9Var) {
        super(v9Var);
    }

    private final na n(Integer num) {
        if (this.f.containsKey(num)) {
            return this.f.get(num);
        }
        na naVar = new na(this, this.d, null);
        this.f.put(num, naVar);
        return naVar;
    }

    private final boolean o(int i2, int i3) {
        na naVar = this.f.get(Integer.valueOf(i2));
        if (naVar == null) {
            return false;
        }
        return naVar.d.get(i3);
    }

    @Override // com.google.android.gms.measurement.internal.m9
    protected final boolean k() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:394:0x0a16, code lost:
    
        if (r8 != false) goto L476;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d9 A[PHI: r0 r5
      0x02d9: PHI (r0v64 java.util.Map) = (r0v46 java.util.Map), (r0v66 java.util.Map), (r0v40 java.util.Map) binds: [B:124:0x0306, B:113:0x02e1, B:110:0x02d7] A[DONT_GENERATE, DONT_INLINE]
      0x02d9: PHI (r5v16 android.database.Cursor) = (r5v9 android.database.Cursor), (r5v17 android.database.Cursor), (r5v17 android.database.Cursor) binds: [B:124:0x0306, B:113:0x02e1, B:110:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x071c A[PHI: r0 r4 r13 r26 r28 r66
      0x071c: PHI (r0v98 java.util.Map) = (r0v100 java.util.Map), (r0v109 java.util.Map) binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x071c: PHI (r4v28 android.database.Cursor) = (r4v29 android.database.Cursor), (r4v31 android.database.Cursor) binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x071c: PHI (r13v12 java.lang.String) = (r13v13 java.lang.String), (r13v16 java.lang.String) binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x071c: PHI (r26v5 java.lang.String) = (r26v6 java.lang.String), (r26v8 java.lang.String) binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x071c: PHI (r28v7 java.lang.String) = (r28v8 java.lang.String), (r28v14 java.lang.String) binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x071c: PHI (r66v5 java.util.Iterator<com.google.android.gms.internal.measurement.k4>) = 
      (r66v6 java.util.Iterator<com.google.android.gms.internal.measurement.k4>)
      (r66v8 java.util.Iterator<com.google.android.gms.internal.measurement.k4>)
     binds: [B:288:0x0750, B:271:0x071a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08d3 A[PHI: r0 r9
      0x08d3: PHI (r0v148 java.util.Map) = (r0v150 java.util.Map), (r0v156 java.util.Map) binds: [B:355:0x08f7, B:344:0x08d1] A[DONT_GENERATE, DONT_INLINE]
      0x08d3: PHI (r9v41 android.database.Cursor) = (r9v42 android.database.Cursor), (r9v43 android.database.Cursor) binds: [B:355:0x08f7, B:344:0x08d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0157 A[PHI: r0 r5
      0x0157: PHI (r0v182 java.util.Map) = (r0v181 java.util.Map), (r0v186 java.util.Map) binds: [B:53:0x0179, B:42:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r5v41 android.database.Cursor) = (r5v40 android.database.Cursor), (r5v43 android.database.Cursor) binds: [B:53:0x0179, B:42:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc A[Catch: SQLiteException -> 0x0226, all -> 0x0ad2, TRY_LEAVE, TryCatch #17 {SQLiteException -> 0x0226, blocks: (B:61:0x01b6, B:63:0x01bc, B:67:0x01ca, B:68:0x01cf, B:69:0x01d9, B:70:0x01e8, B:72:0x01f5), top: B:444:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ca A[Catch: SQLiteException -> 0x0226, all -> 0x0ad2, TRY_ENTER, TryCatch #17 {SQLiteException -> 0x0226, blocks: (B:61:0x01b6, B:63:0x01bc, B:67:0x01ca, B:68:0x01cf, B:69:0x01d9, B:70:0x01e8, B:72:0x01f5), top: B:444:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025d  */
    /* JADX WARN: Type inference failed for: r4v41, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List<com.google.android.gms.internal.measurement.g4> m(java.lang.String r65, java.util.List<com.google.android.gms.internal.measurement.k4> r66, java.util.List<com.google.android.gms.internal.measurement.d5> r67, java.lang.Long r68, java.lang.Long r69) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.sa.m(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }
}
