package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.td;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class j extends m9 {
    private static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f1219g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f1220h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"};

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f1221i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f1222j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f1223k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f1224l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f1225m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final i d;
    private final i9 e;

    j(v9 v9Var) {
        super(v9Var);
        this.e = new i9(this.a.e());
        this.a.z();
        this.d = new i(this, this.a.c(), "google_app_measurement.db");
    }

    static final void J(ContentValues contentValues, String str, Object obj) {
        com.google.android.gms.common.internal.q.g("value");
        com.google.android.gms.common.internal.q.k(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long K(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j2;
            } catch (SQLiteException e) {
                this.a.d().o().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long L(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    return cursorRawQuery.getLong(0);
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j2;
            } catch (SQLiteException e) {
                this.a.d().o().c("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0249: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:108:0x0249 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    public final void I(String str, long j2, long j3, u9 u9Var) throws Throwable {
        ?? IsEmpty;
        Cursor cursor;
        String str2;
        Cursor cursorRawQuery;
        String string;
        char c;
        String str3;
        String[] strArr;
        com.google.android.gms.common.internal.q.k(u9Var);
        h();
        j();
        Cursor cursor2 = null;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                IsEmpty = TextUtils.isEmpty(null);
                try {
                    if (IsEmpty != 0) {
                        String[] strArr2 = j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)};
                        str2 = j3 != -1 ? "rowid <= ? and " : "";
                        StringBuilder sb = new StringBuilder(str2.length() + 148);
                        sb.append("select app_id, metadata_fingerprint from raw_events where ");
                        sb.append(str2);
                        sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseP.rawQuery(sb.toString(), strArr2);
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        String[] strArr3 = j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null};
                        str2 = j3 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb2 = new StringBuilder(str2.length() + 84);
                        sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb2.append(str2);
                        sb2.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseP.rawQuery(sb2.toString(), strArr3);
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        }
                        string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                    }
                    Cursor cursor3 = cursorRawQuery;
                    String str4 = string;
                    try {
                        Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, str4}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                this.a.d().o().b("Raw event metadata record is missing. appId", r3.x(string2));
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                    return;
                                }
                                return;
                            }
                            try {
                                byte[] blob = cursorQuery.getBlob(0);
                                try {
                                    com.google.android.gms.internal.measurement.r4 r4VarK0 = com.google.android.gms.internal.measurement.s4.K0();
                                    x9.J(r4VarK0, blob);
                                    com.google.android.gms.internal.measurement.s4 s4VarP = r4VarK0.p();
                                    if (cursorQuery.moveToNext()) {
                                        this.a.d().r().b("Get multiple raw event metadata records, expected one. appId", r3.x(string2));
                                    }
                                    cursorQuery.close();
                                    com.google.android.gms.common.internal.q.k(s4VarP);
                                    u9Var.a = s4VarP;
                                    if (j3 != -1) {
                                        c = 1;
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr = new String[]{string2, str4, String.valueOf(j3)};
                                    } else {
                                        c = 1;
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr = new String[]{string2, str4};
                                    }
                                    String[] strArr4 = new String[4];
                                    strArr4[0] = "rowid";
                                    strArr4[c] = "name";
                                    strArr4[2] = "timestamp";
                                    strArr4[3] = "data";
                                    Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", strArr4, str3, strArr, null, null, "rowid", null);
                                    if (!cursorQuery2.moveToFirst()) {
                                        this.a.d().r().b("Raw event data disappeared while in transaction. appId", r3.x(string2));
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                            return;
                                        }
                                        return;
                                    }
                                    do {
                                        long j4 = cursorQuery2.getLong(0);
                                        byte[] blob2 = cursorQuery2.getBlob(3);
                                        try {
                                            com.google.android.gms.internal.measurement.j4 j4VarI = com.google.android.gms.internal.measurement.k4.I();
                                            x9.J(j4VarI, blob2);
                                            com.google.android.gms.internal.measurement.j4 j4Var = j4VarI;
                                            j4Var.I(cursorQuery2.getString(1));
                                            j4Var.K(cursorQuery2.getLong(2));
                                            if (!u9Var.a(j4, j4Var.p())) {
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (IOException e) {
                                            this.a.d().o().c("Data loss. Failed to merge raw event. appId", r3.x(string2), e);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                } catch (IOException e2) {
                                    this.a.d().o().c("Data loss. Failed to merge raw event metadata. appId", r3.x(string2), e2);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                IsEmpty = cursorQuery;
                                this.a.d().o().c("Data loss. Error selecting raw event. appId", r3.x(string2), e);
                                if (IsEmpty != 0) {
                                    IsEmpty.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor2 = cursorQuery;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        IsEmpty = cursor3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor3;
                    }
                } catch (SQLiteException e6) {
                    e = e6;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursor;
            }
        } catch (SQLiteException e7) {
            e = e7;
            IsEmpty = 0;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void M() {
        j();
        P().beginTransaction();
    }

    public final void N() {
        j();
        P().setTransactionSuccessful();
    }

    public final void O() {
        j();
        P().endTransaction();
    }

    final SQLiteDatabase P() {
        h();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.a.d().r().b("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.p Q(java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.Q(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.p");
    }

    public final void R(p pVar) {
        com.google.android.gms.common.internal.q.k(pVar);
        h();
        j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", pVar.a);
        contentValues.put("name", pVar.b);
        contentValues.put("lifetime_count", Long.valueOf(pVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(pVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(pVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(pVar.f1248g));
        contentValues.put("last_bundled_day", pVar.f1249h);
        contentValues.put("last_sampled_complex_event_id", pVar.f1250i);
        contentValues.put("last_sampling_rate", pVar.f1251j);
        contentValues.put("current_session_count", Long.valueOf(pVar.e));
        Boolean bool = pVar.f1252k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.a.d().o().b("Failed to insert/update event aggregates (got -1). appId", r3.x(pVar.a));
            }
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing event aggregates. appId", r3.x(pVar.a), e);
        }
    }

    public final void S(String str, String str2) {
        com.google.android.gms.common.internal.q.g(str);
        com.google.android.gms.common.internal.q.g(str2);
        h();
        j();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.d().o().d("Error deleting user property. appId", r3.x(str), this.a.H().r(str2), e);
        }
    }

    public final boolean T(aa aaVar) {
        com.google.android.gms.common.internal.q.k(aaVar);
        h();
        j();
        if (U(aaVar.a, aaVar.c) == null) {
            if (ca.j0(aaVar.c)) {
                if (K("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{aaVar.a}) >= this.a.z().u(aaVar.a, f3.G, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(aaVar.c)) {
                long jK = K("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{aaVar.a, aaVar.b});
                this.a.z();
                if (jK >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", aaVar.a);
        contentValues.put("origin", aaVar.b);
        contentValues.put("name", aaVar.c);
        contentValues.put("set_timestamp", Long.valueOf(aaVar.d));
        J(contentValues, "value", aaVar.e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.a.d().o().b("Failed to insert/update user property (got -1). appId", r3.x(aaVar.a));
            }
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing user property. appId", r3.x(aaVar.a), e);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.aa U(java.lang.String r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r9 = r21
            com.google.android.gms.common.internal.q.g(r20)
            com.google.android.gms.common.internal.q.g(r21)
            r19.h()
            r19.j()
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r19.P()     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            r0 = 3
            java.lang.String[] r13 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            java.lang.String r0 = "set_timestamp"
            r2 = 0
            r13[r2] = r0     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            java.lang.String r0 = "value"
            r3 = 1
            r13[r3] = r0     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            java.lang.String r0 = "origin"
            r4 = 2
            r13[r4] = r0     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            java.lang.String[] r15 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            r15[r2] = r20     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            r15[r3] = r9     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            java.lang.String r12 = "user_attributes"
            java.lang.String r14 = "app_id=? and name=?"
            r16 = 0
            r17 = 0
            r18 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L86 android.database.sqlite.SQLiteException -> L88
            boolean r0 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            if (r0 != 0) goto L47
            if (r11 == 0) goto L46
            r11.close()
        L46:
            return r10
        L47:
            long r6 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            java.lang.Object r8 = r1.o(r11, r3)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            if (r8 != 0) goto L57
            if (r11 == 0) goto L56
            r11.close()
        L56:
            return r10
        L57:
            java.lang.String r4 = r11.getString(r4)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.aa r0 = new com.google.android.gms.measurement.internal.aa     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            r2 = r0
            r3 = r20
            r5 = r21
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            boolean r2 = r11.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            if (r2 == 0) goto L7e
            com.google.android.gms.measurement.internal.a5 r2 = r1.a     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.r3 r2 = r2.d()     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.p3 r2 = r2.o()     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            java.lang.String r3 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.r3.x(r20)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
            r2.b(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L84 java.lang.Throwable -> Lad
        L7e:
            if (r11 == 0) goto L83
            r11.close()
        L83:
            return r0
        L84:
            r0 = move-exception
            goto L8a
        L86:
            r0 = move-exception
            goto Laf
        L88:
            r0 = move-exception
            r11 = r10
        L8a:
            com.google.android.gms.measurement.internal.a5 r2 = r1.a     // Catch: java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.r3 r2 = r2.d()     // Catch: java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.p3 r2 = r2.o()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.r3.x(r20)     // Catch: java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.a5 r5 = r1.a     // Catch: java.lang.Throwable -> Lad
            com.google.android.gms.measurement.internal.m3 r5 = r5.H()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r5 = r5.r(r9)     // Catch: java.lang.Throwable -> Lad
            r2.d(r3, r4, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r11 == 0) goto Lac
            r11.close()
        Lac:
            return r10
        Lad:
            r0 = move-exception
            r10 = r11
        Laf:
            if (r10 == 0) goto Lb4
            r10.close()
        Lb4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.U(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.aa");
    }

    public final List<aa> V(String str) {
        com.google.android.gms.common.internal.q.g(str);
        h();
        j();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objO = o(cursorQuery, 3);
                    if (objO == null) {
                        this.a.d().o().b("Read invalid user property value, ignoring it. appId", r3.x(str));
                    } else {
                        arrayList.add(new aa(str, str2, string, j2, objO));
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                this.a.d().o().c("Error querying user properties. appId", r3.x(str), e);
                List<aa> listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00af, code lost:
    
        r3 = r19.a.d().o();
        r19.a.z();
        r3.b("Read more than the max allowed user properties, ignoring excess", java.lang.Integer.valueOf(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF));
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.aa> W(java.lang.String r20, java.lang.String r21, java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.W(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean X(b bVar) {
        com.google.android.gms.common.internal.q.k(bVar);
        h();
        j();
        String str = bVar.a;
        com.google.android.gms.common.internal.q.k(str);
        if (U(str, bVar.c.b) == null) {
            long jK = K("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.a.z();
            if (jK >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", bVar.b);
        contentValues.put("name", bVar.c.b);
        Object objF = bVar.c.f();
        com.google.android.gms.common.internal.q.k(objF);
        J(contentValues, "value", objF);
        contentValues.put("active", Boolean.valueOf(bVar.e));
        contentValues.put("trigger_event_name", bVar.f);
        contentValues.put("trigger_timeout", Long.valueOf(bVar.f1170h));
        contentValues.put("timed_out_event", this.a.G().L(bVar.f1169g));
        contentValues.put("creation_timestamp", Long.valueOf(bVar.d));
        contentValues.put("triggered_event", this.a.G().L(bVar.f1171i));
        contentValues.put("triggered_timestamp", Long.valueOf(bVar.c.c));
        contentValues.put("time_to_live", Long.valueOf(bVar.f1172j));
        contentValues.put("expired_event", this.a.G().L(bVar.f1173k));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.a.d().o().b("Failed to insert/update conditional user property (got -1)", r3.x(str));
            }
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing conditional user property", r3.x(str), e);
        }
        return true;
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0155: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:30:0x0155 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.b Y(java.lang.String r34, java.lang.String r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.Y(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.b");
    }

    public final int Z(String str, String str2) {
        com.google.android.gms.common.internal.q.g(str);
        com.google.android.gms.common.internal.q.g(str2);
        h();
        j();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.d().o().d("Error deleting conditional property", r3.x(str), this.a.H().r(str2), e);
            return 0;
        }
    }

    public final List<b> a0(String str, String str2, String str3) {
        com.google.android.gms.common.internal.q.g(str);
        h();
        j();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x008f, code lost:
    
        r3 = r41.a.d().o();
        r41.a.z();
        r3.b("Read more than the max allowed conditional properties, ignoring extra", java.lang.Integer.valueOf(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF));
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.b> b0(java.lang.String r42, java.lang.String[] r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.b0(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0285: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:59:0x0285 */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.g5 c0(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.c0(java.lang.String):com.google.android.gms.measurement.internal.g5");
    }

    public final void d0(g5 g5Var) {
        com.google.android.gms.common.internal.q.k(g5Var);
        h();
        j();
        String strN = g5Var.N();
        com.google.android.gms.common.internal.q.k(strN);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strN);
        contentValues.put("app_instance_id", g5Var.O());
        contentValues.put("gmp_app_id", g5Var.Q());
        contentValues.put("resettable_device_id_hash", g5Var.W());
        contentValues.put("last_bundle_index", Long.valueOf(g5Var.i()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(g5Var.a0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(g5Var.c0()));
        contentValues.put("app_version", g5Var.e0());
        contentValues.put("app_store", g5Var.i0());
        contentValues.put("gmp_version", Long.valueOf(g5Var.k0()));
        contentValues.put("dev_cert_hash", Long.valueOf(g5Var.b()));
        contentValues.put("measurement_enabled", Boolean.valueOf(g5Var.f()));
        contentValues.put("day", Long.valueOf(g5Var.o()));
        contentValues.put("daily_public_events_count", Long.valueOf(g5Var.q()));
        contentValues.put("daily_events_count", Long.valueOf(g5Var.s()));
        contentValues.put("daily_conversions_count", Long.valueOf(g5Var.u()));
        contentValues.put("config_fetched_time", Long.valueOf(g5Var.j()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(g5Var.l()));
        contentValues.put("app_version_int", Long.valueOf(g5Var.g0()));
        contentValues.put("firebase_instance_id", g5Var.Y());
        contentValues.put("daily_error_events_count", Long.valueOf(g5Var.y()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(g5Var.w()));
        contentValues.put("health_monitor_sample", g5Var.B());
        contentValues.put("android_id", Long.valueOf(g5Var.E()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(g5Var.G()));
        contentValues.put("admob_app_id", g5Var.S());
        contentValues.put("dynamite_version", Long.valueOf(g5Var.d()));
        List<String> listK = g5Var.K();
        if (listK != null) {
            if (listK.size() == 0) {
                this.a.d().r().b("Safelisted events should not be an empty list. appId", strN);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listK));
            }
        }
        td.a();
        if (this.a.z().w(strN, f3.h0)) {
            contentValues.put("ga_app_id", g5Var.U());
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strN}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.a.d().o().b("Failed to insert/update app (got -1). appId", r3.x(strN));
            }
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing app. appId", r3.x(strN), e);
        }
    }

    public final h e0(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return f0(j2, str, 1L, false, false, z3, false, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.h f0(long r23, java.lang.String r25, long r26, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.f0(long, java.lang.String, long, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.measurement.internal.h");
    }

    public final void g0(String str, byte[] bArr, String str2) {
        com.google.android.gms.common.internal.q.g(str);
        h();
        j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        try {
            if (P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                this.a.d().o().b("Failed to update remote config (got 0). appId", r3.x(str));
            }
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing remote config. appId", r3.x(str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h0(com.google.android.gms.internal.measurement.s4 r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.h0(com.google.android.gms.internal.measurement.s4, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String i0() throws java.lang.Throwable {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.P()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L24 android.database.sqlite.SQLiteException -> L26
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L3e
            if (r2 == 0) goto L1c
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L3e
            if (r0 == 0) goto L1b
            r0.close()
        L1b:
            return r1
        L1c:
            if (r0 == 0) goto L21
            r0.close()
        L21:
            return r1
        L22:
            r2 = move-exception
            goto L29
        L24:
            r0 = move-exception
            goto L42
        L26:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L29:
            com.google.android.gms.measurement.internal.a5 r3 = r6.a     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.measurement.internal.r3 r3 = r3.d()     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.measurement.internal.p3 r3 = r3.o()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r4, r2)     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3d
            r0.close()
        L3d:
            return r1
        L3e:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L42:
            if (r1 == 0) goto L47
            r1.close()
        L47:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.i0():java.lang.String");
    }

    public final boolean j0() {
        return K("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    @Override // com.google.android.gms.measurement.internal.m9
    protected final boolean k() {
        return false;
    }

    final void m() {
        h();
        j();
        if (y()) {
            long jA = this.b.Z().f1281g.a();
            long jC = this.a.e().c();
            long jAbs = Math.abs(jC - jA);
            this.a.z();
            if (jAbs > f3.y.b(null).longValue()) {
                this.b.Z().f1281g.b(jC);
                h();
                j();
                if (y()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    this.a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.a.e().a()), String.valueOf(f.i())});
                    if (iDelete > 0) {
                        this.a.d().w().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    final void n(List<Long> list) throws SQLException {
        h();
        j();
        com.google.android.gms.common.internal.q.k(list);
        com.google.android.gms.common.internal.q.m(list.size());
        if (y()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 80);
            sb2.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb2.append(string);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (K(sb2.toString(), null) > 0) {
                this.a.d().r().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < ");
                sb3.append(Integer.MAX_VALUE);
                sb3.append(")");
                sQLiteDatabaseP.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                this.a.d().o().b("Error incrementing retry count. error", e);
            }
        }
    }

    final Object o(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.a.d().o().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.a.d().o().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.a.d().o().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final long p() {
        return L("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    protected final long q(String str, String str2) {
        long jL;
        com.google.android.gms.common.internal.q.g(str);
        com.google.android.gms.common.internal.q.g("first_open_count");
        h();
        j();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select ");
                sb.append("first_open_count");
                sb.append(" from app2 where app_id=?");
                jL = L(sb.toString(), new String[]{str}, -1L);
                if (jL == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.a.d().o().c("Failed to insert column (got -1). appId", r3.x(str), "first_open_count");
                        return -1L;
                    }
                    jL = 0;
                }
            } catch (SQLiteException e) {
                e = e;
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put("first_open_count", Long.valueOf(1 + jL));
                if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                    this.a.d().o().c("Failed to update column (got 0). appId", r3.x(str), "first_open_count");
                    return -1L;
                }
                sQLiteDatabaseP.setTransactionSuccessful();
                return jL;
            } catch (SQLiteException e2) {
                e = e2;
                j2 = jL;
                this.a.d().o().d("Error inserting column. appId", r3.x(str), "first_open_count", e);
                sQLiteDatabaseP.endTransaction();
                return j2;
            }
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    public final long r() {
        return L("select max(timestamp) from raw_events", null, 0L);
    }

    public final boolean s() {
        return K("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean t() {
        return K("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    public final long u(String str) {
        com.google.android.gms.common.internal.q.g(str);
        return L("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final boolean v(String str, Long l2, long j2, com.google.android.gms.internal.measurement.k4 k4Var) {
        h();
        j();
        com.google.android.gms.common.internal.q.k(k4Var);
        com.google.android.gms.common.internal.q.g(str);
        com.google.android.gms.common.internal.q.k(l2);
        byte[] bArrB = k4Var.b();
        this.a.d().w().c("Saving complex main event, appId, data size", this.a.H().p(str), Integer.valueOf(bArrB.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrB);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.d().o().b("Failed to insert complex main event (got -1). appId", r3.x(str));
            return false;
        } catch (SQLiteException e) {
            this.a.d().o().c("Error storing complex main event. appId", r3.x(str), e);
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00db: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:47:0x00db */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle w(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            r7.h()
            r7.j()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.P()     // Catch: java.lang.Throwable -> Lc1 android.database.sqlite.SQLiteException -> Lc3
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> Lc1 android.database.sqlite.SQLiteException -> Lc3
            r3 = 0
            r2[r3] = r8     // Catch: java.lang.Throwable -> Lc1 android.database.sqlite.SQLiteException -> Lc3
            java.lang.String r4 = "select parameters from default_event_params where app_id=?"
            android.database.Cursor r1 = r1.rawQuery(r4, r2)     // Catch: java.lang.Throwable -> Lc1 android.database.sqlite.SQLiteException -> Lc3
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r2 != 0) goto L32
            com.google.android.gms.measurement.internal.a5 r8 = r7.a     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.r3 r8 = r8.d()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.p3 r8 = r8.w()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            java.lang.String r2 = "Default event parameters not found"
            r8.a(r2)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r1 == 0) goto L31
            r1.close()
        L31:
            return r0
        L32:
            byte[] r2 = r1.getBlob(r3)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.internal.measurement.j4 r3 = com.google.android.gms.internal.measurement.k4.I()     // Catch: java.io.IOException -> La5 android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.x9.J(r3, r2)     // Catch: java.io.IOException -> La5 android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.internal.measurement.j4 r3 = (com.google.android.gms.internal.measurement.j4) r3     // Catch: java.io.IOException -> La5 android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.internal.measurement.z8 r2 = r3.p()     // Catch: java.io.IOException -> La5 android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.internal.measurement.k4 r2 = (com.google.android.gms.internal.measurement.k4) r2     // Catch: java.io.IOException -> La5 android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.v9 r8 = r7.b     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r8.Y()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            java.util.List r8 = r2.x()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            android.os.Bundle r2 = new android.os.Bundle     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r2.<init>()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            java.util.Iterator r8 = r8.iterator()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
        L57:
            boolean r3 = r8.hasNext()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r8.next()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.internal.measurement.o4 r3 = (com.google.android.gms.internal.measurement.o4) r3     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            java.lang.String r4 = r3.y()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            boolean r5 = r3.G()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r5 == 0) goto L75
            double r5 = r3.H()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r2.putDouble(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            goto L57
        L75:
            boolean r5 = r3.D()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r5 == 0) goto L83
            float r3 = r3.E()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r2.putFloat(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            goto L57
        L83:
            boolean r5 = r3.z()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r5 == 0) goto L91
            java.lang.String r3 = r3.A()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r2.putString(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            goto L57
        L91:
            boolean r5 = r3.B()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r5 == 0) goto L57
            long r5 = r3.C()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r2.putLong(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            goto L57
        L9f:
            if (r1 == 0) goto La4
            r1.close()
        La4:
            return r2
        La5:
            r2 = move-exception
            com.google.android.gms.measurement.internal.a5 r3 = r7.a     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.r3 r3 = r3.d()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.p3 r3 = r3.o()     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.r3.x(r8)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            r3.c(r4, r8, r2)     // Catch: android.database.sqlite.SQLiteException -> Lbf java.lang.Throwable -> Lda
            if (r1 == 0) goto Lbe
            r1.close()
        Lbe:
            return r0
        Lbf:
            r8 = move-exception
            goto Lc5
        Lc1:
            r8 = move-exception
            goto Ldc
        Lc3:
            r8 = move-exception
            r1 = r0
        Lc5:
            com.google.android.gms.measurement.internal.a5 r2 = r7.a     // Catch: java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.r3 r2 = r2.d()     // Catch: java.lang.Throwable -> Lda
            com.google.android.gms.measurement.internal.p3 r2 = r2.o()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r3 = "Error selecting default event parameters"
            r2.b(r3, r8)     // Catch: java.lang.Throwable -> Lda
            if (r1 == 0) goto Ld9
            r1.close()
        Ld9:
            return r0
        Lda:
            r8 = move-exception
            r0 = r1
        Ldc:
            if (r0 == 0) goto Le1
            r0.close()
        Le1:
            goto Le3
        Le2:
            throw r8
        Le3:
            goto Le2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.w(java.lang.String):android.os.Bundle");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0334, code lost:
    
        if (r3.D() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0336, code lost:
    
        r0 = java.lang.Boolean.valueOf(r3.E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x033f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0340, code lost:
    
        r11.put("session_scoped", r0);
        r11.put("data", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0354, code lost:
    
        if (P().insertWithOnConflict("property_filters", null, r11, 5) != (-1)) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0356, code lost:
    
        r23.a.d().o().b("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.r3.x(r24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x036a, code lost:
    
        r0 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x036e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x036f, code lost:
    
        r3 = r23.a.d().o();
        r4 = "Error storing property filter. appId";
        r7 = com.google.android.gms.measurement.internal.r3.x(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0381, code lost:
    
        j();
        h();
        com.google.android.gms.common.internal.q.g(r24);
        r0 = P();
        r3 = r17;
        r0.delete("property_filters", r3, new java.lang.String[]{r24, java.lang.String.valueOf(r10)});
        r0.delete("event_filters", r3, new java.lang.String[]{r24, java.lang.String.valueOf(r10)});
        r17 = r3;
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03b8, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0187, code lost:
    
        r0.c(r7, r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x018b, code lost:
    
        r11 = r0.z().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0197, code lost:
    
        if (r11.hasNext() == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01a3, code lost:
    
        if (r11.next().x() != false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a5, code lost:
    
        r0 = r23.a.d().r();
        r7 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
        r8 = com.google.android.gms.measurement.internal.r3.x(r24);
        r10 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ba, code lost:
    
        r11 = r0.C().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d0, code lost:
    
        if (r11.hasNext() == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01d2, code lost:
    
        r12 = r11.next();
        j();
        h();
        com.google.android.gms.common.internal.q.g(r24);
        com.google.android.gms.common.internal.q.k(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r12.z()) == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ee, code lost:
    
        r0 = r23.a.d().r();
        r8 = com.google.android.gms.measurement.internal.r3.x(r24);
        r11 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0206, code lost:
    
        if (r12.x() == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0208, code lost:
    
        r20 = java.lang.Integer.valueOf(r12.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0213, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0215, code lost:
    
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r8, r11, java.lang.String.valueOf(r20));
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0220, code lost:
    
        r3 = r12.b();
        r21 = r4;
        r4 = new android.content.ContentValues();
        r4.put("app_id", r24);
        r4.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0239, code lost:
    
        if (r12.x() == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x023b, code lost:
    
        r8 = java.lang.Integer.valueOf(r12.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0244, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0245, code lost:
    
        r4.put("filter_id", r8);
        r4.put("event_name", r12.z());
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0255, code lost:
    
        if (r12.I() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0257, code lost:
    
        r8 = java.lang.Boolean.valueOf(r12.J());
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0260, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0261, code lost:
    
        r4.put("session_scoped", r8);
        r4.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0275, code lost:
    
        if (P().insertWithOnConflict("event_filters", null, r4, 5) != (-1)) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0277, code lost:
    
        r23.a.d().o().b("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.r3.x(r24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x028a, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0290, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0291, code lost:
    
        r3 = r23.a.d().o();
        r4 = "Error storing event filter. appId";
        r7 = com.google.android.gms.measurement.internal.r3.x(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02a1, code lost:
    
        r3.c(r4, r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02a6, code lost:
    
        r21 = r4;
        r0 = r0.z().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02b4, code lost:
    
        if (r0.hasNext() == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02b6, code lost:
    
        r3 = r0.next();
        j();
        h();
        com.google.android.gms.common.internal.q.g(r24);
        com.google.android.gms.common.internal.q.k(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02d0, code lost:
    
        if (android.text.TextUtils.isEmpty(r3.z()) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02d2, code lost:
    
        r0 = r23.a.d().r();
        r7 = com.google.android.gms.measurement.internal.r3.x(r24);
        r8 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02ea, code lost:
    
        if (r3.x() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02ec, code lost:
    
        r3 = java.lang.Integer.valueOf(r3.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02f5, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02f6, code lost:
    
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r7, r8, java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02ff, code lost:
    
        r4 = r3.b();
        r11 = new android.content.ContentValues();
        r11.put("app_id", r24);
        r11.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0316, code lost:
    
        if (r3.x() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0318, code lost:
    
        r12 = java.lang.Integer.valueOf(r3.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0321, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0322, code lost:
    
        r11.put("filter_id", r12);
        r22 = r0;
        r11.put("property_name", r3.z());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void x(java.lang.String r24, java.util.List<com.google.android.gms.internal.measurement.f3> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j.x(java.lang.String, java.util.List):void");
    }

    protected final boolean y() {
        Context contextC = this.a.c();
        this.a.z();
        return contextC.getDatabasePath("google_app_measurement.db").exists();
    }
}
